package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new zzak();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10266g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10267h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f10268i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f10269j;

    @SafeParcelable.Constructor
    zzaj(@SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param long j8, @SafeParcelable.Param long j9) {
        this.f10266g = i8;
        this.f10267h = i9;
        this.f10268i = j8;
        this.f10269j = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaj.class == obj.getClass()) {
            zzaj zzajVar = (zzaj) obj;
            if (this.f10266g == zzajVar.f10266g && this.f10267h == zzajVar.f10267h && this.f10268i == zzajVar.f10268i && this.f10269j == zzajVar.f10269j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(Integer.valueOf(this.f10267h), Integer.valueOf(this.f10266g), Long.valueOf(this.f10269j), Long.valueOf(this.f10268i));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f10266g + " Cell status: " + this.f10267h + " elapsed time NS: " + this.f10269j + " system time ms: " + this.f10268i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f10266g);
        SafeParcelWriter.i(parcel, 2, this.f10267h);
        SafeParcelWriter.l(parcel, 3, this.f10268i);
        SafeParcelWriter.l(parcel, 4, this.f10269j);
        SafeParcelWriter.b(parcel, iA);
    }
}
