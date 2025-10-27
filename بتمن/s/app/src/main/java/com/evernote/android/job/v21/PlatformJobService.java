package com.evernote.android.job.v21;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Bundle;
import com.evernote.android.job.h;
import com.evernote.android.job.j;
import com.evernote.android.job.l;
import o0.d;

@TargetApi(21)
/* loaded from: classes.dex */
public class PlatformJobService extends JobService {

    /* renamed from: g, reason: collision with root package name */
    private static final d f4396g = new d("PlatformJobService");

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ JobParameters f4397g;

        a(JobParameters jobParameters) {
            this.f4397g = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.a aVar = new j.a((Service) PlatformJobService.this, PlatformJobService.f4396g, this.f4397g.getJobId());
                l lVarM = aVar.m(true, false);
                if (lVarM != null) {
                    if (lVarM.y()) {
                        if (b.d(PlatformJobService.this, lVarM)) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                PlatformJobService.f4396g.c("PendingIntent for transient bundle is not null although running on O, using compat mode, request %s", lVarM);
                            }
                        } else if (Build.VERSION.SDK_INT < 26) {
                            PlatformJobService.f4396g.c("PendingIntent for transient job %s expired", lVarM);
                        }
                    }
                    aVar.q(lVarM);
                    aVar.g(lVarM, PlatformJobService.this.c(this.f4397g));
                }
            } finally {
                PlatformJobService.this.jobFinished(this.f4397g, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(26)
    public Bundle c(JobParameters jobParameters) {
        return Build.VERSION.SDK_INT >= 26 ? jobParameters.getTransientExtras() : Bundle.EMPTY;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        com.evernote.android.job.d.b().execute(new a(jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        com.evernote.android.job.b bVarL = h.g(this).l(jobParameters.getJobId());
        if (bVarL != null) {
            bVarL.a();
            f4396g.c("Called onStopJob for %s", bVarL);
        } else {
            f4396g.c("Called onStopJob, job %d not found", Integer.valueOf(jobParameters.getJobId()));
        }
        return false;
    }
}
