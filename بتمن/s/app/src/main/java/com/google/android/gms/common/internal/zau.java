package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zau implements Parcelable.Creator<zat> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zat createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iB = 0;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                account = (Account) SafeParcelReader.o(parcel, iZ, Account.CREATOR);
            } else if (iV == 3) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 4) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.o(parcel, iZ, GoogleSignInAccount.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zat(iB, account, iB2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zat[] newArray(int i8) {
        return new zat[i8];
    }
}
