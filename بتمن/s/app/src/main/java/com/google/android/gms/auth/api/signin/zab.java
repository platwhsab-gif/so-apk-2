package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zab implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInAccount createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        Uri uri = null;
        String strP5 = null;
        String strP6 = null;
        ArrayList arrayListT = null;
        String strP7 = null;
        String strP8 = null;
        long jC = 0;
        int iB = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 4:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.o(parcel, iZ, Uri.CREATOR);
                    break;
                case 7:
                    strP5 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 9:
                    strP6 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 10:
                    arrayListT = SafeParcelReader.t(parcel, iZ, Scope.CREATOR);
                    break;
                case 11:
                    strP7 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 12:
                    strP8 = SafeParcelReader.p(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new GoogleSignInAccount(iB, strP, strP2, strP3, strP4, uri, strP5, jC, strP6, arrayListT, strP7, strP8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i8) {
        return new GoogleSignInAccount[i8];
    }
}
