package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.zzj;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private zzj f10176g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private List<ClientIdentity> f10177h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private String f10178i;

    /* renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    static final List<ClientIdentity> f10174j = Collections.emptyList();

    /* renamed from: k, reason: collision with root package name */
    static final zzj f10175k = new zzj();
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();

    @SafeParcelable.Constructor
    zzm(@SafeParcelable.Param zzj zzjVar, @SafeParcelable.Param List<ClientIdentity> list, @SafeParcelable.Param String str) {
        this.f10176g = zzjVar;
        this.f10177h = list;
        this.f10178i = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return Objects.a(this.f10176g, zzmVar.f10176g) && Objects.a(this.f10177h, zzmVar.f10177h) && Objects.a(this.f10178i, zzmVar.f10178i);
    }

    public final int hashCode() {
        return this.f10176g.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 1, this.f10176g, i8, false);
        SafeParcelWriter.t(parcel, 2, this.f10177h, false);
        SafeParcelWriter.p(parcel, 3, this.f10178i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
