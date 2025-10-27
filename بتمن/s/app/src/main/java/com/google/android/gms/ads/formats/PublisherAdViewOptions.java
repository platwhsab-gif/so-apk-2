package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzla;
import com.google.android.gms.internal.ads.zzlb;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class PublisherAdViewOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublisherAdViewOptions> CREATOR = new zzc();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f4931g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final zzla f4932h;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4933a = false;
    }

    @SafeParcelable.Constructor
    PublisherAdViewOptions(@SafeParcelable.Param boolean z8, @SafeParcelable.Param IBinder iBinder) {
        this.f4931g = z8;
        this.f4932h = iBinder != null ? zzlb.m7(iBinder) : null;
    }

    public final boolean r() {
        return this.f4931g;
    }

    public final zzla t() {
        return this.f4932h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, r());
        zzla zzlaVar = this.f4932h;
        SafeParcelWriter.h(parcel, 2, zzlaVar == null ? null : zzlaVar.asBinder(), false);
        SafeParcelWriter.b(parcel, iA);
    }
}
