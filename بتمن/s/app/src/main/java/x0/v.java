package x0;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p2.m0;

/* loaded from: classes.dex */
final class v {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;

    /* renamed from: a, reason: collision with root package name */
    private final a f18585a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f18586b;

    /* renamed from: c, reason: collision with root package name */
    private AudioTrack f18587c;

    /* renamed from: d, reason: collision with root package name */
    private int f18588d;

    /* renamed from: e, reason: collision with root package name */
    private int f18589e;

    /* renamed from: f, reason: collision with root package name */
    private u f18590f;

    /* renamed from: g, reason: collision with root package name */
    private int f18591g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f18592h;

    /* renamed from: i, reason: collision with root package name */
    private long f18593i;

    /* renamed from: j, reason: collision with root package name */
    private float f18594j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18595k;

    /* renamed from: l, reason: collision with root package name */
    private long f18596l;

    /* renamed from: m, reason: collision with root package name */
    private long f18597m;

    /* renamed from: n, reason: collision with root package name */
    private Method f18598n;

    /* renamed from: o, reason: collision with root package name */
    private long f18599o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18600p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18601q;

    /* renamed from: r, reason: collision with root package name */
    private long f18602r;

    /* renamed from: s, reason: collision with root package name */
    private long f18603s;

    /* renamed from: t, reason: collision with root package name */
    private long f18604t;

    /* renamed from: u, reason: collision with root package name */
    private long f18605u;

    /* renamed from: v, reason: collision with root package name */
    private int f18606v;

    /* renamed from: w, reason: collision with root package name */
    private int f18607w;

    /* renamed from: x, reason: collision with root package name */
    private long f18608x;

    /* renamed from: y, reason: collision with root package name */
    private long f18609y;

    /* renamed from: z, reason: collision with root package name */
    private long f18610z;

    public interface a {
        void a(long j8);

        void b(int i8, long j8);

        void c(long j8);

        void d(long j8, long j9, long j10, long j11);

        void e(long j8, long j9, long j10, long j11);
    }

    public v(a aVar) {
        this.f18585a = (a) p2.a.e(aVar);
        if (m0.f15859a >= 18) {
            try {
                this.f18598n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f18586b = new long[10];
    }

    private boolean a() {
        return this.f18592h && ((AudioTrack) p2.a.e(this.f18587c)).getPlayState() == 2 && e() == 0;
    }

    private long b(long j8) {
        return (j8 * 1000000) / this.f18591g;
    }

    private long e() {
        AudioTrack audioTrack = (AudioTrack) p2.a.e(this.f18587c);
        if (this.f18608x != -9223372036854775807L) {
            return Math.min(this.A, this.f18610z + ((((SystemClock.elapsedRealtime() * 1000) - this.f18608x) * this.f18591g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack.getPlaybackHeadPosition();
        if (this.f18592h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f18605u = this.f18603s;
            }
            playbackHeadPosition += this.f18605u;
        }
        if (m0.f15859a <= 29) {
            if (playbackHeadPosition == 0 && this.f18603s > 0 && playState == 3) {
                if (this.f18609y == -9223372036854775807L) {
                    this.f18609y = SystemClock.elapsedRealtime();
                }
                return this.f18603s;
            }
            this.f18609y = -9223372036854775807L;
        }
        if (this.f18603s > playbackHeadPosition) {
            this.f18604t++;
        }
        this.f18603s = playbackHeadPosition;
        return playbackHeadPosition + (this.f18604t << 32);
    }

    private long f() {
        return b(e());
    }

    private void l(long j8, long j9) {
        u uVar = (u) p2.a.e(this.f18590f);
        if (uVar.e(j8)) {
            long jC = uVar.c();
            long jB = uVar.b();
            if (Math.abs(jC - j8) > 5000000) {
                this.f18585a.e(jB, jC, j8, j9);
            } else {
                if (Math.abs(b(jB) - j9) <= 5000000) {
                    uVar.a();
                    return;
                }
                this.f18585a.d(jB, jC, j8, j9);
            }
            uVar.f();
        }
    }

    private void m() {
        long jF = f();
        if (jF == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f18597m >= 30000) {
            long[] jArr = this.f18586b;
            int i8 = this.f18606v;
            jArr[i8] = jF - jNanoTime;
            this.f18606v = (i8 + 1) % 10;
            int i9 = this.f18607w;
            if (i9 < 10) {
                this.f18607w = i9 + 1;
            }
            this.f18597m = jNanoTime;
            this.f18596l = 0L;
            int i10 = 0;
            while (true) {
                int i11 = this.f18607w;
                if (i10 >= i11) {
                    break;
                }
                this.f18596l += this.f18586b[i10] / i11;
                i10++;
            }
        }
        if (this.f18592h) {
            return;
        }
        l(jNanoTime, jF);
        n(jNanoTime);
    }

    private void n(long j8) {
        Method method;
        if (!this.f18601q || (method = this.f18598n) == null || j8 - this.f18602r < 500000) {
            return;
        }
        try {
            long jIntValue = (((Integer) m0.j((Integer) method.invoke(p2.a.e(this.f18587c), new Object[0]))).intValue() * 1000) - this.f18593i;
            this.f18599o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f18599o = jMax;
            if (jMax > 5000000) {
                this.f18585a.c(jMax);
                this.f18599o = 0L;
            }
        } catch (Exception unused) {
            this.f18598n = null;
        }
        this.f18602r = j8;
    }

    private static boolean o(int i8) {
        return m0.f15859a < 23 && (i8 == 5 || i8 == 6);
    }

    private void r() {
        this.f18596l = 0L;
        this.f18607w = 0;
        this.f18606v = 0;
        this.f18597m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.f18595k = false;
    }

    public int c(long j8) {
        return this.f18589e - ((int) (j8 - (e() * this.f18588d)));
    }

    public long d(boolean z8) {
        long jF;
        if (((AudioTrack) p2.a.e(this.f18587c)).getPlayState() == 3) {
            m();
        }
        long jNanoTime = System.nanoTime() / 1000;
        u uVar = (u) p2.a.e(this.f18590f);
        boolean zD = uVar.d();
        if (zD) {
            jF = b(uVar.b()) + m0.Z(jNanoTime - uVar.c(), this.f18594j);
        } else {
            jF = this.f18607w == 0 ? f() : this.f18596l + jNanoTime;
            if (!z8) {
                jF = Math.max(0L, jF - this.f18599o);
            }
        }
        if (this.D != zD) {
            this.F = this.C;
            this.E = this.B;
        }
        long j8 = jNanoTime - this.F;
        if (j8 < 1000000) {
            long jZ = this.E + m0.Z(j8, this.f18594j);
            long j9 = (j8 * 1000) / 1000000;
            jF = ((jF * j9) + ((1000 - j9) * jZ)) / 1000;
        }
        if (!this.f18595k) {
            long j10 = this.B;
            if (jF > j10) {
                this.f18595k = true;
                this.f18585a.a(System.currentTimeMillis() - m0.Y0(m0.e0(m0.Y0(jF - j10), this.f18594j)));
            }
        }
        this.C = jNanoTime;
        this.B = jF;
        this.D = zD;
        return jF;
    }

    public void g(long j8) {
        this.f18610z = e();
        this.f18608x = SystemClock.elapsedRealtime() * 1000;
        this.A = j8;
    }

    public boolean h(long j8) {
        return j8 > e() || a();
    }

    public boolean i() {
        return ((AudioTrack) p2.a.e(this.f18587c)).getPlayState() == 3;
    }

    public boolean j(long j8) {
        return this.f18609y != -9223372036854775807L && j8 > 0 && SystemClock.elapsedRealtime() - this.f18609y >= 200;
    }

    public boolean k(long j8) {
        int playState = ((AudioTrack) p2.a.e(this.f18587c)).getPlayState();
        if (this.f18592h) {
            if (playState == 2) {
                this.f18600p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z8 = this.f18600p;
        boolean zH = h(j8);
        this.f18600p = zH;
        if (z8 && !zH && playState != 1) {
            this.f18585a.b(this.f18589e, m0.Y0(this.f18593i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f18608x != -9223372036854775807L) {
            return false;
        }
        ((u) p2.a.e(this.f18590f)).g();
        return true;
    }

    public void q() {
        r();
        this.f18587c = null;
        this.f18590f = null;
    }

    public void s(AudioTrack audioTrack, boolean z8, int i8, int i9, int i10) {
        this.f18587c = audioTrack;
        this.f18588d = i9;
        this.f18589e = i10;
        this.f18590f = new u(audioTrack);
        this.f18591g = audioTrack.getSampleRate();
        this.f18592h = z8 && o(i8);
        boolean zT0 = m0.t0(i8);
        this.f18601q = zT0;
        this.f18593i = zT0 ? b(i10 / i9) : -9223372036854775807L;
        this.f18603s = 0L;
        this.f18604t = 0L;
        this.f18605u = 0L;
        this.f18600p = false;
        this.f18608x = -9223372036854775807L;
        this.f18609y = -9223372036854775807L;
        this.f18602r = 0L;
        this.f18599o = 0L;
        this.f18594j = 1.0f;
    }

    public void t(float f8) {
        this.f18594j = f8;
        u uVar = this.f18590f;
        if (uVar != null) {
            uVar.g();
        }
    }

    public void u() {
        ((u) p2.a.e(this.f18590f)).g();
    }
}
