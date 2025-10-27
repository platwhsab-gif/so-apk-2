package f1;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f11481a;

    /* renamed from: b, reason: collision with root package name */
    public final List<a> f11482b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f11483a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11484b;

        /* renamed from: c, reason: collision with root package name */
        public final long f11485c;

        /* renamed from: d, reason: collision with root package name */
        public final long f11486d;

        public a(String str, String str2, long j8, long j9) {
            this.f11483a = str;
            this.f11484b = str2;
            this.f11485c = j8;
            this.f11486d = j9;
        }
    }

    public b(long j8, List<a> list) {
        this.f11481a = j8;
        this.f11482b = list;
    }

    public MotionPhotoMetadata a(long j8) {
        long j9;
        if (this.f11482b.size() < 2) {
            return null;
        }
        long j10 = j8;
        long j11 = -1;
        long j12 = -1;
        long j13 = -1;
        long j14 = -1;
        boolean z8 = false;
        for (int size = this.f11482b.size() - 1; size >= 0; size--) {
            a aVar = this.f11482b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f11483a) | z8;
            if (size == 0) {
                j9 = j10 - aVar.f11486d;
                j10 = 0;
            } else {
                long j15 = j10;
                j10 -= aVar.f11485c;
                j9 = j15;
            }
            if (!zEquals || j10 == j9) {
                z8 = zEquals;
            } else {
                j14 = j9 - j10;
                j13 = j10;
                z8 = false;
            }
            if (size == 0) {
                j11 = j10;
                j12 = j9;
            }
        }
        if (j13 == -1 || j14 == -1 || j11 == -1 || j12 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j11, j12, this.f11481a, j13, j14);
    }
}
