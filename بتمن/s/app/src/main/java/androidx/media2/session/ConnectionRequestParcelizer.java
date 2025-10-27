package androidx.media2.session;

/* loaded from: classes.dex */
public final class ConnectionRequestParcelizer {
    public static ConnectionRequest read(androidx.versionedparcelable.a aVar) {
        ConnectionRequest connectionRequest = new ConnectionRequest();
        connectionRequest.f2536a = aVar.v(connectionRequest.f2536a, 0);
        connectionRequest.f2537b = aVar.E(connectionRequest.f2537b, 1);
        connectionRequest.f2538c = aVar.v(connectionRequest.f2538c, 2);
        connectionRequest.f2539d = aVar.k(connectionRequest.f2539d, 3);
        return connectionRequest;
    }

    public static void write(ConnectionRequest connectionRequest, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.Y(connectionRequest.f2536a, 0);
        aVar.h0(connectionRequest.f2537b, 1);
        aVar.Y(connectionRequest.f2538c, 2);
        aVar.O(connectionRequest.f2539d, 3);
    }
}
