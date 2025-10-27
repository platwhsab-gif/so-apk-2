package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new zaab();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6040g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private List<MethodInvocation> f6041h;

    @SafeParcelable.Constructor
    public TelemetryData(@SafeParcelable.Param int i8, @SafeParcelable.Param List<MethodInvocation> list) {
        this.f6040g = i8;
        this.f6041h = list;
    }

    public final int r() {
        return this.f6040g;
    }

    public final List<MethodInvocation> t() {
        return this.f6041h;
    }

    public final void u(MethodInvocation methodInvocation) {
        if (this.f6041h == null) {
            this.f6041h = new ArrayList();
        }
        this.f6041h.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6040g);
        SafeParcelWriter.t(parcel, 2, this.f6041h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
