package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.zzbv;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzadh
/* loaded from: classes.dex */
public final class zzsm implements zzm {

    /* renamed from: a, reason: collision with root package name */
    private zzsf f9831a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9832b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f9833c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f9834d = new Object();

    public zzsm(Context context) {
        this.f9833c = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        synchronized (this.f9834d) {
            zzsf zzsfVar = this.f9831a;
            if (zzsfVar == null) {
                return;
            }
            zzsfVar.e();
            this.f9831a = null;
            Binder.flushPendingCommands();
        }
    }

    static /* synthetic */ boolean d(zzsm zzsmVar, boolean z8) {
        zzsmVar.f9832b = true;
        return true;
    }

    private final Future<ParcelFileDescriptor> f(zzsg zzsgVar) {
        xh xhVar = new xh(this);
        yh yhVar = new yh(this, xhVar, zzsgVar);
        bi biVar = new bi(this, xhVar);
        synchronized (this.f9834d) {
            zzsf zzsfVar = new zzsf(this.f9833c, zzbv.u().b(), yhVar, biVar);
            this.f9831a = zzsfVar;
            zzsfVar.v();
        }
        return xhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final zzp a(zzr<?> zzrVar) throws zzae {
        zzp zzpVar;
        zzsg zzsgVarR = zzsg.r(zzrVar);
        long jIntValue = ((Integer) zzkb.g().c(zznk.X3)).intValue();
        long jA = zzbv.m().a();
        try {
            try {
                zzsi zzsiVar = (zzsi) new zzaev(f(zzsgVarR).get(jIntValue, TimeUnit.MILLISECONDS)).r(zzsi.CREATOR);
                if (zzsiVar.f9823g) {
                    throw new zzae(zzsiVar.f9824h);
                }
                if (zzsiVar.f9827k.length != zzsiVar.f9828l.length) {
                    zzpVar = null;
                } else {
                    HashMap map = new HashMap();
                    int i8 = 0;
                    while (true) {
                        String[] strArr = zzsiVar.f9827k;
                        if (i8 >= strArr.length) {
                            break;
                        }
                        map.put(strArr[i8], zzsiVar.f9828l[i8]);
                        i8++;
                    }
                    zzpVar = new zzp(zzsiVar.f9825i, zzsiVar.f9826j, map, zzsiVar.f9829m, zzsiVar.f9830n);
                }
                return zzpVar;
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                long jA2 = zzbv.m().a() - jA;
                StringBuilder sb = new StringBuilder(52);
                sb.append("Http assets remote cache took ");
                sb.append(jA2);
                sb.append("ms");
                zzakb.l(sb.toString());
                return null;
            }
        } finally {
            long jA3 = zzbv.m().a() - jA;
            StringBuilder sb2 = new StringBuilder(52);
            sb2.append("Http assets remote cache took ");
            sb2.append(jA3);
            sb2.append("ms");
            zzakb.l(sb2.toString());
        }
    }
}
