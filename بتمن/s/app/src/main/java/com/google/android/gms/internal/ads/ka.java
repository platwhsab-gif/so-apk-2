package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class ka extends s9<Double> implements RandomAccess {

    /* renamed from: j, reason: collision with root package name */
    private static final ka f6816j;

    /* renamed from: h, reason: collision with root package name */
    private double[] f6817h;

    /* renamed from: i, reason: collision with root package name */
    private int f6818i;

    static {
        ka kaVar = new ka();
        f6816j = kaVar;
        kaVar.f();
    }

    ka() {
        this(new double[10], 0);
    }

    private ka(double[] dArr, int i8) {
        this.f6817h = dArr;
        this.f6818i = i8;
    }

    private final void b(int i8) {
        if (i8 < 0 || i8 >= this.f6818i) {
            throw new IndexOutOfBoundsException(c(i8));
        }
    }

    private final String c(int i8) {
        int i9 = this.f6818i;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i8);
        sb.append(", Size:");
        sb.append(i9);
        return sb.toString();
    }

    private final void d(int i8, double d8) {
        int i9;
        a();
        if (i8 < 0 || i8 > (i9 = this.f6818i)) {
            throw new IndexOutOfBoundsException(c(i8));
        }
        double[] dArr = this.f6817h;
        if (i9 < dArr.length) {
            System.arraycopy(dArr, i8, dArr, i8 + 1, i9 - i8);
        } else {
            double[] dArr2 = new double[((i9 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i8);
            System.arraycopy(this.f6817h, i8, dArr2, i8 + 1, this.f6818i - i8);
            this.f6817h = dArr2;
        }
        this.f6817h[i8] = d8;
        this.f6818i++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        d(i8, ((Double) obj).doubleValue());
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        zzbbq.a(collection);
        if (!(collection instanceof ka)) {
            return super.addAll(collection);
        }
        ka kaVar = (ka) collection;
        int i8 = kaVar.f6818i;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f6818i;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        double[] dArr = this.f6817h;
        if (i10 > dArr.length) {
            this.f6817h = Arrays.copyOf(dArr, i10);
        }
        System.arraycopy(kaVar.f6817h, 0, this.f6817h, this.f6818i, kaVar.f6818i);
        this.f6818i = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(double d8) {
        d(this.f6818i, d8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka)) {
            return super.equals(obj);
        }
        ka kaVar = (ka) obj;
        if (this.f6818i != kaVar.f6818i) {
            return false;
        }
        double[] dArr = kaVar.f6817h;
        for (int i8 = 0; i8 < this.f6818i; i8++) {
            if (this.f6817h[i8] != dArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        b(i8);
        return Double.valueOf(this.f6817h[i8]);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iJ = 1;
        for (int i8 = 0; i8 < this.f6818i; i8++) {
            iJ = (iJ * 31) + zzbbq.j(Double.doubleToLongBits(this.f6817h[i8]));
        }
        return iJ;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        b(i8);
        double[] dArr = this.f6817h;
        double d8 = dArr[i8];
        int i9 = this.f6818i;
        if (i8 < i9 - 1) {
            System.arraycopy(dArr, i8 + 1, dArr, i8, i9 - i8);
        }
        this.f6818i--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i8 = 0; i8 < this.f6818i; i8++) {
            if (obj.equals(Double.valueOf(this.f6817h[i8]))) {
                double[] dArr = this.f6817h;
                System.arraycopy(dArr, i8 + 1, dArr, i8, this.f6818i - i8);
                this.f6818i--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i8, int i9) {
        a();
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f6817h;
        System.arraycopy(dArr, i9, dArr, i8, this.f6818i - i9);
        this.f6818i -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        b(i8);
        double[] dArr = this.f6817h;
        double d8 = dArr[i8];
        dArr[i8] = dDoubleValue;
        return Double.valueOf(d8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6818i;
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 >= this.f6818i) {
            return new ka(Arrays.copyOf(this.f6817h, i8), this.f6818i);
        }
        throw new IllegalArgumentException();
    }
}
