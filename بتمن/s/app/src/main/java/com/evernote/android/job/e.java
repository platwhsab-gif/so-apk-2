package com.evernote.android.job;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public interface e {

    public static abstract class a extends BroadcastReceiver {
        protected abstract void a(Context context, h hVar);

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context == null || intent == null || !"com.evernote.android.job.ADD_JOB_CREATOR".equals(intent.getAction())) {
                return;
            }
            try {
                a(context, h.g(context));
            } catch (i unused) {
            }
        }
    }

    b b(String str);
}
