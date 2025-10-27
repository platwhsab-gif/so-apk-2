package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new zzc();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f5478g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    @Deprecated
    private final int f5479h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f5480i;

    @SafeParcelable.Constructor
    public Feature(@SafeParcelable.Param String str, @SafeParcelable.Param int i8, @SafeParcelable.Param long j8) {
        this.f5478g = str;
        this.f5479h = i8;
        this.f5480i = j8;
    }

    @KeepForSdk
    public Feature(String str, long j8) {
        this.f5478g = str;
        this.f5480i = j8;
        this.f5479h = -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((r() != null && r().equals(feature.r())) || (r() == null && feature.r() == null)) && t() == feature.t()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(r(), Long.valueOf(t()));
    }

    @KeepForSdk
    public String r() {
        return this.f5478g;
    }

    @KeepForSdk
    public long t() {
        long j8 = this.f5480i;
        return j8 == -1 ? this.f5479h : j8;
    }

    public final String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("name", r());
        toStringHelperC.a("version", Long.valueOf(t()));
        return toStringHelperC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, r(), false);
        SafeParcelWriter.i(parcel, 2, this.f5479h);
        SafeParcelWriter.l(parcel, 3, t());
        SafeParcelWriter.b(parcel, iA);
    }
}
