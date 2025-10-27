package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6287g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6288h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6289i;

    @SafeParcelable.Constructor
    zzq(@SafeParcelable.Param boolean z8, @SafeParcelable.Param String str, @SafeParcelable.Param int i8) {
        this.f6287g = z8;
        this.f6288h = str;
        this.f6289i = k.a(i8) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, this.f6287g);
        SafeParcelWriter.p(parcel, 2, this.f6288h, false);
        SafeParcelWriter.i(parcel, 3, this.f6289i);
        SafeParcelWriter.b(parcel, iA);
    }
}
