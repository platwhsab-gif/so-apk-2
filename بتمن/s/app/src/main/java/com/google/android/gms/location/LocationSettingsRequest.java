package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new zzag();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<LocationRequest> f10243g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10244h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f10245i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private zzae f10246j;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayList<LocationRequest> f10247a = new ArrayList<>();

        /* renamed from: b, reason: collision with root package name */
        private boolean f10248b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f10249c = false;

        /* renamed from: d, reason: collision with root package name */
        private zzae f10250d = null;
    }

    @SafeParcelable.Constructor
    LocationSettingsRequest(@SafeParcelable.Param List<LocationRequest> list, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param zzae zzaeVar) {
        this.f10243g = list;
        this.f10244h = z8;
        this.f10245i = z9;
        this.f10246j = zzaeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.t(parcel, 1, Collections.unmodifiableList(this.f10243g), false);
        SafeParcelWriter.c(parcel, 2, this.f10244h);
        SafeParcelWriter.c(parcel, 3, this.f10245i);
        SafeParcelWriter.n(parcel, 5, this.f10246j, i8, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
