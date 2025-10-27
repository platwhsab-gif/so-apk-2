package com.pushpole.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import g4.j;
import g4.k;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PushPoleListenerService extends Service {

    /* renamed from: g, reason: collision with root package name */
    private Intent f10779g;

    /* renamed from: h, reason: collision with root package name */
    private int f10780h;

    public class a extends AsyncTask<Void, Void, Void> {
        public a() {
        }

        private Void a() {
            j jVar;
            try {
                jVar = k.b(PushPoleListenerService.this.f10779g.getBundleExtra("json"));
            } catch (Exception unused) {
                jVar = new j();
            }
            PushPoleListenerService.this.onMessageReceived(jVar.i(), k.b(PushPoleListenerService.this.f10779g.getBundleExtra("messageContent")).i());
            PushPoleListenerService pushPoleListenerService = PushPoleListenerService.this;
            pushPoleListenerService.stopSelfResult(pushPoleListenerService.f10780h);
            return null;
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
            return a();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onMessageReceived(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        this.f10779g = intent;
        this.f10780h = i9;
        a aVar = new a();
        if (Build.VERSION.SDK_INT >= 11) {
            aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return 3;
        }
        aVar.execute(new Void[0]);
        return 3;
    }
}
