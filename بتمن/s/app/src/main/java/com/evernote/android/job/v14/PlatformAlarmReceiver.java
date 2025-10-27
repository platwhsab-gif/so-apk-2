package com.evernote.android.job.v14;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.evernote.android.job.j;

/* loaded from: classes.dex */
public class PlatformAlarmReceiver extends BroadcastReceiver {
    static Intent a(Context context, int i8, boolean z8, Bundle bundle) {
        Intent intentPutExtra = new Intent(context, (Class<?>) PlatformAlarmReceiver.class).putExtra("EXTRA_JOB_ID", i8).putExtra("EXTRA_JOB_EXACT", z8);
        if (bundle != null) {
            intentPutExtra.putExtra("EXTRA_TRANSIENT_EXTRAS", bundle);
        }
        return intentPutExtra;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && intent.hasExtra("EXTRA_JOB_ID") && intent.hasExtra("EXTRA_JOB_EXACT")) {
            int intExtra = intent.getIntExtra("EXTRA_JOB_ID", -1);
            Bundle bundleExtra = intent.getBundleExtra("EXTRA_TRANSIENT_EXTRAS");
            if (intent.getBooleanExtra("EXTRA_JOB_EXACT", false)) {
                j.a.r(context, PlatformAlarmServiceExact.c(context, intExtra, bundleExtra));
            } else {
                PlatformAlarmService.k(context, intExtra, bundleExtra);
            }
        }
    }
}
