package com.google.android.gms.internal.location;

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
public final class zzad extends AbstractSafeParcelable implements Result {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final Status f10141g;

    /* renamed from: h, reason: collision with root package name */
    private static final zzad f10140h = new zzad(Status.f5555l);
    public static final Parcelable.Creator<zzad> CREATOR = new zzae();

    @SafeParcelable.Constructor
    public zzad(@SafeParcelable.Param Status status) {
        this.f10141g = status;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status l() {
        return this.f10141g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 1, l(), i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
