package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.zzbh;
import java.util.ArrayList;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class GeofencingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new zzq();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<zzbh> f10216g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f10217h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10218i;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final List<zzbh> f10219a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private int f10220b = 5;

        /* renamed from: c, reason: collision with root package name */
        private String f10221c = "";
    }

    @SafeParcelable.Constructor
    GeofencingRequest(@SafeParcelable.Param List<zzbh> list, @SafeParcelable.Param int i8, @SafeParcelable.Param String str) {
        this.f10216g = list;
        this.f10217h = i8;
        this.f10218i = str;
    }

    public int r() {
        return this.f10217h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GeofencingRequest[");
        sb.append("geofences=");
        sb.append(this.f10216g);
        int i8 = this.f10217h;
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(", initialTrigger=");
        sb2.append(i8);
        sb2.append(", ");
        sb.append(sb2.toString());
        String strValueOf = String.valueOf(this.f10218i);
        sb.append(strValueOf.length() != 0 ? "tag=".concat(strValueOf) : new String("tag="));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.t(parcel, 1, this.f10216g, false);
        SafeParcelWriter.i(parcel, 2, r());
        SafeParcelWriter.p(parcel, 3, this.f10218i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
