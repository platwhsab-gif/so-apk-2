package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new zzai();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6033g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6034h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6035i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6036j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6037k;

    @SafeParcelable.Constructor
    public RootTelemetryConfiguration(@SafeParcelable.Param int i8, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10) {
        this.f6033g = i8;
        this.f6034h = z8;
        this.f6035i = z9;
        this.f6036j = i9;
        this.f6037k = i10;
    }

    @KeepForSdk
    public int C() {
        return this.f6033g;
    }

    @KeepForSdk
    public int r() {
        return this.f6036j;
    }

    @KeepForSdk
    public int t() {
        return this.f6037k;
    }

    @KeepForSdk
    public boolean u() {
        return this.f6034h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, C());
        SafeParcelWriter.c(parcel, 2, u());
        SafeParcelWriter.c(parcel, 3, y());
        SafeParcelWriter.i(parcel, 4, r());
        SafeParcelWriter.i(parcel, 5, t());
        SafeParcelWriter.b(parcel, iA);
    }

    @KeepForSdk
    public boolean y() {
        return this.f6035i;
    }
}
