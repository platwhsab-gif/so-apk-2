package d2;

import android.os.Bundle;
import android.os.Parcel;
import com.google.common.collect.q;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c {
    public q<b> a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return p2.c.b(b.f11129y, (ArrayList) p2.a.e(bundle.getParcelableArrayList("c")));
    }
}
