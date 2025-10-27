package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.zzu;
import com.google.android.gms.location.zzv;
import com.google.android.gms.location.zzx;
import com.google.android.gms.location.zzy;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzbf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbf> CREATOR = new zzbg();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10158g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private zzbd f10159h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private zzx f10160i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private PendingIntent f10161j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private zzu f10162k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private zzaj f10163l;

    @SafeParcelable.Constructor
    zzbf(@SafeParcelable.Param int i8, @SafeParcelable.Param zzbd zzbdVar, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param PendingIntent pendingIntent, @SafeParcelable.Param IBinder iBinder2, @SafeParcelable.Param IBinder iBinder3) {
        this.f10158g = i8;
        this.f10159h = zzbdVar;
        zzaj zzalVar = null;
        this.f10160i = iBinder == null ? null : zzy.O(iBinder);
        this.f10161j = pendingIntent;
        this.f10162k = iBinder2 == null ? null : zzv.O(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zzalVar = iInterfaceQueryLocalInterface instanceof zzaj ? (zzaj) iInterfaceQueryLocalInterface : new zzal(iBinder3);
        }
        this.f10163l = zzalVar;
    }

    public static zzbf r(zzu zzuVar, zzaj zzajVar) {
        return new zzbf(2, null, null, null, zzuVar.asBinder(), zzajVar != null ? zzajVar.asBinder() : null);
    }

    public static zzbf t(zzx zzxVar, zzaj zzajVar) {
        return new zzbf(2, null, zzxVar.asBinder(), null, null, zzajVar != null ? zzajVar.asBinder() : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10158g);
        SafeParcelWriter.n(parcel, 2, this.f10159h, i8, false);
        zzx zzxVar = this.f10160i;
        SafeParcelWriter.h(parcel, 3, zzxVar == null ? null : zzxVar.asBinder(), false);
        SafeParcelWriter.n(parcel, 4, this.f10161j, i8, false);
        zzu zzuVar = this.f10162k;
        SafeParcelWriter.h(parcel, 5, zzuVar == null ? null : zzuVar.asBinder(), false);
        zzaj zzajVar = this.f10163l;
        SafeParcelWriter.h(parcel, 6, zzajVar != null ? zzajVar.asBinder() : null, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
