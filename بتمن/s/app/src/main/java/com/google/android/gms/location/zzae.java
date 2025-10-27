package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzaf();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10263g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10264h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10265i;

    @SafeParcelable.Constructor
    zzae(@SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3) {
        this.f10265i = str;
        this.f10263g = str2;
        this.f10264h = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, this.f10263g, false);
        SafeParcelWriter.p(parcel, 2, this.f10264h, false);
        SafeParcelWriter.p(parcel, 5, this.f10265i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
