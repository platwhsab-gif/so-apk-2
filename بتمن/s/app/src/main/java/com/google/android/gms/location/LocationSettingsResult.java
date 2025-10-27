package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new zzah();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final Status f10251g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final LocationSettingsStates f10252h;

    @SafeParcelable.Constructor
    public LocationSettingsResult(@SafeParcelable.Param Status status, @SafeParcelable.Param LocationSettingsStates locationSettingsStates) {
        this.f10251g = status;
        this.f10252h = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status l() {
        return this.f10251g;
    }

    public final LocationSettingsStates r() {
        return this.f10252h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 1, l(), i8, false);
        SafeParcelWriter.n(parcel, 2, r(), i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
