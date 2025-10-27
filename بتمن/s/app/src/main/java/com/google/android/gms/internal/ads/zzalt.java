package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzalt {

    /* renamed from: a, reason: collision with root package name */
    private static zzv f8098a;

    /* renamed from: b, reason: collision with root package name */
    private static final Object f8099b = new Object();

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    private static final zzalz<Void> f8100c = new j3();

    public zzalt(Context context) {
        c(context.getApplicationContext() != null ? context.getApplicationContext() : context);
    }

    @VisibleForTesting
    private static zzv c(Context context) {
        zzv zzvVar;
        zzv zzvVar2;
        synchronized (f8099b) {
            if (f8098a == null) {
                zznk.a(context);
                if (((Boolean) zzkb.g().c(zznk.V3)).booleanValue()) {
                    zzvVar2 = zzaln.d(context);
                } else {
                    zzvVar2 = new zzv(new zzam(new File(context.getCacheDir(), "volley")), new zzaj((zzai) new zzas()));
                    zzvVar2.a();
                }
                f8098a = zzvVar2;
            }
            zzvVar = f8098a;
        }
        return zzvVar;
    }

    public final zzanz<String> a(int i8, String str, Map<String, String> map, byte[] bArr) {
        o3 o3Var = new o3(null);
        m3 m3Var = new m3(this, str, o3Var);
        zzamy zzamyVar = new zzamy(null);
        n3 n3Var = new n3(this, i8, str, o3Var, m3Var, bArr, map, zzamyVar);
        if (zzamy.a()) {
            try {
                zzamyVar.f(str, "GET", n3Var.a(), n3Var.x());
            } catch (zza e8) {
                zzane.i(e8.getMessage());
            }
        }
        f8098a.b(n3Var);
        return o3Var;
    }

    @Deprecated
    public final <T> zzanz<T> b(String str, zzalz<T> zzalzVar) {
        zzaoj zzaojVar = new zzaoj();
        f8098a.b(new zzamb(str, zzaojVar));
        return zzano.d(zzano.c(zzaojVar, new l3(this, zzalzVar), zzaki.f8050a), Throwable.class, new k3(this, zzalzVar), zzaoe.f8158b);
    }

    public final zzanz<String> d(String str, Map<String, String> map) {
        return a(0, str, map, null);
    }
}
