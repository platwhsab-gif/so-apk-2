package com.google.android.gms.internal.ads;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

@zzadh
/* loaded from: classes.dex */
public final class zzms extends zzjn {
    public zzms(zzjn zzjnVar) {
        super(zzjnVar.f9315g, zzjnVar.f9316h, zzjnVar.f9317i, zzjnVar.f9318j, zzjnVar.f9319k, zzjnVar.f9320l, zzjnVar.f9321m, zzjnVar.f9322n, zzjnVar.f9323o, zzjnVar.f9324p);
    }

    @Override // com.google.android.gms.internal.ads.zzjn, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f9315g, false);
        SafeParcelWriter.i(parcel, 3, this.f9316h);
        SafeParcelWriter.i(parcel, 6, this.f9319k);
        SafeParcelWriter.b(parcel, iA);
    }
}
