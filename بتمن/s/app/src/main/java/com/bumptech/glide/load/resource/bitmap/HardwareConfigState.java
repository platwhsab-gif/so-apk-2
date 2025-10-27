package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class HardwareConfigState {

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f3921g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f3922h;

    /* renamed from: i, reason: collision with root package name */
    private static final File f3923i;

    /* renamed from: j, reason: collision with root package name */
    private static volatile HardwareConfigState f3924j;

    /* renamed from: k, reason: collision with root package name */
    private static volatile int f3925k;

    /* renamed from: b, reason: collision with root package name */
    private final int f3927b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3928c;

    /* renamed from: d, reason: collision with root package name */
    private int f3929d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3930e = true;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f3931f = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3926a = f();

    static {
        int i8 = Build.VERSION.SDK_INT;
        f3921g = i8 < 29;
        f3922h = i8 >= 26;
        f3923i = new File("/proc/self/fd");
        f3925k = -1;
    }

    HardwareConfigState() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3927b = 20000;
            this.f3928c = 0;
        } else {
            this.f3927b = 700;
            this.f3928c = 128;
        }
    }

    private boolean a() {
        return f3921g && !this.f3931f.get();
    }

    public static HardwareConfigState b() {
        if (f3924j == null) {
            synchronized (HardwareConfigState.class) {
                if (f3924j == null) {
                    f3924j = new HardwareConfigState();
                }
            }
        }
        return f3924j;
    }

    private int c() {
        return f3925k != -1 ? f3925k : this.f3927b;
    }

    private synchronized boolean d() {
        boolean z8 = true;
        int i8 = this.f3929d + 1;
        this.f3929d = i8;
        if (i8 >= 50) {
            this.f3929d = 0;
            int length = f3923i.list().length;
            long jC = c();
            if (length >= jC) {
                z8 = false;
            }
            this.f3930e = z8;
            if (!z8 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
            }
        }
        return this.f3930e;
    }

    private static boolean f() {
        return (g() || h()) ? false : true;
    }

    private static boolean g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    public boolean e(int i8, int i9, boolean z8, boolean z9) {
        if (!z8) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f3926a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f3922h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z9) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i10 = this.f3928c;
        if (i8 < i10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i9 < i10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    boolean i(int i8, int i9, BitmapFactory.Options options, boolean z8, boolean z9) {
        boolean zE = e(i8, i9, z8, z9);
        if (zE) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zE;
    }
}
