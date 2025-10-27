package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
final class w2 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzakk f7273a;

    private w2(zzakk zzakkVar) {
        this.f7273a = zzakkVar;
    }

    /* synthetic */ w2(zzakk zzakkVar, s2 s2Var) {
        this(zzakkVar);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.f7273a.f8054b = true;
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f7273a.f8054b = false;
        }
    }
}
