package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new zzaa();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    @Deprecated
    private int f10222g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    @Deprecated
    private int f10223h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10224i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10225j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private zzaj[] f10226k;

    @SafeParcelable.Constructor
    LocationAvailability(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10, @SafeParcelable.Param long j8, @SafeParcelable.Param zzaj[] zzajVarArr) {
        this.f10225j = i8;
        this.f10222g = i9;
        this.f10223h = i10;
        this.f10224i = j8;
        this.f10226k = zzajVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LocationAvailability.class == obj.getClass()) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f10222g == locationAvailability.f10222g && this.f10223h == locationAvailability.f10223h && this.f10224i == locationAvailability.f10224i && this.f10225j == locationAvailability.f10225j && Arrays.equals(this.f10226k, locationAvailability.f10226k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(Integer.valueOf(this.f10225j), Integer.valueOf(this.f10222g), Integer.valueOf(this.f10223h), Long.valueOf(this.f10224i), this.f10226k);
    }

    public final boolean r() {
        return this.f10225j < 1000;
    }

    public final String toString() {
        boolean zR = r();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zR);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10222g);
        SafeParcelWriter.i(parcel, 2, this.f10223h);
        SafeParcelWriter.l(parcel, 3, this.f10224i);
        SafeParcelWriter.i(parcel, 4, this.f10225j);
        SafeParcelWriter.s(parcel, 5, this.f10226k, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
