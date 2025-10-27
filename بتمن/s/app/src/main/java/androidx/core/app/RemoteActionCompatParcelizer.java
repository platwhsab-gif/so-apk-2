package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1603a = (IconCompat) aVar.I(remoteActionCompat.f1603a, 1);
        remoteActionCompat.f1604b = aVar.o(remoteActionCompat.f1604b, 2);
        remoteActionCompat.f1605c = aVar.o(remoteActionCompat.f1605c, 3);
        remoteActionCompat.f1606d = (PendingIntent) aVar.A(remoteActionCompat.f1606d, 4);
        remoteActionCompat.f1607e = aVar.i(remoteActionCompat.f1607e, 5);
        remoteActionCompat.f1608f = aVar.i(remoteActionCompat.f1608f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        aVar.m0(remoteActionCompat.f1603a, 1);
        aVar.S(remoteActionCompat.f1604b, 2);
        aVar.S(remoteActionCompat.f1605c, 3);
        aVar.d0(remoteActionCompat.f1606d, 4);
        aVar.M(remoteActionCompat.f1607e, 5);
        aVar.M(remoteActionCompat.f1608f, 6);
    }
}
