package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zae implements Parcelable.Creator<GoogleSignInOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInOptions createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListT = null;
        Account account = null;
        String strP = null;
        String strP2 = null;
        ArrayList arrayListT2 = null;
        String strP3 = null;
        int iB = 0;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    arrayListT = SafeParcelReader.t(parcel, iZ, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.o(parcel, iZ, Account.CREATOR);
                    break;
                case 4:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 5:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 7:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 9:
                    arrayListT2 = SafeParcelReader.t(parcel, iZ, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new GoogleSignInOptions(iB, (ArrayList<Scope>) arrayListT, account, zW, zW2, zW3, strP, strP2, (ArrayList<GoogleSignInOptionsExtensionParcelable>) arrayListT2, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptions[] newArray(int i8) {
        return new GoogleSignInOptions[i8];
    }
}
