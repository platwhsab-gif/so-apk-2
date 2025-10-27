package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new zak();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6211g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final String f6212h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    final FastJsonResponse.Field<?, ?> f6213i;

    @SafeParcelable.Constructor
    zam(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param FastJsonResponse.Field<?, ?> field) {
        this.f6211g = i8;
        this.f6212h = str;
        this.f6213i = field;
    }

    zam(String str, FastJsonResponse.Field<?, ?> field) {
        this.f6211g = 1;
        this.f6212h = str;
        this.f6213i = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6211g);
        SafeParcelWriter.p(parcel, 2, this.f6212h, false);
        SafeParcelWriter.n(parcel, 3, this.f6213i, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
