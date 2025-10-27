package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class DataBufferRef {

    /* renamed from: a, reason: collision with root package name */
    @KeepForSdk
    protected final DataHolder f5901a;

    /* renamed from: b, reason: collision with root package name */
    @KeepForSdk
    protected int f5902b;

    /* renamed from: c, reason: collision with root package name */
    private int f5903c;

    protected final void a(int i8) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f5901a.getCount()) {
            z8 = true;
        }
        Preconditions.m(z8);
        this.f5902b = i8;
        this.f5903c = this.f5901a.C(i8);
    }

    @KeepForSdk
    public boolean equals(Object obj) {
        if (obj instanceof DataBufferRef) {
            DataBufferRef dataBufferRef = (DataBufferRef) obj;
            if (Objects.a(Integer.valueOf(dataBufferRef.f5902b), Integer.valueOf(this.f5902b)) && Objects.a(Integer.valueOf(dataBufferRef.f5903c), Integer.valueOf(this.f5903c)) && dataBufferRef.f5901a == this.f5901a) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f5902b), Integer.valueOf(this.f5903c), this.f5901a);
    }
}
