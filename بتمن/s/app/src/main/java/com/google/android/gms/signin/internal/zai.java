package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zat;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new zaj();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f10297g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final zat f10298h;

    @SafeParcelable.Constructor
    zai(@SafeParcelable.Param int i8, @SafeParcelable.Param zat zatVar) {
        this.f10297g = i8;
        this.f10298h = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10297g);
        SafeParcelWriter.n(parcel, 2, this.f10298h, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
