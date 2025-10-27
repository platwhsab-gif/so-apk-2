package com.bumptech.glide.load.engine.cache;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* loaded from: classes.dex */
public final class MemorySizeCalculator {

    /* renamed from: a, reason: collision with root package name */
    private final int f3555a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3556b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f3557c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3558d;

    public static final class Builder {

        /* renamed from: i, reason: collision with root package name */
        static final int f3559i;

        /* renamed from: a, reason: collision with root package name */
        final Context f3560a;

        /* renamed from: b, reason: collision with root package name */
        ActivityManager f3561b;

        /* renamed from: c, reason: collision with root package name */
        b f3562c;

        /* renamed from: e, reason: collision with root package name */
        float f3564e;

        /* renamed from: d, reason: collision with root package name */
        float f3563d = 2.0f;

        /* renamed from: f, reason: collision with root package name */
        float f3565f = 0.4f;

        /* renamed from: g, reason: collision with root package name */
        float f3566g = 0.33f;

        /* renamed from: h, reason: collision with root package name */
        int f3567h = 4194304;

        static {
            f3559i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public Builder(Context context) {
            this.f3564e = f3559i;
            this.f3560a = context;
            this.f3561b = (ActivityManager) context.getSystemService("activity");
            this.f3562c = new a(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !MemorySizeCalculator.e(this.f3561b)) {
                return;
            }
            this.f3564e = 0.0f;
        }

        public MemorySizeCalculator a() {
            return new MemorySizeCalculator(this);
        }
    }

    private static final class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f3568a;

        a(DisplayMetrics displayMetrics) {
            this.f3568a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.b
        public int a() {
            return this.f3568a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.b
        public int b() {
            return this.f3568a.widthPixels;
        }
    }

    interface b {
        int a();

        int b();
    }

    MemorySizeCalculator(Builder builder) {
        this.f3557c = builder.f3560a;
        int i8 = e(builder.f3561b) ? builder.f3567h / 2 : builder.f3567h;
        this.f3558d = i8;
        int iC = c(builder.f3561b, builder.f3565f, builder.f3566g);
        float fB = builder.f3562c.b() * builder.f3562c.a() * 4;
        int iRound = Math.round(builder.f3564e * fB);
        int iRound2 = Math.round(fB * builder.f3563d);
        int i9 = iC - i8;
        int i10 = iRound2 + iRound;
        if (i10 <= i9) {
            this.f3556b = iRound2;
            this.f3555a = iRound;
        } else {
            float f8 = i9;
            float f9 = builder.f3564e;
            float f10 = builder.f3563d;
            float f11 = f8 / (f9 + f10);
            this.f3556b = Math.round(f10 * f11);
            this.f3555a = Math.round(f11 * builder.f3564e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f3556b));
            sb.append(", pool size: ");
            sb.append(f(this.f3555a));
            sb.append(", byte array size: ");
            sb.append(f(i8));
            sb.append(", memory class limited? ");
            sb.append(i10 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(builder.f3561b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(builder.f3561b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f8, float f9) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e(activityManager)) {
            f8 = f9;
        }
        return Math.round(memoryClass * f8);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    private String f(int i8) {
        return Formatter.formatFileSize(this.f3557c, i8);
    }

    public int a() {
        return this.f3558d;
    }

    public int b() {
        return this.f3555a;
    }

    public int d() {
        return this.f3556b;
    }
}
