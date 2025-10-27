package androidx.media2.session;

/* loaded from: classes.dex */
public final class SessionCommandParcelizer {
    public static SessionCommand read(androidx.versionedparcelable.a aVar) {
        SessionCommand sessionCommand = new SessionCommand();
        sessionCommand.f2595a = aVar.v(sessionCommand.f2595a, 1);
        sessionCommand.f2596b = aVar.E(sessionCommand.f2596b, 2);
        sessionCommand.f2597c = aVar.k(sessionCommand.f2597c, 3);
        return sessionCommand;
    }

    public static void write(SessionCommand sessionCommand, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.Y(sessionCommand.f2595a, 1);
        aVar.h0(sessionCommand.f2596b, 2);
        aVar.O(sessionCommand.f2597c, 3);
    }
}
