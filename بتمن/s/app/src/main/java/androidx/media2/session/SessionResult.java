package androidx.media2.session;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.media2.common.MediaItem;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* loaded from: classes.dex */
public class SessionResult extends CustomVersionedParcelable {

    /* renamed from: a, reason: collision with root package name */
    int f2599a;

    /* renamed from: b, reason: collision with root package name */
    long f2600b;

    /* renamed from: c, reason: collision with root package name */
    Bundle f2601c;

    /* renamed from: d, reason: collision with root package name */
    MediaItem f2602d;

    /* renamed from: e, reason: collision with root package name */
    MediaItem f2603e;

    SessionResult() {
    }

    public SessionResult(int i8, Bundle bundle) {
        this(i8, bundle, null, SystemClock.elapsedRealtime());
    }

    SessionResult(int i8, Bundle bundle, MediaItem mediaItem, long j8) {
        this.f2599a = i8;
        this.f2601c = bundle;
        this.f2602d = mediaItem;
        this.f2600b = j8;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        this.f2602d = this.f2603e;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        MediaItem mediaItem = this.f2602d;
        if (mediaItem != null) {
            synchronized (mediaItem) {
                if (this.f2603e == null) {
                    this.f2603e = b.c(this.f2602d);
                }
            }
        }
    }
}
