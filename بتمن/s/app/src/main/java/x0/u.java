package x0;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p2.m0;

/* loaded from: classes.dex */
final class u {

    /* renamed from: a, reason: collision with root package name */
    private final a f18574a;

    /* renamed from: b, reason: collision with root package name */
    private int f18575b;

    /* renamed from: c, reason: collision with root package name */
    private long f18576c;

    /* renamed from: d, reason: collision with root package name */
    private long f18577d;

    /* renamed from: e, reason: collision with root package name */
    private long f18578e;

    /* renamed from: f, reason: collision with root package name */
    private long f18579f;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final AudioTrack f18580a;

        /* renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f18581b = new AudioTimestamp();

        /* renamed from: c, reason: collision with root package name */
        private long f18582c;

        /* renamed from: d, reason: collision with root package name */
        private long f18583d;

        /* renamed from: e, reason: collision with root package name */
        private long f18584e;

        public a(AudioTrack audioTrack) {
            this.f18580a = audioTrack;
        }

        public long a() {
            return this.f18584e;
        }

        public long b() {
            return this.f18581b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f18580a.getTimestamp(this.f18581b);
            if (timestamp) {
                long j8 = this.f18581b.framePosition;
                if (this.f18583d > j8) {
                    this.f18582c++;
                }
                this.f18583d = j8;
                this.f18584e = j8 + (this.f18582c << 32);
            }
            return timestamp;
        }
    }

    public u(AudioTrack audioTrack) {
        if (m0.f15859a >= 19) {
            this.f18574a = new a(audioTrack);
            g();
        } else {
            this.f18574a = null;
            h(3);
        }
    }

    private void h(int i8) {
        this.f18575b = i8;
        long j8 = 10000;
        if (i8 == 0) {
            this.f18578e = 0L;
            this.f18579f = -1L;
            this.f18576c = System.nanoTime() / 1000;
        } else if (i8 != 1) {
            if (i8 == 2 || i8 == 3) {
                j8 = 10000000;
            } else {
                if (i8 != 4) {
                    throw new IllegalStateException();
                }
                j8 = 500000;
            }
        }
        this.f18577d = j8;
    }

    public void a() {
        if (this.f18575b == 4) {
            g();
        }
    }

    @TargetApi(19)
    public long b() {
        a aVar = this.f18574a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    @TargetApi(19)
    public long c() {
        a aVar = this.f18574a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        return this.f18575b == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    @android.annotation.TargetApi(19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(long r8) {
        /*
            r7 = this;
            x0.u$a r0 = r7.f18574a
            r1 = 0
            if (r0 == 0) goto L71
            long r2 = r7.f18578e
            long r2 = r8 - r2
            long r4 = r7.f18577d
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L10
            goto L71
        L10:
            r7.f18578e = r8
            boolean r0 = r0.c()
            int r2 = r7.f18575b
            r3 = 3
            r4 = 1
            if (r2 == 0) goto L49
            r8 = 2
            if (r2 == r4) goto L33
            if (r2 == r8) goto L30
            if (r2 == r3) goto L2d
            r8 = 4
            if (r2 != r8) goto L27
            goto L70
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L2d:
            if (r0 == 0) goto L70
            goto L45
        L30:
            if (r0 != 0) goto L70
            goto L45
        L33:
            if (r0 == 0) goto L45
            x0.u$a r9 = r7.f18574a
            long r1 = r9.a()
            long r3 = r7.f18579f
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 <= 0) goto L70
            r7.h(r8)
            goto L70
        L45:
            r7.g()
            goto L70
        L49:
            if (r0 == 0) goto L63
            x0.u$a r8 = r7.f18574a
            long r8 = r8.b()
            long r2 = r7.f18576c
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 < 0) goto L71
            x0.u$a r8 = r7.f18574a
            long r8 = r8.a()
            r7.f18579f = r8
            r7.h(r4)
            goto L70
        L63:
            long r1 = r7.f18576c
            long r8 = r8 - r1
            r1 = 500000(0x7a120, double:2.47033E-318)
            int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r4 <= 0) goto L70
            r7.h(r3)
        L70:
            r1 = r0
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.u.e(long):boolean");
    }

    public void f() {
        h(4);
    }

    public void g() {
        if (this.f18574a != null) {
            h(0);
        }
    }
}
