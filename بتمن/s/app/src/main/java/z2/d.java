package z2;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.firebase_messaging.zzb;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    private static d f19348e;

    /* renamed from: a, reason: collision with root package name */
    private final Context f19349a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f19350b;

    /* renamed from: c, reason: collision with root package name */
    private f f19351c = new f(this);

    /* renamed from: d, reason: collision with root package name */
    private int f19352d = 1;

    private d(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f19350b = scheduledExecutorService;
        this.f19349a = context.getApplicationContext();
    }

    private final synchronized <T> Task<T> c(m<T> mVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(mVar);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 9);
            sb.append("Queueing ");
            sb.append(strValueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f19351c.e(mVar)) {
            f fVar = new f(this);
            this.f19351c = fVar;
            fVar.e(mVar);
        }
        return mVar.f19367b.a();
    }

    public static synchronized d f(Context context) {
        if (f19348e == null) {
            f19348e = new d(context, zzb.a().a(1, new NamedThreadFactory("MessengerIpcClient"), 9));
        }
        return f19348e;
    }

    private final synchronized int g() {
        int i8;
        i8 = this.f19352d;
        this.f19352d = i8 + 1;
        return i8;
    }

    public final Task<Void> b(int i8, Bundle bundle) {
        return c(new l(g(), 2, bundle));
    }

    public final Task<Bundle> d(int i8, Bundle bundle) {
        return c(new o(g(), 1, bundle));
    }
}
