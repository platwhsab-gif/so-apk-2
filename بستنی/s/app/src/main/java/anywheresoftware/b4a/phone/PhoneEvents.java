package anywheresoftware.b4a.phone;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.SmsMessage;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.phone.Phone;
import java.util.HashMap;
import java.util.Map;

@BA.ShortName("PhoneEvents")
/* loaded from: classes.dex */
public class PhoneEvents {
    private BA ba;
    private BroadcastReceiver br;
    private String ev;
    private HashMap<String, ActionHandler> map = new HashMap<>();

    public PhoneEvents() {
        this.map.put("android.speech.tts.TTS_QUEUE_PROCESSING_COMPLETED", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.1
            {
                this.event = "_texttospeechfinish";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.net.conn.CONNECTIVITY_CHANGE", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.2
            {
                this.event = "_connectivitychanged";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                NetworkInfo ni = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                String type = ni.getTypeName();
                String state = ni.getState().toString();
                send(intent, new Object[]{type, state});
            }
        });
        this.map.put("android.intent.action.USER_PRESENT", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.3
            {
                this.event = "_userpresent";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.intent.action.ACTION_SHUTDOWN", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.4
            {
                this.event = "_shutdown";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.intent.action.SCREEN_ON", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.5
            {
                this.event = "_screenon";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.intent.action.SCREEN_OFF", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.6
            {
                this.event = "_screenoff";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.intent.action.PACKAGE_REMOVED", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.7
            {
                this.event = "_packageremoved";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, new Object[]{intent.getDataString()});
            }
        });
        this.map.put("android.intent.action.PACKAGE_ADDED", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.8
            {
                this.event = "_packageadded";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, new Object[]{intent.getDataString()});
            }
        });
        this.map.put("android.intent.action.DEVICE_STORAGE_LOW", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.9
            {
                this.event = "_devicestoragelow";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("b4a.smssent", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.10
            {
                this.event = "_smssentstatus";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                String msg = "";
                switch (this.resultCode) {
                    case -1:
                        msg = "OK";
                        break;
                    case 1:
                        msg = "GENERIC_FAILURE";
                        break;
                    case 2:
                        msg = "RADIO_OFF";
                        break;
                    case 3:
                        msg = "NULL_PDU";
                        break;
                    case 4:
                        msg = "NO_SERVICE";
                        break;
                }
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(this.resultCode == -1);
                objArr[1] = msg;
                objArr[2] = intent.getStringExtra("phone");
                send(intent, objArr);
            }
        });
        this.map.put("b4a.smsdelivered", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.11
            {
                this.event = "_smsdelivered";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, new Object[]{intent.getStringExtra("phone")});
            }
        });
        this.map.put("android.intent.action.DEVICE_STORAGE_OK", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.12
            {
                this.event = "_devicestorageok";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                send(intent, null);
            }
        });
        this.map.put("android.intent.action.BATTERY_CHANGED", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.13
            {
                this.event = "_batterychanged";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                int level = intent.getIntExtra("level", 0);
                int scale = intent.getIntExtra("scale", 1);
                boolean plugged = intent.getIntExtra("plugged", 0) > 0;
                send(intent, new Object[]{Integer.valueOf(level), Integer.valueOf(scale), Boolean.valueOf(plugged)});
            }
        });
        this.map.put("android.intent.action.AIRPLANE_MODE", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.14
            {
                this.event = "_airplanemodechanged";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                boolean state = intent.getBooleanExtra("state", false);
                send(intent, new Object[]{Boolean.valueOf(state)});
            }
        });
        for (Map.Entry<String, ActionHandler> e : this.map.entrySet()) {
            e.getValue().action = e.getKey();
        }
    }

    public void InitializeWithPhoneState(BA ba, String EventName, Phone.PhoneId PhoneId) {
        this.map.put("android.intent.action.PHONE_STATE", new ActionHandler() { // from class: anywheresoftware.b4a.phone.PhoneEvents.15
            {
                this.event = "_phonestatechanged";
            }

            @Override // anywheresoftware.b4a.phone.PhoneEvents.ActionHandler
            public void handle(Intent intent) {
                String state = intent.getStringExtra("state");
                String incomingNumber = intent.getStringExtra("incoming_number");
                if (incomingNumber == null) {
                    incomingNumber = "";
                }
                send(intent, new Object[]{state, incomingNumber});
            }
        });
        this.map.get("android.intent.action.PHONE_STATE").action = "android.intent.action.PHONE_STATE";
        Initialize(ba, EventName);
    }

    public void Initialize(BA ba, String EventName) {
        this.ba = ba;
        this.ev = EventName.toLowerCase(BA.cul);
        StopListening();
        this.br = new BroadcastReceiver() { // from class: anywheresoftware.b4a.phone.PhoneEvents.16
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ActionHandler ah;
                if (intent.getAction() != null && (ah = (ActionHandler) PhoneEvents.this.map.get(intent.getAction())) != null) {
                    ah.resultCode = getResultCode();
                    ah.handle(intent);
                }
            }
        };
        IntentFilter f1 = new IntentFilter();
        IntentFilter f2 = null;
        for (ActionHandler ah : this.map.values()) {
            if (ba.subExists(String.valueOf(this.ev) + ah.event)) {
                if (ah.action == "android.intent.action.PACKAGE_ADDED" || ah.action == "android.intent.action.PACKAGE_REMOVED") {
                    if (f2 == null) {
                        f2 = new IntentFilter();
                        f2.addDataScheme("package");
                    }
                    f2.addAction(ah.action);
                }
                f1.addAction(ah.action);
            }
        }
        BA.applicationContext.registerReceiver(this.br, f1);
        if (f2 != null) {
            BA.applicationContext.registerReceiver(this.br, f2);
        }
    }

    public void StopListening() {
        if (this.br != null) {
            BA.applicationContext.unregisterReceiver(this.br);
        }
        this.br = null;
    }

    private abstract class ActionHandler {
        public String action;
        public String event;
        public int resultCode;

        public abstract void handle(Intent intent);

        private ActionHandler() {
        }

        /* synthetic */ ActionHandler(PhoneEvents phoneEvents, ActionHandler actionHandler) {
            this();
        }

        protected void send(Intent intent, Object[] args) {
            final Object[] o;
            if (args == null) {
                o = new Object[1];
            } else {
                o = new Object[args.length + 1];
                System.arraycopy(args, 0, o, 0, args.length);
            }
            o[o.length - 1] = AbsObjectWrapper.ConvertToWrapper(new IntentWrapper(), intent);
            if (!BA.debugMode) {
                PhoneEvents.this.ba.raiseEvent(this, String.valueOf(PhoneEvents.this.ev) + this.event, o);
            } else {
                BA.handler.post(new BA.B4ARunnable() { // from class: anywheresoftware.b4a.phone.PhoneEvents.ActionHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PhoneEvents.this.ba.raiseEvent(this, String.valueOf(PhoneEvents.this.ev) + ActionHandler.this.event, o);
                    }
                });
            }
        }
    }

    @BA.ShortName("SmsInterceptor")
    public static class SMSInterceptor {
        private BA ba;
        private BroadcastReceiver br;
        private String eventName;

        public void Initialize(String EventName, BA ba) {
            Initialize2(EventName, ba, 0);
        }

        public void ListenToOutgoingMessages() {
            final Uri content = Uri.parse("content://sms");
            ContentObserver co = new ContentObserver(new Handler()) { // from class: anywheresoftware.b4a.phone.PhoneEvents.SMSInterceptor.1
                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    super.onChange(selfChange);
                    Cursor cursor = BA.applicationContext.getContentResolver().query(content, null, null, null, null);
                    if (cursor.moveToNext()) {
                        String protocol = cursor.getString(cursor.getColumnIndex("protocol"));
                        int type = cursor.getInt(cursor.getColumnIndex("type"));
                        if (protocol == null && type == 2) {
                            SMSInterceptor.this.ba.raiseEvent(null, String.valueOf(SMSInterceptor.this.eventName) + "_messagesent", Integer.valueOf(cursor.getInt(cursor.getColumnIndex("_id"))));
                            cursor.close();
                        }
                    }
                }
            };
            ContentResolver contentResolver = BA.applicationContext.getContentResolver();
            contentResolver.registerContentObserver(content, true, co);
        }

        public void Initialize2(String EventName, final BA ba, int Priority) {
            this.ba = ba;
            this.eventName = EventName.toLowerCase(BA.cul);
            this.br = new BroadcastReceiver() { // from class: anywheresoftware.b4a.phone.PhoneEvents.SMSInterceptor.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Bundle bundle;
                    if (intent.getAction().equals("android.provider.Telephony.SMS_RECEIVED") && (bundle = intent.getExtras()) != null) {
                        Object[] pduObj = (Object[]) bundle.get("pdus");
                        for (Object obj : pduObj) {
                            SmsMessage sm = SmsMessage.createFromPdu((byte[]) obj);
                            Boolean res = (Boolean) ba.raiseEvent(SMSInterceptor.this, String.valueOf(SMSInterceptor.this.eventName) + "_messagereceived", sm.getOriginatingAddress(), sm.getMessageBody());
                            if (res != null && res.booleanValue()) {
                                abortBroadcast();
                            }
                        }
                    }
                }
            };
            IntentFilter fil = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
            fil.setPriority(Priority);
            BA.applicationContext.registerReceiver(this.br, fil);
        }

        public void StopListening() {
            if (this.br != null) {
                BA.applicationContext.unregisterReceiver(this.br);
            }
            this.br = null;
        }
    }
}
