package androidx.media2.session;

import androidx.media.AudioAttributesCompat;
import w.c;

/* loaded from: classes.dex */
public final class MediaController$PlaybackInfo implements i0.b {

    /* renamed from: a, reason: collision with root package name */
    int f2575a;

    /* renamed from: b, reason: collision with root package name */
    int f2576b;

    /* renamed from: c, reason: collision with root package name */
    int f2577c;

    /* renamed from: d, reason: collision with root package name */
    int f2578d;

    /* renamed from: e, reason: collision with root package name */
    AudioAttributesCompat f2579e;

    MediaController$PlaybackInfo() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MediaController$PlaybackInfo)) {
            return false;
        }
        MediaController$PlaybackInfo mediaController$PlaybackInfo = (MediaController$PlaybackInfo) obj;
        return this.f2575a == mediaController$PlaybackInfo.f2575a && this.f2576b == mediaController$PlaybackInfo.f2576b && this.f2577c == mediaController$PlaybackInfo.f2577c && this.f2578d == mediaController$PlaybackInfo.f2578d && c.a(this.f2579e, mediaController$PlaybackInfo.f2579e);
    }

    public int hashCode() {
        return c.b(Integer.valueOf(this.f2575a), Integer.valueOf(this.f2576b), Integer.valueOf(this.f2577c), Integer.valueOf(this.f2578d), this.f2579e);
    }
}
