package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new zzt();

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    private final String f6290g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    private final f f6291h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6292i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    private final boolean f6293j;

    @SafeParcelable.Constructor
    zzs(@SafeParcelable.Param String str, @SafeParcelable.Param IBinder iBinder, @SafeParcelable.Param boolean z8, @SafeParcelable.Param boolean z9) {
        this.f6290g = str;
        g gVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper iObjectWrapperP = com.google.android.gms.common.internal.zzy.O(iBinder).P();
                byte[] bArr = iObjectWrapperP == null ? null : (byte[]) ObjectWrapper.T(iObjectWrapperP);
                if (bArr != null) {
                    gVar = new g(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e8) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e8);
            }
        }
        this.f6291h = gVar;
        this.f6292i = z8;
        this.f6293j = z9;
    }

    zzs(String str, f fVar, boolean z8, boolean z9) {
        this.f6290g = str;
        this.f6291h = fVar;
        this.f6292i = z8;
        this.f6293j = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.p(parcel, 1, this.f6290g, false);
        f fVar = this.f6291h;
        if (fVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            fVar = null;
        }
        SafeParcelWriter.h(parcel, 2, fVar, false);
        SafeParcelWriter.c(parcel, 3, this.f6292i);
        SafeParcelWriter.c(parcel, 4, this.f6293j);
        SafeParcelWriter.b(parcel, iA);
    }
}
