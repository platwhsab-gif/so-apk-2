package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzatv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzatv> CREATOR = new zzatw();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    private final int f8379g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private zzba f8380h = null;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f8381i;

    @SafeParcelable.Constructor
    zzatv(@SafeParcelable.Param int i8, @SafeParcelable.Param byte[] bArr) {
        this.f8379g = i8;
        this.f8381i = bArr;
        t();
    }

    private final void t() {
        zzba zzbaVar = this.f8380h;
        if (zzbaVar != null || this.f8381i == null) {
            if (zzbaVar == null || this.f8381i != null) {
                if (zzbaVar != null && this.f8381i != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (zzbaVar != null || this.f8381i != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }

    public final zzba r() {
        if (!(this.f8380h != null)) {
            try {
                this.f8380h = (zzba) zzbfi.b(new zzba(), this.f8381i);
                this.f8381i = null;
            } catch (zzbfh e8) {
                throw new IllegalStateException(e8);
            }
        }
        t();
        return this.f8380h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f8379g);
        byte[] bArrG = this.f8381i;
        if (bArrG == null) {
            bArrG = zzbfi.g(this.f8380h);
        }
        SafeParcelWriter.e(parcel, 2, bArrG, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
