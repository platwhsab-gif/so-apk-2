package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzbd extends AbstractSafeParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private LocationRequest f10150g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private List<ClientIdentity> f10151h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private String f10152i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f10153j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f10154k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private boolean f10155l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private String f10156m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10157n = true;

    /* renamed from: o, reason: collision with root package name */
    static final List<ClientIdentity> f10149o = Collections.emptyList();
    public static final Parcelable.Creator<zzbd> CREATOR = new zzbe();

    @SafeParcelable.Constructor
    zzbd(@SafeParcelable.Param LocationRequest locationRequest, @SafeParcelable.Param List<ClientIdentity> list, @SafeParcelable.Param String str, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param boolean z10, @SafeParcelable.Param String str2) {
        this.f10150g = locationRequest;
        this.f10151h = list;
        this.f10152i = str;
        this.f10153j = z8;
        this.f10154k = z9;
        this.f10155l = z10;
        this.f10156m = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        return Objects.a(this.f10150g, zzbdVar.f10150g) && Objects.a(this.f10151h, zzbdVar.f10151h) && Objects.a(this.f10152i, zzbdVar.f10152i) && this.f10153j == zzbdVar.f10153j && this.f10154k == zzbdVar.f10154k && this.f10155l == zzbdVar.f10155l && Objects.a(this.f10156m, zzbdVar.f10156m);
    }

    public final int hashCode() {
        return this.f10150g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10150g);
        if (this.f10152i != null) {
            sb.append(" tag=");
            sb.append(this.f10152i);
        }
        if (this.f10156m != null) {
            sb.append(" moduleId=");
            sb.append(this.f10156m);
        }
        sb.append(" hideAppOps=");
        sb.append(this.f10153j);
        sb.append(" clients=");
        sb.append(this.f10151h);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f10154k);
        if (this.f10155l) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 1, this.f10150g, i8, false);
        SafeParcelWriter.t(parcel, 5, this.f10151h, false);
        SafeParcelWriter.p(parcel, 6, this.f10152i, false);
        SafeParcelWriter.c(parcel, 7, this.f10153j);
        SafeParcelWriter.c(parcel, 8, this.f10154k);
        SafeParcelWriter.c(parcel, 9, this.f10155l);
        SafeParcelWriter.p(parcel, 10, this.f10156m, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
