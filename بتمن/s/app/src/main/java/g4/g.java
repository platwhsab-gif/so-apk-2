package g4;

import android.app.Notification;
import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class g {
    protected g() {
    }

    public static g b(Context context, t3.n nVar, int i8) {
        return Build.VERSION.SDK_INT >= 16 ? new h(context, nVar, i8) : new i(context, nVar, i8);
    }

    public abstract Notification a() throws z3.a;
}
