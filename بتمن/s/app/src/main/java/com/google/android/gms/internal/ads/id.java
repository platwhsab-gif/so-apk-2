package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class id implements Cloneable {

    /* renamed from: g, reason: collision with root package name */
    private zzbfd<?, ?> f6728g;

    /* renamed from: h, reason: collision with root package name */
    private Object f6729h;

    /* renamed from: i, reason: collision with root package name */
    private List<jd> f6730i = new ArrayList();

    id() {
    }

    private final byte[] c() throws IOException {
        byte[] bArr = new byte[h()];
        d(zzbfa.y(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final id clone() {
        Object objClone;
        id idVar = new id();
        try {
            idVar.f6728g = this.f6728g;
            List<jd> list = this.f6730i;
            if (list == null) {
                idVar.f6730i = null;
            } else {
                idVar.f6730i.addAll(list);
            }
            Object obj = this.f6729h;
            if (obj != null) {
                if (obj instanceof zzbfi) {
                    objClone = (zzbfi) ((zzbfi) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i8 = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        idVar.f6729h = bArr2;
                        while (i8 < bArr.length) {
                            bArr2[i8] = (byte[]) bArr[i8].clone();
                            i8++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof zzbfi[]) {
                        zzbfi[] zzbfiVarArr = (zzbfi[]) obj;
                        zzbfi[] zzbfiVarArr2 = new zzbfi[zzbfiVarArr.length];
                        idVar.f6729h = zzbfiVarArr2;
                        while (i8 < zzbfiVarArr.length) {
                            zzbfiVarArr2[i8] = (zzbfi) zzbfiVarArr[i8].clone();
                            i8++;
                        }
                    }
                }
                idVar.f6729h = objClone;
            }
            return idVar;
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    final void d(zzbfa zzbfaVar) throws IOException {
        if (this.f6729h != null) {
            throw new NoSuchMethodError();
        }
        for (jd jdVar : this.f6730i) {
            zzbfaVar.n(jdVar.f6781a);
            zzbfaVar.A(jdVar.f6782b);
        }
    }

    public final boolean equals(Object obj) {
        List<jd> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof id)) {
            return false;
        }
        id idVar = (id) obj;
        if (this.f6729h == null || idVar.f6729h == null) {
            List<jd> list2 = this.f6730i;
            if (list2 != null && (list = idVar.f6730i) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(c(), idVar.c());
            } catch (IOException e8) {
                throw new IllegalStateException(e8);
            }
        }
        zzbfd<?, ?> zzbfdVar = this.f6728g;
        if (zzbfdVar != idVar.f6728g) {
            return false;
        }
        if (!zzbfdVar.f8632a.isArray()) {
            return this.f6729h.equals(idVar.f6729h);
        }
        Object obj2 = this.f6729h;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) idVar.f6729h) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) idVar.f6729h) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) idVar.f6729h) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) idVar.f6729h) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) idVar.f6729h) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) idVar.f6729h) : Arrays.deepEquals((Object[]) obj2, (Object[]) idVar.f6729h);
    }

    final void f(jd jdVar) throws IOException {
        List<jd> list = this.f6730i;
        if (list != null) {
            list.add(jdVar);
            return;
        }
        Object obj = this.f6729h;
        if (!(obj instanceof zzbfi)) {
            boolean z8 = obj instanceof zzbfi[];
            Collections.singletonList(jdVar);
            if (!z8) {
                throw new NoSuchMethodError();
            }
            throw new NoSuchMethodError();
        }
        byte[] bArr = jdVar.f6782b;
        zzbez zzbezVarV = zzbez.v(bArr, 0, bArr.length);
        int iK = zzbezVarV.k();
        if (iK != bArr.length - zzbfa.j(iK)) {
            throw zzbfh.a();
        }
        zzbfi zzbfiVarA = ((zzbfi) this.f6729h).a(zzbezVarV);
        this.f6728g = this.f6728g;
        this.f6729h = zzbfiVarA;
        this.f6730i = null;
    }

    final int h() {
        if (this.f6729h != null) {
            throw new NoSuchMethodError();
        }
        int iK = 0;
        for (jd jdVar : this.f6730i) {
            iK += zzbfa.k(jdVar.f6781a) + 0 + jdVar.f6782b.length;
        }
        return iK;
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(c()) + 527;
        } catch (IOException e8) {
            throw new IllegalStateException(e8);
        }
    }
}
