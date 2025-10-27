package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new zap();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6208g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    final String f6209h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    final ArrayList<zam> f6210i;

    @SafeParcelable.Constructor
    zal(@SafeParcelable.Param int i8, @SafeParcelable.Param String str, @SafeParcelable.Param ArrayList<zam> arrayList) {
        this.f6208g = i8;
        this.f6209h = str;
        this.f6210i = arrayList;
    }

    zal(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
        ArrayList<zam> arrayList;
        this.f6208g = 1;
        this.f6209h = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, map.get(str2)));
            }
        }
        this.f6210i = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6208g);
        SafeParcelWriter.p(parcel, 2, this.f6209h, false);
        SafeParcelWriter.t(parcel, 3, this.f6210i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
