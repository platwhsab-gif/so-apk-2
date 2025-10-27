package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<Location> f10236g;

    /* renamed from: h, reason: collision with root package name */
    static final List<Location> f10235h = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new zzac();

    @SafeParcelable.Constructor
    LocationResult(@SafeParcelable.Param List<Location> list) {
        this.f10236g = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.f10236g.size() != this.f10236g.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f10236g.iterator();
        Iterator<Location> it2 = this.f10236g.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<Location> it = this.f10236g.iterator();
        int i8 = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i8 = (i8 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i8;
    }

    public final List<Location> r() {
        return this.f10236g;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10236g);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.t(parcel, 1, r(), false);
        SafeParcelWriter.b(parcel, iA);
    }
}
