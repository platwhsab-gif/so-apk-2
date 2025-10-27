package z2;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.firebase_messaging.zza;
import com.google.android.gms.internal.firebase_messaging.zzb;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class q extends Service {

    /* renamed from: g, reason: collision with root package name */
    final ExecutorService f19376g;

    /* renamed from: h, reason: collision with root package name */
    private Binder f19377h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f19378i;

    /* renamed from: j, reason: collision with root package name */
    private int f19379j;

    /* renamed from: k, reason: collision with root package name */
    private int f19380k;

    public q() {
        zza zzaVarA = zzb.a();
        String simpleName = getClass().getSimpleName();
        this.f19376g = zzaVarA.b(new NamedThreadFactory(simpleName.length() != 0 ? "Firebase-".concat(simpleName) : new String("Firebase-")), 9);
        this.f19378i = new Object();
        this.f19380k = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Intent intent) {
        if (intent != null) {
            c0.a.a(intent);
        }
        synchronized (this.f19378i) {
            int i8 = this.f19380k - 1;
            this.f19380k = i8;
            if (i8 == 0) {
                stopSelfResult(this.f19379j);
            }
        }
    }

    protected Intent c(Intent intent) {
        return intent;
    }

    public boolean d(Intent intent) {
        return false;
    }

    public abstract void e(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f19377h == null) {
            this.f19377h = new u(this);
        }
        return this.f19377h;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        synchronized (this.f19378i) {
            this.f19379j = i9;
            this.f19380k++;
        }
        Intent intentC = c(intent);
        if (intentC == null) {
            a(intent);
            return 2;
        }
        if (d(intentC)) {
            a(intent);
            return 2;
        }
        this.f19376g.execute(new r(this, intentC, intent));
        return 3;
    }
}
