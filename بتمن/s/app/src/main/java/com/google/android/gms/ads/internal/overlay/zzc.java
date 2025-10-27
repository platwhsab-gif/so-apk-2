package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzadh;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new zzb();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5107g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5108h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5109i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5110j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5111k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5112l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5113m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final Intent f5114n;

    public zzc(Intent intent) {
        this(null, null, null, null, null, null, null, intent);
    }

    public zzc(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, null);
    }

    @SafeParcelable.Constructor
    public zzc(@SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param String str5, @SafeParcelable.Param String str6, @SafeParcelable.Param String str7, @SafeParcelable.Param Intent intent) {
        this.f5107g = str;
        this.f5108h = str2;
        this.f5109i = str3;
        this.f5110j = str4;
        this.f5111k = str5;
        this.f5112l = str6;
        this.f5113m = str7;
        this.f5114n = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f5107g, false);
        SafeParcelWriter.p(parcel, 3, this.f5108h, false);
        SafeParcelWriter.p(parcel, 4, this.f5109i, false);
        SafeParcelWriter.p(parcel, 5, this.f5110j, false);
        SafeParcelWriter.p(parcel, 6, this.f5111k, false);
        SafeParcelWriter.p(parcel, 7, this.f5112l, false);
        SafeParcelWriter.p(parcel, 8, this.f5113m, false);
        SafeParcelWriter.n(parcel, 9, this.f5114n, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
