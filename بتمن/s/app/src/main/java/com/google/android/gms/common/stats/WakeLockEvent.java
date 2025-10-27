package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@KeepForSdk
@SafeParcelable.Class
@Deprecated
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6222g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f6223h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private int f6224i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6225j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6226k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6227l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final int f6228m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private final List<String> f6229n;

    /* renamed from: o, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6230o;

    /* renamed from: p, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f6231p;

    /* renamed from: q, reason: collision with root package name */
    @SafeParcelable.Field
    private int f6232q;

    /* renamed from: r, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6233r;

    /* renamed from: s, reason: collision with root package name */
    @SafeParcelable.Field
    private final float f6234s;

    /* renamed from: t, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f6235t;

    /* renamed from: u, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6236u;

    /* renamed from: v, reason: collision with root package name */
    private long f6237v = -1;

    @SafeParcelable.Constructor
    WakeLockEvent(@SafeParcelable.Param int i8, @SafeParcelable.Param long j8, @SafeParcelable.Param int i9, @SafeParcelable.Param String str, @SafeParcelable.Param int i10, @SafeParcelable.Param List<String> list, @SafeParcelable.Param String str2, @SafeParcelable.Param long j9, @SafeParcelable.Param int i11, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param float f8, @SafeParcelable.Param long j10, @SafeParcelable.Param String str5, @SafeParcelable.Param boolean z8) {
        this.f6222g = i8;
        this.f6223h = j8;
        this.f6224i = i9;
        this.f6225j = str;
        this.f6226k = str3;
        this.f6227l = str5;
        this.f6228m = i10;
        this.f6229n = list;
        this.f6230o = str2;
        this.f6231p = j9;
        this.f6232q = i11;
        this.f6233r = str4;
        this.f6234s = f8;
        this.f6235t = j10;
        this.f6236u = z8;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int r() {
        return this.f6224i;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long t() {
        return this.f6237v;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long u() {
        return this.f6223h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6222g);
        SafeParcelWriter.l(parcel, 2, this.f6223h);
        SafeParcelWriter.p(parcel, 4, this.f6225j, false);
        SafeParcelWriter.i(parcel, 5, this.f6228m);
        SafeParcelWriter.r(parcel, 6, this.f6229n, false);
        SafeParcelWriter.l(parcel, 8, this.f6231p);
        SafeParcelWriter.p(parcel, 10, this.f6226k, false);
        SafeParcelWriter.i(parcel, 11, this.f6224i);
        SafeParcelWriter.p(parcel, 12, this.f6230o, false);
        SafeParcelWriter.p(parcel, 13, this.f6233r, false);
        SafeParcelWriter.i(parcel, 14, this.f6232q);
        SafeParcelWriter.g(parcel, 15, this.f6234s);
        SafeParcelWriter.l(parcel, 16, this.f6235t);
        SafeParcelWriter.p(parcel, 17, this.f6227l, false);
        SafeParcelWriter.c(parcel, 18, this.f6236u);
        SafeParcelWriter.b(parcel, iA);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String y() {
        List<String> list = this.f6229n;
        String str = this.f6225j;
        int i8 = this.f6228m;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i9 = this.f6232q;
        String str2 = this.f6226k;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f6233r;
        if (str3 == null) {
            str3 = "";
        }
        float f8 = this.f6234s;
        String str4 = this.f6227l;
        String str5 = str4 != null ? str4 : "";
        boolean z8 = this.f6236u;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(strJoin).length() + str2.length() + str3.length() + str5.length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i8);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i9);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(f8);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z8);
        return sb.toString();
    }
}
