package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class zzbah implements Serializable, Iterable<Byte> {

    /* renamed from: h, reason: collision with root package name */
    public static final zzbah f8521h = new da(zzbbq.f8581c);

    /* renamed from: i, reason: collision with root package name */
    private static final aa f8522i;

    /* renamed from: g, reason: collision with root package name */
    private int f8523g = 0;

    static {
        x9 x9Var = null;
        f8522i = t9.a() ? new ea(x9Var) : new y9(x9Var);
    }

    zzbah() {
    }

    static ba l(int i8) {
        return new ba(i8, null);
    }

    public static zzbah n(byte[] bArr, int i8, int i9) {
        return new da(f8522i.a(bArr, i8, i9));
    }

    static int o(int i8, int i9, int i10) {
        int i11 = i9 - i8;
        if ((i8 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i8);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i9 < i8) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i8);
            sb2.append(", ");
            sb2.append(i9);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i9);
        sb3.append(" >= ");
        sb3.append(i10);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static zzbah p(String str) {
        return new da(str.getBytes(zzbbq.f8579a));
    }

    public static zzbah r(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    static zzbah s(byte[] bArr) {
        return new da(bArr);
    }

    public final byte[] a() {
        int size = size();
        if (size == 0) {
            return zzbbq.f8581c;
        }
        byte[] bArr = new byte[size];
        d(bArr, 0, 0, size);
        return bArr;
    }

    protected abstract String b(Charset charset);

    abstract void c(zzbag zzbagVar) throws IOException;

    protected abstract void d(byte[] bArr, int i8, int i9, int i10);

    public final String e() {
        return size() == 0 ? "" : b(zzbbq.f8579a);
    }

    public abstract boolean equals(Object obj);

    public abstract boolean g();

    public final int hashCode() {
        int iM = this.f8523g;
        if (iM == 0) {
            int size = size();
            iM = m(size, 0, size);
            if (iM == 0) {
                iM = 1;
            }
            this.f8523g = iM;
        }
        return iM;
    }

    public abstract zzbaq i();

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new x9(this);
    }

    protected final int j() {
        return this.f8523g;
    }

    public abstract byte k(int i8);

    protected abstract int m(int i8, int i9, int i10);

    public abstract zzbah q(int i8, int i9);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
