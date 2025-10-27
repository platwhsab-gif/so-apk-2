package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class w9 extends s9<Boolean> implements RandomAccess {

    /* renamed from: j, reason: collision with root package name */
    private static final w9 f7287j;

    /* renamed from: h, reason: collision with root package name */
    private boolean[] f7288h;

    /* renamed from: i, reason: collision with root package name */
    private int f7289i;

    static {
        w9 w9Var = new w9();
        f7287j = w9Var;
        w9Var.f();
    }

    w9() {
        this(new boolean[10], 0);
    }

    private w9(boolean[] zArr, int i8) {
        this.f7288h = zArr;
        this.f7289i = i8;
    }

    private final void c(int i8) {
        if (i8 < 0 || i8 >= this.f7289i) {
            throw new IndexOutOfBoundsException(d(i8));
        }
    }

    private final String d(int i8) {
        int i9 = this.f7289i;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i8);
        sb.append(", Size:");
        sb.append(i9);
        return sb.toString();
    }

    private final void e(int i8, boolean z8) {
        int i9;
        a();
        if (i8 < 0 || i8 > (i9 = this.f7289i)) {
            throw new IndexOutOfBoundsException(d(i8));
        }
        boolean[] zArr = this.f7288h;
        if (i9 < zArr.length) {
            System.arraycopy(zArr, i8, zArr, i8 + 1, i9 - i8);
        } else {
            boolean[] zArr2 = new boolean[((i9 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i8);
            System.arraycopy(this.f7288h, i8, zArr2, i8 + 1, this.f7289i - i8);
            this.f7288h = zArr2;
        }
        this.f7288h[i8] = z8;
        this.f7289i++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        e(i8, ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        a();
        zzbbq.a(collection);
        if (!(collection instanceof w9)) {
            return super.addAll(collection);
        }
        w9 w9Var = (w9) collection;
        int i8 = w9Var.f7289i;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f7289i;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        boolean[] zArr = this.f7288h;
        if (i10 > zArr.length) {
            this.f7288h = Arrays.copyOf(zArr, i10);
        }
        System.arraycopy(w9Var.f7288h, 0, this.f7288h, this.f7289i, w9Var.f7289i);
        this.f7289i = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(boolean z8) {
        e(this.f7289i, z8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9)) {
            return super.equals(obj);
        }
        w9 w9Var = (w9) obj;
        if (this.f7289i != w9Var.f7289i) {
            return false;
        }
        boolean[] zArr = w9Var.f7288h;
        for (int i8 = 0; i8 < this.f7289i; i8++) {
            if (this.f7288h[i8] != zArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        c(i8);
        return Boolean.valueOf(this.f7288h[i8]);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iF = 1;
        for (int i8 = 0; i8 < this.f7289i; i8++) {
            iF = (iF * 31) + zzbbq.f(this.f7288h[i8]);
        }
        return iF;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        c(i8);
        boolean[] zArr = this.f7288h;
        boolean z8 = zArr[i8];
        int i9 = this.f7289i;
        if (i8 < i9 - 1) {
            System.arraycopy(zArr, i8 + 1, zArr, i8, i9 - i8);
        }
        this.f7289i--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i8 = 0; i8 < this.f7289i; i8++) {
            if (obj.equals(Boolean.valueOf(this.f7288h[i8]))) {
                boolean[] zArr = this.f7288h;
                System.arraycopy(zArr, i8 + 1, zArr, i8, this.f7289i - i8);
                this.f7289i--;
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
        boolean[] zArr = this.f7288h;
        System.arraycopy(zArr, i9, zArr, i8, this.f7289i - i9);
        this.f7289i -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        c(i8);
        boolean[] zArr = this.f7288h;
        boolean z8 = zArr[i8];
        zArr[i8] = zBooleanValue;
        return Boolean.valueOf(z8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7289i;
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 >= this.f7289i) {
            return new w9(Arrays.copyOf(this.f7288h, i8), this.f7289i);
        }
        throw new IllegalArgumentException();
    }
}
