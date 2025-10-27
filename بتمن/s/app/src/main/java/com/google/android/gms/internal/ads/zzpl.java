package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzpl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpl> CREATOR = new zzpm();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9742g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9743h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9744i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9745j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9746k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzmu f9747l;

    @SafeParcelable.Constructor
    public zzpl(@SafeParcelable.Param int i8, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i9, @SafeParcelable.Param boolean z9, @SafeParcelable.Param int i10, @SafeParcelable.Param zzmu zzmuVar) {
        this.f9742g = i8;
        this.f9743h = z8;
        this.f9744i = i9;
        this.f9745j = z9;
        this.f9746k = i10;
        this.f9747l = zzmuVar;
    }

    public zzpl(NativeAdOptions nativeAdOptions) {
        this(3, nativeAdOptions.e(), nativeAdOptions.b(), nativeAdOptions.d(), nativeAdOptions.a(), nativeAdOptions.c() != null ? new zzmu(nativeAdOptions.c()) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f9742g);
        SafeParcelWriter.c(parcel, 2, this.f9743h);
        SafeParcelWriter.i(parcel, 3, this.f9744i);
        SafeParcelWriter.c(parcel, 4, this.f9745j);
        SafeParcelWriter.i(parcel, 5, this.f9746k);
        SafeParcelWriter.n(parcel, 6, this.f9747l, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
