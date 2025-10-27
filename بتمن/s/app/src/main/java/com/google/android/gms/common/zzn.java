package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zzo();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6282g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6283h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6284i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final Context f6285j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6286k;

    @SafeParcelable.Constructor
    zzn(@SafeParcelable.Param String str, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param boolean z10) {
        this.f6282g = str;
        this.f6283h = z8;
        this.f6284i = z9;
        this.f6285j = (Context) ObjectWrapper.T(IObjectWrapper.Stub.O(iBinder));
        this.f6286k = z10;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, this.f6282g, false);
        SafeParcelWriter.c(parcel, 2, this.f6283h);
        SafeParcelWriter.c(parcel, 3, this.f6284i);
        SafeParcelWriter.h(parcel, 4, ObjectWrapper.Z(this.f6285j), false);
        SafeParcelWriter.c(parcel, 5, this.f6286k);
        SafeParcelWriter.b(parcel, iA);
    }
}
