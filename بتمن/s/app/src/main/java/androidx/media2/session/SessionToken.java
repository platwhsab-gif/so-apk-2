package androidx.media2.session;

/* loaded from: classes.dex */
public final class SessionToken implements i0.b {

    /* renamed from: a, reason: collision with root package name */
    SessionTokenImpl f2604a;

    interface SessionTokenImpl extends i0.b {
    }

    SessionToken() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof SessionToken) {
            return this.f2604a.equals(((SessionToken) obj).f2604a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2604a.hashCode();
    }

    public String toString() {
        return this.f2604a.toString();
    }
}
