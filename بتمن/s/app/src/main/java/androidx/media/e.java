package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    f f2494a;

    public e(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String strA = g.a(remoteUserInfo);
        if (strA == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(strA)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        this.f2494a = new g(remoteUserInfo);
    }

    public e(String str, int i8, int i9) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        this.f2494a = Build.VERSION.SDK_INT >= 28 ? new g(str, i8, i9) : new h(str, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f2494a.equals(((e) obj).f2494a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2494a.hashCode();
    }
}
