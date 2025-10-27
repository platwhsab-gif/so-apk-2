package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzae;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class j {

    /* renamed from: e, reason: collision with root package name */
    private static volatile zzaf f6144e;

    /* renamed from: g, reason: collision with root package name */
    private static Context f6146g;

    /* renamed from: a, reason: collision with root package name */
    static final h f6140a = new b(f.T("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* renamed from: b, reason: collision with root package name */
    static final h f6141b = new c(f.T("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* renamed from: c, reason: collision with root package name */
    static final h f6142c = new d(f.T("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: d, reason: collision with root package name */
    static final h f6143d = new e(f.T("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: f, reason: collision with root package name */
    private static final Object f6145f = new Object();

    static /* synthetic */ String a(boolean z8, String str, f fVar) throws Exception {
        String str2 = true != (!z8 && c(str, fVar, true, false).f6149a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestA = AndroidUtilsLight.a("SHA-1");
        Preconditions.k(messageDigestA);
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", str2, str, Hex.a(messageDigestA.digest(fVar.Z())), Boolean.valueOf(z8), "12451000.false");
    }

    static synchronized void b(Context context) {
        if (f6146g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f6146g = context.getApplicationContext();
        }
    }

    private static m c(final String str, final f fVar, final boolean z8, boolean z9) {
        try {
            d();
            Preconditions.k(f6146g);
            try {
                return f6144e.N3(new zzs(str, fVar, z8, z9), ObjectWrapper.Z(f6146g.getPackageManager())) ? m.a() : new l(new Callable() { // from class: com.google.android.gms.common.zzd
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return j.a(z8, str, fVar);
                    }
                }, null);
            } catch (RemoteException e8) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e8);
                return m.b("module call", e8);
            }
        } catch (DynamiteModule.LoadingException e9) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
            String strValueOf = String.valueOf(e9.getMessage());
            return m.b(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e9);
        }
    }

    private static void d() throws DynamiteModule.LoadingException {
        if (f6144e != null) {
            return;
        }
        Preconditions.k(f6146g);
        synchronized (f6145f) {
            if (f6144e == null) {
                f6144e = zzae.O(DynamiteModule.e(f6146g, DynamiteModule.f6305f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }
}
