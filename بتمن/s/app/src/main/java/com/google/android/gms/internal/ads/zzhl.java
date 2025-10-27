package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
@zzadh
/* loaded from: classes.dex */
public final class zzhl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhl> CREATOR = new zzhm();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f9125g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final long f9126h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f9127i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f9128j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f9129k;

    /* renamed from: l, reason: collision with root package name */
    @SafeParcelable.Field
    private final Bundle f9130l;

    /* renamed from: m, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f9131m;

    /* renamed from: n, reason: collision with root package name */
    @SafeParcelable.Field
    private long f9132n;

    @SafeParcelable.Constructor
    zzhl(@SafeParcelable.Param String str, @SafeParcelable.Param long j8, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param Bundle bundle, @SafeParcelable.Param boolean z8, @SafeParcelable.Param long j9) {
        this.f9125g = str;
        this.f9126h = j8;
        this.f9127i = str2 == null ? "" : str2;
        this.f9128j = str3 == null ? "" : str3;
        this.f9129k = str4 == null ? "" : str4;
        this.f9130l = bundle == null ? new Bundle() : bundle;
        this.f9131m = z8;
        this.f9132n = j9;
    }

    public static zzhl r(String str) {
        return t(Uri.parse(str));
    }

    public static zzhl t(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                StringBuilder sb = new StringBuilder(62);
                sb.append("Expected 2 path parts for namespace and id, found :");
                sb.append(size);
                zzane.i(sb.toString());
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean zEquals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long j8 = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : zzbv.h().n(uri)) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new zzhl(queryParameter, j8, host, str, str2, bundle, zEquals, 0L);
        } catch (NullPointerException | NumberFormatException e8) {
            zzane.e("Unable to parse Uri into cache offering.", e8);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 2, this.f9125g, false);
        SafeParcelWriter.l(parcel, 3, this.f9126h);
        SafeParcelWriter.p(parcel, 4, this.f9127i, false);
        SafeParcelWriter.p(parcel, 5, this.f9128j, false);
        SafeParcelWriter.p(parcel, 6, this.f9129k, false);
        SafeParcelWriter.d(parcel, 7, this.f9130l, false);
        SafeParcelWriter.c(parcel, 8, this.f9131m);
        SafeParcelWriter.l(parcel, 9, this.f9132n);
        SafeParcelWriter.b(parcel, iA);
    }
}
