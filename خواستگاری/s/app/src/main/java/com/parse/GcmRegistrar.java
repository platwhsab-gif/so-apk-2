package com.parse;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
class GcmRegistrar {
    private static final String ERROR_EXTRA = "error";
    public static final String REGISTER_ACTION = "com.google.android.c2dm.intent.REGISTER";
    public static final String REGISTER_RESPONSE_ACTION = "com.google.android.c2dm.intent.REGISTRATION";
    private static final String REGISTRATION_ID_EXTRA = "registration_id";
    private static final String SENDER_ID = "1076345567071";
    private static final String TAG = "com.parse.GcmRegistrar";
    private Context context;
    private Object lock = new Object();
    private Request request = null;

    public static GcmRegistrar getInstance() {
        return Singleton.INSTANCE;
    }

    private static class Singleton {
        public static final GcmRegistrar INSTANCE = new GcmRegistrar(Parse.getApplicationContext());

        private Singleton() {
        }
    }

    public static void updateAsync() {
        Task.callInBackground(new Callable<Void>() { // from class: com.parse.GcmRegistrar.1
            @Override // java.util.concurrent.Callable
            public Void call() {
                GcmRegistrar.getInstance().update();
                return null;
            }
        });
    }

    GcmRegistrar(Context context) {
        this.context = null;
        this.context = context;
    }

    public void register() {
        if (ManifestInfo.getPushType() == PushType.GCM) {
            synchronized (this.lock) {
                ParseInstallation installation = ParseInstallation.getCurrentInstallation();
                if (installation.getDeviceToken() == null || installation.isDeviceTokenStale()) {
                    if (installation.getPushType() != PushType.GCM) {
                        installation.setPushType(PushType.GCM);
                        installation.saveEventually();
                    }
                    sendRegistrationRequest();
                }
            }
        }
    }

    public void update() {
        if (ParseInstallation.hasCurrentInstallation() && ManifestInfo.getPushType() == PushType.GCM) {
            synchronized (this.lock) {
                ParseInstallation installation = ParseInstallation.getCurrentInstallation();
                if (installation.getPushType() == PushType.GCM && (installation.getDeviceToken() == null || installation.isDeviceTokenStale())) {
                    sendRegistrationRequest();
                }
            }
        }
    }

    private void sendRegistrationRequest() {
        synchronized (this.lock) {
            if (this.request == null) {
                this.request = Request.createAndSend(this.context, SENDER_ID);
                this.request.getTask().continueWith(new Continuation<String, Void>() { // from class: com.parse.GcmRegistrar.2
                    @Override // com.parse.Continuation
                    public Void then(Task<String> task) {
                        Exception e = task.getError();
                        if (e != null) {
                            Parse.logE(GcmRegistrar.TAG, "Got error when trying to register for GCM push", e);
                        }
                        synchronized (GcmRegistrar.this.lock) {
                            GcmRegistrar.this.request = null;
                        }
                        return null;
                    }
                });
            }
        }
    }

    public boolean isRegistrationIntent(Intent intent) {
        return intent != null && REGISTER_RESPONSE_ACTION.equals(intent.getAction());
    }

    public void handleRegistrationIntent(Intent intent) {
        if (isRegistrationIntent(intent)) {
            String registrationId = intent.getStringExtra(REGISTRATION_ID_EXTRA);
            if (registrationId != null && registrationId.length() > 0) {
                ParseInstallation installation = ParseInstallation.getCurrentInstallation();
                installation.setPushType(PushType.GCM);
                installation.setDeviceToken(registrationId);
                installation.saveEventually();
            }
            synchronized (this.lock) {
                if (this.request != null) {
                    this.request.onReceiveResponseIntent(intent);
                }
            }
        }
    }

    int getRequestIdentifier() {
        int i;
        synchronized (this.lock) {
            i = this.request != null ? this.request.identifier : 0;
        }
        return i;
    }

    private static class Request {
        private static final int BACKOFF_INTERVAL_MS = 3000;
        private static final int MAX_RETRIES = 5;
        private static final String RETRY_ACTION = "com.parse.RetryGcmRegistration";
        private final PendingIntent appIntent;
        private final Context context;
        private final PendingIntent retryIntent;
        private final BroadcastReceiver retryReceiver;
        private final String senderId;
        private final Random random = new Random();
        private final int identifier = this.random.nextInt();
        private final Task<String>.TaskCompletionSource tcs = Task.create();
        private final AtomicInteger tries = new AtomicInteger(0);

        public static Request createAndSend(Context context, String senderId) {
            Request request = new Request(context, senderId);
            request.send();
            return request;
        }

        private Request(Context context, String senderId) {
            this.context = context;
            this.senderId = senderId;
            this.appIntent = PendingIntent.getBroadcast(this.context, this.identifier, new Intent(), 0);
            String packageName = this.context.getPackageName();
            Intent intent = new Intent(RETRY_ACTION).setPackage(packageName);
            intent.addCategory(packageName);
            intent.putExtra("random", this.identifier);
            this.retryIntent = PendingIntent.getBroadcast(this.context, this.identifier, intent, 0);
            this.retryReceiver = new BroadcastReceiver() { // from class: com.parse.GcmRegistrar.Request.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent2) {
                    if (intent2 != null && intent2.getIntExtra("random", 0) == Request.this.identifier) {
                        Request.this.send();
                    }
                }
            };
            IntentFilter filter = new IntentFilter();
            filter.addAction(RETRY_ACTION);
            filter.addCategory(packageName);
            context.registerReceiver(this.retryReceiver, filter);
        }

        public Task<String> getTask() {
            return this.tcs.getTask();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void send() {
            Intent intent = new Intent(GcmRegistrar.REGISTER_ACTION);
            intent.setPackage("com.google.android.gsf");
            intent.putExtra("sender", this.senderId);
            intent.putExtra("app", this.appIntent);
            ComponentName name = null;
            try {
                name = this.context.startService(intent);
            } catch (SecurityException e) {
            }
            if (name == null) {
                finish(null, "GSF_PACKAGE_NOT_AVAILABLE");
            }
            this.tries.incrementAndGet();
            Parse.logV(GcmRegistrar.TAG, "Sending GCM registration intent");
        }

        public void onReceiveResponseIntent(Intent intent) {
            String registrationId = intent.getStringExtra(GcmRegistrar.REGISTRATION_ID_EXTRA);
            String error = intent.getStringExtra(GcmRegistrar.ERROR_EXTRA);
            if (registrationId == null && error == null) {
                Parse.logE(GcmRegistrar.TAG, "Got no registration info in GCM onReceiveResponseIntent");
                return;
            }
            if ("SERVICE_NOT_AVAILABLE".equals(error) && this.tries.get() < 5) {
                AlarmManager manager = (AlarmManager) this.context.getSystemService("alarm");
                long delay = ((1 << this.tries.get()) * BACKOFF_INTERVAL_MS) + this.random.nextInt(BACKOFF_INTERVAL_MS);
                long start = SystemClock.elapsedRealtime() + delay;
                manager.set(2, start, this.retryIntent);
                return;
            }
            finish(registrationId, error);
        }

        private void finish(String registrationId, String error) {
            boolean didSetResult;
            if (registrationId != null) {
                didSetResult = this.tcs.trySetResult(registrationId);
            } else {
                didSetResult = this.tcs.trySetError(new Exception("GCM registration error: " + error));
            }
            if (didSetResult) {
                this.appIntent.cancel();
                this.retryIntent.cancel();
                this.context.unregisterReceiver(this.retryReceiver);
            }
        }
    }
}
