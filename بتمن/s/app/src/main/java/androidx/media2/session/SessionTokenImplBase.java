package androidx.media2.session;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media2.session.SessionToken;
import w.c;

/* loaded from: classes.dex */
final class SessionTokenImplBase implements SessionToken.SessionTokenImpl {

    /* renamed from: a, reason: collision with root package name */
    int f2605a;

    /* renamed from: b, reason: collision with root package name */
    int f2606b;

    /* renamed from: c, reason: collision with root package name */
    String f2607c;

    /* renamed from: d, reason: collision with root package name */
    String f2608d;

    /* renamed from: e, reason: collision with root package name */
    IBinder f2609e;

    /* renamed from: f, reason: collision with root package name */
    ComponentName f2610f;

    /* renamed from: g, reason: collision with root package name */
    Bundle f2611g;

    SessionTokenImplBase() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SessionTokenImplBase)) {
            return false;
        }
        SessionTokenImplBase sessionTokenImplBase = (SessionTokenImplBase) obj;
        return this.f2605a == sessionTokenImplBase.f2605a && TextUtils.equals(this.f2607c, sessionTokenImplBase.f2607c) && TextUtils.equals(this.f2608d, sessionTokenImplBase.f2608d) && this.f2606b == sessionTokenImplBase.f2606b && c.a(this.f2609e, sessionTokenImplBase.f2609e);
    }

    public int hashCode() {
        return c.b(Integer.valueOf(this.f2606b), Integer.valueOf(this.f2605a), this.f2607c, this.f2608d);
    }

    public String toString() {
        return "SessionToken {pkg=" + this.f2607c + " type=" + this.f2606b + " service=" + this.f2608d + " IMediaSession=" + this.f2609e + " extras=" + this.f2611g + "}";
    }
}
