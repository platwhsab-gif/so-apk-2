package androidx.media2.common;

import i0.b;
import java.util.Arrays;
import w.c;

/* loaded from: classes.dex */
public final class SubtitleData implements b {

    /* renamed from: a, reason: collision with root package name */
    long f2531a;

    /* renamed from: b, reason: collision with root package name */
    long f2532b;

    /* renamed from: c, reason: collision with root package name */
    byte[] f2533c;

    SubtitleData() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SubtitleData.class != obj.getClass()) {
            return false;
        }
        SubtitleData subtitleData = (SubtitleData) obj;
        return this.f2531a == subtitleData.f2531a && this.f2532b == subtitleData.f2532b && Arrays.equals(this.f2533c, subtitleData.f2533c);
    }

    public int hashCode() {
        return c.b(Long.valueOf(this.f2531a), Long.valueOf(this.f2532b), Integer.valueOf(Arrays.hashCode(this.f2533c)));
    }
}
