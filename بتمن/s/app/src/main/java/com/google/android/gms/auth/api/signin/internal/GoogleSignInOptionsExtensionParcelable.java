package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new zaa();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5457g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private int f5458h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private Bundle f5459i;

    @SafeParcelable.Constructor
    GoogleSignInOptionsExtensionParcelable(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param Bundle bundle) {
        this.f5457g = i8;
        this.f5458h = i9;
        this.f5459i = bundle;
    }

    @KeepForSdk
    public int r() {
        return this.f5458h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f5457g);
        SafeParcelWriter.i(parcel, 2, r());
        SafeParcelWriter.d(parcel, 3, this.f5459i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
