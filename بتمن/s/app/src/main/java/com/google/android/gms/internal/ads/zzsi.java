package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzsi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzsi> CREATOR = new zzsj();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9823g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9824h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9825i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final byte[] f9826j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final String[] f9827k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final String[] f9828l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9829m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final long f9830n;

    @SafeParcelable.Constructor
    zzsi(@SafeParcelable.Param boolean z8, @SafeParcelable.Param String str, @SafeParcelable.Param int i8, @SafeParcelable.Param byte[] bArr, @SafeParcelable.Param String[] strArr, @SafeParcelable.Param String[] strArr2, @SafeParcelable.Param boolean z9, @SafeParcelable.Param long j8) {
        this.f9823g = z8;
        this.f9824h = str;
        this.f9825i = i8;
        this.f9826j = bArr;
        this.f9827k = strArr;
        this.f9828l = strArr2;
        this.f9829m = z9;
        this.f9830n = j8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, this.f9823g);
        SafeParcelWriter.p(parcel, 2, this.f9824h, false);
        SafeParcelWriter.i(parcel, 3, this.f9825i);
        SafeParcelWriter.e(parcel, 4, this.f9826j, false);
        SafeParcelWriter.q(parcel, 5, this.f9827k, false);
        SafeParcelWriter.q(parcel, 6, this.f9828l, false);
        SafeParcelWriter.c(parcel, 7, this.f9829m);
        SafeParcelWriter.l(parcel, 8, this.f9830n);
        SafeParcelWriter.b(parcel, iA);
    }
}
