package l3;

import android.content.Context;

/* loaded from: classes.dex */
public final class a extends com.pushpole.sdk.a.a {
    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.APP;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        com.pushpole.sdk.internal.log.f.m("[Notif-Action] Running Application", new Object[0]);
        context.startActivity(context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()));
    }
}
