package androidx.media2.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import androidx.media2.common.MediaItem;
import androidx.media2.common.MediaMetadata;
import androidx.media2.common.ParcelImplListSlice;
import androidx.media2.common.SessionPlayer$TrackInfo;
import androidx.media2.common.VideoSize;
import androidx.media2.session.a;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.util.List;

/* loaded from: classes.dex */
class ConnectionResult extends CustomVersionedParcelable {
    MediaMetadata A;
    int B;

    /* renamed from: a, reason: collision with root package name */
    int f2540a;

    /* renamed from: b, reason: collision with root package name */
    a f2541b;

    /* renamed from: c, reason: collision with root package name */
    IBinder f2542c;

    /* renamed from: d, reason: collision with root package name */
    PendingIntent f2543d;

    /* renamed from: e, reason: collision with root package name */
    int f2544e;

    /* renamed from: f, reason: collision with root package name */
    MediaItem f2545f;

    /* renamed from: g, reason: collision with root package name */
    MediaItem f2546g;

    /* renamed from: h, reason: collision with root package name */
    long f2547h;

    /* renamed from: i, reason: collision with root package name */
    long f2548i;

    /* renamed from: j, reason: collision with root package name */
    float f2549j;

    /* renamed from: k, reason: collision with root package name */
    long f2550k;

    /* renamed from: l, reason: collision with root package name */
    MediaController$PlaybackInfo f2551l;

    /* renamed from: m, reason: collision with root package name */
    int f2552m;

    /* renamed from: n, reason: collision with root package name */
    int f2553n;

    /* renamed from: o, reason: collision with root package name */
    ParcelImplListSlice f2554o;

    /* renamed from: p, reason: collision with root package name */
    SessionCommandGroup f2555p;

    /* renamed from: q, reason: collision with root package name */
    int f2556q;

    /* renamed from: r, reason: collision with root package name */
    int f2557r;

    /* renamed from: s, reason: collision with root package name */
    int f2558s;

    /* renamed from: t, reason: collision with root package name */
    Bundle f2559t;

    /* renamed from: u, reason: collision with root package name */
    VideoSize f2560u;

    /* renamed from: v, reason: collision with root package name */
    List<SessionPlayer$TrackInfo> f2561v;

    /* renamed from: w, reason: collision with root package name */
    SessionPlayer$TrackInfo f2562w;

    /* renamed from: x, reason: collision with root package name */
    SessionPlayer$TrackInfo f2563x;

    /* renamed from: y, reason: collision with root package name */
    SessionPlayer$TrackInfo f2564y;

    /* renamed from: z, reason: collision with root package name */
    SessionPlayer$TrackInfo f2565z;

    ConnectionResult() {
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        this.f2541b = a.AbstractBinderC0039a.C(this.f2542c);
        this.f2545f = this.f2546g;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        synchronized (this.f2541b) {
            if (this.f2542c == null) {
                this.f2542c = (IBinder) this.f2541b;
                this.f2546g = b.c(this.f2545f);
            }
        }
    }
}
