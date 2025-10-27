package androidx.media2.session;

import android.content.ComponentName;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.media2.session.SessionToken;
import androidx.versionedparcelable.CustomVersionedParcelable;
import w.c;

/* loaded from: classes.dex */
final class SessionTokenImplLegacy extends CustomVersionedParcelable implements SessionToken.SessionTokenImpl {

    /* renamed from: a, reason: collision with root package name */
    private MediaSessionCompat.Token f2612a;

    /* renamed from: b, reason: collision with root package name */
    Bundle f2613b;

    /* renamed from: c, reason: collision with root package name */
    int f2614c;

    /* renamed from: d, reason: collision with root package name */
    int f2615d;

    /* renamed from: e, reason: collision with root package name */
    ComponentName f2616e;

    /* renamed from: f, reason: collision with root package name */
    String f2617f;

    /* renamed from: g, reason: collision with root package name */
    Bundle f2618g;

    SessionTokenImplLegacy() {
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        this.f2612a = MediaSessionCompat.Token.a(this.f2613b);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        MediaSessionCompat.Token token = this.f2612a;
        if (token == null) {
            this.f2613b = null;
            return;
        }
        synchronized (token) {
            i0.b bVarE = this.f2612a.e();
            this.f2612a.j(null);
            this.f2613b = this.f2612a.k();
            this.f2612a.j(bVarE);
        }
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (!(obj instanceof SessionTokenImplLegacy)) {
            return false;
        }
        SessionTokenImplLegacy sessionTokenImplLegacy = (SessionTokenImplLegacy) obj;
        int i8 = this.f2615d;
        if (i8 != sessionTokenImplLegacy.f2615d) {
            return false;
        }
        if (i8 == 100) {
            obj2 = this.f2612a;
            obj3 = sessionTokenImplLegacy.f2612a;
        } else {
            if (i8 != 101) {
                return false;
            }
            obj2 = this.f2616e;
            obj3 = sessionTokenImplLegacy.f2616e;
        }
        return c.a(obj2, obj3);
    }

    public int hashCode() {
        return c.b(Integer.valueOf(this.f2615d), this.f2616e, this.f2612a);
    }

    public String toString() {
        return "SessionToken {legacyToken=" + this.f2612a + "}";
    }
}
