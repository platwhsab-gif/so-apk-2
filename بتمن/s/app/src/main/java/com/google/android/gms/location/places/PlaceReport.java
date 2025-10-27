package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new zza();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    private final int f10259g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10260h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10261i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10262j;

    @SafeParcelable.Constructor
    PlaceReport(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3) {
        this.f10259g = i8;
        this.f10260h = str;
        this.f10261i = str2;
        this.f10262j = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return Objects.a(this.f10260h, placeReport.f10260h) && Objects.a(this.f10261i, placeReport.f10261i) && Objects.a(this.f10262j, placeReport.f10262j);
    }

    public int hashCode() {
        return Objects.b(this.f10260h, this.f10261i, this.f10262j);
    }

    public String r() {
        return this.f10260h;
    }

    public String t() {
        return this.f10261i;
    }

    public String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("placeId", this.f10260h);
        toStringHelperC.a("tag", this.f10261i);
        if (!"unknown".equals(this.f10262j)) {
            toStringHelperC.a("source", this.f10262j);
        }
        return toStringHelperC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10259g);
        SafeParcelWriter.p(parcel, 2, r(), false);
        SafeParcelWriter.p(parcel, 3, t(), false);
        SafeParcelWriter.p(parcel, 4, this.f10262j, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
