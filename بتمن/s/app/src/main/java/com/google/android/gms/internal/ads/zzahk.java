package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzahk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzahk> CREATOR = new zzahl();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzjj f7848g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f7849h;

    @SafeParcelable.Constructor
    public zzahk(@SafeParcelable.Param zzjj zzjjVar, @SafeParcelable.Param String str) {
        this.f7848g = zzjjVar;
        this.f7849h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 2, this.f7848g, i8, false);
        SafeParcelWriter.p(parcel, 3, this.f7849h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
