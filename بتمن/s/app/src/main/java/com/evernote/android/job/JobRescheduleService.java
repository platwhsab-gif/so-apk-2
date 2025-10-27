package com.evernote.android.job;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class JobRescheduleService extends androidx.core.app.g {

    /* renamed from: p, reason: collision with root package name */
    private static final o0.d f4284p = new o0.d("JobRescheduleService", false);

    /* renamed from: q, reason: collision with root package name */
    static CountDownLatch f4285q;

    static void k(Context context) {
        try {
            androidx.core.app.g.d(context, JobRescheduleService.class, 2147480000, new Intent());
            f4285q = new CountDownLatch(1);
        } catch (Exception e8) {
            f4284p.f(e8);
        }
    }

    @Override // androidx.core.app.g
    protected void g(Intent intent) {
        try {
            o0.d dVar = f4284p;
            dVar.b("Reschedule service started");
            SystemClock.sleep(d.d());
            try {
                h hVarG = h.g(this);
                Set<l> setH = hVarG.h(null, true, true);
                dVar.c("Reschedule %d jobs of %d jobs", Integer.valueOf(j(hVarG, setH)), Integer.valueOf(setH.size()));
            } catch (i unused) {
                if (f4285q != null) {
                    f4285q.countDown();
                }
            }
        } finally {
            CountDownLatch countDownLatch = f4285q;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    int j(h hVar, Collection<l> collection) {
        int i8 = 0;
        boolean z8 = false;
        for (l lVar : collection) {
            if (lVar.x() ? hVar.l(lVar.m()) == null : !hVar.o(lVar.l()).a(lVar)) {
                try {
                    lVar.b().s().H();
                } catch (Exception e8) {
                    if (!z8) {
                        f4284p.f(e8);
                        z8 = true;
                    }
                }
                i8++;
            }
        }
        return i8;
    }
}
