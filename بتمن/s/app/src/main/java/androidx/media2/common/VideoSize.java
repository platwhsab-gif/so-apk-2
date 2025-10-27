package androidx.media2.common;

import i0.b;

/* loaded from: classes.dex */
public class VideoSize implements b {

    /* renamed from: a, reason: collision with root package name */
    int f2534a;

    /* renamed from: b, reason: collision with root package name */
    int f2535b;

    VideoSize() {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.f2534a == videoSize.f2534a && this.f2535b == videoSize.f2535b;
    }

    public int hashCode() {
        int i8 = this.f2535b;
        int i9 = this.f2534a;
        return i8 ^ ((i9 >>> 16) | (i9 << 16));
    }

    public String toString() {
        return this.f2534a + "x" + this.f2535b;
    }
}
