package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class eb extends s9<Long> implements RandomAccess {

    /* renamed from: j, reason: collision with root package name */
    private static final eb f6595j;

    /* renamed from: h, reason: collision with root package name */
    private long[] f6596h;

    /* renamed from: i, reason: collision with root package name */
    private int f6597i;

    static {
        eb ebVar = new eb();
        f6595j = ebVar;
        ebVar.f();
    }

    eb() {
        this(new long[10], 0);
    }

    private eb(long[] jArr, int i8) {
        this.f6596h = jArr;
        this.f6597i = i8;
    }

    private final void c(int i8) {
        if (i8 < 0 || i8 >= this.f6597i) {
            throw new IndexOutOfBoundsException(d(i8));
        }
    }

    private final String d(int i8) {
        int i9 = this.f6597i;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i8);
        sb.append(", Size:");
        sb.append(i9);
        return sb.toString();
    }

    private final void e(int i8, long j8) {
        int i9;
        a();
        if (i8 < 0 || i8 > (i9 = this.f6597i)) {
            throw new IndexOutOfBoundsException(d(i8));
        }
        long[] jArr = this.f6596h;
        if (i9 < jArr.length) {
            System.arraycopy(jArr, i8, jArr, i8 + 1, i9 - i8);
        } else {
            long[] jArr2 = new long[((i9 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i8);
            System.arraycopy(this.f6596h, i8, jArr2, i8 + 1, this.f6597i - i8);
            this.f6596h = jArr2;
        }
        this.f6596h[i8] = j8;
        this.f6597i++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        e(i8, ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        a();
        zzbbq.a(collection);
        if (!(collection instanceof eb)) {
            return super.addAll(collection);
        }
        eb ebVar = (eb) collection;
        int i8 = ebVar.f6597i;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f6597i;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        long[] jArr = this.f6596h;
        if (i10 > jArr.length) {
            this.f6596h = Arrays.copyOf(jArr, i10);
        }
        System.arraycopy(ebVar.f6596h, 0, this.f6596h, this.f6597i, ebVar.f6597i);
        this.f6597i = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i8) {
        c(i8);
        return this.f6596h[i8];
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return super.equals(obj);
        }
        eb ebVar = (eb) obj;
        if (this.f6597i != ebVar.f6597i) {
            return false;
        }
        long[] jArr = ebVar.f6596h;
        for (int i8 = 0; i8 < this.f6597i; i8++) {
            if (this.f6596h[i8] != jArr[i8]) {
                return false;
            }
        }
        return true;
    }

    public final void g(long j8) {
        e(this.f6597i, j8);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        return Long.valueOf(b(i8));
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iJ = 1;
        for (int i8 = 0; i8 < this.f6597i; i8++) {
            iJ = (iJ * 31) + zzbbq.j(this.f6596h[i8]);
        }
        return iJ;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        c(i8);
        long[] jArr = this.f6596h;
        long j8 = jArr[i8];
        int i9 = this.f6597i;
        if (i8 < i9 - 1) {
            System.arraycopy(jArr, i8 + 1, jArr, i8, i9 - i8);
        }
        this.f6597i--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i8 = 0; i8 < this.f6597i; i8++) {
            if (obj.equals(Long.valueOf(this.f6596h[i8]))) {
                long[] jArr = this.f6596h;
                System.arraycopy(jArr, i8 + 1, jArr, i8, this.f6597i - i8);
                this.f6597i--;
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
        long[] jArr = this.f6596h;
        System.arraycopy(jArr, i9, jArr, i8, this.f6597i - i9);
        this.f6597i -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        c(i8);
        long[] jArr = this.f6596h;
        long j8 = jArr[i8];
        jArr[i8] = jLongValue;
        return Long.valueOf(j8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6597i;
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 >= this.f6597i) {
            return new eb(Arrays.copyOf(this.f6596h, i8), this.f6597i);
        }
        throw new IllegalArgumentException();
    }
}
