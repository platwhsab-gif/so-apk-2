package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzaey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaey> CREATOR = new zzaez();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final Bundle f7662g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final zzang f7663h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final ApplicationInfo f7664i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f7665j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<String> f7666k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final PackageInfo f7667l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f7668m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f7669n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f7670o;

    @SafeParcelable.Constructor
    public zzaey(@SafeParcelable.Param Bundle bundle, @SafeParcelable.Param zzang zzangVar, @SafeParcelable.Param ApplicationInfo applicationInfo, @SafeParcelable.Param String str, @SafeParcelable.Param List<String> list, @SafeParcelable.Param PackageInfo packageInfo, @SafeParcelable.Param String str2, @SafeParcelable.Param boolean z8, @SafeParcelable.Param String str3) {
        this.f7662g = bundle;
        this.f7663h = zzangVar;
        this.f7665j = str;
        this.f7664i = applicationInfo;
        this.f7666k = list;
        this.f7667l = packageInfo;
        this.f7668m = str2;
        this.f7669n = z8;
        this.f7670o = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.d(parcel, 1, this.f7662g, false);
        SafeParcelWriter.n(parcel, 2, this.f7663h, i8, false);
        SafeParcelWriter.n(parcel, 3, this.f7664i, i8, false);
        SafeParcelWriter.p(parcel, 4, this.f7665j, false);
        SafeParcelWriter.r(parcel, 5, this.f7666k, false);
        SafeParcelWriter.n(parcel, 6, this.f7667l, i8, false);
        SafeParcelWriter.p(parcel, 7, this.f7668m, false);
        SafeParcelWriter.c(parcel, 8, this.f7669n);
        SafeParcelWriter.p(parcel, 9, this.f7670o, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
