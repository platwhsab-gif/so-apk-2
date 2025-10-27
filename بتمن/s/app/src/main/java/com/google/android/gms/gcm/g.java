package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6386a;

    /* renamed from: b, reason: collision with root package name */
    private final PendingIntent f6387b;

    g(Context context) {
        this.f6386a = context;
        this.f6387b = PendingIntent.getBroadcast(context, 0, new Intent().setPackage("com.google.example.invalidpackage"), 0);
    }

    private final Intent c(String str) {
        Intent intent = new Intent("com.google.android.gms.gcm.ACTION_SCHEDULE");
        intent.setPackage("com.google.android.gms");
        intent.putExtra("app", this.f6387b);
        intent.putExtra("source", 4);
        intent.putExtra("source_version", 12451000);
        intent.putExtra("scheduler_action", str);
        return intent;
    }

    @Override // com.google.android.gms.gcm.h
    public final boolean a(ComponentName componentName, String str) {
        Intent intentC = c("CANCEL_TASK");
        intentC.putExtra("component", componentName);
        intentC.putExtra("tag", str);
        this.f6386a.sendBroadcast(intentC);
        return true;
    }

    @Override // com.google.android.gms.gcm.h
    public final boolean b(Task task) {
        Intent intentC = c("SCHEDULE_TASK");
        Bundle bundle = new Bundle();
        task.c(bundle);
        intentC.putExtras(bundle);
        this.f6386a.sendBroadcast(intentC);
        return true;
    }
}
