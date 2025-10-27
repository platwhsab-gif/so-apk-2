package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    Bundle f6124g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    Feature[] f6125h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    int f6126i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    ConnectionTelemetryConfiguration f6127j;

    public zzj() {
    }

    @SafeParcelable.Constructor
    zzj(@SafeParcelable.Param Bundle bundle, @SafeParcelable.Param Feature[] featureArr, @SafeParcelable.Param int i8, @SafeParcelable.Param ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f6124g = bundle;
        this.f6125h = featureArr;
        this.f6126i = i8;
        this.f6127j = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.d(parcel, 1, this.f6124g, false);
        SafeParcelWriter.s(parcel, 2, this.f6125h, i8, false);
        SafeParcelWriter.i(parcel, 3, this.f6126i);
        SafeParcelWriter.n(parcel, 4, this.f6127j, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
