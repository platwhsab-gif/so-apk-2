package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;

/* loaded from: classes.dex */
public final class zzag {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f6109a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f6110b;

    /* renamed from: c, reason: collision with root package name */
    private static String f6111c;

    /* renamed from: d, reason: collision with root package name */
    private static int f6112d;

    public static int a(Context context) {
        b(context);
        return f6112d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f6109a) {
            if (f6110b) {
                return;
            }
            f6110b = true;
            try {
                bundle = Wrappers.a(context).c(context.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e8) {
                Log.wtf("MetadataValueReader", "This should never happen.", e8);
            }
            if (bundle == null) {
                return;
            }
            f6111c = bundle.getString("com.google.app.id");
            f6112d = bundle.getInt("com.google.android.gms.version");
        }
    }
}
