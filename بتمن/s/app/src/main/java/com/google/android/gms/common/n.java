package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzag;
import java.util.List;

/* loaded from: classes.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private String f6152a = null;

    /* renamed from: b, reason: collision with root package name */
    private long f6153b = -1;

    /* renamed from: c, reason: collision with root package name */
    private zzag<byte[]> f6154c = zzag.m();

    /* renamed from: d, reason: collision with root package name */
    private zzag<byte[]> f6155d = zzag.m();

    n() {
    }

    final n a(long j8) {
        this.f6153b = j8;
        return this;
    }

    final n b(List<byte[]> list) {
        Preconditions.k(list);
        this.f6155d = zzag.l(list);
        return this;
    }

    final n c(List<byte[]> list) {
        Preconditions.k(list);
        this.f6154c = zzag.l(list);
        return this;
    }

    final n d(String str) {
        this.f6152a = str;
        return this;
    }

    final o e() {
        if (this.f6152a == null) {
            throw new IllegalStateException("packageName must be defined");
        }
        if (this.f6153b < 0) {
            throw new IllegalStateException("minimumStampedVersionNumber must be greater than or equal to 0");
        }
        if (this.f6154c.isEmpty() && this.f6155d.isEmpty()) {
            throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
        return new o(this.f6152a, this.f6153b, this.f6154c, this.f6155d, null);
    }
}
