package com.google.firebase.iid;

import android.content.Intent;
import android.util.Log;

@Deprecated
/* loaded from: classes.dex */
public class FirebaseInstanceIdService extends z2.q {
    @Override // z2.q
    protected final Intent c(Intent intent) {
        return i.c().f10526d.poll();
    }

    @Override // z2.q
    public final void e(Intent intent) {
        if ("com.google.firebase.iid.TOKEN_REFRESH".equals(intent.getAction())) {
            f();
            return;
        }
        String stringExtra = intent.getStringExtra("CMD");
        if (stringExtra != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(intent.getExtras());
                StringBuilder sb = new StringBuilder(stringExtra.length() + 21 + strValueOf.length());
                sb.append("Received command: ");
                sb.append(stringExtra);
                sb.append(" - ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            if ("RST".equals(stringExtra) || "RST_FULL".equals(stringExtra)) {
                FirebaseInstanceId.a().A();
            } else if ("SYNC".equals(stringExtra)) {
                FirebaseInstanceId.a().C();
            }
        }
    }

    @Deprecated
    public void f() {
    }
}
