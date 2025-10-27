package z2;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public final class u extends Binder {

    /* renamed from: g, reason: collision with root package name */
    private final q f19390g;

    u(q qVar) {
        this.f19390g = qVar;
    }

    public final void b(s sVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "service received new intent via bind strategy");
        }
        if (this.f19390g.d(sVar.f19384a)) {
            sVar.a();
            return;
        }
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "intent being queued for bg execution");
        }
        this.f19390g.f19376g.execute(new v(this, sVar));
    }
}
