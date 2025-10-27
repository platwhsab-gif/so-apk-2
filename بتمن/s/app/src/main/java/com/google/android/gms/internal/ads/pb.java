package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class pb<T> implements ac<T> {

    /* renamed from: s, reason: collision with root package name */
    private static final Unsafe f6997s = vc.m();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f6998a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f6999b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7000c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7001d;

    /* renamed from: e, reason: collision with root package name */
    private final int f7002e;

    /* renamed from: f, reason: collision with root package name */
    private final zzbcu f7003f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f7004g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f7005h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f7006i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f7007j;

    /* renamed from: k, reason: collision with root package name */
    private final int[] f7008k;

    /* renamed from: l, reason: collision with root package name */
    private final int[] f7009l;

    /* renamed from: m, reason: collision with root package name */
    private final int[] f7010m;

    /* renamed from: n, reason: collision with root package name */
    private final rb f7011n;

    /* renamed from: o, reason: collision with root package name */
    private final ab f7012o;

    /* renamed from: p, reason: collision with root package name */
    private final rc<?, ?> f7013p;

    /* renamed from: q, reason: collision with root package name */
    private final na<?> f7014q;

    /* renamed from: r, reason: collision with root package name */
    private final jb f7015r;

    private pb(int[] iArr, Object[] objArr, int i8, int i9, int i10, zzbcu zzbcuVar, boolean z8, boolean z9, int[] iArr2, int[] iArr3, int[] iArr4, rb rbVar, ab abVar, rc<?, ?> rcVar, na<?> naVar, jb jbVar) {
        this.f6998a = iArr;
        this.f6999b = objArr;
        this.f7000c = i8;
        this.f7001d = i9;
        this.f7002e = i10;
        this.f7005h = zzbcuVar instanceof zzbbo;
        this.f7006i = z8;
        this.f7004g = naVar != null && naVar.h(zzbcuVar);
        this.f7007j = false;
        this.f7008k = iArr2;
        this.f7009l = iArr3;
        this.f7010m = iArr4;
        this.f7011n = rbVar;
        this.f7012o = abVar;
        this.f7013p = rcVar;
        this.f7014q = naVar;
        this.f7003f = zzbcuVar;
        this.f7015r = jbVar;
    }

    private final void A(T t8, T t9, int i8) {
        long jN = N(i8) & 1048575;
        if (B(t9, i8)) {
            Object objI = vc.I(t8, jN);
            Object objI2 = vc.I(t9, jN);
            if (objI != null && objI2 != null) {
                vc.g(t8, jN, zzbbq.d(objI, objI2));
                F(t8, i8);
            } else if (objI2 != null) {
                vc.g(t8, jN, objI2);
                F(t8, i8);
            }
        }
    }

    private final boolean B(T t8, int i8) {
        if (!this.f7006i) {
            int iO = O(i8);
            return (vc.D(t8, (long) (iO & 1048575)) & (1 << (iO >>> 20))) != 0;
        }
        int iN = N(i8);
        long j8 = iN & 1048575;
        switch ((iN & 267386880) >>> 20) {
            case 0:
                return vc.H(t8, j8) != 0.0d;
            case 1:
                return vc.G(t8, j8) != 0.0f;
            case 2:
                return vc.E(t8, j8) != 0;
            case 3:
                return vc.E(t8, j8) != 0;
            case 4:
                return vc.D(t8, j8) != 0;
            case 5:
                return vc.E(t8, j8) != 0;
            case 6:
                return vc.D(t8, j8) != 0;
            case 7:
                return vc.F(t8, j8);
            case 8:
                Object objI = vc.I(t8, j8);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof zzbah) {
                    return !zzbah.f8521h.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return vc.I(t8, j8) != null;
            case 10:
                return !zzbah.f8521h.equals(vc.I(t8, j8));
            case 11:
                return vc.D(t8, j8) != 0;
            case 12:
                return vc.D(t8, j8) != 0;
            case 13:
                return vc.D(t8, j8) != 0;
            case 14:
                return vc.E(t8, j8) != 0;
            case 15:
                return vc.D(t8, j8) != 0;
            case 16:
                return vc.E(t8, j8) != 0;
            case 17:
                return vc.I(t8, j8) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean C(T t8, int i8, int i9) {
        return vc.D(t8, (long) (O(i9) & 1048575)) == i8;
    }

    private final boolean D(T t8, int i8, int i9, int i10) {
        return this.f7006i ? B(t8, i8) : (i9 & i10) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean E(Object obj, int i8, ac acVar) {
        return acVar.c(vc.I(obj, i8 & 1048575));
    }

    private final void F(T t8, int i8) {
        if (this.f7006i) {
            return;
        }
        int iO = O(i8);
        long j8 = iO & 1048575;
        vc.t(t8, j8, vc.D(t8, j8) | (1 << (iO >>> 20)));
    }

    private final void G(T t8, int i8, int i9) {
        vc.t(t8, O(i9) & 1048575, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void H(T r19, com.google.android.gms.internal.ads.hd r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.H(java.lang.Object, com.google.android.gms.internal.ads.hd):void");
    }

    private final void I(T t8, T t9, int i8) {
        int iN = N(i8);
        int i9 = this.f6998a[i8];
        long j8 = iN & 1048575;
        if (C(t9, i9, i8)) {
            Object objI = vc.I(t8, j8);
            Object objI2 = vc.I(t9, j8);
            if (objI != null && objI2 != null) {
                vc.g(t8, j8, zzbbq.d(objI, objI2));
                G(t8, i9, i8);
            } else if (objI2 != null) {
                vc.g(t8, j8, objI2);
                G(t8, i9, i8);
            }
        }
    }

    private final boolean J(T t8, T t9, int i8) {
        return B(t8, i8) == B(t9, i8);
    }

    private final ac K(int i8) {
        int i9 = (i8 / 4) << 1;
        ac acVar = (ac) this.f6999b[i9];
        if (acVar != null) {
            return acVar;
        }
        ac<T> acVarC = ub.b().c((Class) this.f6999b[i9 + 1]);
        this.f6999b[i9] = acVarC;
        return acVarC;
    }

    private final Object L(int i8) {
        return this.f6999b[(i8 / 4) << 1];
    }

    private final zzbbs<?> M(int i8) {
        return (zzbbs) this.f6999b[((i8 / 4) << 1) + 1];
    }

    private final int N(int i8) {
        return this.f6998a[i8 + 1];
    }

    private final int O(int i8) {
        return this.f6998a[i8 + 2];
    }

    private static boolean P(int i8) {
        return (i8 & 536870912) != 0;
    }

    private final int Q(int i8) {
        int i9 = this.f7000c;
        if (i8 >= i9) {
            int i10 = this.f7002e;
            if (i8 < i10) {
                int i11 = (i8 - i9) << 2;
                if (this.f6998a[i11] == i8) {
                    return i11;
                }
                return -1;
            }
            if (i8 <= this.f7001d) {
                int i12 = i10 - i9;
                int length = (this.f6998a.length / 4) - 1;
                while (i12 <= length) {
                    int i13 = (length + i12) >>> 1;
                    int i14 = i13 << 2;
                    int i15 = this.f6998a[i14];
                    if (i8 == i15) {
                        return i14;
                    }
                    if (i8 < i15) {
                        length = i13 - 1;
                    } else {
                        i12 = i13 + 1;
                    }
                }
            }
        }
        return -1;
    }

    private static <E> List<E> R(Object obj, long j8) {
        return (List) vc.I(obj, j8);
    }

    private static <T> double S(T t8, long j8) {
        return ((Double) vc.I(t8, j8)).doubleValue();
    }

    private static <T> float T(T t8, long j8) {
        return ((Float) vc.I(t8, j8)).floatValue();
    }

    private static <T> int U(T t8, long j8) {
        return ((Integer) vc.I(t8, j8)).intValue();
    }

    private static <T> long V(T t8, long j8) {
        return ((Long) vc.I(t8, j8)).longValue();
    }

    private static <T> boolean W(T t8, long j8) {
        return ((Boolean) vc.I(t8, j8)).booleanValue();
    }

    private static zzbef X(Object obj) {
        zzbbo zzbboVar = (zzbbo) obj;
        zzbef zzbefVar = zzbboVar.zzdtt;
        if (zzbefVar != zzbef.f()) {
            return zzbefVar;
        }
        zzbef zzbefVarG = zzbef.g();
        zzbboVar.zzdtt = zzbefVarG;
        return zzbefVarG;
    }

    private static int k(int i8, byte[] bArr, int i9, int i10, Object obj, v9 v9Var) throws IOException {
        return u9.c(i8, bArr, i9, i10, X(obj), v9Var);
    }

    private static int l(ac<?> acVar, int i8, byte[] bArr, int i9, int i10, zzbbt<?> zzbbtVar, v9 v9Var) throws IOException {
        int iN = n(acVar, bArr, i9, i10, v9Var);
        while (true) {
            zzbbtVar.add(v9Var.f7229c);
            if (iN >= i10) {
                break;
            }
            int iE = u9.e(bArr, iN, v9Var);
            if (i8 != v9Var.f7227a) {
                break;
            }
            iN = n(acVar, bArr, iE, i10, v9Var);
        }
        return iN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int m(ac acVar, byte[] bArr, int i8, int i9, int i10, v9 v9Var) throws IOException {
        pb pbVar = (pb) acVar;
        Object objH = pbVar.h();
        int iS = pbVar.s(objH, bArr, i8, i9, i10, v9Var);
        pbVar.i(objH);
        v9Var.f7229c = objH;
        return iS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int n(ac acVar, byte[] bArr, int i8, int i9, v9 v9Var) throws IOException {
        int iD = i8 + 1;
        int i10 = bArr[i8];
        if (i10 < 0) {
            iD = u9.d(i10, bArr, iD, v9Var);
            i10 = v9Var.f7227a;
        }
        int i11 = iD;
        if (i10 < 0 || i10 > i9 - i11) {
            throw zzbbu.a();
        }
        Object objH = acVar.h();
        int i12 = i10 + i11;
        acVar.a(objH, bArr, i11, i12, v9Var);
        acVar.i(objH);
        v9Var.f7229c = objH;
        return i12;
    }

    private static <UT, UB> int o(rc<UT, UB> rcVar, T t8) {
        return rcVar.s(rcVar.g(t8));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int p(T t8, byte[] bArr, int i8, int i9, int i10, int i11, int i12, int i13, int i14, long j8, int i15, v9 v9Var) throws IOException {
        Object objValueOf;
        Object objValueOf2;
        int iG;
        long jC;
        int iB;
        Object objValueOf3;
        int i16;
        Unsafe unsafe = f6997s;
        long j9 = this.f6998a[i15 + 2] & 1048575;
        switch (i14) {
            case 51:
                if (i12 == 1) {
                    objValueOf = Double.valueOf(u9.m(bArr, i8));
                    unsafe.putObject(t8, j8, objValueOf);
                    iG = i8 + 8;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 52:
                if (i12 == 5) {
                    objValueOf2 = Float.valueOf(u9.n(bArr, i8));
                    unsafe.putObject(t8, j8, objValueOf2);
                    iG = i8 + 4;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 53:
            case 54:
                if (i12 == 0) {
                    iG = u9.g(bArr, i8, v9Var);
                    jC = v9Var.f7228b;
                    objValueOf3 = Long.valueOf(jC);
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 55:
            case 62:
                if (i12 == 0) {
                    iG = u9.e(bArr, i8, v9Var);
                    iB = v9Var.f7227a;
                    objValueOf3 = Integer.valueOf(iB);
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 56:
            case 65:
                if (i12 == 1) {
                    objValueOf = Long.valueOf(u9.l(bArr, i8));
                    unsafe.putObject(t8, j8, objValueOf);
                    iG = i8 + 8;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 57:
            case 64:
                if (i12 == 5) {
                    objValueOf2 = Integer.valueOf(u9.j(bArr, i8));
                    unsafe.putObject(t8, j8, objValueOf2);
                    iG = i8 + 4;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 58:
                if (i12 == 0) {
                    iG = u9.g(bArr, i8, v9Var);
                    objValueOf3 = Boolean.valueOf(v9Var.f7228b != 0);
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 59:
                if (i12 == 2) {
                    iG = u9.e(bArr, i8, v9Var);
                    i16 = v9Var.f7227a;
                    if (i16 == 0) {
                        objValueOf3 = "";
                        unsafe.putObject(t8, j8, objValueOf3);
                        unsafe.putInt(t8, j9, i11);
                        return iG;
                    }
                    if ((i13 & 536870912) != 0 && !xc.g(bArr, iG, iG + i16)) {
                        throw zzbbu.h();
                    }
                    unsafe.putObject(t8, j8, new String(bArr, iG, i16, zzbbq.f8579a));
                    iG += i16;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 60:
                if (i12 == 2) {
                    iG = n(K(i15), bArr, i8, i9, v9Var);
                    Object object = unsafe.getInt(t8, j9) == i11 ? unsafe.getObject(t8, j8) : null;
                    objValueOf3 = v9Var.f7229c;
                    if (object != null) {
                        objValueOf3 = zzbbq.d(object, objValueOf3);
                    }
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 61:
                if (i12 == 2) {
                    iG = u9.e(bArr, i8, v9Var);
                    i16 = v9Var.f7227a;
                    if (i16 == 0) {
                        objValueOf3 = zzbah.f8521h;
                        unsafe.putObject(t8, j8, objValueOf3);
                        unsafe.putInt(t8, j9, i11);
                        return iG;
                    }
                    unsafe.putObject(t8, j8, zzbah.n(bArr, iG, i16));
                    iG += i16;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 63:
                if (i12 == 0) {
                    int iE = u9.e(bArr, i8, v9Var);
                    int i17 = v9Var.f7227a;
                    zzbbs<?> zzbbsVarM = M(i15);
                    if (zzbbsVarM != null && zzbbsVarM.a(i17) == null) {
                        X(t8).i(i10, Long.valueOf(i17));
                        return iE;
                    }
                    unsafe.putObject(t8, j8, Integer.valueOf(i17));
                    iG = iE;
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 66:
                if (i12 == 0) {
                    iG = u9.e(bArr, i8, v9Var);
                    iB = zzbaq.B(v9Var.f7227a);
                    objValueOf3 = Integer.valueOf(iB);
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 67:
                if (i12 == 0) {
                    iG = u9.g(bArr, i8, v9Var);
                    jC = zzbaq.C(v9Var.f7228b);
                    objValueOf3 = Long.valueOf(jC);
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            case 68:
                if (i12 == 3) {
                    iG = m(K(i15), bArr, i8, i9, (i10 & (-8)) | 4, v9Var);
                    Object object2 = unsafe.getInt(t8, j9) == i11 ? unsafe.getObject(t8, j8) : null;
                    objValueOf3 = v9Var.f7229c;
                    if (object2 != null) {
                        objValueOf3 = zzbbq.d(object2, objValueOf3);
                    }
                    unsafe.putObject(t8, j8, objValueOf3);
                    unsafe.putInt(t8, j9, i11);
                    return iG;
                }
                return i8;
            default:
                return i8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x022f, code lost:
    
        if (r29.f7228b != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0231, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0233, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0234, code lost:
    
        r12.b(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0237, code lost:
    
        if (r4 >= r19) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0239, code lost:
    
        r6 = com.google.android.gms.internal.ads.u9.e(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x023f, code lost:
    
        if (r20 != r29.f7227a) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0241, code lost:
    
        r4 = com.google.android.gms.internal.ads.u9.g(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0249, code lost:
    
        if (r29.f7228b == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0147, code lost:
    
        r12.add(com.google.android.gms.internal.ads.zzbah.n(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0234, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0137, code lost:
    
        if (r4 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0139, code lost:
    
        r12.add(com.google.android.gms.internal.ads.zzbah.f8521h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
    
        r12.add(com.google.android.gms.internal.ads.zzbah.n(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0147, code lost:
    
        if (r1 >= r19) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        r4 = com.google.android.gms.internal.ads.u9.e(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r20 != r29.f7227a) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0151, code lost:
    
        r1 = com.google.android.gms.internal.ads.u9.e(r17, r4, r29);
        r4 = r29.f7227a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
    
        if (r4 != 0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x01de -> B:91:0x01b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0249 -> B:125:0x0231). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0157 -> B:64:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01a8 -> B:79:0x0189). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int q(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.ads.v9 r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.q(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.ads.v9):int");
    }

    private final <K, V> int r(T t8, byte[] bArr, int i8, int i9, int i10, int i11, long j8, v9 v9Var) throws IOException {
        Unsafe unsafe = f6997s;
        Object objL = L(i10);
        Object object = unsafe.getObject(t8, j8);
        if (this.f7015r.c(object)) {
            Object objA = this.f7015r.a(objL);
            this.f7015r.h(objA, object);
            unsafe.putObject(t8, j8, objA);
            object = objA;
        }
        this.f7015r.g(objL);
        this.f7015r.e(object);
        int iE = u9.e(bArr, i8, v9Var);
        int i12 = v9Var.f7227a;
        if (i12 < 0 || i12 > i9 - iE) {
            throw zzbbu.a();
        }
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0377 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int s(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.internal.ads.v9 r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.s(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.v9):int");
    }

    static <T> pb<T> t(Class<T> cls, mb mbVar, rb rbVar, ab abVar, rc<?, ?> rcVar, na<?> naVar, jb jbVar) {
        int iK;
        int i8;
        int i9;
        int iB;
        int iN;
        int iB2;
        if (!(mbVar instanceof wb)) {
            ((nc) mbVar).a();
            throw new NoSuchMethodError();
        }
        wb wbVar = (wb) mbVar;
        boolean z8 = wbVar.a() == zzbbo.zze.f8574j;
        if (wbVar.d() == 0) {
            iK = 0;
            i8 = 0;
            i9 = 0;
        } else {
            int iF = wbVar.f();
            int iG = wbVar.g();
            iK = wbVar.k();
            i8 = iF;
            i9 = iG;
        }
        int[] iArr = new int[iK << 2];
        Object[] objArr = new Object[iK << 1];
        int[] iArr2 = wbVar.h() > 0 ? new int[wbVar.h()] : null;
        int[] iArr3 = wbVar.i() > 0 ? new int[wbVar.i()] : null;
        xb xbVarE = wbVar.e();
        if (xbVarE.a()) {
            int iD = xbVarE.d();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (iD >= wbVar.l() || i10 >= ((iD - i8) << 2)) {
                    if (xbVarE.h()) {
                        iB = (int) vc.b(xbVarE.i());
                        iB2 = (int) vc.b(xbVarE.j());
                        iN = 0;
                    } else {
                        iB = (int) vc.b(xbVarE.k());
                        if (xbVarE.l()) {
                            iB2 = (int) vc.b(xbVarE.m());
                            iN = xbVarE.n();
                        } else {
                            iN = 0;
                            iB2 = 0;
                        }
                    }
                    iArr[i10] = xbVarE.d();
                    int i13 = i10 + 1;
                    iArr[i13] = (xbVarE.p() ? 536870912 : 0) | (xbVarE.o() ? 268435456 : 0) | (xbVarE.f() << 20) | iB;
                    iArr[i10 + 2] = (iN << 20) | iB2;
                    if (xbVarE.s() != null) {
                        int i14 = (i10 / 4) << 1;
                        objArr[i14] = xbVarE.s();
                        if (xbVarE.q() != null) {
                            objArr[i14 + 1] = xbVarE.q();
                        } else if (xbVarE.r() != null) {
                            objArr[i14 + 1] = xbVarE.r();
                        }
                    } else if (xbVarE.q() != null) {
                        objArr[((i10 / 4) << 1) + 1] = xbVarE.q();
                    } else if (xbVarE.r() != null) {
                        objArr[((i10 / 4) << 1) + 1] = xbVarE.r();
                    }
                    int iF2 = xbVarE.f();
                    if (iF2 == zzbbj.zzdta.ordinal()) {
                        iArr2[i11] = i10;
                        i11++;
                    } else if (iF2 >= 18 && iF2 <= 49) {
                        iArr3[i12] = iArr[i13] & 1048575;
                        i12++;
                    }
                    if (!xbVarE.a()) {
                        break;
                    }
                    iD = xbVarE.d();
                } else {
                    for (int i15 = 0; i15 < 4; i15++) {
                        iArr[i10 + i15] = -1;
                    }
                }
                i10 += 4;
            }
        }
        return new pb<>(iArr, objArr, i8, i9, wbVar.l(), wbVar.c(), z8, false, wbVar.j(), iArr2, iArr3, rbVar, abVar, rcVar, naVar, jbVar);
    }

    private final <K, V, UT, UB> UB u(int i8, int i9, Map<K, V> map, zzbbs<?> zzbbsVar, UB ub, rc<UT, UB> rcVar) {
        ib<?, ?> ibVarG = this.f7015r.g(L(i8));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (zzbbsVar.a(((Integer) next.getValue()).intValue()) == null) {
                if (ub == null) {
                    ub = rcVar.j();
                }
                ba baVarL = zzbah.l(zzbcm.a(ibVarG, next.getKey(), next.getValue()));
                try {
                    zzbcm.b(baVarL.b(), ibVarG, next.getKey(), next.getValue());
                    rcVar.b(ub, i9, baVarL.a());
                    it.remove();
                } catch (IOException e8) {
                    throw new RuntimeException(e8);
                }
            }
        }
        return ub;
    }

    private final <UT, UB> UB v(Object obj, int i8, UB ub, rc<UT, UB> rcVar) {
        zzbbs<?> zzbbsVarM;
        int i9 = this.f6998a[i8];
        Object objI = vc.I(obj, N(i8) & 1048575);
        return (objI == null || (zzbbsVarM = M(i8)) == null) ? ub : (UB) u(i8, i9, this.f7015r.e(objI), zzbbsVarM, ub, rcVar);
    }

    private static void w(int i8, Object obj, hd hdVar) throws IOException {
        if (obj instanceof String) {
            hdVar.N(i8, (String) obj);
        } else {
            hdVar.u(i8, (zzbah) obj);
        }
    }

    private static <UT, UB> void x(rc<UT, UB> rcVar, T t8, hd hdVar) throws IOException {
        rcVar.d(rcVar.g(t8), hdVar);
    }

    private final <K, V> void y(hd hdVar, int i8, Object obj, int i9) throws IOException {
        if (obj != null) {
            hdVar.L(i8, this.f7015r.g(L(i9)), this.f7015r.d(obj));
        }
    }

    private final void z(Object obj, int i8, zb zbVar) throws IOException {
        long j8;
        Object objK;
        if (P(i8)) {
            j8 = i8 & 1048575;
            objK = zbVar.G();
        } else {
            int i9 = i8 & 1048575;
            if (this.f7005h) {
                j8 = i9;
                objK = zbVar.B();
            } else {
                j8 = i9;
                objK = zbVar.K();
            }
        }
        vc.g(obj, j8, objK);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0164, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0188, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a1, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r23, byte[] r24, int r25, int r26, com.google.android.gms.internal.ads.v9 r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.ads.v9):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(T r7, T r8) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.b(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(T r17) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.c(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0414, code lost:
    
        if (C(r20, r15, r5) != false) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0434, code lost:
    
        if (C(r20, r15, r5) != false) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x043c, code lost:
    
        if (C(r20, r15, r5) != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x045c, code lost:
    
        if (C(r20, r15, r5) != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0464, code lost:
    
        if (C(r20, r15, r5) != false) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x047c, code lost:
    
        if (C(r20, r15, r5) != false) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x06b4, code lost:
    
        if ((r12 & r18) != 0) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x06b6, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzbav.H(r15, (com.google.android.gms.internal.ads.zzbcu) r2.getObject(r20, r10), K(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x06e1, code lost:
    
        if ((r12 & r18) != 0) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x06e3, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzbav.j0(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x06ec, code lost:
    
        if ((r12 & r18) != 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x06ee, code lost:
    
        r9 = com.google.android.gms.internal.ads.zzbav.D0(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0711, code lost:
    
        if ((r12 & r18) != 0) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0713, code lost:
    
        r4 = r2.getObject(r20, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0720, code lost:
    
        if ((r12 & r18) != 0) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0722, code lost:
    
        r4 = com.google.android.gms.internal.ads.cc.B(r15, r2.getObject(r20, r10), K(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0747, code lost:
    
        if ((r12 & r18) != 0) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0749, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzbav.h0(r15, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020d A[PHI: r5
  0x020d: PHI (r5v71 int) = 
  (r5v34 int)
  (r5v37 int)
  (r5v40 int)
  (r5v43 int)
  (r5v46 int)
  (r5v49 int)
  (r5v52 int)
  (r5v55 int)
  (r5v58 int)
  (r5v61 int)
  (r5v64 int)
  (r5v67 int)
  (r5v70 int)
  (r5v75 int)
 binds: [B:141:0x020b, B:136:0x01fa, B:131:0x01e9, B:126:0x01d8, B:121:0x01c7, B:116:0x01b6, B:111:0x01a5, B:106:0x0193, B:101:0x0181, B:96:0x016f, B:91:0x015d, B:86:0x014b, B:81:0x0139, B:76:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030a A[PHI: r5
  0x030a: PHI (r5v94 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object), (r5v96 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab, B:185:0x0306] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0334 A[PHI: r5
  0x0334: PHI (r5v90 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05fa A[PHI: r4
  0x05fa: PHI (r4v105 int) = 
  (r4v68 int)
  (r4v71 int)
  (r4v74 int)
  (r4v77 int)
  (r4v80 int)
  (r4v83 int)
  (r4v86 int)
  (r4v89 int)
  (r4v92 int)
  (r4v95 int)
  (r4v98 int)
  (r4v101 int)
  (r4v104 int)
  (r4v109 int)
 binds: [B:373:0x05f8, B:368:0x05e7, B:363:0x05d6, B:358:0x05c5, B:353:0x05b4, B:348:0x05a3, B:343:0x0592, B:338:0x0580, B:333:0x056e, B:328:0x055c, B:323:0x054a, B:318:0x0538, B:313:0x0526, B:308:0x0514] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06aa A[PHI: r6
  0x06aa: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v13 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v14 int)
  (r6v1 int)
 binds: [B:245:0x040b, B:435:0x0751, B:432:0x0747, B:426:0x0732, B:423:0x0720, B:419:0x0711, B:415:0x0704, B:411:0x06f7, B:407:0x06ec, B:404:0x06e1, B:400:0x06d4, B:396:0x06c7, B:393:0x06b4, B:371:0x05f4, B:366:0x05e3, B:361:0x05d2, B:356:0x05c1, B:351:0x05b0, B:346:0x059f, B:341:0x058e, B:336:0x057c, B:331:0x056a, B:326:0x0558, B:321:0x0546, B:316:0x0534, B:311:0x0522, B:306:0x0510, B:301:0x04dc, B:298:0x04cf, B:295:0x04bf, B:292:0x04af, B:289:0x049f, B:286:0x0491, B:283:0x0484, B:280:0x047c, B:275:0x046c, B:272:0x0464, B:269:0x045c, B:266:0x0450, B:263:0x0444, B:409:0x06f3, B:260:0x043c, B:257:0x0434, B:254:0x0428, B:251:0x041c, B:389:0x06a9, B:248:0x0414] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0717 A[PHI: r4
  0x0717: PHI (r4v140 java.lang.Object) = (r4v14 java.lang.Object), (r4v136 java.lang.Object), (r4v143 java.lang.Object) binds: [B:428:0x073a, B:277:0x0474, B:420:0x0713] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x073d A[PHI: r4
  0x073d: PHI (r4v132 java.lang.Object) = (r4v14 java.lang.Object), (r4v136 java.lang.Object) binds: [B:428:0x073a, B:277:0x0474] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d(T r20) {
        /*
            Method dump skipped, instructions count: 2290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.d(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.ac
    public final void e(T t8, zb zbVar, zzbbb zzbbbVar) throws IOException {
        long j8;
        Object objD;
        int iJ;
        List<Double> listA;
        List<Float> listA2;
        List<Long> listA3;
        List<Long> listA4;
        List<Integer> listA5;
        List<Long> listA6;
        List<Integer> listA7;
        List<Boolean> listA8;
        List<Integer> listA9;
        List<Integer> listA10;
        zzbbs<?> zzbbsVarM;
        List<Integer> listA11;
        List<Long> listA12;
        List<Integer> listA13;
        List<Long> listA14;
        zzbbbVar.getClass();
        rc rcVar = this.f7013p;
        na<?> naVar = this.f7014q;
        Object objJ = null;
        Object objV = null;
        while (true) {
            int i8 = 0;
            try {
                int iU = zbVar.u();
                int iQ = Q(iU);
                if (iQ >= 0) {
                    int iN = N(iQ);
                    switch ((267386880 & iN) >>> 20) {
                        case 0:
                            vc.d(t8, iN & 1048575, zbVar.readDouble());
                            F(t8, iQ);
                            break;
                        case 1:
                            vc.e(t8, iN & 1048575, zbVar.readFloat());
                            F(t8, iQ);
                            break;
                        case 2:
                            vc.f(t8, iN & 1048575, zbVar.h());
                            F(t8, iQ);
                            break;
                        case 3:
                            vc.f(t8, iN & 1048575, zbVar.a());
                            F(t8, iQ);
                            break;
                        case 4:
                            vc.t(t8, iN & 1048575, zbVar.m());
                            F(t8, iQ);
                            break;
                        case 5:
                            vc.f(t8, iN & 1048575, zbVar.p());
                            F(t8, iQ);
                            break;
                        case 6:
                            vc.t(t8, iN & 1048575, zbVar.v());
                            F(t8, iQ);
                            break;
                        case 7:
                            vc.h(t8, iN & 1048575, zbVar.A());
                            F(t8, iQ);
                            break;
                        case 8:
                            z(t8, iN, zbVar);
                            F(t8, iQ);
                            break;
                        case 9:
                            if (!B(t8, iQ)) {
                                vc.g(t8, iN & 1048575, zbVar.J(K(iQ), zzbbbVar));
                                F(t8, iQ);
                                break;
                            } else {
                                j8 = iN & 1048575;
                                objD = zzbbq.d(vc.I(t8, j8), zbVar.J(K(iQ), zzbbbVar));
                                vc.g(t8, j8, objD);
                                break;
                            }
                        case 10:
                            vc.g(t8, iN & 1048575, zbVar.K());
                            F(t8, iQ);
                            break;
                        case 11:
                            vc.t(t8, iN & 1048575, zbVar.e());
                            F(t8, iQ);
                            break;
                        case 12:
                            iJ = zbVar.j();
                            zzbbs<?> zzbbsVarM2 = M(iQ);
                            if (zzbbsVarM2 != null && zzbbsVarM2.a(iJ) == null) {
                                objV = cc.a(iU, iJ, objV, rcVar);
                                break;
                            } else {
                                vc.t(t8, iN & 1048575, iJ);
                                F(t8, iQ);
                                break;
                            }
                        case 13:
                            vc.t(t8, iN & 1048575, zbVar.n());
                            F(t8, iQ);
                            break;
                        case 14:
                            vc.f(t8, iN & 1048575, zbVar.s());
                            F(t8, iQ);
                            break;
                        case 15:
                            vc.t(t8, iN & 1048575, zbVar.z());
                            F(t8, iQ);
                            break;
                        case 16:
                            vc.f(t8, iN & 1048575, zbVar.C());
                            F(t8, iQ);
                            break;
                        case 17:
                            if (!B(t8, iQ)) {
                                vc.g(t8, iN & 1048575, zbVar.b(K(iQ), zzbbbVar));
                                F(t8, iQ);
                                break;
                            } else {
                                j8 = iN & 1048575;
                                objD = zzbbq.d(vc.I(t8, j8), zbVar.b(K(iQ), zzbbbVar));
                                vc.g(t8, j8, objD);
                                break;
                            }
                        case 18:
                            listA = this.f7012o.a(t8, iN & 1048575);
                            zbVar.g(listA);
                            break;
                        case 19:
                            listA2 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.t(listA2);
                            break;
                        case 20:
                            listA3 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.D(listA3);
                            break;
                        case 21:
                            listA4 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.o(listA4);
                            break;
                        case 22:
                            listA5 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.w(listA5);
                            break;
                        case 23:
                            listA6 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.M(listA6);
                            break;
                        case 24:
                            listA7 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.H(listA7);
                            break;
                        case 25:
                            listA8 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.k(listA8);
                            break;
                        case 26:
                            if (!P(iN)) {
                                zbVar.F(this.f7012o.a(t8, iN & 1048575));
                                break;
                            } else {
                                zbVar.i(this.f7012o.a(t8, iN & 1048575));
                                break;
                            }
                        case 27:
                            zbVar.d(this.f7012o.a(t8, iN & 1048575), K(iQ), zzbbbVar);
                            break;
                        case 28:
                            zbVar.c(this.f7012o.a(t8, iN & 1048575));
                            break;
                        case 29:
                            listA9 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.q(listA9);
                            break;
                        case 30:
                            listA10 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.l(listA10);
                            zzbbsVarM = M(iQ);
                            objV = cc.b(iU, listA10, zzbbsVarM, objV, rcVar);
                            break;
                        case 31:
                            listA11 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.I(listA11);
                            break;
                        case 32:
                            listA12 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.N(listA12);
                            break;
                        case 33:
                            listA13 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.y(listA13);
                            break;
                        case 34:
                            listA14 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.E(listA14);
                            break;
                        case 35:
                            listA = this.f7012o.a(t8, iN & 1048575);
                            zbVar.g(listA);
                            break;
                        case 36:
                            listA2 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.t(listA2);
                            break;
                        case 37:
                            listA3 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.D(listA3);
                            break;
                        case 38:
                            listA4 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.o(listA4);
                            break;
                        case 39:
                            listA5 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.w(listA5);
                            break;
                        case 40:
                            listA6 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.M(listA6);
                            break;
                        case 41:
                            listA7 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.H(listA7);
                            break;
                        case 42:
                            listA8 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.k(listA8);
                            break;
                        case 43:
                            listA9 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.q(listA9);
                            break;
                        case 44:
                            listA10 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.l(listA10);
                            zzbbsVarM = M(iQ);
                            objV = cc.b(iU, listA10, zzbbsVarM, objV, rcVar);
                            break;
                        case 45:
                            listA11 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.I(listA11);
                            break;
                        case 46:
                            listA12 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.N(listA12);
                            break;
                        case 47:
                            listA13 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.y(listA13);
                            break;
                        case 48:
                            listA14 = this.f7012o.a(t8, iN & 1048575);
                            zbVar.E(listA14);
                            break;
                        case 49:
                            zbVar.r(this.f7012o.a(t8, iN & 1048575), K(iQ), zzbbbVar);
                            break;
                        case 50:
                            Object objL = L(iQ);
                            long jN = N(iQ) & 1048575;
                            Object objI = vc.I(t8, jN);
                            if (objI == null) {
                                objI = this.f7015r.a(objL);
                                vc.g(t8, jN, objI);
                            } else if (this.f7015r.c(objI)) {
                                Object objA = this.f7015r.a(objL);
                                this.f7015r.h(objA, objI);
                                vc.g(t8, jN, objA);
                                objI = objA;
                            }
                            zbVar.f(this.f7015r.e(objI), this.f7015r.g(objL), zzbbbVar);
                            break;
                        case 51:
                            vc.g(t8, iN & 1048575, Double.valueOf(zbVar.readDouble()));
                            G(t8, iU, iQ);
                            break;
                        case 52:
                            vc.g(t8, iN & 1048575, Float.valueOf(zbVar.readFloat()));
                            G(t8, iU, iQ);
                            break;
                        case 53:
                            vc.g(t8, iN & 1048575, Long.valueOf(zbVar.h()));
                            G(t8, iU, iQ);
                            break;
                        case 54:
                            vc.g(t8, iN & 1048575, Long.valueOf(zbVar.a()));
                            G(t8, iU, iQ);
                            break;
                        case 55:
                            vc.g(t8, iN & 1048575, Integer.valueOf(zbVar.m()));
                            G(t8, iU, iQ);
                            break;
                        case 56:
                            vc.g(t8, iN & 1048575, Long.valueOf(zbVar.p()));
                            G(t8, iU, iQ);
                            break;
                        case 57:
                            vc.g(t8, iN & 1048575, Integer.valueOf(zbVar.v()));
                            G(t8, iU, iQ);
                            break;
                        case 58:
                            vc.g(t8, iN & 1048575, Boolean.valueOf(zbVar.A()));
                            G(t8, iU, iQ);
                            break;
                        case 59:
                            z(t8, iN, zbVar);
                            G(t8, iU, iQ);
                            break;
                        case 60:
                            int i9 = iN & 1048575;
                            if (C(t8, iU, iQ)) {
                                long j9 = i9;
                                vc.g(t8, j9, zzbbq.d(vc.I(t8, j9), zbVar.J(K(iQ), zzbbbVar)));
                            } else {
                                vc.g(t8, i9, zbVar.J(K(iQ), zzbbbVar));
                                F(t8, iQ);
                            }
                            G(t8, iU, iQ);
                            break;
                        case 61:
                            vc.g(t8, iN & 1048575, zbVar.K());
                            G(t8, iU, iQ);
                            break;
                        case 62:
                            vc.g(t8, iN & 1048575, Integer.valueOf(zbVar.e()));
                            G(t8, iU, iQ);
                            break;
                        case 63:
                            iJ = zbVar.j();
                            zzbbs<?> zzbbsVarM3 = M(iQ);
                            if (zzbbsVarM3 != null && zzbbsVarM3.a(iJ) == null) {
                                objV = cc.a(iU, iJ, objV, rcVar);
                                break;
                            }
                            vc.g(t8, iN & 1048575, Integer.valueOf(iJ));
                            G(t8, iU, iQ);
                            break;
                        case 64:
                            vc.g(t8, iN & 1048575, Integer.valueOf(zbVar.n()));
                            G(t8, iU, iQ);
                            break;
                        case 65:
                            vc.g(t8, iN & 1048575, Long.valueOf(zbVar.s()));
                            G(t8, iU, iQ);
                            break;
                        case 66:
                            vc.g(t8, iN & 1048575, Integer.valueOf(zbVar.z()));
                            G(t8, iU, iQ);
                            break;
                        case 67:
                            vc.g(t8, iN & 1048575, Long.valueOf(zbVar.C()));
                            G(t8, iU, iQ);
                            break;
                        case 68:
                            vc.g(t8, iN & 1048575, zbVar.b(K(iQ), zzbbbVar));
                            G(t8, iU, iQ);
                            break;
                        default:
                            if (objV == null) {
                                try {
                                    objV = rcVar.j();
                                } catch (zzbbv unused) {
                                    rcVar.e(zbVar);
                                    if (objV == null) {
                                        objV = rcVar.h(t8);
                                    }
                                    if (!rcVar.f(objV, zbVar)) {
                                        int[] iArr = this.f7009l;
                                        if (iArr != null) {
                                            int length = iArr.length;
                                            while (i8 < length) {
                                                objV = v(t8, iArr[i8], objV, rcVar);
                                                i8++;
                                            }
                                        }
                                        if (objV != null) {
                                            rcVar.o(t8, objV);
                                            return;
                                        }
                                        return;
                                    }
                                    break;
                                }
                            }
                            if (!rcVar.f(objV, zbVar)) {
                                int[] iArr2 = this.f7009l;
                                if (iArr2 != null) {
                                    int length2 = iArr2.length;
                                    while (i8 < length2) {
                                        objV = v(t8, iArr2[i8], objV, rcVar);
                                        i8++;
                                    }
                                }
                                if (objV != null) {
                                    rcVar.o(t8, objV);
                                    return;
                                }
                                return;
                            }
                            break;
                    }
                } else {
                    if (iU == Integer.MAX_VALUE) {
                        int[] iArr3 = this.f7009l;
                        if (iArr3 != null) {
                            int length3 = iArr3.length;
                            while (i8 < length3) {
                                objV = v(t8, iArr3[i8], objV, rcVar);
                                i8++;
                            }
                        }
                        if (objV != null) {
                            rcVar.o(t8, objV);
                            return;
                        }
                        return;
                    }
                    Object objB = !this.f7004g ? null : naVar.b(zzbbbVar, this.f7003f, iU);
                    if (objB != null) {
                        if (objJ == null) {
                            objJ = naVar.j(t8);
                        }
                        qa<T> qaVar = objJ;
                        objV = naVar.c(zbVar, objB, zzbbbVar, qaVar, objV, rcVar);
                        objJ = qaVar;
                    } else {
                        rcVar.e(zbVar);
                        if (objV == null) {
                            objV = rcVar.h(t8);
                        }
                        if (!rcVar.f(objV, zbVar)) {
                            int[] iArr4 = this.f7009l;
                            if (iArr4 != null) {
                                int length4 = iArr4.length;
                                while (i8 < length4) {
                                    objV = v(t8, iArr4[i8], objV, rcVar);
                                    i8++;
                                }
                            }
                            if (objV != null) {
                                rcVar.o(t8, objV);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                int[] iArr5 = this.f7009l;
                if (iArr5 != null) {
                    int length5 = iArr5.length;
                    while (i8 < length5) {
                        objV = v(t8, iArr5[i8], objV, rcVar);
                        i8++;
                    }
                }
                if (objV != null) {
                    rcVar.o(t8, objV);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2  */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.f(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(T r14, com.google.android.gms.internal.ads.hd r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.g(java.lang.Object, com.google.android.gms.internal.ads.hd):void");
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final T h() {
        return (T) this.f7011n.a(this.f7003f);
    }

    @Override // com.google.android.gms.internal.ads.ac
    public final void i(T t8) {
        int[] iArr = this.f7009l;
        if (iArr != null) {
            for (int i8 : iArr) {
                long jN = N(i8) & 1048575;
                Object objI = vc.I(t8, jN);
                if (objI != null) {
                    vc.g(t8, jN, this.f7015r.b(objI));
                }
            }
        }
        int[] iArr2 = this.f7010m;
        if (iArr2 != null) {
            for (int i9 : iArr2) {
                this.f7012o.e(t8, i9);
            }
        }
        this.f7013p.q(t8);
        if (this.f7004g) {
            this.f7014q.k(t8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[PHI: r3
  0x00e2: PHI (r3v13 java.lang.Object) = (r3v11 java.lang.Object), (r3v14 java.lang.Object) binds: [B:67:0x00e0, B:62:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j(T r9) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.pb.j(java.lang.Object):int");
    }
}
