package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new zzm();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f5993g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final int f5994h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    int f5995i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    String f5996j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    IBinder f5997k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    Scope[] f5998l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    Bundle f5999m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    Account f6000n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    Feature[] f6001o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    Feature[] f6002p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    boolean f6003q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    int f6004r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    boolean f6005s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    private String f6006t;

    @SafeParcelable.Constructor
    GetServiceRequest(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10, @SafeParcelable.Param String str, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param Scope[] scopeArr, @SafeParcelable.Param Bundle bundle, @SafeParcelable.Param Account account, @SafeParcelable.Param Feature[] featureArr, @SafeParcelable.Param Feature[] featureArr2, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i11, @SafeParcelable.Param boolean z9, @SafeParcelable.Param String str2) {
        this.f5993g = i8;
        this.f5994h = i9;
        this.f5995i = i10;
        if ("com.google.android.gms".equals(str)) {
            this.f5996j = "com.google.android.gms";
        } else {
            this.f5996j = str;
        }
        if (i8 < 2) {
            this.f6000n = iBinder != null ? AccountAccessor.T(IAccountAccessor.Stub.O(iBinder)) : null;
        } else {
            this.f5997k = iBinder;
            this.f6000n = account;
        }
        this.f5998l = scopeArr;
        this.f5999m = bundle;
        this.f6001o = featureArr;
        this.f6002p = featureArr2;
        this.f6003q = z8;
        this.f6004r = i11;
        this.f6005s = z9;
        this.f6006t = str2;
    }

    public GetServiceRequest(int i8, String str) {
        this.f5993g = 6;
        this.f5995i = GoogleApiAvailabilityLight.f5487a;
        this.f5994h = i8;
        this.f6003q = true;
        this.f6006t = str;
    }

    public final String r() {
        return this.f6006t;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        zzm.a(this, parcel, i8);
    }
}
