package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new zzl();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final RootTelemetryConfiguration f5985g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f5986h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f5987i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final int[] f5988j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f5989k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final int[] f5990l;

    @SafeParcelable.Constructor
    public ConnectionTelemetryConfiguration(@SafeParcelable.Param RootTelemetryConfiguration rootTelemetryConfiguration, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param int[] iArr, @SafeParcelable.Param int i8, @SafeParcelable.Param int[] iArr2) {
        this.f5985g = rootTelemetryConfiguration;
        this.f5986h = z8;
        this.f5987i = z9;
        this.f5988j = iArr;
        this.f5989k = i8;
        this.f5990l = iArr2;
    }

    @KeepForSdk
    public boolean C() {
        return this.f5987i;
    }

    public final RootTelemetryConfiguration F() {
        return this.f5985g;
    }

    @KeepForSdk
    public int r() {
        return this.f5989k;
    }

    @KeepForSdk
    public int[] t() {
        return this.f5988j;
    }

    @KeepForSdk
    public int[] u() {
        return this.f5990l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.n(parcel, 1, this.f5985g, i8, false);
        SafeParcelWriter.c(parcel, 2, y());
        SafeParcelWriter.c(parcel, 3, C());
        SafeParcelWriter.j(parcel, 4, t(), false);
        SafeParcelWriter.i(parcel, 5, r());
        SafeParcelWriter.j(parcel, 6, u(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    @KeepForSdk
    public boolean y() {
        return this.f5986h;
    }
}
