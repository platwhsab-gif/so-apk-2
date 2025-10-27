package t4;

import android.app.Activity;
import kotlin.jvm.internal.i;
import t4.a;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private Activity f16599a;

    private final boolean a() {
        Activity activity = this.f16599a;
        i.c(activity);
        return (activity.getWindow().getAttributes().flags & 128) != 0;
    }

    public final a.C0201a b() throws e {
        if (this.f16599a == null) {
            throw new e();
        }
        a.C0201a c0201a = new a.C0201a();
        c0201a.b(Boolean.valueOf(a()));
        return c0201a;
    }

    public final void c(Activity activity) {
        this.f16599a = activity;
    }

    public final void d(a.b message) throws e {
        i.e(message, "message");
        Activity activity = this.f16599a;
        if (activity == null) {
            throw new e();
        }
        i.c(activity);
        boolean zA = a();
        Boolean boolB = message.b();
        i.c(boolB);
        if (boolB.booleanValue()) {
            if (zA) {
                return;
            }
            activity.getWindow().addFlags(128);
        } else if (zA) {
            activity.getWindow().clearFlags(128);
        }
    }
}
