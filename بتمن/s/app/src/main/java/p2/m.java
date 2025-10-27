package p2;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f15854a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f15855b = {12344};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f15856c = {12445, 13120, 12344};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f15857d = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f15858e = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static void a() {
        int i8 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            r.c("GlUtil", "glError: " + GLU.gluErrorString(iGlGetError));
            i8 = iGlGetError;
        }
        if (i8 != 0) {
            d("glError: " + GLU.gluErrorString(i8));
        }
    }

    public static boolean b(Context context) {
        String strEglQueryString;
        int i8 = m0.f15859a;
        if (i8 < 24) {
            return false;
        }
        if (i8 >= 26 || !("samsung".equals(m0.f15861c) || "XT1650".equals(m0.f15862d))) {
            return (i8 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    public static boolean c() {
        String strEglQueryString;
        return m0.f15859a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    static void d(String str) {
        if (f15854a) {
            throw new a(str);
        }
        r.c("GlUtil", str);
    }
}
