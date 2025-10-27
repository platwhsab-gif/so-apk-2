package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes.dex */
public final class zzm implements Parcelable.Creator<GetServiceRequest> {
    static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i8) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, getServiceRequest.f5993g);
        SafeParcelWriter.i(parcel, 2, getServiceRequest.f5994h);
        SafeParcelWriter.i(parcel, 3, getServiceRequest.f5995i);
        SafeParcelWriter.p(parcel, 4, getServiceRequest.f5996j, false);
        SafeParcelWriter.h(parcel, 5, getServiceRequest.f5997k, false);
        SafeParcelWriter.s(parcel, 6, getServiceRequest.f5998l, i8, false);
        SafeParcelWriter.d(parcel, 7, getServiceRequest.f5999m, false);
        SafeParcelWriter.n(parcel, 8, getServiceRequest.f6000n, i8, false);
        SafeParcelWriter.s(parcel, 10, getServiceRequest.f6001o, i8, false);
        SafeParcelWriter.s(parcel, 11, getServiceRequest.f6002p, i8, false);
        SafeParcelWriter.c(parcel, 12, getServiceRequest.f6003q);
        SafeParcelWriter.i(parcel, 13, getServiceRequest.f6004r);
        SafeParcelWriter.c(parcel, 14, getServiceRequest.f6005s);
        SafeParcelWriter.p(parcel, 15, getServiceRequest.r(), false);
        SafeParcelWriter.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GetServiceRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        IBinder iBinderA = null;
        Scope[] scopeArr = null;
        Bundle bundleF = null;
        Account account = null;
        Feature[] featureArr = null;
        Feature[] featureArr2 = null;
        String strP2 = null;
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        boolean zW = false;
        int iB4 = 0;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 3:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 4:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    iBinderA = SafeParcelReader.A(parcel, iZ);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.s(parcel, iZ, Scope.CREATOR);
                    break;
                case 7:
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.o(parcel, iZ, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.s(parcel, iZ, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.s(parcel, iZ, Feature.CREATOR);
                    break;
                case 12:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 13:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 14:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 15:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new GetServiceRequest(iB, iB2, iB3, strP, iBinderA, scopeArr, bundleF, account, featureArr, featureArr2, zW, iB4, zW2, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GetServiceRequest[] newArray(int i8) {
        return new GetServiceRequest[i8];
    }
}
