package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class ua extends s9<Float> implements RandomAccess {

    /* renamed from: j, reason: collision with root package name */
    private static final ua f7205j;

    /* renamed from: h, reason: collision with root package name */
    private float[] f7206h;

    /* renamed from: i, reason: collision with root package name */
    private int f7207i;

    static {
        ua uaVar = new ua();
        f7205j = uaVar;
        uaVar.f();
    }

    ua() {
        this(new float[10], 0);
    }

    private ua(float[] fArr, int i8) {
        this.f7206h = fArr;
        this.f7207i = i8;
    }

    private final void b(int i8) {
        if (i8 < 0 || i8 >= this.f7207i) {
            throw new IndexOutOfBoundsException(c(i8));
        }
    }

    private final String c(int i8) {
        int i9 = this.f7207i;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i8);
        sb.append(", Size:");
        sb.append(i9);
        return sb.toString();
    }

    private final void d(int i8, float f8) {
        int i9;
        a();
        if (i8 < 0 || i8 > (i9 = this.f7207i)) {
            throw new IndexOutOfBoundsException(c(i8));
        }
        float[] fArr = this.f7206h;
        if (i9 < fArr.length) {
            System.arraycopy(fArr, i8, fArr, i8 + 1, i9 - i8);
        } else {
            float[] fArr2 = new float[((i9 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i8);
            System.arraycopy(this.f7206h, i8, fArr2, i8 + 1, this.f7207i - i8);
            this.f7206h = fArr2;
        }
        this.f7206h[i8] = f8;
        this.f7207i++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        d(i8, ((Float) obj).floatValue());
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        zzbbq.a(collection);
        if (!(collection instanceof ua)) {
            return super.addAll(collection);
        }
        ua uaVar = (ua) collection;
        int i8 = uaVar.f7207i;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f7207i;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        float[] fArr = this.f7206h;
        if (i10 > fArr.length) {
            this.f7206h = Arrays.copyOf(fArr, i10);
        }
        System.arraycopy(uaVar.f7206h, 0, this.f7206h, this.f7207i, uaVar.f7207i);
        this.f7207i = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(float f8) {
        d(this.f7207i, f8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua)) {
            return super.equals(obj);
        }
        ua uaVar = (ua) obj;
        if (this.f7207i != uaVar.f7207i) {
            return false;
        }
        float[] fArr = uaVar.f7206h;
        for (int i8 = 0; i8 < this.f7207i; i8++) {
            if (this.f7206h[i8] != fArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        b(i8);
        return Float.valueOf(this.f7206h[i8]);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i8 = 0; i8 < this.f7207i; i8++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f7206h[i8]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        b(i8);
        float[] fArr = this.f7206h;
        float f8 = fArr[i8];
        int i9 = this.f7207i;
        if (i8 < i9 - 1) {
            System.arraycopy(fArr, i8 + 1, fArr, i8, i9 - i8);
        }
        this.f7207i--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i8 = 0; i8 < this.f7207i; i8++) {
            if (obj.equals(Float.valueOf(this.f7206h[i8]))) {
                float[] fArr = this.f7206h;
                System.arraycopy(fArr, i8 + 1, fArr, i8, this.f7207i - i8);
                this.f7207i--;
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
        float[] fArr = this.f7206h;
        System.arraycopy(fArr, i9, fArr, i8, this.f7207i - i9);
        this.f7207i -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        b(i8);
        float[] fArr = this.f7206h;
        float f8 = fArr[i8];
        fArr[i8] = fFloatValue;
        return Float.valueOf(f8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7207i;
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 >= this.f7207i) {
            return new ua(Arrays.copyOf(this.f7206h, i8), this.f7207i);
        }
        throw new IllegalArgumentException();
    }
}
