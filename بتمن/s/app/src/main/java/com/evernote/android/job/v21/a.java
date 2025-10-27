package com.evernote.android.job.v21;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.evernote.android.job.j;
import com.evernote.android.job.k;
import com.evernote.android.job.l;
import java.util.Iterator;
import java.util.List;
import o0.d;
import o0.g;

@TargetApi(21)
/* loaded from: classes.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f4399a;

    /* renamed from: b, reason: collision with root package name */
    protected final d f4400b;

    /* renamed from: com.evernote.android.job.v21.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0069a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4401a;

        static {
            int[] iArr = new int[l.f.values().length];
            f4401a = iArr;
            try {
                iArr[l.f.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4401a[l.f.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4401a[l.f.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4401a[l.f.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4401a[l.f.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public a(Context context) {
        this(context, "JobProxy21");
    }

    protected a(Context context, String str) {
        this.f4399a = context;
        this.f4400b = new d(str);
    }

    protected static String m(int i8) {
        return i8 == 1 ? "success" : "failure";
    }

    @Override // com.evernote.android.job.j
    public boolean a(l lVar) {
        try {
            List<JobInfo> allPendingJobs = j().getAllPendingJobs();
            if (allPendingJobs != null && !allPendingJobs.isEmpty()) {
                Iterator<JobInfo> it = allPendingJobs.iterator();
                while (it.hasNext()) {
                    if (k(it.next(), lVar)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e8) {
            this.f4400b.f(e8);
            return false;
        }
    }

    @Override // com.evernote.android.job.j
    public void b(l lVar) {
        long jK = lVar.k();
        long j8 = lVar.j();
        int iL = l(i(g(lVar, true), jK, j8).build());
        if (iL == -123) {
            iL = l(i(g(lVar, false), jK, j8).build());
        }
        this.f4400b.c("Schedule periodic jobInfo %s, %s, interval %s, flex %s", m(iL), lVar, g.d(jK), g.d(j8));
    }

    @Override // com.evernote.android.job.j
    public void c(int i8) {
        try {
            j().cancel(i8);
        } catch (Exception e8) {
            this.f4400b.f(e8);
        }
        b.a(this.f4399a, i8, null);
    }

    @Override // com.evernote.android.job.j
    public void d(l lVar) {
        long jP = j.a.p(lVar);
        long jL = j.a.l(lVar);
        int iL = l(h(g(lVar, true), jP, jL).build());
        if (iL == -123) {
            iL = l(h(g(lVar, false), jP, jL).build());
        }
        this.f4400b.c("Schedule periodic (flex support) jobInfo %s, %s, start %s, end %s, flex %s", m(iL), lVar, g.d(jP), g.d(jL), g.d(lVar.j()));
    }

    @Override // com.evernote.android.job.j
    public void e(l lVar) {
        long jO = j.a.o(lVar);
        long jK = j.a.k(lVar, true);
        int iL = l(h(g(lVar, true), jO, jK).build());
        if (iL == -123) {
            iL = l(h(g(lVar, false), jO, jK).build());
        }
        this.f4400b.c("Schedule one-off jobInfo %s, %s, start %s, end %s (from now), reschedule count %d", m(iL), lVar, g.d(jO), g.d(j.a.k(lVar, false)), Integer.valueOf(j.a.n(lVar)));
    }

    protected int f(l.f fVar) {
        int i8 = C0069a.f4401a[fVar.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 3 || i8 == 4) {
            return 2;
        }
        if (i8 == 5) {
            return 1;
        }
        throw new IllegalStateException("not implemented");
    }

    protected JobInfo.Builder g(l lVar, boolean z8) {
        return n(lVar, new JobInfo.Builder(lVar.m(), new ComponentName(this.f4399a, (Class<?>) PlatformJobService.class)).setRequiresCharging(lVar.D()).setRequiresDeviceIdle(lVar.E()).setRequiredNetworkType(f(lVar.A())).setPersisted(z8 && !lVar.y() && g.a(this.f4399a)));
    }

    protected JobInfo.Builder h(JobInfo.Builder builder, long j8, long j9) {
        return builder.setMinimumLatency(j8).setOverrideDeadline(j9);
    }

    protected JobInfo.Builder i(JobInfo.Builder builder, long j8, long j9) {
        return builder.setPeriodic(j8);
    }

    protected final JobScheduler j() {
        return (JobScheduler) this.f4399a.getSystemService("jobscheduler");
    }

    protected boolean k(JobInfo jobInfo, l lVar) {
        if (jobInfo != null && jobInfo.getId() == lVar.m()) {
            return !lVar.y() || b.b(this.f4399a, lVar.m());
        }
        return false;
    }

    protected final int l(JobInfo jobInfo) {
        JobScheduler jobSchedulerJ = j();
        if (jobSchedulerJ == null) {
            throw new k("JobScheduler is null");
        }
        try {
            return jobSchedulerJ.schedule(jobInfo);
        } catch (IllegalArgumentException e8) {
            this.f4400b.f(e8);
            String message = e8.getMessage();
            if (message != null && message.contains("RECEIVE_BOOT_COMPLETED")) {
                return -123;
            }
            if (message == null || !message.contains("No such service ComponentInfo")) {
                throw e8;
            }
            throw new k(e8);
        } catch (NullPointerException e9) {
            this.f4400b.f(e9);
            throw new k(e9);
        }
    }

    protected JobInfo.Builder n(l lVar, JobInfo.Builder builder) {
        if (lVar.y()) {
            b.c(this.f4399a, lVar);
        }
        return builder;
    }
}
