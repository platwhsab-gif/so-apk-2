package com.google.android.gms.gcm;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* loaded from: classes.dex */
final class c extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ GoogleCloudMessaging f6385a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(GoogleCloudMessaging googleCloudMessaging, Looper looper) {
        super(looper);
        this.f6385a = googleCloudMessaging;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null || !(message.obj instanceof Intent)) {
            Log.w("GCM", "Dropping invalid message");
        }
        Intent intent = (Intent) message.obj;
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
            this.f6385a.f6347c.add(intent);
        } else {
            if (this.f6385a.b(intent)) {
                return;
            }
            intent.setPackage(this.f6385a.f6345a.getPackageName());
            this.f6385a.f6345a.sendBroadcast(intent);
        }
    }
}
