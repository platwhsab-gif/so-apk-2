package com.evernote.android.job.v14;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.g;
import com.evernote.android.job.j;
import com.evernote.android.job.l;
import o0.d;

/* loaded from: classes.dex */
public final class PlatformAlarmService extends g {

    /* renamed from: p, reason: collision with root package name */
    private static final d f4385p = new d("PlatformAlarmService");

    static void j(Intent intent, Service service, d dVar) {
        if (intent == null) {
            dVar.h("Delivered intent is null");
            return;
        }
        int intExtra = intent.getIntExtra("EXTRA_JOB_ID", -1);
        Bundle bundleExtra = intent.getBundleExtra("EXTRA_TRANSIENT_EXTRAS");
        j.a aVar = new j.a(service, dVar, intExtra);
        l lVarM = aVar.m(true, true);
        if (lVarM != null) {
            aVar.g(lVarM, bundleExtra);
        }
    }

    public static void k(Context context, int i8, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("EXTRA_JOB_ID", i8);
        if (bundle != null) {
            intent.putExtra("EXTRA_TRANSIENT_EXTRAS", bundle);
        }
        g.d(context, PlatformAlarmService.class, 2147480001, intent);
    }

    @Override // androidx.core.app.g
    protected void g(Intent intent) {
        j(intent, this, f4385p);
    }
}
