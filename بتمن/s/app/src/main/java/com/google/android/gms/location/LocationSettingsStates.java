package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new zzai();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10253g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10254h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10255i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10256j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10257k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10258l;

    @SafeParcelable.Constructor
    public LocationSettingsStates(@SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param boolean z10, @SafeParcelable.Param boolean z11, @SafeParcelable.Param boolean z12, @SafeParcelable.Param boolean z13) {
        this.f10253g = z8;
        this.f10254h = z9;
        this.f10255i = z10;
        this.f10256j = z11;
        this.f10257k = z12;
        this.f10258l = z13;
    }

    public final boolean C() {
        return this.f10257k;
    }

    public final boolean F() {
        return this.f10254h;
    }

    public final boolean r() {
        return this.f10258l;
    }

    public final boolean t() {
        return this.f10255i;
    }

    public final boolean u() {
        return this.f10256j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, y());
        SafeParcelWriter.c(parcel, 2, F());
        SafeParcelWriter.c(parcel, 3, t());
        SafeParcelWriter.c(parcel, 4, u());
        SafeParcelWriter.c(parcel, 5, C());
        SafeParcelWriter.c(parcel, 6, r());
        SafeParcelWriter.b(parcel, iA);
    }

    public final boolean y() {
        return this.f10253g;
    }
}
