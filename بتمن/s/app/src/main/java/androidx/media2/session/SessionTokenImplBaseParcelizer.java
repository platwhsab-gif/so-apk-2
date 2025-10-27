package androidx.media2.session;

import android.content.ComponentName;

/* loaded from: classes.dex */
public final class SessionTokenImplBaseParcelizer {
    public static SessionTokenImplBase read(androidx.versionedparcelable.a aVar) {
        SessionTokenImplBase sessionTokenImplBase = new SessionTokenImplBase();
        sessionTokenImplBase.f2605a = aVar.v(sessionTokenImplBase.f2605a, 1);
        sessionTokenImplBase.f2606b = aVar.v(sessionTokenImplBase.f2606b, 2);
        sessionTokenImplBase.f2607c = aVar.E(sessionTokenImplBase.f2607c, 3);
        sessionTokenImplBase.f2608d = aVar.E(sessionTokenImplBase.f2608d, 4);
        sessionTokenImplBase.f2609e = aVar.G(sessionTokenImplBase.f2609e, 5);
        sessionTokenImplBase.f2610f = (ComponentName) aVar.A(sessionTokenImplBase.f2610f, 6);
        sessionTokenImplBase.f2611g = aVar.k(sessionTokenImplBase.f2611g, 7);
        return sessionTokenImplBase;
    }

    public static void write(SessionTokenImplBase sessionTokenImplBase, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.Y(sessionTokenImplBase.f2605a, 1);
        aVar.Y(sessionTokenImplBase.f2606b, 2);
        aVar.h0(sessionTokenImplBase.f2607c, 3);
        aVar.h0(sessionTokenImplBase.f2608d, 4);
        aVar.j0(sessionTokenImplBase.f2609e, 5);
        aVar.d0(sessionTokenImplBase.f2610f, 6);
        aVar.O(sessionTokenImplBase.f2611g, 7);
    }
}
