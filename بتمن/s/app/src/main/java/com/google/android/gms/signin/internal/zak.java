package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zav;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new zal();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f10299g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final ConnectionResult f10300h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final zav f10301i;

    @SafeParcelable.Constructor
    zak(@SafeParcelable.Param int i8, @SafeParcelable.Param ConnectionResult connectionResult, @SafeParcelable.Param zav zavVar) {
        this.f10299g = i8;
        this.f10300h = connectionResult;
        this.f10301i = zavVar;
    }

    public final ConnectionResult r() {
        return this.f10300h;
    }

    public final zav t() {
        return this.f10301i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10299g);
        SafeParcelWriter.n(parcel, 2, this.f10300h, i8, false);
        SafeParcelWriter.n(parcel, 3, this.f10301i, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
