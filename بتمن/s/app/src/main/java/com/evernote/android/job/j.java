package com.evernote.android.job;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.evernote.android.job.b;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface j {

    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        private static final Object f4334e = new Object();

        /* renamed from: a, reason: collision with root package name */
        private final Context f4335a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4336b;

        /* renamed from: c, reason: collision with root package name */
        private final o0.d f4337c;

        /* renamed from: d, reason: collision with root package name */
        private final h f4338d;

        public a(Service service, o0.d dVar, int i8) {
            this((Context) service, dVar, i8);
        }

        a(Context context, o0.d dVar, int i8) {
            h hVarG;
            this.f4335a = context;
            this.f4336b = i8;
            this.f4337c = dVar;
            try {
                hVarG = h.g(context);
            } catch (i e8) {
                this.f4337c.f(e8);
                hVarG = null;
            }
            this.f4338d = hVarG;
        }

        private static long a(long j8, boolean z8) {
            if (z8) {
                return j8;
            }
            return Long.MAX_VALUE;
        }

        private static long b(long j8, long j9) {
            long j10 = j8 + j9;
            return a(j10, ((j9 ^ j8) < 0) | ((j8 ^ j10) >= 0));
        }

        private static long c(long j8, long j9) {
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(j8 ^ (-1)) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros((-1) ^ j9);
            if (iNumberOfLeadingZeros > 65) {
                return j8 * j9;
            }
            boolean z8 = true;
            long jA = a(a(j8 * j9, iNumberOfLeadingZeros >= 64), (j8 >= 0) | (j9 != Long.MIN_VALUE));
            if (j8 != 0 && jA / j8 != j9) {
                z8 = false;
            }
            return a(jA, z8);
        }

        static void d(Context context, int i8) {
            for (c cVar : c.values()) {
                if (cVar.isSupported(context)) {
                    try {
                        cVar.getProxy(context).c(i8);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        private void e(boolean z8) {
            if (z8) {
                d(this.f4335a, this.f4336b);
            }
        }

        public static boolean f(Intent intent) {
            return o.c(intent);
        }

        public static long h(l lVar) {
            return b(o(lVar), (j(lVar) - o(lVar)) / 2);
        }

        public static long i(l lVar) {
            return b(p(lVar), (l(lVar) - p(lVar)) / 2);
        }

        public static long j(l lVar) {
            return k(lVar, false);
        }

        public static long k(l lVar, boolean z8) {
            long jF = lVar.i() > 0 ? lVar.f() : lVar.h();
            return (z8 && lVar.B() && lVar.t()) ? c(jF, 100L) : jF;
        }

        public static long l(l lVar) {
            return lVar.k();
        }

        public static int n(l lVar) {
            return lVar.i();
        }

        public static long o(l lVar) {
            return lVar.i() > 0 ? lVar.f() : lVar.q();
        }

        public static long p(l lVar) {
            return Math.max(1L, lVar.k() - lVar.j());
        }

        public static ComponentName r(Context context, Intent intent) {
            return o.e(context, intent);
        }

        public b.c g(l lVar, Bundle bundle) {
            String str;
            long jCurrentTimeMillis = System.currentTimeMillis() - lVar.p();
            if (lVar.w()) {
                str = String.format(Locale.US, "interval %s, flex %s", o0.g.d(lVar.k()), o0.g.d(lVar.j()));
            } else if (lVar.l().supportsExecutionWindow()) {
                str = String.format(Locale.US, "start %s, end %s", o0.g.d(o(lVar)), o0.g.d(j(lVar)));
            } else {
                str = "delay " + o0.g.d(h(lVar));
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.f4337c.k("Running JobRequest on a main thread, this could cause stutter or ANR in your app.");
            }
            this.f4337c.c("Run job, %s, waited %s, %s", lVar, o0.g.d(jCurrentTimeMillis), str);
            g gVarN = this.f4338d.n();
            b bVar = null;
            try {
                try {
                    b bVarB = this.f4338d.m().b(lVar.r());
                    if (!lVar.w()) {
                        lVar.K(true);
                    }
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    Future<b.c> futureD = gVarN.d(this.f4335a, lVar, bVarB, bundle);
                    if (futureD == null) {
                        b.c cVar = b.c.FAILURE;
                        if (bVarB == null || !lVar.w()) {
                            this.f4338d.q().p(lVar);
                        } else if (lVar.v() && !bVarB.g()) {
                            this.f4338d.q().p(lVar);
                            lVar.G(false, false);
                        }
                        return cVar;
                    }
                    b.c cVar2 = futureD.get();
                    this.f4337c.c("Finished job, %s %s", lVar, cVar2);
                    if (bVarB == null || !lVar.w()) {
                        this.f4338d.q().p(lVar);
                    } else if (lVar.v() && !bVarB.g()) {
                        this.f4338d.q().p(lVar);
                        lVar.G(false, false);
                    }
                    return cVar2;
                } catch (InterruptedException | ExecutionException e8) {
                    this.f4337c.f(e8);
                    if (0 != 0) {
                        bVar.a();
                        this.f4337c.e("Canceled %s", lVar);
                    }
                    b.c cVar3 = b.c.FAILURE;
                    if (0 == 0 || !lVar.w()) {
                        this.f4338d.q().p(lVar);
                    } else if (lVar.v() && !bVar.g()) {
                        this.f4338d.q().p(lVar);
                        lVar.G(false, false);
                    }
                    return cVar3;
                }
            } catch (Throwable th) {
                if (0 == 0 || !lVar.w()) {
                    this.f4338d.q().p(lVar);
                } else if (lVar.v() && !bVar.g()) {
                    this.f4338d.q().p(lVar);
                    lVar.G(false, false);
                }
                throw th;
            }
        }

        public l m(boolean z8, boolean z9) {
            synchronized (f4334e) {
                h hVar = this.f4338d;
                if (hVar == null) {
                    return null;
                }
                l lVarP = hVar.p(this.f4336b, true);
                b bVarL = this.f4338d.l(this.f4336b);
                boolean z10 = lVarP != null && lVarP.w();
                if (bVarL != null && !bVarL.h()) {
                    this.f4337c.c("Job %d is already running, %s", Integer.valueOf(this.f4336b), lVarP);
                    return null;
                }
                if (bVarL != null && !z10) {
                    this.f4337c.c("Job %d already finished, %s", Integer.valueOf(this.f4336b), lVarP);
                    e(z8);
                    return null;
                }
                if (bVarL != null && System.currentTimeMillis() - bVarL.d() < 2000) {
                    this.f4337c.c("Job %d is periodic and just finished, %s", Integer.valueOf(this.f4336b), lVarP);
                    return null;
                }
                if (lVarP != null && lVarP.x()) {
                    this.f4337c.c("Request %d already started, %s", Integer.valueOf(this.f4336b), lVarP);
                    return null;
                }
                if (lVarP != null && this.f4338d.n().h(lVarP)) {
                    this.f4337c.c("Request %d is in the queue to start, %s", Integer.valueOf(this.f4336b), lVarP);
                    return null;
                }
                if (lVarP == null) {
                    this.f4337c.c("Request for ID %d was null", Integer.valueOf(this.f4336b));
                    e(z8);
                    return null;
                }
                if (z9) {
                    q(lVarP);
                }
                return lVarP;
            }
        }

        public void q(l lVar) {
            this.f4338d.n().j(lVar);
        }
    }

    boolean a(l lVar);

    void b(l lVar);

    void c(int i8);

    void d(l lVar);

    void e(l lVar);
}
