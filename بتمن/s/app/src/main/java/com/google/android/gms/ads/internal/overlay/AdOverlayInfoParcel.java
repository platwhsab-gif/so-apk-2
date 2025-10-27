package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzaq;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzjd;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzm();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzc f5079g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzjd f5080h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzn f5081i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzaqw f5082j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final com.google.android.gms.ads.internal.gmsg.zzd f5083k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5084l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f5085m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5086n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzt f5087o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f5088p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f5089q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5090r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzang f5091s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f5092t;

    /* renamed from: u, reason: collision with root package name */
    @SafeParcelable.Field
    public final zzaq f5093u;

    /* renamed from: v, reason: collision with root package name */
    @SafeParcelable.Field
    public final com.google.android.gms.ads.internal.gmsg.zzb f5094v;

    @SafeParcelable.Constructor
    AdOverlayInfoParcel(@SafeParcelable.Param zzc zzcVar, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param IBinder iBinder2, @SafeParcelable.Param IBinder iBinder3, @SafeParcelable.Param IBinder iBinder4, @SafeParcelable.Param String str, @SafeParcelable.Param boolean z8, @SafeParcelable.Param String str2, @SafeParcelable.Param IBinder iBinder5, @SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param String str3, @SafeParcelable.Param zzang zzangVar, @SafeParcelable.Param String str4, @SafeParcelable.Param zzaq zzaqVar, @SafeParcelable.Param IBinder iBinder6) {
        this.f5079g = zzcVar;
        this.f5080h = (zzjd) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder));
        this.f5081i = (zzn) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder2));
        this.f5082j = (zzaqw) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder3));
        this.f5094v = (com.google.android.gms.ads.internal.gmsg.zzb) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder6));
        this.f5083k = (com.google.android.gms.ads.internal.gmsg.zzd) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder4));
        this.f5084l = str;
        this.f5085m = z8;
        this.f5086n = str2;
        this.f5087o = (zzt) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder5));
        this.f5088p = i8;
        this.f5089q = i9;
        this.f5090r = str3;
        this.f5091s = zzangVar;
        this.f5092t = str4;
        this.f5093u = zzaqVar;
    }

    public AdOverlayInfoParcel(zzc zzcVar, zzjd zzjdVar, zzn zznVar, zzt zztVar, zzang zzangVar) {
        this.f5079g = zzcVar;
        this.f5080h = zzjdVar;
        this.f5081i = zznVar;
        this.f5082j = null;
        this.f5094v = null;
        this.f5083k = null;
        this.f5084l = null;
        this.f5085m = false;
        this.f5086n = null;
        this.f5087o = zztVar;
        this.f5088p = -1;
        this.f5089q = 4;
        this.f5090r = null;
        this.f5091s = zzangVar;
        this.f5092t = null;
        this.f5093u = null;
    }

    public AdOverlayInfoParcel(zzjd zzjdVar, zzn zznVar, com.google.android.gms.ads.internal.gmsg.zzb zzbVar, com.google.android.gms.ads.internal.gmsg.zzd zzdVar, zzt zztVar, zzaqw zzaqwVar, boolean z8, int i8, String str, zzang zzangVar) {
        this.f5079g = null;
        this.f5080h = zzjdVar;
        this.f5081i = zznVar;
        this.f5082j = zzaqwVar;
        this.f5094v = zzbVar;
        this.f5083k = zzdVar;
        this.f5084l = null;
        this.f5085m = z8;
        this.f5086n = null;
        this.f5087o = zztVar;
        this.f5088p = i8;
        this.f5089q = 3;
        this.f5090r = str;
        this.f5091s = zzangVar;
        this.f5092t = null;
        this.f5093u = null;
    }

    public AdOverlayInfoParcel(zzjd zzjdVar, zzn zznVar, com.google.android.gms.ads.internal.gmsg.zzb zzbVar, com.google.android.gms.ads.internal.gmsg.zzd zzdVar, zzt zztVar, zzaqw zzaqwVar, boolean z8, int i8, String str, String str2, zzang zzangVar) {
        this.f5079g = null;
        this.f5080h = zzjdVar;
        this.f5081i = zznVar;
        this.f5082j = zzaqwVar;
        this.f5094v = zzbVar;
        this.f5083k = zzdVar;
        this.f5084l = str2;
        this.f5085m = z8;
        this.f5086n = str;
        this.f5087o = zztVar;
        this.f5088p = i8;
        this.f5089q = 3;
        this.f5090r = null;
        this.f5091s = zzangVar;
        this.f5092t = null;
        this.f5093u = null;
    }

    public AdOverlayInfoParcel(zzjd zzjdVar, zzn zznVar, zzt zztVar, zzaqw zzaqwVar, int i8, zzang zzangVar, String str, zzaq zzaqVar) {
        this.f5079g = null;
        this.f5080h = zzjdVar;
        this.f5081i = zznVar;
        this.f5082j = zzaqwVar;
        this.f5094v = null;
        this.f5083k = null;
        this.f5084l = null;
        this.f5085m = false;
        this.f5086n = null;
        this.f5087o = zztVar;
        this.f5088p = i8;
        this.f5089q = 1;
        this.f5090r = null;
        this.f5091s = zzangVar;
        this.f5092t = str;
        this.f5093u = zzaqVar;
    }

    public AdOverlayInfoParcel(zzjd zzjdVar, zzn zznVar, zzt zztVar, zzaqw zzaqwVar, boolean z8, int i8, zzang zzangVar) {
        this.f5079g = null;
        this.f5080h = zzjdVar;
        this.f5081i = zznVar;
        this.f5082j = zzaqwVar;
        this.f5094v = null;
        this.f5083k = null;
        this.f5084l = null;
        this.f5085m = z8;
        this.f5086n = null;
        this.f5087o = zztVar;
        this.f5088p = i8;
        this.f5089q = 2;
        this.f5090r = null;
        this.f5091s = zzangVar;
        this.f5092t = null;
        this.f5093u = null;
    }

    public static void r(Intent intent, AdOverlayInfoParcel adOverlayInfoParcel) {
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
    }

    public static AdOverlayInfoParcel t(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 2, this.f5079g, i8, false);
        SafeParcelWriter.h(parcel, 3, ObjectWrapper.Z(this.f5080h).asBinder(), false);
        SafeParcelWriter.h(parcel, 4, ObjectWrapper.Z(this.f5081i).asBinder(), false);
        SafeParcelWriter.h(parcel, 5, ObjectWrapper.Z(this.f5082j).asBinder(), false);
        SafeParcelWriter.h(parcel, 6, ObjectWrapper.Z(this.f5083k).asBinder(), false);
        SafeParcelWriter.p(parcel, 7, this.f5084l, false);
        SafeParcelWriter.c(parcel, 8, this.f5085m);
        SafeParcelWriter.p(parcel, 9, this.f5086n, false);
        SafeParcelWriter.h(parcel, 10, ObjectWrapper.Z(this.f5087o).asBinder(), false);
        SafeParcelWriter.i(parcel, 11, this.f5088p);
        SafeParcelWriter.i(parcel, 12, this.f5089q);
        SafeParcelWriter.p(parcel, 13, this.f5090r, false);
        SafeParcelWriter.n(parcel, 14, this.f5091s, i8, false);
        SafeParcelWriter.p(parcel, 16, this.f5092t, false);
        SafeParcelWriter.n(parcel, 17, this.f5093u, i8, false);
        SafeParcelWriter.h(parcel, 18, ObjectWrapper.Z(this.f5094v).asBinder(), false);
        SafeParcelWriter.b(parcel, iA);
    }
}
