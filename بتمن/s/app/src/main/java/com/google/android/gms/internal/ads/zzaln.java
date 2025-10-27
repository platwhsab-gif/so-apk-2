package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;
import java.util.regex.Pattern;

@zzadh
/* loaded from: classes.dex */
public final class zzaln extends zzaj {

    /* renamed from: e, reason: collision with root package name */
    private final Context f8084e;

    private zzaln(Context context, zzar zzarVar) {
        super(zzarVar);
        this.f8084e = context;
    }

    public static zzv d(Context context) {
        zzv zzvVar = new zzv(new zzam(new File(context.getCacheDir(), "admob_volley")), new zzaln(context, new zzas()));
        zzvVar.a();
        return zzvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaj, com.google.android.gms.internal.ads.zzm
    public final zzp a(zzr<?> zzrVar) throws zzae {
        if (zzrVar.y() && zzrVar.c() == 0) {
            if (Pattern.matches((String) zzkb.g().c(zznk.W3), zzrVar.f())) {
                zzkb.b();
                if (zzamu.n(this.f8084e)) {
                    zzp zzpVarA = new zzsm(this.f8084e).a(zzrVar);
                    if (zzpVarA != null) {
                        String strValueOf = String.valueOf(zzrVar.f());
                        zzakb.l(strValueOf.length() != 0 ? "Got gmscore asset response: ".concat(strValueOf) : new String("Got gmscore asset response: "));
                        return zzpVarA;
                    }
                    String strValueOf2 = String.valueOf(zzrVar.f());
                    zzakb.l(strValueOf2.length() != 0 ? "Failed to get gmscore asset response: ".concat(strValueOf2) : new String("Failed to get gmscore asset response: "));
                }
            }
        }
        return super.a(zzrVar);
    }
}
