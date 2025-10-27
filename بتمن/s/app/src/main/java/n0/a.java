package n0;

import android.content.Context;
import com.evernote.android.job.gcm.PlatformGcmService;
import com.evernote.android.job.j;
import com.evernote.android.job.k;
import com.evernote.android.job.l;
import com.google.android.gms.gcm.GcmNetworkManager;
import com.google.android.gms.gcm.OneoffTask;
import com.google.android.gms.gcm.PeriodicTask;
import com.google.android.gms.gcm.Task;
import o0.d;
import o0.g;

/* loaded from: classes.dex */
public class a implements j {

    /* renamed from: c, reason: collision with root package name */
    private static final d f14831c = new d("JobProxyGcm");

    /* renamed from: a, reason: collision with root package name */
    private final Context f14832a;

    /* renamed from: b, reason: collision with root package name */
    private final GcmNetworkManager f14833b;

    /* renamed from: n0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0180a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14834a;

        static {
            int[] iArr = new int[l.f.values().length];
            f14834a = iArr;
            try {
                iArr[l.f.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14834a[l.f.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14834a[l.f.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14834a[l.f.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(Context context) {
        this.f14832a = context;
        this.f14833b = GcmNetworkManager.b(context);
    }

    private void j(Task task) {
        try {
            this.f14833b.c(task);
        } catch (IllegalArgumentException e8) {
            if (e8.getMessage() != null && e8.getMessage().startsWith("The GcmTaskService class you provided")) {
                throw new k(e8);
            }
            throw e8;
        }
    }

    @Override // com.evernote.android.job.j
    public boolean a(l lVar) {
        return true;
    }

    @Override // com.evernote.android.job.j
    public void b(l lVar) {
        j(((PeriodicTask.Builder) i(new PeriodicTask.Builder(), lVar)).l(lVar.k() / 1000).k(lVar.j() / 1000).i());
        f14831c.c("Scheduled PeriodicTask, %s, interval %s, flex %s", lVar, g.d(lVar.k()), g.d(lVar.j()));
    }

    @Override // com.evernote.android.job.j
    public void c(int i8) {
        this.f14833b.a(g(i8), PlatformGcmService.class);
    }

    @Override // com.evernote.android.job.j
    public void d(l lVar) {
        d dVar = f14831c;
        dVar.k("plantPeriodicFlexSupport called although flex is supported");
        long jP = j.a.p(lVar);
        long jL = j.a.l(lVar);
        j(((OneoffTask.Builder) i(new OneoffTask.Builder(), lVar)).j(jP / 1000, jL / 1000).i());
        dVar.c("Scheduled periodic (flex support), %s, start %s, end %s, flex %s", lVar, g.d(jP), g.d(jL), g.d(lVar.j()));
    }

    @Override // com.evernote.android.job.j
    public void e(l lVar) {
        long jO = j.a.o(lVar);
        long j8 = jO / 1000;
        long j9 = j.a.j(lVar);
        j(((OneoffTask.Builder) i(new OneoffTask.Builder(), lVar)).j(j8, Math.max(j9 / 1000, 1 + j8)).i());
        f14831c.c("Scheduled OneoffTask, %s, start %s, end %s (from now), reschedule count %d", lVar, g.d(jO), g.d(j9), Integer.valueOf(j.a.n(lVar)));
    }

    protected int f(l.f fVar) {
        int i8 = C0180a.f14834a[fVar.ordinal()];
        if (i8 == 1) {
            return 2;
        }
        if (i8 == 2) {
            return 0;
        }
        if (i8 == 3 || i8 == 4) {
            return 1;
        }
        throw new IllegalStateException("not implemented");
    }

    protected String g(int i8) {
        return String.valueOf(i8);
    }

    protected String h(l lVar) {
        return g(lVar.m());
    }

    protected <T extends Task.Builder> T i(T t8, l lVar) {
        t8.g(h(lVar)).f(PlatformGcmService.class).h(true).d(f(lVar.A())).c(g.a(this.f14832a)).e(lVar.D()).b(lVar.s());
        return t8;
    }
}
