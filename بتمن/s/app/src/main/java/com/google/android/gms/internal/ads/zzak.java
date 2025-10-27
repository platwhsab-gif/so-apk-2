package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzak {

    /* renamed from: e, reason: collision with root package name */
    private static final Comparator<byte[]> f8025e = new z2();

    /* renamed from: a, reason: collision with root package name */
    private final List<byte[]> f8026a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    private final List<byte[]> f8027b = new ArrayList(64);

    /* renamed from: c, reason: collision with root package name */
    private int f8028c = 0;

    /* renamed from: d, reason: collision with root package name */
    private final int f8029d = 4096;

    public zzak(int i8) {
    }

    private final synchronized void c() {
        while (this.f8028c > this.f8029d) {
            byte[] bArrRemove = this.f8026a.remove(0);
            this.f8027b.remove(bArrRemove);
            this.f8028c -= bArrRemove.length;
        }
    }

    public final synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f8029d) {
                this.f8026a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f8027b, bArr, f8025e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f8027b.add(iBinarySearch, bArr);
                this.f8028c += bArr.length;
                c();
            }
        }
    }

    public final synchronized byte[] b(int i8) {
        for (int i9 = 0; i9 < this.f8027b.size(); i9++) {
            byte[] bArr = this.f8027b.get(i9);
            if (bArr.length >= i8) {
                this.f8028c -= bArr.length;
                this.f8027b.remove(i9);
                this.f8026a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i8];
    }
}
