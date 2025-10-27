package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new zae();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6167g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final String f6168h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    final int f6169i;

    @SafeParcelable.Constructor
    zac(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param int i9) {
        this.f6167g = i8;
        this.f6168h = str;
        this.f6169i = i9;
    }

    zac(String str, int i8) {
        this.f6167g = 1;
        this.f6168h = str;
        this.f6169i = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6167g);
        SafeParcelWriter.p(parcel, 2, this.f6168h, false);
        SafeParcelWriter.i(parcel, 3, this.f6169i);
        SafeParcelWriter.b(parcel, iA);
    }
}
