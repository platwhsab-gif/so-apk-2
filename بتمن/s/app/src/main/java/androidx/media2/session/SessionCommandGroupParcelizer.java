package androidx.media2.session;

/* loaded from: classes.dex */
public final class SessionCommandGroupParcelizer {
    public static SessionCommandGroup read(androidx.versionedparcelable.a aVar) {
        SessionCommandGroup sessionCommandGroup = new SessionCommandGroup();
        sessionCommandGroup.f2598a = aVar.C(sessionCommandGroup.f2598a, 1);
        return sessionCommandGroup;
    }

    public static void write(SessionCommandGroup sessionCommandGroup, androidx.versionedparcelable.a aVar) throws IllegalArgumentException {
        aVar.K(false, false);
        aVar.f0(sessionCommandGroup.f2598a, 1);
    }
}
