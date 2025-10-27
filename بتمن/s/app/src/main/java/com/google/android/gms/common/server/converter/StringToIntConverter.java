package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new zad();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.VersionField
    final int f6162g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, Integer> f6163h;

    /* renamed from: i, reason: collision with root package name */
    private final SparseArray<String> f6164i;

    @KeepForSdk
    public StringToIntConverter() {
        this.f6162g = 1;
        this.f6163h = new HashMap<>();
        this.f6164i = new SparseArray<>();
    }

    @SafeParcelable.Constructor
    StringToIntConverter(@SafeParcelable.Param int i8, @SafeParcelable.Param ArrayList<zac> arrayList) {
        this.f6162g = i8;
        this.f6163h = new HashMap<>();
        this.f6164i = new SparseArray<>();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            zac zacVar = arrayList.get(i9);
            r(zacVar.f6168h, zacVar.f6169i);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final /* bridge */ /* synthetic */ String a(Integer num) {
        String str = this.f6164i.get(num.intValue());
        return (str == null && this.f6163h.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @KeepForSdk
    public StringToIntConverter r(String str, int i8) {
        this.f6163h.put(str, Integer.valueOf(i8));
        this.f6164i.put(i8, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f6162g);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f6163h.keySet()) {
            arrayList.add(new zac(str, this.f6163h.get(str).intValue()));
        }
        SafeParcelWriter.t(parcel, 2, arrayList, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
