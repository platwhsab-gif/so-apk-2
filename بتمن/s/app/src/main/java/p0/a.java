package p0;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import com.evernote.android.job.j;
import com.evernote.android.job.l;
import o0.g;

@TargetApi(19)
/* loaded from: classes.dex */
public class a extends com.evernote.android.job.v14.a {
    public a(Context context) {
        super(context, "JobProxy19");
    }

    @Override // com.evernote.android.job.v14.a
    protected void o(l lVar, AlarmManager alarmManager, PendingIntent pendingIntent) {
        alarmManager.setWindow(1, System.currentTimeMillis() + j.a.p(lVar), j.a.l(lVar) - j.a.p(lVar), pendingIntent);
        this.f4394b.c("Scheduled repeating alarm (flex support), %s, start %s, end %s, flex %s", lVar, g.d(j.a.p(lVar)), g.d(j.a.l(lVar)), g.d(lVar.j()));
    }

    @Override // com.evernote.android.job.v14.a
    protected void p(l lVar, AlarmManager alarmManager, PendingIntent pendingIntent) {
        alarmManager.setWindow(1, System.currentTimeMillis() + j.a.o(lVar), j.a.j(lVar) - j.a.o(lVar), pendingIntent);
        this.f4394b.c("Schedule alarm, %s, start %s, end %s", lVar, g.d(j.a.o(lVar)), g.d(j.a.j(lVar)));
    }
}
