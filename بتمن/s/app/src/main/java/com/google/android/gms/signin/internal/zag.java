package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zag> CREATOR = new zah();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<String> f10295g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f10296h;

    @SafeParcelable.Constructor
    public zag(@SafeParcelable.Param List<String> list, @SafeParcelable.Param String str) {
        this.f10295g = list;
        this.f10296h = str;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status l() {
        return this.f10296h != null ? Status.f5555l : Status.f5559p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.r(parcel, 1, this.f10295g, false);
        SafeParcelWriter.p(parcel, 2, this.f10296h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
