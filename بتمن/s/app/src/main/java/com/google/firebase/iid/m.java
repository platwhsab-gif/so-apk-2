package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
/* loaded from: classes.dex */
final class m extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private l f10540a;

    public m(l lVar) {
        this.f10540a = lVar;
    }

    public final void a() {
        if (FirebaseInstanceId.z()) {
            Log.d("FirebaseInstanceId", "Connectivity change received registered");
        }
        this.f10540a.a().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l lVar = this.f10540a;
        if (lVar != null && lVar.c()) {
            if (FirebaseInstanceId.z()) {
                Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
            }
            FirebaseInstanceId.l(this.f10540a, 0L);
            this.f10540a.a().unregisterReceiver(this);
            this.f10540a = null;
        }
    }
}
