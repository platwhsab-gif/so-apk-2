package com.evernote.android.job;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.evernote.android.job.e;
import com.evernote.android.job.j;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    private static final o0.d f4328e = new o0.d("JobManager");

    /* renamed from: f, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile h f4329f;

    /* renamed from: a, reason: collision with root package name */
    private final Context f4330a;

    /* renamed from: c, reason: collision with root package name */
    private final m f4332c;

    /* renamed from: b, reason: collision with root package name */
    private final f f4331b = new f();

    /* renamed from: d, reason: collision with root package name */
    private final g f4333d = new g();

    private h(Context context) {
        this.f4330a = context;
        this.f4332c = new m(context);
        if (d.j()) {
            return;
        }
        JobRescheduleService.k(context);
    }

    private synchronized int d(String str) {
        int i8;
        i8 = 0;
        Iterator<l> it = h(str, true, false).iterator();
        while (it.hasNext()) {
            if (f(it.next())) {
                i8++;
            }
        }
        Iterator<b> it2 = (TextUtils.isEmpty(str) ? i() : j(str)).iterator();
        while (it2.hasNext()) {
            if (e(it2.next())) {
                i8++;
            }
        }
        return i8;
    }

    private boolean e(b bVar) {
        if (bVar == null || !bVar.b(true)) {
            return false;
        }
        f4328e.i("Cancel running %s", bVar);
        return true;
    }

    private boolean f(l lVar) {
        if (lVar == null) {
            return false;
        }
        f4328e.i("Found pending job %s, canceling", lVar);
        o(lVar.l()).c(lVar.m());
        q().p(lVar);
        lVar.J(0L);
        return true;
    }

    public static h g(Context context) throws i {
        if (f4329f == null) {
            synchronized (h.class) {
                if (f4329f == null) {
                    o0.f.g(context, "Context cannot be null");
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c cVar = c.getDefault(context);
                    if (cVar == c.V_14 && !cVar.isSupported(context)) {
                        throw new i("All APIs are disabled, cannot schedule any job");
                    }
                    f4329f = new h(context);
                    if (!o0.g.c(context)) {
                        f4328e.k("No wake lock permission");
                    }
                    if (!o0.g.a(context)) {
                        f4328e.k("No boot permission");
                    }
                    u(context);
                }
            }
        }
        return f4329f;
    }

    public static h r() {
        if (f4329f == null) {
            synchronized (h.class) {
                if (f4329f == null) {
                    throw new IllegalStateException("You need to call create() at least once to create the singleton");
                }
            }
        }
        return f4329f;
    }

    private void t(l lVar, c cVar, boolean z8, boolean z9) {
        j jVarO = o(cVar);
        if (!z8) {
            jVarO.e(lVar);
        } else if (z9) {
            jVarO.d(lVar);
        } else {
            jVarO.b(lVar);
        }
    }

    private static void u(Context context) {
        List<ResolveInfo> listEmptyList;
        String packageName = context.getPackageName();
        Intent intent = new Intent("com.evernote.android.job.ADD_JOB_CREATOR");
        intent.setPackage(packageName);
        try {
            listEmptyList = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        } catch (Exception unused) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<ResolveInfo> it = listEmptyList.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && !activityInfo.exported && packageName.equals(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                try {
                    ((e.a) Class.forName(activityInfo.name).newInstance()).a(context, f4329f);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public void a(e eVar) {
        this.f4331b.a(eVar);
    }

    public boolean b(int i8) {
        boolean zF = f(p(i8, true)) | e(l(i8));
        j.a.d(this.f4330a, i8);
        return zF;
    }

    public int c(String str) {
        return d(str);
    }

    Set<l> h(String str, boolean z8, boolean z9) {
        Set<l> setJ = this.f4332c.j(str, z8);
        if (z9) {
            Iterator<l> it = setJ.iterator();
            while (it.hasNext()) {
                l next = it.next();
                if (next.y() && !next.l().getProxy(this.f4330a).a(next)) {
                    this.f4332c.p(next);
                    it.remove();
                }
            }
        }
        return setJ;
    }

    public Set<b> i() {
        return this.f4333d.e();
    }

    public Set<b> j(String str) {
        return this.f4333d.f(str);
    }

    Context k() {
        return this.f4330a;
    }

    public b l(int i8) {
        return this.f4333d.g(i8);
    }

    f m() {
        return this.f4331b;
    }

    g n() {
        return this.f4333d;
    }

    j o(c cVar) {
        return cVar.getProxy(this.f4330a);
    }

    l p(int i8, boolean z8) {
        l lVarI = this.f4332c.i(i8);
        if (z8 || lVarI == null || !lVarI.x()) {
            return lVarI;
        }
        return null;
    }

    m q() {
        return this.f4332c;
    }

    public synchronized void s(l lVar) {
        c cVar;
        if (this.f4331b.c()) {
            f4328e.k("you haven't registered a JobCreator with addJobCreator(), it's likely that your job never will be executed");
        }
        if (lVar.p() > 0) {
            return;
        }
        if (lVar.z()) {
            c(lVar.r());
        }
        j.a.d(this.f4330a, lVar.m());
        c cVarL = lVar.l();
        boolean zW = lVar.w();
        boolean z8 = zW && cVarL.isFlexSupport() && lVar.j() < lVar.k();
        lVar.J(d.a().b());
        lVar.I(z8);
        this.f4332c.o(lVar);
        try {
            try {
                t(lVar, cVarL, zW, z8);
            } catch (k unused) {
                cVarL.invalidateCachedProxy();
                t(lVar, cVarL, zW, z8);
            } catch (Exception e8) {
                this.f4332c.p(lVar);
                throw e8;
            }
        } catch (Exception e9) {
            c cVar2 = c.V_14;
            if (cVarL == cVar2 || cVarL == (cVar = c.V_19)) {
                this.f4332c.p(lVar);
                throw e9;
            }
            if (cVar.isSupported(this.f4330a)) {
                cVar2 = cVar;
            }
            try {
                t(lVar, cVar2, zW, z8);
            } catch (Exception e10) {
                this.f4332c.p(lVar);
                throw e10;
            }
        }
    }
}
