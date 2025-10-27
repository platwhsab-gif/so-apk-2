package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new zzd();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10196g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10197h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f10198i;

    @SafeParcelable.Constructor
    public ActivityTransitionEvent(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param long j8) {
        DetectedActivity.u(i8);
        ActivityTransition.u(i9);
        this.f10196g = i8;
        this.f10197h = i9;
        this.f10198i = j8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f10196g == activityTransitionEvent.f10196g && this.f10197h == activityTransitionEvent.f10197h && this.f10198i == activityTransitionEvent.f10198i;
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f10196g), Integer.valueOf(this.f10197h), Long.valueOf(this.f10198i));
    }

    public int r() {
        return this.f10196g;
    }

    public long t() {
        return this.f10198i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i8 = this.f10196g;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("ActivityType ");
        sb2.append(i8);
        sb.append(sb2.toString());
        sb.append(" ");
        int i9 = this.f10197h;
        StringBuilder sb3 = new StringBuilder(26);
        sb3.append("TransitionType ");
        sb3.append(i9);
        sb.append(sb3.toString());
        sb.append(" ");
        long j8 = this.f10198i;
        StringBuilder sb4 = new StringBuilder(41);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j8);
        sb.append(sb4.toString());
        return sb.toString();
    }

    public int u() {
        return this.f10197h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, r());
        SafeParcelWriter.i(parcel, 2, u());
        SafeParcelWriter.l(parcel, 3, t());
        SafeParcelWriter.b(parcel, iA);
    }
}
