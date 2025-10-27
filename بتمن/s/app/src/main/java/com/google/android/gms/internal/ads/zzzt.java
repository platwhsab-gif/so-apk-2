package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzzt> CREATOR = new zzzu();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10036g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10037h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10038i;

    @SafeParcelable.Constructor
    zzzt(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10) {
        this.f10036g = i8;
        this.f10037h = i9;
        this.f10038i = i10;
    }

    public static zzzt r(zzatk zzatkVar) {
        return new zzzt(zzatkVar.f8373a, zzatkVar.f8374b, zzatkVar.f8375c);
    }

    public final String toString() {
        int i8 = this.f10036g;
        int i9 = this.f10037h;
        int i10 = this.f10038i;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i8);
        sb.append(".");
        sb.append(i9);
        sb.append(".");
        sb.append(i10);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10036g);
        SafeParcelWriter.i(parcel, 2, this.f10037h);
        SafeParcelWriter.i(parcel, 3, this.f10038i);
        SafeParcelWriter.b(parcel, iA);
    }
}
