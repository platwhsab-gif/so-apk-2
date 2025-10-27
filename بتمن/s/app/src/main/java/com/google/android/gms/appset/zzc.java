package com.google.android.gms.appset;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new zzd();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5411g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5412h;

    @SafeParcelable.Constructor
    public zzc(@SafeParcelable.Param String str, @SafeParcelable.Param int i8) {
        this.f5411g = str;
        this.f5412h = i8;
    }

    public final int r() {
        return this.f5412h;
    }

    public final String t() {
        return this.f5411g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, this.f5411g, false);
        SafeParcelWriter.i(parcel, 2, this.f5412h);
        SafeParcelWriter.b(parcel, iA);
    }
}
