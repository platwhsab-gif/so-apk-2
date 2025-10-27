package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzab();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10227g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10228h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10229i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f10230j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10231k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10232l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private float f10233m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10234n;

    public LocationRequest() {
        this.f10227g = 102;
        this.f10228h = 3600000L;
        this.f10229i = 600000L;
        this.f10230j = false;
        this.f10231k = Long.MAX_VALUE;
        this.f10232l = Integer.MAX_VALUE;
        this.f10233m = 0.0f;
        this.f10234n = 0L;
    }

    @SafeParcelable.Constructor
    LocationRequest(@SafeParcelable.Param int i8, @SafeParcelable.Param long j8, @SafeParcelable.Param long j9, @SafeParcelable.Param boolean z8, @SafeParcelable.Param long j10, @SafeParcelable.Param int i9, @SafeParcelable.Param float f8, @SafeParcelable.Param long j11) {
        this.f10227g = i8;
        this.f10228h = j8;
        this.f10229i = j9;
        this.f10230j = z8;
        this.f10231k = j10;
        this.f10232l = i9;
        this.f10233m = f8;
        this.f10234n = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        return this.f10227g == locationRequest.f10227g && this.f10228h == locationRequest.f10228h && this.f10229i == locationRequest.f10229i && this.f10230j == locationRequest.f10230j && this.f10231k == locationRequest.f10231k && this.f10232l == locationRequest.f10232l && this.f10233m == locationRequest.f10233m && r() == locationRequest.r();
    }

    public final int hashCode() {
        return Objects.b(Integer.valueOf(this.f10227g), Long.valueOf(this.f10228h), Float.valueOf(this.f10233m), Long.valueOf(this.f10234n));
    }

    public final long r() {
        long j8 = this.f10234n;
        long j9 = this.f10228h;
        return j8 < j9 ? j9 : j8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i8 = this.f10227g;
        sb.append(i8 != 100 ? i8 != 102 ? i8 != 104 ? i8 != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f10227g != 105) {
            sb.append(" requested=");
            sb.append(this.f10228h);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f10229i);
        sb.append("ms");
        if (this.f10234n > this.f10228h) {
            sb.append(" maxWait=");
            sb.append(this.f10234n);
            sb.append("ms");
        }
        if (this.f10233m > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.f10233m);
            sb.append("m");
        }
        long j8 = this.f10231k;
        if (j8 != Long.MAX_VALUE) {
            long jElapsedRealtime = j8 - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f10232l != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f10232l);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10227g);
        SafeParcelWriter.l(parcel, 2, this.f10228h);
        SafeParcelWriter.l(parcel, 3, this.f10229i);
        SafeParcelWriter.c(parcel, 4, this.f10230j);
        SafeParcelWriter.l(parcel, 5, this.f10231k);
        SafeParcelWriter.i(parcel, 6, this.f10232l);
        SafeParcelWriter.g(parcel, 7, this.f10233m);
        SafeParcelWriter.l(parcel, 8, this.f10234n);
        SafeParcelWriter.b(parcel, iA);
    }
}
