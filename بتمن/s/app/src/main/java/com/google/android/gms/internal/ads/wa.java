package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class wa extends s9<Integer> implements RandomAccess {

    /* renamed from: j, reason: collision with root package name */
    private static final wa f7290j;

    /* renamed from: h, reason: collision with root package name */
    private int[] f7291h;

    /* renamed from: i, reason: collision with root package name */
    private int f7292i;

    static {
        wa waVar = new wa();
        f7290j = waVar;
        waVar.f();
    }

    wa() {
        this(new int[10], 0);
    }

    private wa(int[] iArr, int i8) {
        this.f7291h = iArr;
        this.f7292i = i8;
    }

    private final void c(int i8) {
        if (i8 < 0 || i8 >= this.f7292i) {
            throw new IndexOutOfBoundsException(d(i8));
        }
    }

    private final String d(int i8) {
        int i9 = this.f7292i;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i8);
        sb.append(", Size:");
        sb.append(i9);
        return sb.toString();
    }

    private final void g(int i8, int i9) {
        int i10;
        a();
        if (i8 < 0 || i8 > (i10 = this.f7292i)) {
            throw new IndexOutOfBoundsException(d(i8));
        }
        int[] iArr = this.f7291h;
        if (i10 < iArr.length) {
            System.arraycopy(iArr, i8, iArr, i8 + 1, i10 - i8);
        } else {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            System.arraycopy(this.f7291h, i8, iArr2, i8 + 1, this.f7292i - i8);
            this.f7291h = iArr2;
        }
        this.f7291h[i8] = i9;
        this.f7292i++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        g(i8, ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        zzbbq.a(collection);
        if (!(collection instanceof wa)) {
            return super.addAll(collection);
        }
        wa waVar = (wa) collection;
        int i8 = waVar.f7292i;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f7292i;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        int[] iArr = this.f7291h;
        if (i10 > iArr.length) {
            this.f7291h = Arrays.copyOf(iArr, i10);
        }
        System.arraycopy(waVar.f7291h, 0, this.f7291h, this.f7292i, waVar.f7292i);
        this.f7292i = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int b(int i8) {
        c(i8);
        return this.f7291h[i8];
    }

    public final void e(int i8) {
        g(this.f7292i, i8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa)) {
            return super.equals(obj);
        }
        wa waVar = (wa) obj;
        if (this.f7292i != waVar.f7292i) {
            return false;
        }
        int[] iArr = waVar.f7291h;
        for (int i8 = 0; i8 < this.f7292i; i8++) {
            if (this.f7291h[i8] != iArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        return Integer.valueOf(b(i8));
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f7292i; i9++) {
            i8 = (i8 * 31) + this.f7291h[i9];
        }
        return i8;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        c(i8);
        int[] iArr = this.f7291h;
        int i9 = iArr[i8];
        int i10 = this.f7292i;
        if (i8 < i10 - 1) {
            System.arraycopy(iArr, i8 + 1, iArr, i8, i10 - i8);
        }
        this.f7292i--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i9);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i8 = 0; i8 < this.f7292i; i8++) {
            if (obj.equals(Integer.valueOf(this.f7291h[i8]))) {
                int[] iArr = this.f7291h;
                System.arraycopy(iArr, i8 + 1, iArr, i8, this.f7292i - i8);
                this.f7292i--;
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
        int[] iArr = this.f7291h;
        System.arraycopy(iArr, i9, iArr, i8, this.f7292i - i9);
        this.f7292i -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        c(i8);
        int[] iArr = this.f7291h;
        int i9 = iArr[i8];
        iArr[i8] = iIntValue;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7292i;
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 >= this.f7292i) {
            return new wa(Arrays.copyOf(this.f7291h, i8), this.f7292i);
        }
        throw new IllegalArgumentException();
    }
}
