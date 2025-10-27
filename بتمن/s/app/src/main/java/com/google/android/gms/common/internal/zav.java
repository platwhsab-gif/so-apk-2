package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new zaw();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6099g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final IBinder f6100h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final ConnectionResult f6101i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6102j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6103k;

    @SafeParcelable.Constructor
    zav(@SafeParcelable.Param int i8, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param ConnectionResult connectionResult, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9) {
        this.f6099g = i8;
        this.f6100h = iBinder;
        this.f6101i = connectionResult;
        this.f6102j = z8;
        this.f6103k = z9;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.f6101i.equals(zavVar.f6101i) && Objects.a(t(), zavVar.t());
    }

    public final ConnectionResult r() {
        return this.f6101i;
    }

    public final IAccountAccessor t() {
        IBinder iBinder = this.f6100h;
        if (iBinder == null) {
            return null;
        }
        return IAccountAccessor.Stub.O(iBinder);
    }

    public final boolean u() {
        return this.f6102j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6099g);
        SafeParcelWriter.h(parcel, 2, this.f6100h, false);
        SafeParcelWriter.n(parcel, 3, this.f6101i, i8, false);
        SafeParcelWriter.c(parcel, 4, this.f6102j);
        SafeParcelWriter.c(parcel, 5, this.f6103k);
        SafeParcelWriter.b(parcel, iA);
    }

    public final boolean y() {
        return this.f6103k;
    }
}
