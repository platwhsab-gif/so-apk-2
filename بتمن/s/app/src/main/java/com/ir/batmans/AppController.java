package com.ir.batmans;

import android.content.Context;
import com.pushpole.sdk.PushPole;
import v4.a;

/* loaded from: classes.dex */
public class AppController extends a {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        f0.a.l(this);
    }

    @Override // v4.a, android.app.Application
    public void onCreate() {
        super.onCreate();
        PushPole.initialize(this, true);
    }
}
