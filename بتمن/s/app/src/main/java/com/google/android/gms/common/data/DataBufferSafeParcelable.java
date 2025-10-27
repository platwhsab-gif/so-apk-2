package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public class DataBufferSafeParcelable<T extends SafeParcelable> extends AbstractDataBuffer<T> {

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f5904i = {"data"};

    /* renamed from: h, reason: collision with root package name */
    private final Parcelable.Creator<T> f5905h;

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @KeepForSdk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T get(int i8) {
        DataHolder dataHolder = (DataHolder) Preconditions.k(this.f5891g);
        byte[] bArrR = dataHolder.r("data", i8, dataHolder.C(i8));
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrR, 0, bArrR.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = this.f5905h.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }
}
