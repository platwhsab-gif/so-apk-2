package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.math.BigInteger;
import java.util.Locale;

@zzadh
/* loaded from: classes.dex */
public final class zzajw {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f8020a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static String f8021b;

    public static String a(Context context, String str, String str2) {
        String str3;
        String str4;
        synchronized (f8020a) {
            if (f8021b == null && !TextUtils.isEmpty(str)) {
                try {
                    ClassLoader classLoader = context.createPackageContext(str2, 3).getClassLoader();
                    Class<?> cls = Class.forName("com.google.ads.mediation.b", false, classLoader);
                    BigInteger bigInteger = new BigInteger(new byte[1]);
                    String[] strArrSplit = str.split(",");
                    for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                        zzbv.f();
                        if (zzakk.x(classLoader, cls, strArrSplit[i8])) {
                            bigInteger = bigInteger.setBit(i8);
                        }
                    }
                    str4 = String.format(Locale.US, "%X", bigInteger);
                } catch (Throwable unused) {
                    str4 = "err";
                }
                f8021b = str4;
            }
            str3 = f8021b;
        }
        return str3;
    }

    public static String b() {
        String str;
        synchronized (f8020a) {
            str = f8021b;
        }
        return str;
    }
}
