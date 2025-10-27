package androidx.media2.common;

import androidx.versionedparcelable.CustomVersionedParcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import w.d;

/* loaded from: classes.dex */
public class MediaItem extends CustomVersionedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f2507a;

    /* renamed from: b, reason: collision with root package name */
    MediaMetadata f2508b;

    /* renamed from: c, reason: collision with root package name */
    long f2509c;

    /* renamed from: d, reason: collision with root package name */
    long f2510d;

    /* renamed from: e, reason: collision with root package name */
    private final List<d<Object, Executor>> f2511e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        MediaMetadata f2512a;

        /* renamed from: b, reason: collision with root package name */
        long f2513b = 0;

        /* renamed from: c, reason: collision with root package name */
        long f2514c = 576460752303423487L;

        public MediaItem a() {
            return new MediaItem(this);
        }

        public a b(long j8) {
            if (j8 < 0) {
                j8 = 576460752303423487L;
            }
            this.f2514c = j8;
            return this;
        }

        public a c(MediaMetadata mediaMetadata) {
            this.f2512a = mediaMetadata;
            return this;
        }

        public a d(long j8) {
            if (j8 < 0) {
                j8 = 0;
            }
            this.f2513b = j8;
            return this;
        }
    }

    MediaItem() {
        this.f2507a = new Object();
        this.f2509c = 0L;
        this.f2510d = 576460752303423487L;
        this.f2511e = new ArrayList();
    }

    MediaItem(a aVar) {
        this(aVar.f2512a, aVar.f2513b, aVar.f2514c);
    }

    MediaItem(MediaItem mediaItem) {
        this(mediaItem.f2508b, mediaItem.f2509c, mediaItem.f2510d);
    }

    MediaItem(MediaMetadata mediaMetadata, long j8, long j9) {
        this.f2507a = new Object();
        this.f2509c = 0L;
        this.f2510d = 576460752303423487L;
        this.f2511e = new ArrayList();
        if (j8 > j9) {
            throw new IllegalStateException("Illegal start/end position: " + j8 + " : " + j9);
        }
        if (mediaMetadata != null && mediaMetadata.e("android.media.metadata.DURATION")) {
            long jF = mediaMetadata.f("android.media.metadata.DURATION");
            if (jF != Long.MIN_VALUE && j9 != 576460752303423487L && j9 > jF) {
                throw new IllegalStateException("endPositionMs shouldn't be greater than duration in the metdata, endPositionMs=" + j9 + ", durationMs=" + jF);
            }
        }
        this.f2508b = mediaMetadata;
        this.f2509c = j8;
        this.f2510d = j9;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        if (getClass() != MediaItem.class) {
            throw new RuntimeException("MediaItem's subclasses shouldn't be parcelized.");
        }
        super.d(z8);
    }

    public long e() {
        return this.f2510d;
    }

    public String f() {
        String strG;
        synchronized (this.f2507a) {
            MediaMetadata mediaMetadata = this.f2508b;
            strG = mediaMetadata != null ? mediaMetadata.g("android.media.metadata.MEDIA_ID") : null;
        }
        return strG;
    }

    public MediaMetadata g() {
        MediaMetadata mediaMetadata;
        synchronized (this.f2507a) {
            mediaMetadata = this.f2508b;
        }
        return mediaMetadata;
    }

    public long h() {
        return this.f2509c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        synchronized (this.f2507a) {
            sb.append("{Media Id=");
            sb.append(f());
            sb.append(", mMetadata=");
            sb.append(this.f2508b);
            sb.append(", mStartPositionMs=");
            sb.append(this.f2509c);
            sb.append(", mEndPositionMs=");
            sb.append(this.f2510d);
            sb.append('}');
        }
        return sb.toString();
    }
}
