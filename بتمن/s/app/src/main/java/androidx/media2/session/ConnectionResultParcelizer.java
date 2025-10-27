package androidx.media2.session;

import android.app.PendingIntent;
import androidx.media2.common.MediaItem;
import androidx.media2.common.MediaMetadata;
import androidx.media2.common.ParcelImplListSlice;
import androidx.media2.common.SessionPlayer$TrackInfo;
import androidx.media2.common.VideoSize;

/* loaded from: classes.dex */
public final class ConnectionResultParcelizer {
    public static ConnectionResult read(androidx.versionedparcelable.a aVar) {
        ConnectionResult connectionResult = new ConnectionResult();
        connectionResult.f2540a = aVar.v(connectionResult.f2540a, 0);
        connectionResult.f2542c = aVar.G(connectionResult.f2542c, 1);
        connectionResult.f2552m = aVar.v(connectionResult.f2552m, 10);
        connectionResult.f2553n = aVar.v(connectionResult.f2553n, 11);
        connectionResult.f2554o = (ParcelImplListSlice) aVar.A(connectionResult.f2554o, 12);
        connectionResult.f2555p = (SessionCommandGroup) aVar.I(connectionResult.f2555p, 13);
        connectionResult.f2556q = aVar.v(connectionResult.f2556q, 14);
        connectionResult.f2557r = aVar.v(connectionResult.f2557r, 15);
        connectionResult.f2558s = aVar.v(connectionResult.f2558s, 16);
        connectionResult.f2559t = aVar.k(connectionResult.f2559t, 17);
        connectionResult.f2560u = (VideoSize) aVar.I(connectionResult.f2560u, 18);
        connectionResult.f2561v = aVar.w(connectionResult.f2561v, 19);
        connectionResult.f2543d = (PendingIntent) aVar.A(connectionResult.f2543d, 2);
        connectionResult.f2562w = (SessionPlayer$TrackInfo) aVar.I(connectionResult.f2562w, 20);
        connectionResult.f2563x = (SessionPlayer$TrackInfo) aVar.I(connectionResult.f2563x, 21);
        connectionResult.f2564y = (SessionPlayer$TrackInfo) aVar.I(connectionResult.f2564y, 23);
        connectionResult.f2565z = (SessionPlayer$TrackInfo) aVar.I(connectionResult.f2565z, 24);
        connectionResult.A = (MediaMetadata) aVar.I(connectionResult.A, 25);
        connectionResult.B = aVar.v(connectionResult.B, 26);
        connectionResult.f2544e = aVar.v(connectionResult.f2544e, 3);
        connectionResult.f2546g = (MediaItem) aVar.I(connectionResult.f2546g, 4);
        connectionResult.f2547h = aVar.y(connectionResult.f2547h, 5);
        connectionResult.f2548i = aVar.y(connectionResult.f2548i, 6);
        connectionResult.f2549j = aVar.s(connectionResult.f2549j, 7);
        connectionResult.f2550k = aVar.y(connectionResult.f2550k, 8);
        connectionResult.f2551l = (MediaController$PlaybackInfo) aVar.I(connectionResult.f2551l, 9);
        connectionResult.c();
        return connectionResult;
    }

    public static void write(ConnectionResult connectionResult, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        connectionResult.d(aVar.g());
        aVar.Y(connectionResult.f2540a, 0);
        aVar.j0(connectionResult.f2542c, 1);
        aVar.Y(connectionResult.f2552m, 10);
        aVar.Y(connectionResult.f2553n, 11);
        aVar.d0(connectionResult.f2554o, 12);
        aVar.m0(connectionResult.f2555p, 13);
        aVar.Y(connectionResult.f2556q, 14);
        aVar.Y(connectionResult.f2557r, 15);
        aVar.Y(connectionResult.f2558s, 16);
        aVar.O(connectionResult.f2559t, 17);
        aVar.m0(connectionResult.f2560u, 18);
        aVar.Z(connectionResult.f2561v, 19);
        aVar.d0(connectionResult.f2543d, 2);
        aVar.m0(connectionResult.f2562w, 20);
        aVar.m0(connectionResult.f2563x, 21);
        aVar.m0(connectionResult.f2564y, 23);
        aVar.m0(connectionResult.f2565z, 24);
        aVar.m0(connectionResult.A, 25);
        aVar.Y(connectionResult.B, 26);
        aVar.Y(connectionResult.f2544e, 3);
        aVar.m0(connectionResult.f2546g, 4);
        aVar.b0(connectionResult.f2547h, 5);
        aVar.b0(connectionResult.f2548i, 6);
        aVar.W(connectionResult.f2549j, 7);
        aVar.b0(connectionResult.f2550k, 8);
        aVar.m0(connectionResult.f2551l, 9);
    }
}
