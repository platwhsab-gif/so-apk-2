package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.search.SearchAdRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzmq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmq> CREATOR = new zzmr();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9420g;

    public zzmq(SearchAdRequest searchAdRequest) {
        this.f9420g = searchAdRequest.a();
    }

    @SafeParcelable.Constructor
    zzmq(@SafeParcelable.Param String str) {
        this.f9420g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 15, this.f9420g, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
