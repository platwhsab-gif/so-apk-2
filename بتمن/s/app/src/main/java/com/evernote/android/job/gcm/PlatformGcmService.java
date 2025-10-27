package com.evernote.android.job.gcm;

import android.app.Service;
import com.evernote.android.job.b;
import com.evernote.android.job.h;
import com.evernote.android.job.i;
import com.evernote.android.job.j;
import com.evernote.android.job.l;
import com.google.android.gms.gcm.GcmTaskService;
import com.google.android.gms.gcm.TaskParams;
import o0.d;

/* loaded from: classes.dex */
public class PlatformGcmService extends GcmTaskService {

    /* renamed from: m, reason: collision with root package name */
    private static final d f4327m = new d("PlatformGcmService");

    @Override // com.google.android.gms.gcm.GcmTaskService
    public void a() {
        super.a();
        try {
            h.g(getApplicationContext());
        } catch (i unused) {
        }
    }

    @Override // com.google.android.gms.gcm.GcmTaskService
    public int b(TaskParams taskParams) {
        j.a aVar = new j.a((Service) this, f4327m, Integer.parseInt(taskParams.b()));
        l lVarM = aVar.m(true, true);
        if (lVarM == null) {
            return 2;
        }
        return b.c.SUCCESS.equals(aVar.g(lVarM, taskParams.a())) ? 0 : 2;
    }
}
