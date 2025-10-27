package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzang extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzang> CREATOR = new zzanh();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public String f8152g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public int f8153h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public int f8154i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public boolean f8155j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public boolean f8156k;

    public zzang(int i8, int i9, boolean z8) {
        this(i8, i9, z8, false, false);
    }

    public zzang(int i8, int i9, boolean z8, boolean z9) {
        this(12451000, i9, true, false, z9);
    }

    private zzang(int i8, int i9, boolean z8, boolean z9, boolean z10) {
        String str = z8 ? "0" : "1";
        StringBuilder sb = new StringBuilder(str.length() + 36);
        sb.append("afma-sdk-a-v");
        sb.append(i8);
        sb.append(".");
        sb.append(i9);
        sb.append(".");
        sb.append(str);
        this(sb.toString(), i8, i9, z8, z10);
    }

    @SafeParcelable.Constructor
    zzang(@SafeParcelable.Param String str, @SafeParcelable.Param int i8, @SafeParcelable.Param int i9, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9) {
        this.f8152g = str;
        this.f8153h = i8;
        this.f8154i = i9;
        this.f8155j = z8;
        this.f8156k = z9;
    }

    public static zzang r() {
        return new zzang(12451009, 12451009, true);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f8152g, false);
        SafeParcelWriter.i(parcel, 3, this.f8153h);
        SafeParcelWriter.i(parcel, 4, this.f8154i);
        SafeParcelWriter.c(parcel, 5, this.f8155j);
        SafeParcelWriter.c(parcel, 6, this.f8156k);
        SafeParcelWriter.b(parcel, iA);
    }
}
