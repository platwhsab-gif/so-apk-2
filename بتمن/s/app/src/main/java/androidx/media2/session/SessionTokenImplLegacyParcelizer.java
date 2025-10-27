package androidx.media2.session;

import android.content.ComponentName;

/* loaded from: classes.dex */
public final class SessionTokenImplLegacyParcelizer {
    public static SessionTokenImplLegacy read(androidx.versionedparcelable.a aVar) {
        SessionTokenImplLegacy sessionTokenImplLegacy = new SessionTokenImplLegacy();
        sessionTokenImplLegacy.f2613b = aVar.k(sessionTokenImplLegacy.f2613b, 1);
        sessionTokenImplLegacy.f2614c = aVar.v(sessionTokenImplLegacy.f2614c, 2);
        sessionTokenImplLegacy.f2615d = aVar.v(sessionTokenImplLegacy.f2615d, 3);
        sessionTokenImplLegacy.f2616e = (ComponentName) aVar.A(sessionTokenImplLegacy.f2616e, 4);
        sessionTokenImplLegacy.f2617f = aVar.E(sessionTokenImplLegacy.f2617f, 5);
        sessionTokenImplLegacy.f2618g = aVar.k(sessionTokenImplLegacy.f2618g, 6);
        sessionTokenImplLegacy.c();
        return sessionTokenImplLegacy;
    }

    public static void write(SessionTokenImplLegacy sessionTokenImplLegacy, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        sessionTokenImplLegacy.d(aVar.g());
        aVar.O(sessionTokenImplLegacy.f2613b, 1);
        aVar.Y(sessionTokenImplLegacy.f2614c, 2);
        aVar.Y(sessionTokenImplLegacy.f2615d, 3);
        aVar.d0(sessionTokenImplLegacy.f2616e, 4);
        aVar.h0(sessionTokenImplLegacy.f2617f, 5);
        aVar.O(sessionTokenImplLegacy.f2618g, 6);
    }
}
