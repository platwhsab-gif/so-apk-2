package androidx.media;

import android.media.session.MediaSessionManager;

/* loaded from: classes.dex */
final class g extends h {

    /* renamed from: d, reason: collision with root package name */
    final MediaSessionManager.RemoteUserInfo f2495d;

    g(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
        this.f2495d = remoteUserInfo;
    }

    g(String str, int i8, int i9) {
        super(str, i8, i9);
        this.f2495d = new MediaSessionManager.RemoteUserInfo(str, i8, i9);
    }

    static String a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        return remoteUserInfo.getPackageName();
    }
}
