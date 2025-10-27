package com.evernote.android.job;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: g, reason: collision with root package name */
    public static final c f4339g = c.EXPONENTIAL;

    /* renamed from: h, reason: collision with root package name */
    public static final f f4340h = f.ANY;

    /* renamed from: i, reason: collision with root package name */
    public static final e f4341i = new a();

    /* renamed from: j, reason: collision with root package name */
    public static final long f4342j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f4343k;

    /* renamed from: l, reason: collision with root package name */
    private static final o0.d f4344l;

    /* renamed from: a, reason: collision with root package name */
    private final d f4345a;

    /* renamed from: b, reason: collision with root package name */
    private int f4346b;

    /* renamed from: c, reason: collision with root package name */
    private long f4347c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4348d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4349e;

    /* renamed from: f, reason: collision with root package name */
    private long f4350f;

    static class a implements e {
        a() {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4351a;

        static {
            int[] iArr = new int[c.values().length];
            f4351a = iArr;
            try {
                iArr[c.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4351a[c.EXPONENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum c {
        LINEAR,
        EXPONENTIAL
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private int f4352a;

        /* renamed from: b, reason: collision with root package name */
        final String f4353b;

        /* renamed from: c, reason: collision with root package name */
        private long f4354c;

        /* renamed from: d, reason: collision with root package name */
        private long f4355d;

        /* renamed from: e, reason: collision with root package name */
        private long f4356e;

        /* renamed from: f, reason: collision with root package name */
        private c f4357f;

        /* renamed from: g, reason: collision with root package name */
        private long f4358g;

        /* renamed from: h, reason: collision with root package name */
        private long f4359h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f4360i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f4361j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f4362k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f4363l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f4364m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f4365n;

        /* renamed from: o, reason: collision with root package name */
        private f f4366o;

        /* renamed from: p, reason: collision with root package name */
        private String f4367p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f4368q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f4369r;

        /* renamed from: s, reason: collision with root package name */
        private Bundle f4370s;

        private d(Cursor cursor) {
            this.f4370s = Bundle.EMPTY;
            this.f4352a = cursor.getInt(cursor.getColumnIndex("_id"));
            this.f4353b = cursor.getString(cursor.getColumnIndex("tag"));
            this.f4354c = cursor.getLong(cursor.getColumnIndex("startMs"));
            this.f4355d = cursor.getLong(cursor.getColumnIndex("endMs"));
            this.f4356e = cursor.getLong(cursor.getColumnIndex("backoffMs"));
            try {
                this.f4357f = c.valueOf(cursor.getString(cursor.getColumnIndex("backoffPolicy")));
            } catch (Throwable th) {
                l.f4344l.f(th);
                this.f4357f = l.f4339g;
            }
            this.f4358g = cursor.getLong(cursor.getColumnIndex("intervalMs"));
            this.f4359h = cursor.getLong(cursor.getColumnIndex("flexMs"));
            this.f4360i = cursor.getInt(cursor.getColumnIndex("requirementsEnforced")) > 0;
            this.f4361j = cursor.getInt(cursor.getColumnIndex("requiresCharging")) > 0;
            this.f4362k = cursor.getInt(cursor.getColumnIndex("requiresDeviceIdle")) > 0;
            this.f4363l = cursor.getInt(cursor.getColumnIndex("requiresBatteryNotLow")) > 0;
            this.f4364m = cursor.getInt(cursor.getColumnIndex("requiresStorageNotLow")) > 0;
            this.f4365n = cursor.getInt(cursor.getColumnIndex("exact")) > 0;
            try {
                this.f4366o = f.valueOf(cursor.getString(cursor.getColumnIndex("networkType")));
            } catch (Throwable th2) {
                l.f4344l.f(th2);
                this.f4366o = l.f4340h;
            }
            this.f4367p = cursor.getString(cursor.getColumnIndex("extras"));
            this.f4369r = cursor.getInt(cursor.getColumnIndex("transient")) > 0;
        }

        /* synthetic */ d(Cursor cursor, a aVar) {
            this(cursor);
        }

        private d(d dVar) {
            this(dVar, false);
        }

        /* synthetic */ d(d dVar, a aVar) {
            this(dVar);
        }

        private d(d dVar, boolean z8) {
            this.f4370s = Bundle.EMPTY;
            this.f4352a = z8 ? -8765 : dVar.f4352a;
            this.f4353b = dVar.f4353b;
            this.f4354c = dVar.f4354c;
            this.f4355d = dVar.f4355d;
            this.f4356e = dVar.f4356e;
            this.f4357f = dVar.f4357f;
            this.f4358g = dVar.f4358g;
            this.f4359h = dVar.f4359h;
            this.f4360i = dVar.f4360i;
            this.f4361j = dVar.f4361j;
            this.f4362k = dVar.f4362k;
            this.f4363l = dVar.f4363l;
            this.f4364m = dVar.f4364m;
            this.f4365n = dVar.f4365n;
            this.f4366o = dVar.f4366o;
            this.f4367p = dVar.f4367p;
            this.f4368q = dVar.f4368q;
            this.f4369r = dVar.f4369r;
            this.f4370s = dVar.f4370s;
        }

        /* synthetic */ d(d dVar, boolean z8, a aVar) {
            this(dVar, z8);
        }

        public d(String str) {
            this.f4370s = Bundle.EMPTY;
            this.f4353b = (String) o0.f.e(str);
            this.f4352a = -8765;
            this.f4354c = -1L;
            this.f4355d = -1L;
            this.f4356e = 30000L;
            this.f4357f = l.f4339g;
            this.f4366o = l.f4340h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(ContentValues contentValues) {
            contentValues.put("_id", Integer.valueOf(this.f4352a));
            contentValues.put("tag", this.f4353b);
            contentValues.put("startMs", Long.valueOf(this.f4354c));
            contentValues.put("endMs", Long.valueOf(this.f4355d));
            contentValues.put("backoffMs", Long.valueOf(this.f4356e));
            contentValues.put("backoffPolicy", this.f4357f.toString());
            contentValues.put("intervalMs", Long.valueOf(this.f4358g));
            contentValues.put("flexMs", Long.valueOf(this.f4359h));
            contentValues.put("requirementsEnforced", Boolean.valueOf(this.f4360i));
            contentValues.put("requiresCharging", Boolean.valueOf(this.f4361j));
            contentValues.put("requiresDeviceIdle", Boolean.valueOf(this.f4362k));
            contentValues.put("requiresBatteryNotLow", Boolean.valueOf(this.f4363l));
            contentValues.put("requiresStorageNotLow", Boolean.valueOf(this.f4364m));
            contentValues.put("exact", Boolean.valueOf(this.f4365n));
            contentValues.put("networkType", this.f4366o.toString());
            if (!TextUtils.isEmpty(this.f4367p)) {
                contentValues.put("extras", this.f4367p);
            }
            contentValues.put("transient", Boolean.valueOf(this.f4369r));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && d.class == obj.getClass() && this.f4352a == ((d) obj).f4352a;
        }

        public int hashCode() {
            return this.f4352a;
        }

        public l s() {
            o0.f.e(this.f4353b);
            o0.f.d(this.f4356e, "backoffMs must be > 0");
            o0.f.f(this.f4357f);
            o0.f.f(this.f4366o);
            long j8 = this.f4358g;
            if (j8 > 0) {
                o0.f.a(j8, l.o(), Long.MAX_VALUE, "intervalMs");
                o0.f.a(this.f4359h, l.n(), this.f4358g, "flexMs");
                long j9 = this.f4358g;
                long j10 = l.f4342j;
                if (j9 < j10 || this.f4359h < l.f4343k) {
                    l.f4344l.l("AllowSmallerIntervals enabled, this will crash on Android N and later, interval %d (minimum is %d), flex %d (minimum is %d)", Long.valueOf(this.f4358g), Long.valueOf(j10), Long.valueOf(this.f4359h), Long.valueOf(l.f4343k));
                }
            }
            boolean z8 = this.f4365n;
            if (z8 && this.f4358g > 0) {
                throw new IllegalArgumentException("Can't call setExact() on a periodic job.");
            }
            if (z8 && this.f4354c != this.f4355d) {
                throw new IllegalArgumentException("Can't call setExecutionWindow() for an exact job.");
            }
            if (z8 && (this.f4360i || this.f4362k || this.f4361j || !l.f4340h.equals(this.f4366o) || this.f4363l || this.f4364m)) {
                throw new IllegalArgumentException("Can't require any condition for an exact job.");
            }
            long j11 = this.f4358g;
            if (j11 <= 0 && (this.f4354c == -1 || this.f4355d == -1)) {
                throw new IllegalArgumentException("You're trying to build a job with no constraints, this is not allowed.");
            }
            if (j11 > 0 && (this.f4354c != -1 || this.f4355d != -1)) {
                throw new IllegalArgumentException("Can't call setExecutionWindow() on a periodic job.");
            }
            if (j11 > 0 && (this.f4356e != 30000 || !l.f4339g.equals(this.f4357f))) {
                throw new IllegalArgumentException("A periodic job will not respect any back-off policy, so calling setBackoffCriteria() with setPeriodic() is an error.");
            }
            if (this.f4358g <= 0 && (this.f4354c > 3074457345618258602L || this.f4355d > 3074457345618258602L)) {
                l.f4344l.k("Attention: your execution window is too large. This could result in undesired behavior, see https://github.com/evernote/android-job/wiki/FAQ");
            }
            if (this.f4358g <= 0 && this.f4354c > TimeUnit.DAYS.toMillis(365L)) {
                l.f4344l.l("Warning: job with tag %s scheduled over a year in the future", this.f4353b);
            }
            int i8 = this.f4352a;
            if (i8 != -8765) {
                o0.f.b(i8, "id can't be negative");
            }
            d dVar = new d(this);
            if (this.f4352a == -8765) {
                int iN = h.r().q().n();
                dVar.f4352a = iN;
                o0.f.b(iN, "id can't be negative");
            }
            return new l(dVar, null);
        }

        public d u(long j8, long j9) {
            this.f4354c = o0.f.d(j8, "startInMs must be greater than 0");
            this.f4355d = o0.f.a(j9, j8, Long.MAX_VALUE, "endInMs");
            if (this.f4354c > 6148914691236517204L) {
                o0.d dVar = l.f4344l;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                dVar.i("startInMs reduced from %d days to %d days", Long.valueOf(timeUnit.toDays(this.f4354c)), Long.valueOf(timeUnit.toDays(6148914691236517204L)));
                this.f4354c = 6148914691236517204L;
            }
            if (this.f4355d > 6148914691236517204L) {
                o0.d dVar2 = l.f4344l;
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                dVar2.i("endInMs reduced from %d days to %d days", Long.valueOf(timeUnit2.toDays(this.f4355d)), Long.valueOf(timeUnit2.toDays(6148914691236517204L)));
                this.f4355d = 6148914691236517204L;
            }
            return this;
        }

        public d v(long j8) {
            return w(j8, j8);
        }

        public d w(long j8, long j9) {
            this.f4358g = o0.f.a(j8, l.o(), Long.MAX_VALUE, "intervalMs");
            this.f4359h = o0.f.a(j9, l.n(), this.f4358g, "flexMs");
            return this;
        }

        public d x(f fVar) {
            this.f4366o = fVar;
            return this;
        }

        public d y(boolean z8) {
            this.f4368q = z8;
            return this;
        }
    }

    public interface e {
    }

    public enum f {
        ANY,
        CONNECTED,
        UNMETERED,
        NOT_ROAMING,
        METERED
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f4342j = timeUnit.toMillis(15L);
        f4343k = timeUnit.toMillis(5L);
        f4344l = new o0.d("JobRequest");
    }

    private l(d dVar) {
        this.f4345a = dVar;
    }

    /* synthetic */ l(d dVar, a aVar) {
        this(dVar);
    }

    private static Context c() {
        return h.r().k();
    }

    static l d(Cursor cursor) {
        l lVarS = new d(cursor, (a) null).s();
        lVarS.f4346b = cursor.getInt(cursor.getColumnIndex("numFailures"));
        lVarS.f4347c = cursor.getLong(cursor.getColumnIndex("scheduledAt"));
        lVarS.f4348d = cursor.getInt(cursor.getColumnIndex("started")) > 0;
        lVarS.f4349e = cursor.getInt(cursor.getColumnIndex("flexSupport")) > 0;
        lVarS.f4350f = cursor.getLong(cursor.getColumnIndex("lastRun"));
        o0.f.b(lVarS.f4346b, "failure count can't be negative");
        o0.f.c(lVarS.f4347c, "scheduled at can't be negative");
        return lVarS;
    }

    static long n() {
        return com.evernote.android.job.d.e() ? TimeUnit.SECONDS.toMillis(30L) : f4343k;
    }

    static long o() {
        return com.evernote.android.job.d.e() ? TimeUnit.MINUTES.toMillis(1L) : f4342j;
    }

    public f A() {
        return this.f4345a.f4366o;
    }

    public boolean B() {
        return this.f4345a.f4360i;
    }

    public boolean C() {
        return this.f4345a.f4363l;
    }

    public boolean D() {
        return this.f4345a.f4361j;
    }

    public boolean E() {
        return this.f4345a.f4362k;
    }

    public boolean F() {
        return this.f4345a.f4364m;
    }

    l G(boolean z8, boolean z9) {
        l lVarS = new d(this.f4345a, z9, null).s();
        if (z8) {
            lVarS.f4346b = this.f4346b + 1;
        }
        try {
            lVarS.H();
        } catch (Exception e8) {
            f4344l.f(e8);
        }
        return lVarS;
    }

    public int H() {
        h.r().s(this);
        return m();
    }

    void I(boolean z8) {
        this.f4349e = z8;
    }

    void J(long j8) {
        this.f4347c = j8;
    }

    void K(boolean z8) {
        this.f4348d = z8;
        ContentValues contentValues = new ContentValues();
        contentValues.put("started", Boolean.valueOf(this.f4348d));
        h.r().q().t(this, contentValues);
    }

    ContentValues L() {
        ContentValues contentValues = new ContentValues();
        this.f4345a.t(contentValues);
        contentValues.put("numFailures", Integer.valueOf(this.f4346b));
        contentValues.put("scheduledAt", Long.valueOf(this.f4347c));
        contentValues.put("started", Boolean.valueOf(this.f4348d));
        contentValues.put("flexSupport", Boolean.valueOf(this.f4349e));
        contentValues.put("lastRun", Long.valueOf(this.f4350f));
        return contentValues;
    }

    void M(boolean z8, boolean z9) {
        ContentValues contentValues = new ContentValues();
        if (z8) {
            int i8 = this.f4346b + 1;
            this.f4346b = i8;
            contentValues.put("numFailures", Integer.valueOf(i8));
        }
        if (z9) {
            long jB = com.evernote.android.job.d.a().b();
            this.f4350f = jB;
            contentValues.put("lastRun", Long.valueOf(jB));
        }
        h.r().q().t(this, contentValues);
    }

    public d b() {
        long j8 = this.f4347c;
        h.r().b(m());
        d dVar = new d(this.f4345a, (a) null);
        this.f4348d = false;
        if (!w()) {
            long jB = com.evernote.android.job.d.a().b() - j8;
            dVar.u(Math.max(1L, q() - jB), Math.max(1L, h() - jB));
        }
        return dVar;
    }

    public long e() {
        return this.f4345a.f4356e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return this.f4345a.equals(((l) obj).f4345a);
    }

    long f() {
        long jE = 0;
        if (w()) {
            return 0L;
        }
        int i8 = b.f4351a[g().ordinal()];
        if (i8 == 1) {
            jE = this.f4346b * e();
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("not implemented");
            }
            if (this.f4346b != 0) {
                double dE = e();
                double dPow = Math.pow(2.0d, this.f4346b - 1);
                Double.isNaN(dE);
                jE = (long) (dE * dPow);
            }
        }
        return Math.min(jE, TimeUnit.HOURS.toMillis(5L));
    }

    public c g() {
        return this.f4345a.f4357f;
    }

    public long h() {
        return this.f4345a.f4355d;
    }

    public int hashCode() {
        return this.f4345a.hashCode();
    }

    public int i() {
        return this.f4346b;
    }

    public long j() {
        return this.f4345a.f4359h;
    }

    public long k() {
        return this.f4345a.f4358g;
    }

    com.evernote.android.job.c l() {
        return this.f4345a.f4365n ? com.evernote.android.job.c.V_14 : com.evernote.android.job.c.getDefault(c());
    }

    public int m() {
        return this.f4345a.f4352a;
    }

    public long p() {
        return this.f4347c;
    }

    public long q() {
        return this.f4345a.f4354c;
    }

    public String r() {
        return this.f4345a.f4353b;
    }

    public Bundle s() {
        return this.f4345a.f4370s;
    }

    public boolean t() {
        return D() || E() || C() || F() || A() != f4340h;
    }

    public String toString() {
        return "request{id=" + m() + ", tag=" + r() + ", transient=" + y() + '}';
    }

    public boolean u() {
        return this.f4345a.f4365n;
    }

    boolean v() {
        return this.f4349e;
    }

    public boolean w() {
        return k() > 0;
    }

    boolean x() {
        return this.f4348d;
    }

    public boolean y() {
        return this.f4345a.f4369r;
    }

    public boolean z() {
        return this.f4345a.f4368q;
    }
}
