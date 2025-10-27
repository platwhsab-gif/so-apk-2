package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class vc {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f7233a = Logger.getLogger(vc.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final Unsafe f7234b;

    /* renamed from: c, reason: collision with root package name */
    private static final Class<?> f7235c;

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f7236d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f7237e;

    /* renamed from: f, reason: collision with root package name */
    private static final d f7238f;

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f7239g;

    /* renamed from: h, reason: collision with root package name */
    private static final boolean f7240h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f7241i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f7242j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f7243k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f7244l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f7245m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f7246n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f7247o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f7248p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f7249q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f7250r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f7251s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f7252t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f7253u;

    /* renamed from: v, reason: collision with root package name */
    private static final long f7254v;

    /* renamed from: w, reason: collision with root package name */
    private static final long f7255w;

    /* renamed from: x, reason: collision with root package name */
    private static final boolean f7256x;

    static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void b(Object obj, long j8, double d8) {
            d(obj, j8, Double.doubleToLongBits(d8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void c(Object obj, long j8, float f8) {
            f(obj, j8, Float.floatToIntBits(f8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void e(Object obj, long j8, boolean z8) {
            if (vc.f7256x) {
                vc.u(obj, j8, z8);
            } else {
                vc.w(obj, j8, z8);
            }
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void g(Object obj, long j8, byte b8) {
            if (vc.f7256x) {
                vc.c(obj, j8, b8);
            } else {
                vc.s(obj, j8, b8);
            }
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final boolean j(Object obj, long j8) {
            return vc.f7256x ? vc.L(obj, j8) : vc.M(obj, j8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final float k(Object obj, long j8) {
            return Float.intBitsToFloat(h(obj, j8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final double l(Object obj, long j8) {
            return Double.longBitsToDouble(i(obj, j8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final byte m(Object obj, long j8) {
            return vc.f7256x ? vc.J(obj, j8) : vc.K(obj, j8);
        }
    }

    static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void b(Object obj, long j8, double d8) {
            d(obj, j8, Double.doubleToLongBits(d8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void c(Object obj, long j8, float f8) {
            f(obj, j8, Float.floatToIntBits(f8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void e(Object obj, long j8, boolean z8) {
            if (vc.f7256x) {
                vc.u(obj, j8, z8);
            } else {
                vc.w(obj, j8, z8);
            }
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void g(Object obj, long j8, byte b8) {
            if (vc.f7256x) {
                vc.c(obj, j8, b8);
            } else {
                vc.s(obj, j8, b8);
            }
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final boolean j(Object obj, long j8) {
            return vc.f7256x ? vc.L(obj, j8) : vc.M(obj, j8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final float k(Object obj, long j8) {
            return Float.intBitsToFloat(h(obj, j8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final double l(Object obj, long j8) {
            return Double.longBitsToDouble(i(obj, j8));
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final byte m(Object obj, long j8) {
            return vc.f7256x ? vc.J(obj, j8) : vc.K(obj, j8);
        }
    }

    static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void b(Object obj, long j8, double d8) {
            this.f7257a.putDouble(obj, j8, d8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void c(Object obj, long j8, float f8) {
            this.f7257a.putFloat(obj, j8, f8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void e(Object obj, long j8, boolean z8) {
            this.f7257a.putBoolean(obj, j8, z8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final void g(Object obj, long j8, byte b8) {
            this.f7257a.putByte(obj, j8, b8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final boolean j(Object obj, long j8) {
            return this.f7257a.getBoolean(obj, j8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final float k(Object obj, long j8) {
            return this.f7257a.getFloat(obj, j8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final double l(Object obj, long j8) {
            return this.f7257a.getDouble(obj, j8);
        }

        @Override // com.google.android.gms.internal.ads.vc.d
        public final byte m(Object obj, long j8) {
            return this.f7257a.getByte(obj, j8);
        }
    }

    static abstract class d {

        /* renamed from: a, reason: collision with root package name */
        Unsafe f7257a;

        d(Unsafe unsafe) {
            this.f7257a = unsafe;
        }

        public final long a(Field field) {
            return this.f7257a.objectFieldOffset(field);
        }

        public abstract void b(Object obj, long j8, double d8);

        public abstract void c(Object obj, long j8, float f8);

        public final void d(Object obj, long j8, long j9) {
            this.f7257a.putLong(obj, j8, j9);
        }

        public abstract void e(Object obj, long j8, boolean z8);

        public final void f(Object obj, long j8, int i8) {
            this.f7257a.putInt(obj, j8, i8);
        }

        public abstract void g(Object obj, long j8, byte b8);

        public final int h(Object obj, long j8) {
            return this.f7257a.getInt(obj, j8);
        }

        public final long i(Object obj, long j8) {
            return this.f7257a.getLong(obj, j8);
        }

        public abstract boolean j(Object obj, long j8);

        public abstract float k(Object obj, long j8);

        public abstract double l(Object obj, long j8);

        public abstract byte m(Object obj, long j8);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0037  */
    static {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.vc.<clinit>():void");
    }

    private vc() {
    }

    private static int A(Class<?> cls) {
        if (f7240h) {
            return f7238f.f7257a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int B(Class<?> cls) {
        if (f7240h) {
            return f7238f.f7257a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static boolean C(Class<?> cls) {
        if (!t9.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f7235c;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static int D(Object obj, long j8) {
        return f7238f.h(obj, j8);
    }

    static long E(Object obj, long j8) {
        return f7238f.i(obj, j8);
    }

    static boolean F(Object obj, long j8) {
        return f7238f.j(obj, j8);
    }

    static float G(Object obj, long j8) {
        return f7238f.k(obj, j8);
    }

    static double H(Object obj, long j8) {
        return f7238f.l(obj, j8);
    }

    static Object I(Object obj, long j8) {
        return f7238f.f7257a.getObject(obj, j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte J(Object obj, long j8) {
        return (byte) (D(obj, (-4) & j8) >>> ((int) (((j8 ^ (-1)) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte K(Object obj, long j8) {
        return (byte) (D(obj, (-4) & j8) >>> ((int) ((j8 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean L(Object obj, long j8) {
        return J(obj, j8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean M(Object obj, long j8) {
        return K(obj, j8) != 0;
    }

    static byte a(byte[] bArr, long j8) {
        return f7238f.m(bArr, f7241i + j8);
    }

    static long b(Field field) {
        return f7238f.a(field);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Object obj, long j8, byte b8) {
        long j9 = (-4) & j8;
        int i8 = ((((int) j8) ^ (-1)) & 3) << 3;
        t(obj, j9, ((255 & b8) << i8) | (D(obj, j9) & ((255 << i8) ^ (-1))));
    }

    static void d(Object obj, long j8, double d8) {
        f7238f.b(obj, j8, d8);
    }

    static void e(Object obj, long j8, float f8) {
        f7238f.c(obj, j8, f8);
    }

    static void f(Object obj, long j8, long j9) {
        f7238f.d(obj, j8, j9);
    }

    static void g(Object obj, long j8, Object obj2) {
        f7238f.f7257a.putObject(obj, j8, obj2);
    }

    static void h(Object obj, long j8, boolean z8) {
        f7238f.e(obj, j8, z8);
    }

    static void i(byte[] bArr, long j8, byte b8) {
        f7238f.g(bArr, f7241i + j8, b8);
    }

    static boolean k() {
        return f7240h;
    }

    static boolean l() {
        return f7239g;
    }

    static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new wc());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean n() {
        Unsafe unsafe = f7234b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (t9.a()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = f7233a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean o() {
        Unsafe unsafe = f7234b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (p() == null) {
                return false;
            }
            if (t9.a()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger logger = f7233a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field p() {
        Field fieldR;
        if (t9.a() && (fieldR = r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldR;
        }
        Field fieldR2 = r(Buffer.class, "address");
        if (fieldR2 == null || fieldR2.getType() != Long.TYPE) {
            return null;
        }
        return fieldR2;
    }

    private static long q(Field field) {
        d dVar;
        if (field == null || (dVar = f7238f) == null) {
            return -1L;
        }
        return dVar.a(field);
    }

    private static Field r(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(Object obj, long j8, byte b8) {
        long j9 = (-4) & j8;
        int i8 = (((int) j8) & 3) << 3;
        t(obj, j9, ((255 & b8) << i8) | (D(obj, j9) & ((255 << i8) ^ (-1))));
    }

    static void t(Object obj, long j8, int i8) {
        f7238f.f(obj, j8, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(Object obj, long j8, boolean z8) {
        c(obj, j8, z8 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(Object obj, long j8, boolean z8) {
        s(obj, j8, z8 ? (byte) 1 : (byte) 0);
    }
}
