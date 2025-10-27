package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public class zzjn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjn> CREATOR = new zzjo();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9315g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9316h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9317i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9318j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9319k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f9320l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzjn[] f9321m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9322n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f9323o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    public boolean f9324p;

    public zzjn() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public zzjn(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzjn(android.content.Context r14, com.google.android.gms.ads.AdSize[] r15) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzjn.<init>(android.content.Context, com.google.android.gms.ads.AdSize[]):void");
    }

    public zzjn(zzjn zzjnVar, zzjn[] zzjnVarArr) {
        this(zzjnVar.f9315g, zzjnVar.f9316h, zzjnVar.f9317i, zzjnVar.f9318j, zzjnVar.f9319k, zzjnVar.f9320l, zzjnVarArr, zzjnVar.f9322n, zzjnVar.f9323o, zzjnVar.f9324p);
    }

    @SafeParcelable.Constructor
    zzjn(@SafeParcelable.Param String str, @SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param boolean z8, @SafeParcelable.Param int i10, @SafeParcelable.Param int i11, @SafeParcelable.Param zzjn[] zzjnVarArr, @SafeParcelable.Param boolean z9, @SafeParcelable.Param boolean z10, @SafeParcelable.Param boolean z11) {
        this.f9315g = str;
        this.f9316h = i8;
        this.f9317i = i9;
        this.f9318j = z8;
        this.f9319k = i10;
        this.f9320l = i11;
        this.f9321m = zzjnVarArr;
        this.f9322n = z9;
        this.f9323o = z10;
        this.f9324p = z11;
    }

    public static zzjn C() {
        return new zzjn("reward_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public static int r(DisplayMetrics displayMetrics) {
        return displayMetrics.widthPixels;
    }

    public static int t(DisplayMetrics displayMetrics) {
        return (int) (u(displayMetrics) * displayMetrics.density);
    }

    private static int u(DisplayMetrics displayMetrics) {
        int i8 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i8 <= 400) {
            return 32;
        }
        return i8 <= 720 ? 50 : 90;
    }

    public static zzjn y(Context context) {
        return new zzjn("320x50_mb", 0, 0, false, 0, 0, null, true, false, false);
    }

    public final AdSize F() {
        return com.google.android.gms.ads.zzb.a(this.f9319k, this.f9316h, this.f9315g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f9315g, false);
        SafeParcelWriter.i(parcel, 3, this.f9316h);
        SafeParcelWriter.i(parcel, 4, this.f9317i);
        SafeParcelWriter.c(parcel, 5, this.f9318j);
        SafeParcelWriter.i(parcel, 6, this.f9319k);
        SafeParcelWriter.i(parcel, 7, this.f9320l);
        SafeParcelWriter.s(parcel, 8, this.f9321m, i8, false);
        SafeParcelWriter.c(parcel, 9, this.f9322n);
        SafeParcelWriter.c(parcel, 10, this.f9323o);
        SafeParcelWriter.c(parcel, 11, this.f9324p);
        SafeParcelWriter.b(parcel, iA);
    }
}
