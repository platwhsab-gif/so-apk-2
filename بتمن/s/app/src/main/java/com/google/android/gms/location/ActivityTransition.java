package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransition extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new zzc();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10192g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10193h;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private int f10194a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f10195b = -1;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SupportedActivityTransition {
    }

    @SafeParcelable.Constructor
    ActivityTransition(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9) {
        this.f10192g = i8;
        this.f10193h = i9;
    }

    public static void u(int i8) {
        boolean z8 = i8 >= 0 && i8 <= 1;
        StringBuilder sb = new StringBuilder(41);
        sb.append("Transition type ");
        sb.append(i8);
        sb.append(" is not valid.");
        Preconditions.b(z8, sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f10192g == activityTransition.f10192g && this.f10193h == activityTransition.f10193h;
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f10192g), Integer.valueOf(this.f10193h));
    }

    public int r() {
        return this.f10192g;
    }

    public int t() {
        return this.f10193h;
    }

    public String toString() {
        int i8 = this.f10192g;
        int i9 = this.f10193h;
        StringBuilder sb = new StringBuilder(75);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i8);
        sb.append(", mTransitionType=");
        sb.append(i9);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, r());
        SafeParcelWriter.i(parcel, 2, t());
        SafeParcelWriter.b(parcel, iA);
    }
}
