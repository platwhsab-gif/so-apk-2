package com.evernote.android.job.v14;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.evernote.android.job.j;
import com.evernote.android.job.l;
import o0.d;
import o0.g;

/* loaded from: classes.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f4393a;

    /* renamed from: b, reason: collision with root package name */
    protected final d f4394b;

    /* renamed from: c, reason: collision with root package name */
    private AlarmManager f4395c;

    public a(Context context) {
        this(context, "JobProxy14");
    }

    protected a(Context context, String str) {
        this.f4393a = context;
        this.f4394b = new d(str);
    }

    private void m(l lVar) {
        this.f4394b.c("Scheduled alarm, %s, delay %s (from now), exact %b, reschedule count %d", lVar, g.d(j.a.h(lVar)), Boolean.valueOf(lVar.u()), Integer.valueOf(j.a.n(lVar)));
    }

    @Override // com.evernote.android.job.j
    public boolean a(l lVar) {
        return i(lVar, 536870912) != null;
    }

    @Override // com.evernote.android.job.j
    public void b(l lVar) {
        PendingIntent pendingIntentJ = j(lVar, true);
        AlarmManager alarmManagerG = g();
        if (alarmManagerG != null) {
            alarmManagerG.setRepeating(l(true), k(lVar), lVar.k(), pendingIntentJ);
        }
        this.f4394b.c("Scheduled repeating alarm, %s, interval %s", lVar, g.d(lVar.k()));
    }

    @Override // com.evernote.android.job.j
    public void c(int i8) {
        AlarmManager alarmManagerG = g();
        if (alarmManagerG != null) {
            try {
                alarmManagerG.cancel(h(i8, false, null, f(true)));
                alarmManagerG.cancel(h(i8, false, null, f(false)));
            } catch (Exception e8) {
                this.f4394b.f(e8);
            }
        }
    }

    @Override // com.evernote.android.job.j
    public void d(l lVar) {
        PendingIntent pendingIntentJ = j(lVar, false);
        AlarmManager alarmManagerG = g();
        if (alarmManagerG == null) {
            return;
        }
        try {
            o(lVar, alarmManagerG, pendingIntentJ);
        } catch (Exception e8) {
            this.f4394b.f(e8);
        }
    }

    @Override // com.evernote.android.job.j
    public void e(l lVar) {
        PendingIntent pendingIntentJ = j(lVar, false);
        AlarmManager alarmManagerG = g();
        if (alarmManagerG == null) {
            return;
        }
        try {
            if (!lVar.u()) {
                p(lVar, alarmManagerG, pendingIntentJ);
            } else if (lVar.q() != 1 || lVar.i() > 0) {
                n(lVar, alarmManagerG, pendingIntentJ);
            } else {
                PlatformAlarmService.k(this.f4393a, lVar.m(), lVar.s());
            }
        } catch (Exception e8) {
            this.f4394b.f(e8);
        }
    }

    protected int f(boolean z8) {
        return !z8 ? 1207959552 : 134217728;
    }

    protected AlarmManager g() {
        if (this.f4395c == null) {
            this.f4395c = (AlarmManager) this.f4393a.getSystemService("alarm");
        }
        if (this.f4395c == null) {
            this.f4394b.d("AlarmManager is null");
        }
        return this.f4395c;
    }

    protected PendingIntent h(int i8, boolean z8, Bundle bundle, int i9) {
        try {
            return PendingIntent.getBroadcast(this.f4393a, i8, PlatformAlarmReceiver.a(this.f4393a, i8, z8, bundle), i9);
        } catch (Exception e8) {
            this.f4394b.f(e8);
            return null;
        }
    }

    protected PendingIntent i(l lVar, int i8) {
        return h(lVar.m(), lVar.u(), lVar.s(), i8);
    }

    protected PendingIntent j(l lVar, boolean z8) {
        return i(lVar, f(z8));
    }

    protected long k(l lVar) {
        return (com.evernote.android.job.d.i() ? com.evernote.android.job.d.a().b() : com.evernote.android.job.d.a().a()) + j.a.h(lVar);
    }

    protected int l(boolean z8) {
        return z8 ? com.evernote.android.job.d.i() ? 0 : 2 : com.evernote.android.job.d.i() ? 1 : 3;
    }

    protected void n(l lVar, AlarmManager alarmManager, PendingIntent pendingIntent) {
        long jK = k(lVar);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            alarmManager.setExactAndAllowWhileIdle(l(true), jK, pendingIntent);
        } else if (i8 >= 19) {
            alarmManager.setExact(l(true), jK, pendingIntent);
        } else {
            alarmManager.set(l(true), jK, pendingIntent);
        }
        m(lVar);
    }

    protected void o(l lVar, AlarmManager alarmManager, PendingIntent pendingIntent) {
        alarmManager.set(1, com.evernote.android.job.d.a().b() + j.a.i(lVar), pendingIntent);
        this.f4394b.c("Scheduled repeating alarm (flex support), %s, interval %s, flex %s", lVar, g.d(lVar.k()), g.d(lVar.j()));
    }

    protected void p(l lVar, AlarmManager alarmManager, PendingIntent pendingIntent) {
        alarmManager.set(l(false), k(lVar), pendingIntent);
        m(lVar);
    }
}
