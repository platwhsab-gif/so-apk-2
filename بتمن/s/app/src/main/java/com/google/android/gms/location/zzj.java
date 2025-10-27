package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f10273g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10274h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private float f10275i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private long f10276j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private int f10277k;

    public zzj() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    @SafeParcelable.Constructor
    zzj(@SafeParcelable.Param boolean z8, @SafeParcelable.Param long j8, @SafeParcelable.Param float f8, @SafeParcelable.Param long j9, @SafeParcelable.Param int i8) {
        this.f10273g = z8;
        this.f10274h = j8;
        this.f10275i = f8;
        this.f10276j = j9;
        this.f10277k = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        return this.f10273g == zzjVar.f10273g && this.f10274h == zzjVar.f10274h && Float.compare(this.f10275i, zzjVar.f10275i) == 0 && this.f10276j == zzjVar.f10276j && this.f10277k == zzjVar.f10277k;
    }

    public final int hashCode() {
        return Objects.b(Boolean.valueOf(this.f10273g), Long.valueOf(this.f10274h), Float.valueOf(this.f10275i), Long.valueOf(this.f10276j), Integer.valueOf(this.f10277k));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f10273g);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f10274h);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f10275i);
        long j8 = this.f10276j;
        if (j8 != Long.MAX_VALUE) {
            long jElapsedRealtime = j8 - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f10277k != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f10277k);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, this.f10273g);
        SafeParcelWriter.l(parcel, 2, this.f10274h);
        SafeParcelWriter.g(parcel, 3, this.f10275i);
        SafeParcelWriter.l(parcel, 4, this.f10276j);
        SafeParcelWriter.i(parcel, 5, this.f10277k);
        SafeParcelWriter.b(parcel, iA);
    }
}
