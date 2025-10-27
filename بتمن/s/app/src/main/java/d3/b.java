package d3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.firebase.messaging.RemoteMessage;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator<RemoteMessage> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ RemoteMessage createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Bundle bundleF = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            if (SafeParcelReader.v(iZ) != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                bundleF = SafeParcelReader.f(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new RemoteMessage(bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ RemoteMessage[] newArray(int i8) {
        return new RemoteMessage[i8];
    }
}
