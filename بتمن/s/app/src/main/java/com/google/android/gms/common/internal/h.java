package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class h extends com.google.android.gms.internal.common.zzi {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6056a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper);
        this.f6056a = baseGmsClient;
    }

    private static final void a(Message message) {
        zzc zzcVar = (zzc) message.obj;
        zzcVar.b();
        zzcVar.e();
    }

    private static final boolean b(Message message) {
        int i8 = message.what;
        return i8 == 2 || i8 == 1 || i8 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f6056a.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i8 = message.what;
        if ((i8 == 1 || i8 == 7 || ((i8 == 4 && !this.f6056a.y()) || message.what == 5)) && !this.f6056a.g()) {
            a(message);
            return;
        }
        int i9 = message.what;
        if (i9 == 4) {
            this.f6056a.f5965z = new ConnectionResult(message.arg2);
            if (BaseGmsClient.m0(this.f6056a)) {
                BaseGmsClient baseGmsClient = this.f6056a;
                if (!baseGmsClient.A) {
                    baseGmsClient.n0(3, null);
                    return;
                }
            }
            BaseGmsClient baseGmsClient2 = this.f6056a;
            ConnectionResult connectionResult = baseGmsClient2.f5965z != null ? baseGmsClient2.f5965z : new ConnectionResult(8);
            this.f6056a.f5955p.a(connectionResult);
            this.f6056a.Q(connectionResult);
            return;
        }
        if (i9 == 5) {
            BaseGmsClient baseGmsClient3 = this.f6056a;
            ConnectionResult connectionResult2 = baseGmsClient3.f5965z != null ? baseGmsClient3.f5965z : new ConnectionResult(8);
            this.f6056a.f5955p.a(connectionResult2);
            this.f6056a.Q(connectionResult2);
            return;
        }
        if (i9 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f6056a.f5955p.a(connectionResult3);
            this.f6056a.Q(connectionResult3);
            return;
        }
        if (i9 == 6) {
            this.f6056a.n0(5, null);
            BaseGmsClient baseGmsClient4 = this.f6056a;
            if (baseGmsClient4.f5960u != null) {
                baseGmsClient4.f5960u.C(message.arg2);
            }
            this.f6056a.R(message.arg2);
            BaseGmsClient.l0(this.f6056a, 5, 1, null);
            return;
        }
        if (i9 == 2 && !this.f6056a.a()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((zzc) message.obj).c();
            return;
        }
        int i10 = message.what;
        StringBuilder sb = new StringBuilder(45);
        sb.append("Don't know how to handle message: ");
        sb.append(i10);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
