package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new zay();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6104g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6105h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6106i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    @Deprecated
    private final Scope[] f6107j;

    @SafeParcelable.Constructor
    zax(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10, @SafeParcelable.Param Scope[] scopeArr) {
        this.f6104g = i8;
        this.f6105h = i9;
        this.f6106i = i10;
        this.f6107j = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6104g);
        SafeParcelWriter.i(parcel, 2, this.f6105h);
        SafeParcelWriter.i(parcel, 3, this.f6106i);
        SafeParcelWriter.s(parcel, 4, this.f6107j, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
