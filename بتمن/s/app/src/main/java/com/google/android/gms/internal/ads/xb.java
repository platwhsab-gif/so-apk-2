package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.util.Arrays;

/* loaded from: classes.dex */
final class xb {
    private int A;
    private int B;
    private Field C;
    private Object D;
    private Object E;
    private Object F;

    /* renamed from: a, reason: collision with root package name */
    private final yb f7324a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f7325b;

    /* renamed from: c, reason: collision with root package name */
    private Class<?> f7326c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7327d;

    /* renamed from: e, reason: collision with root package name */
    private final int f7328e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7329f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7330g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7331h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7332i;

    /* renamed from: j, reason: collision with root package name */
    private final int f7333j;

    /* renamed from: k, reason: collision with root package name */
    private final int f7334k;

    /* renamed from: l, reason: collision with root package name */
    private final int f7335l;

    /* renamed from: m, reason: collision with root package name */
    private final int f7336m;

    /* renamed from: n, reason: collision with root package name */
    private final int[] f7337n;

    /* renamed from: o, reason: collision with root package name */
    private int f7338o;

    /* renamed from: p, reason: collision with root package name */
    private int f7339p;

    /* renamed from: q, reason: collision with root package name */
    private int f7340q = Integer.MAX_VALUE;

    /* renamed from: r, reason: collision with root package name */
    private int f7341r = Integer.MIN_VALUE;

    /* renamed from: s, reason: collision with root package name */
    private int f7342s = 0;

    /* renamed from: t, reason: collision with root package name */
    private int f7343t = 0;

    /* renamed from: u, reason: collision with root package name */
    private int f7344u = 0;

    /* renamed from: v, reason: collision with root package name */
    private int f7345v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f7346w = 0;

    /* renamed from: x, reason: collision with root package name */
    private int f7347x;

    /* renamed from: y, reason: collision with root package name */
    private int f7348y;

    /* renamed from: z, reason: collision with root package name */
    private int f7349z;

    xb(Class<?> cls, String str, Object[] objArr) {
        this.f7326c = cls;
        yb ybVar = new yb(str);
        this.f7324a = ybVar;
        this.f7325b = objArr;
        this.f7327d = ybVar.b();
        int iB = ybVar.b();
        this.f7328e = iB;
        if (iB == 0) {
            this.f7329f = 0;
            this.f7330g = 0;
            this.f7331h = 0;
            this.f7332i = 0;
            this.f7333j = 0;
            this.f7335l = 0;
            this.f7334k = 0;
            this.f7336m = 0;
            this.f7337n = null;
            return;
        }
        int iB2 = ybVar.b();
        this.f7329f = iB2;
        int iB3 = ybVar.b();
        this.f7330g = iB3;
        this.f7331h = ybVar.b();
        this.f7332i = ybVar.b();
        this.f7335l = ybVar.b();
        this.f7334k = ybVar.b();
        this.f7333j = ybVar.b();
        this.f7336m = ybVar.b();
        int iB4 = ybVar.b();
        this.f7337n = iB4 != 0 ? new int[iB4] : null;
        this.f7338o = (iB2 << 1) + iB3;
    }

    private static Field c(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final Object e() {
        Object[] objArr = this.f7325b;
        int i8 = this.f7338o;
        this.f7338o = i8 + 1;
        return objArr[i8];
    }

    private final boolean g() {
        return (this.f7327d & 1) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean a() {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.xb.a():boolean");
    }

    final int d() {
        return this.f7347x;
    }

    final int f() {
        return this.f7349z;
    }

    final boolean h() {
        return this.f7349z > zzbbj.zzdta.id();
    }

    final Field i() {
        int i8 = this.A << 1;
        Object obj = this.f7325b[i8];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f7326c, (String) obj);
        this.f7325b[i8] = fieldC;
        return fieldC;
    }

    final Field j() {
        int i8 = (this.A << 1) + 1;
        Object obj = this.f7325b[i8];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f7326c, (String) obj);
        this.f7325b[i8] = fieldC;
        return fieldC;
    }

    final Field k() {
        return this.C;
    }

    final boolean l() {
        return g() && this.f7349z <= zzbbj.zzdrt.id();
    }

    final Field m() {
        int i8 = (this.f7329f << 1) + (this.B / 32);
        Object obj = this.f7325b[i8];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f7326c, (String) obj);
        this.f7325b[i8] = fieldC;
        return fieldC;
    }

    final int n() {
        return this.B % 32;
    }

    final boolean o() {
        return (this.f7348y & 256) != 0;
    }

    final boolean p() {
        return (this.f7348y & 512) != 0;
    }

    final Object q() {
        return this.D;
    }

    final Object r() {
        return this.E;
    }

    final Object s() {
        return this.F;
    }
}
