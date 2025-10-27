package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Map;

@SafeParcelable.Class
@zzadh
/* loaded from: classes.dex */
public final class zzsg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzsg> CREATOR = new zzsh();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f9820g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final String[] f9821h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final String[] f9822i;

    @SafeParcelable.Constructor
    zzsg(@SafeParcelable.Param String str, @SafeParcelable.Param String[] strArr, @SafeParcelable.Param String[] strArr2) {
        this.f9820g = str;
        this.f9821h = strArr;
        this.f9822i = strArr2;
    }

    public static zzsg r(zzr zzrVar) throws zza {
        Map<String, String> mapA = zzrVar.a();
        int size = mapA.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i8 = 0;
        for (Map.Entry<String, String> entry : mapA.entrySet()) {
            strArr[i8] = entry.getKey();
            strArr2[i8] = entry.getValue();
            i8++;
        }
        return new zzsg(zzrVar.f(), strArr, strArr2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, this.f9820g, false);
        SafeParcelWriter.q(parcel, 2, this.f9821h, false);
        SafeParcelWriter.q(parcel, 3, this.f9822i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
