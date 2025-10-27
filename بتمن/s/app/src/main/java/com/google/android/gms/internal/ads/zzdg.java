package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.UUID;

/* loaded from: classes.dex */
public final class zzdg {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f8909a = "0123456789abcdef".toCharArray();

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static long b(double d8, DisplayMetrics displayMetrics) {
        double d9 = displayMetrics.density;
        Double.isNaN(d9);
        return Math.round(d8 / d9);
    }

    public static String c(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        zzazr.a(th, new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static boolean d(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == 0.0f) ? false : true;
    }

    public static Activity e(View view) {
        View rootView = view.getRootView();
        if (rootView != null) {
            view = rootView;
        }
        Context context = view.getContext();
        for (int i8 = 0; (context instanceof ContextWrapper) && i8 < 10; i8++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static String f(String str) {
        if (str == null || !str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            return str;
        }
        UUID uuidFromString = UUID.fromString(str);
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuidFromString.getMostSignificantBits());
        byteBufferWrap.putLong(uuidFromString.getLeastSignificantBits());
        return zzbi.a(bArr, true);
    }

    public static boolean g(String str) {
        return str == null || str.isEmpty();
    }
}
