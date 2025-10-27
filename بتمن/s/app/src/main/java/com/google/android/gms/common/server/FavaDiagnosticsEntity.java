package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new zaa();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6159g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f6160h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f6161i;

    @SafeParcelable.Constructor
    public FavaDiagnosticsEntity(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param int i9) {
        this.f6159g = i8;
        this.f6160h = str;
        this.f6161i = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6159g);
        SafeParcelWriter.p(parcel, 2, this.f6160h, false);
        SafeParcelWriter.i(parcel, 3, this.f6161i);
        SafeParcelWriter.b(parcel, iA);
    }
}
