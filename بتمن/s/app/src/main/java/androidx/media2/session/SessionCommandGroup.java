package androidx.media2.session;

import java.util.HashSet;
import java.util.Set;
import w.c;

/* loaded from: classes.dex */
public final class SessionCommandGroup implements i0.b {

    /* renamed from: a, reason: collision with root package name */
    Set<SessionCommand> f2598a = new HashSet();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionCommandGroup)) {
            return false;
        }
        Set<SessionCommand> set = this.f2598a;
        Set<SessionCommand> set2 = ((SessionCommandGroup) obj).f2598a;
        return set == null ? set2 == null : set.equals(set2);
    }

    public int hashCode() {
        return c.c(this.f2598a);
    }
}
