package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class cc {

    /* renamed from: a, reason: collision with root package name */
    private static final Class<?> f6520a = m();

    /* renamed from: b, reason: collision with root package name */
    private static final rc<?, ?> f6521b = x(false);

    /* renamed from: c, reason: collision with root package name */
    private static final rc<?, ?> f6522c = x(true);

    /* renamed from: d, reason: collision with root package name */
    private static final rc<?, ?> f6523d = new sc();

    public static void A(int i8, List<Float> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.K(i8, list, z8);
    }

    static int B(int i8, Object obj, ac acVar) {
        return obj instanceof zzbcb ? zzbav.c(i8, (zzbcb) obj) : zzbav.y(i8, (zzbcu) obj, acVar);
    }

    static int C(int i8, List<?> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        int iM = zzbav.M(i8) * size;
        if (list instanceof zzbcd) {
            zzbcd zzbcdVar = (zzbcd) list;
            while (i9 < size) {
                Object objC = zzbcdVar.C(i9);
                iM += objC instanceof zzbah ? zzbav.r((zzbah) objC) : zzbav.a0((String) objC);
                i9++;
            }
        } else {
            while (i9 < size) {
                Object obj = list.get(i9);
                iM += obj instanceof zzbah ? zzbav.r((zzbah) obj) : zzbav.a0((String) obj);
                i9++;
            }
        }
        return iM;
    }

    static int D(int i8, List<?> list, ac acVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = zzbav.M(i8) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            iM += obj instanceof zzbcb ? zzbav.d((zzbcb) obj) : zzbav.e((zzbcu) obj, acVar);
        }
        return iM;
    }

    public static void E(int i8, List<Long> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.j(i8, list, z8);
    }

    static int F(int i8, List<zzbah> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = size * zzbav.M(i8);
        for (int i9 = 0; i9 < list.size(); i9++) {
            iM += zzbav.r(list.get(i9));
        }
        return iM;
    }

    static int G(int i8, List<zzbcu> list, ac acVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iH += zzbav.H(i8, list.get(i9), acVar);
        }
        return iH;
    }

    public static void H(int i8, List<Long> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.C(i8, list, z8);
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void J(int i8, List<Long> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.x(i8, list, z8);
    }

    public static boolean K(int i8, int i9, int i10) {
        if (i9 < 40) {
            return true;
        }
        long j8 = i10;
        return ((((long) i9) - ((long) i8)) + 1) + 9 <= ((2 * j8) + 3) + ((j8 + 3) * 3);
    }

    public static void L(int i8, List<Long> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.w(i8, list, z8);
    }

    public static void M(Class<?> cls) {
        Class<?> cls2;
        if (!zzbbo.class.isAssignableFrom(cls) && (cls2 = f6520a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void N(int i8, List<Long> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.k(i8, list, z8);
    }

    public static void O(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.e(i8, list, z8);
    }

    public static void P(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.p(i8, list, z8);
    }

    public static void Q(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.D(i8, list, z8);
    }

    public static void R(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.m(i8, list, z8);
    }

    public static void S(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.q(i8, list, z8);
    }

    public static void T(int i8, List<Integer> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.f(i8, list, z8);
    }

    public static void U(int i8, List<Boolean> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.b(i8, list, z8);
    }

    static int V(int i8, List<Long> list, boolean z8) {
        if (list.size() == 0) {
            return 0;
        }
        return i(list) + (list.size() * zzbav.M(i8));
    }

    static int W(int i8, List<Long> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return o(list) + (size * zzbav.M(i8));
    }

    static int X(int i8, List<Long> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return p(list) + (size * zzbav.M(i8));
    }

    static int Y(int i8, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return q(list) + (size * zzbav.M(i8));
    }

    static int Z(int i8, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return r(list) + (size * zzbav.M(i8));
    }

    static <UT, UB> UB a(int i8, int i9, UB ub, rc<UT, UB> rcVar) {
        if (ub == null) {
            ub = rcVar.j();
        }
        rcVar.a(ub, i8, i9);
        return ub;
    }

    static int a0(int i8, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s(list) + (size * zzbav.M(i8));
    }

    static <UT, UB> UB b(int i8, List<Integer> list, zzbbs<?> zzbbsVar, UB ub, rc<UT, UB> rcVar) {
        if (zzbbsVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                int iIntValue = list.get(i10).intValue();
                if (zzbbsVar.a(iIntValue) != null) {
                    if (i10 != i9) {
                        list.set(i9, Integer.valueOf(iIntValue));
                    }
                    i9++;
                } else {
                    ub = (UB) a(i8, iIntValue, ub, rcVar);
                }
            }
            if (i9 != size) {
                list.subList(i9, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (zzbbsVar.a(iIntValue2) == null) {
                    ub = (UB) a(i8, iIntValue2, ub, rcVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static int b0(int i8, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t(list) + (size * zzbav.M(i8));
    }

    public static void c(int i8, List<String> list, hd hdVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.M(i8, list);
    }

    static int c0(int i8, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbav.B0(i8, 0);
    }

    public static void d(int i8, List<?> list, hd hdVar, ac acVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.c(i8, list, acVar);
    }

    static int d0(int i8, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbav.f0(i8, 0L);
    }

    public static void e(int i8, List<Double> list, hd hdVar, boolean z8) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.G(i8, list, z8);
    }

    static int e0(int i8, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbav.h0(i8, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends zzbbi<FT>> void f(na<FT> naVar, T t8, T t9) {
        qa<T> qaVarI = naVar.i(t9);
        if (qaVarI.b()) {
            return;
        }
        naVar.j(t8).h(qaVarI);
    }

    static <T> void g(jb jbVar, T t8, T t9, long j8) {
        vc.g(t8, j8, jbVar.h(vc.I(t8, j8), vc.I(t9, j8)));
    }

    static <T, UT, UB> void h(rc<UT, UB> rcVar, T t8, T t9) {
        rcVar.n(t8, rcVar.p(rcVar.g(t8), rcVar.g(t9)));
    }

    static int i(List<Long> list) {
        int iR0;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eb) {
            eb ebVar = (eb) list;
            iR0 = 0;
            while (i8 < size) {
                iR0 += zzbav.r0(ebVar.b(i8));
                i8++;
            }
        } else {
            iR0 = 0;
            while (i8 < size) {
                iR0 += zzbav.r0(list.get(i8).longValue());
                i8++;
            }
        }
        return iR0;
    }

    public static rc<?, ?> j() {
        return f6521b;
    }

    public static rc<?, ?> k() {
        return f6522c;
    }

    public static rc<?, ?> l() {
        return f6523d;
    }

    private static Class<?> m() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> n() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int o(List<Long> list) {
        int iU0;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eb) {
            eb ebVar = (eb) list;
            iU0 = 0;
            while (i8 < size) {
                iU0 += zzbav.u0(ebVar.b(i8));
                i8++;
            }
        } else {
            iU0 = 0;
            while (i8 < size) {
                iU0 += zzbav.u0(list.get(i8).longValue());
                i8++;
            }
        }
        return iU0;
    }

    static int p(List<Long> list) {
        int iX0;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eb) {
            eb ebVar = (eb) list;
            iX0 = 0;
            while (i8 < size) {
                iX0 += zzbav.x0(ebVar.b(i8));
                i8++;
            }
        } else {
            iX0 = 0;
            while (i8 < size) {
                iX0 += zzbav.x0(list.get(i8).longValue());
                i8++;
            }
        }
        return iX0;
    }

    static int q(List<Integer> list) {
        int iS;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wa) {
            wa waVar = (wa) list;
            iS = 0;
            while (i8 < size) {
                iS += zzbav.S(waVar.b(i8));
                i8++;
            }
        } else {
            iS = 0;
            while (i8 < size) {
                iS += zzbav.S(list.get(i8).intValue());
                i8++;
            }
        }
        return iS;
    }

    static int r(List<Integer> list) {
        int iN;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wa) {
            wa waVar = (wa) list;
            iN = 0;
            while (i8 < size) {
                iN += zzbav.N(waVar.b(i8));
                i8++;
            }
        } else {
            iN = 0;
            while (i8 < size) {
                iN += zzbav.N(list.get(i8).intValue());
                i8++;
            }
        }
        return iN;
    }

    static int s(List<Integer> list) {
        int iO;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wa) {
            wa waVar = (wa) list;
            iO = 0;
            while (i8 < size) {
                iO += zzbav.O(waVar.b(i8));
                i8++;
            }
        } else {
            iO = 0;
            while (i8 < size) {
                iO += zzbav.O(list.get(i8).intValue());
                i8++;
            }
        }
        return iO;
    }

    static int t(List<Integer> list) {
        int iP;
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof wa) {
            wa waVar = (wa) list;
            iP = 0;
            while (i8 < size) {
                iP += zzbav.P(waVar.b(i8));
                i8++;
            }
        } else {
            iP = 0;
            while (i8 < size) {
                iP += zzbav.P(list.get(i8).intValue());
                i8++;
            }
        }
        return iP;
    }

    static int u(List<?> list) {
        return list.size() << 2;
    }

    static int v(List<?> list) {
        return list.size() << 3;
    }

    static int w(List<?> list) {
        return list.size();
    }

    private static rc<?, ?> x(boolean z8) {
        try {
            Class<?> clsN = n();
            if (clsN == null) {
                return null;
            }
            return (rc) clsN.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z8));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void y(int i8, List<zzbah> list, hd hdVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.H(i8, list);
    }

    public static void z(int i8, List<?> list, hd hdVar, ac acVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        hdVar.g(i8, list, acVar);
    }
}
