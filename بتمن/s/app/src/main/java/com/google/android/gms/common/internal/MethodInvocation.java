package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new zan();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6017g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6018h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6019i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f6020j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f6021k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6022l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6023m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6024n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6025o;

    @SafeParcelable.Constructor
    public MethodInvocation(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10, @SafeParcelable.Param long j8, @SafeParcelable.Param long j9, @SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param int i11, @SafeParcelable.Param int i12) {
        this.f6017g = i8;
        this.f6018h = i9;
        this.f6019i = i10;
        this.f6020j = j8;
        this.f6021k = j9;
        this.f6022l = str;
        this.f6023m = str2;
        this.f6024n = i11;
        this.f6025o = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6017g);
        SafeParcelWriter.i(parcel, 2, this.f6018h);
        SafeParcelWriter.i(parcel, 3, this.f6019i);
        SafeParcelWriter.l(parcel, 4, this.f6020j);
        SafeParcelWriter.l(parcel, 5, this.f6021k);
        SafeParcelWriter.p(parcel, 6, this.f6022l, false);
        SafeParcelWriter.p(parcel, 7, this.f6023m, false);
        SafeParcelWriter.i(parcel, 8, this.f6024n);
        SafeParcelWriter.i(parcel, 9, this.f6025o);
        SafeParcelWriter.b(parcel, iA);
    }
}
