package v0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
final class x3 {

    /* renamed from: a, reason: collision with root package name */
    private final PowerManager f17714a;

    /* renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f17715b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17716c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f17717d;

    public x3(Context context) {
        this.f17714a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f17715b;
        if (wakeLock == null) {
            return;
        }
        if (this.f17716c && this.f17717d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z8) {
        if (z8 && this.f17715b == null) {
            PowerManager powerManager = this.f17714a;
            if (powerManager == null) {
                p2.r.i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f17715b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f17716c = z8;
        c();
    }

    public void b(boolean z8) {
        this.f17717d = z8;
        c();
    }
}
