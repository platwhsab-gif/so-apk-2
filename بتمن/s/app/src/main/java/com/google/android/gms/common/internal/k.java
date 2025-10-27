package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* loaded from: classes.dex */
final class k implements Handler.Callback {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ l f6064g;

    /* synthetic */ k(l lVar, zzp zzpVar) {
        this.f6064g = lVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        if (i8 == 0) {
            synchronized (this.f6064g.f6065f) {
                zzn zznVar = (zzn) message.obj;
                j jVar = (j) this.f6064g.f6065f.get(zznVar);
                if (jVar != null && jVar.i()) {
                    if (jVar.j()) {
                        jVar.g("GmsClientSupervisor");
                    }
                    this.f6064g.f6065f.remove(zznVar);
                }
            }
            return true;
        }
        if (i8 != 1) {
            return false;
        }
        synchronized (this.f6064g.f6065f) {
            zzn zznVar2 = (zzn) message.obj;
            j jVar2 = (j) this.f6064g.f6065f.get(zznVar2);
            if (jVar2 != null && jVar2.a() == 3) {
                String strValueOf = String.valueOf(zznVar2);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentNameB = jVar2.b();
                if (componentNameB == null) {
                    componentNameB = zznVar2.b();
                }
                if (componentNameB == null) {
                    String strD = zznVar2.d();
                    Preconditions.k(strD);
                    componentNameB = new ComponentName(strD, "unknown");
                }
                jVar2.onServiceDisconnected(componentNameB);
            }
        }
        return true;
    }
}
