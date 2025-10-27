package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

@VisibleForTesting
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzbh extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzbh> CREATOR = new zzbi();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10164g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f10165h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final short f10166i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final double f10167j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final double f10168k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final float f10169l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10170m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10171n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10172o;

    @SafeParcelable.Constructor
    public zzbh(@SafeParcelable.Param String str, @SafeParcelable.Param int i8, @SafeParcelable.Param short s8, @SafeParcelable.Param double d8, @SafeParcelable.Param double d9, @SafeParcelable.Param float f8, @SafeParcelable.Param long j8, @SafeParcelable.Param int i9, @SafeParcelable.Param int i10) {
        if (str == null || str.length() > 100) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "requestId is null or too long: ".concat(strValueOf) : new String("requestId is null or too long: "));
        }
        if (f8 <= 0.0f) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("invalid radius: ");
            sb.append(f8);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d8 > 90.0d || d8 < -90.0d) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("invalid latitude: ");
            sb2.append(d8);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d9 > 180.0d || d9 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(43);
            sb3.append("invalid longitude: ");
            sb3.append(d9);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i11 = i8 & 7;
        if (i11 == 0) {
            StringBuilder sb4 = new StringBuilder(46);
            sb4.append("No supported transition specified: ");
            sb4.append(i8);
            throw new IllegalArgumentException(sb4.toString());
        }
        this.f10166i = s8;
        this.f10164g = str;
        this.f10167j = d8;
        this.f10168k = d9;
        this.f10169l = f8;
        this.f10165h = j8;
        this.f10170m = i11;
        this.f10171n = i9;
        this.f10172o = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzbh)) {
            return false;
        }
        zzbh zzbhVar = (zzbh) obj;
        return this.f10169l == zzbhVar.f10169l && this.f10167j == zzbhVar.f10167j && this.f10168k == zzbhVar.f10168k && this.f10166i == zzbhVar.f10166i;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f10167j);
        int i8 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f10168k);
        return (((((((i8 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.f10169l)) * 31) + this.f10166i) * 31) + this.f10170m;
    }

    public final String r() {
        return this.f10164g;
    }

    public final String toString() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[9];
        objArr[0] = this.f10166i != 1 ? null : "CIRCLE";
        objArr[1] = this.f10164g.replaceAll("\\p{C}", "?");
        objArr[2] = Integer.valueOf(this.f10170m);
        objArr[3] = Double.valueOf(this.f10167j);
        objArr[4] = Double.valueOf(this.f10168k);
        objArr[5] = Float.valueOf(this.f10169l);
        objArr[6] = Integer.valueOf(this.f10171n / 1000);
        objArr[7] = Integer.valueOf(this.f10172o);
        objArr[8] = Long.valueOf(this.f10165h);
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", objArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, r(), false);
        SafeParcelWriter.l(parcel, 2, this.f10165h);
        SafeParcelWriter.o(parcel, 3, this.f10166i);
        SafeParcelWriter.f(parcel, 4, this.f10167j);
        SafeParcelWriter.f(parcel, 5, this.f10168k);
        SafeParcelWriter.g(parcel, 6, this.f10169l);
        SafeParcelWriter.i(parcel, 7, this.f10170m);
        SafeParcelWriter.i(parcel, 8, this.f10171n);
        SafeParcelWriter.i(parcel, 9, this.f10172o);
        SafeParcelWriter.b(parcel, iA);
    }
}
