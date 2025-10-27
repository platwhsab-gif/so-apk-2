package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzatt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzatt> CREATOR = new zzatu();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    private final int f8376g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f8377h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f8378i;

    @SafeParcelable.Constructor
    zzatt(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param String str2) {
        this.f8376g = i8;
        this.f8377h = str;
        this.f8378i = str2;
    }

    public zzatt(String str, String str2) {
        this(1, str, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f8376g);
        SafeParcelWriter.p(parcel, 2, this.f8377h, false);
        SafeParcelWriter.p(parcel, 3, this.f8378i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
