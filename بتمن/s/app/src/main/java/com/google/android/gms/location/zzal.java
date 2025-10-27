package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new zzam();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<String> f10270g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final PendingIntent f10271h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10272i;

    @SafeParcelable.Constructor
    zzal(@SafeParcelable.Param List<String> list, @SafeParcelable.Param PendingIntent pendingIntent, @SafeParcelable.Param String str) {
        this.f10270g = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f10271h = pendingIntent;
        this.f10272i = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.r(parcel, 1, this.f10270g, false);
        SafeParcelWriter.n(parcel, 2, this.f10271h, i8, false);
        SafeParcelWriter.p(parcel, 3, this.f10272i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
