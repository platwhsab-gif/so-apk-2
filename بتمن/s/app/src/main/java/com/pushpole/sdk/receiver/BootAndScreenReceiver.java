package com.pushpole.sdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.PushPole;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import w3.c;
import y3.b;

/* loaded from: classes.dex */
public class BootAndScreenReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                f.h("pushpole: ACTION_SCREEN_ON", new Object[0]);
                b.e(context).k(Constants.a("\u0087EG"), String.valueOf(System.currentTimeMillis()));
                return;
            }
            if (!intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                if (intent.getAction().equals("android.intent.action.BOOT_COMPLETED")) {
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    c.a(context).e(Constants.a("\u0087ED"), strValueOf);
                    f.g("Inserting boot event time in ScheduledData DB", new com.pushpole.sdk.internal.log.c("data", strValueOf));
                    f.h("pushpole: Boot Complete Received!", new Object[0]);
                    PushPole.d(context);
                    return;
                }
                return;
            }
            f.h("pushpole: ACTION_SCREEN_OFF", new Object[0]);
            String strD = b.e(context).d(Constants.a("\u0087EG"), null);
            if (strD == null || strD.contains("-")) {
                return;
            }
            j jVar = new j();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < 0) {
                return;
            }
            jVar.put("on", strD);
            jVar.put("off", String.valueOf(jCurrentTimeMillis));
            c.a(context).d(Constants.a("\u0087EG"), jVar);
            f.g("Inserting screen On/Off time in ScheduledData DB", new com.pushpole.sdk.internal.log.c("data", jVar.i().toString()));
        } catch (Exception e8) {
            Log.e("PushPole", "Error occurred in PushPole broadcast receiver", e8);
            f.t("Error occurred in BootAndScreenReceiver", e8);
        }
    }
}
