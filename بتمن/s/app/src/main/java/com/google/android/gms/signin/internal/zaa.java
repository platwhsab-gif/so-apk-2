package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zaa> CREATOR = new zab();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f10292g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10293h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private Intent f10294i;

    public zaa() {
        this(2, 0, null);
    }

    @SafeParcelable.Constructor
    zaa(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param Intent intent) {
        this.f10292g = i8;
        this.f10293h = i9;
        this.f10294i = intent;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status l() {
        return this.f10293h == 0 ? Status.f5555l : Status.f5559p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10292g);
        SafeParcelWriter.i(parcel, 2, this.f10293h);
        SafeParcelWriter.n(parcel, 3, this.f10294i, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
