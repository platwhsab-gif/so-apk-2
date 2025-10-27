package v0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes.dex */
final class m3 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f17423a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f17424b;

    /* renamed from: c, reason: collision with root package name */
    private final b f17425c;

    /* renamed from: d, reason: collision with root package name */
    private final AudioManager f17426d;

    /* renamed from: e, reason: collision with root package name */
    private c f17427e;

    /* renamed from: f, reason: collision with root package name */
    private int f17428f;

    /* renamed from: g, reason: collision with root package name */
    private int f17429g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17430h;

    public interface b {
        void E(int i8, boolean z8);

        void a(int i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = m3.this.f17424b;
            final m3 m3Var = m3.this;
            handler.post(new Runnable() { // from class: v0.n3
                @Override // java.lang.Runnable
                public final void run() {
                    m3.b(m3Var);
                }
            });
        }
    }

    public m3(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f17423a = applicationContext;
        this.f17424b = handler;
        this.f17425c = bVar;
        AudioManager audioManager = (AudioManager) p2.a.h((AudioManager) applicationContext.getSystemService("audio"));
        this.f17426d = audioManager;
        this.f17428f = 3;
        this.f17429g = f(audioManager, 3);
        this.f17430h = e(audioManager, this.f17428f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f17427e = cVar;
        } catch (RuntimeException e8) {
            p2.r.j("StreamVolumeManager", "Error registering stream volume receiver", e8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(m3 m3Var) {
        m3Var.i();
    }

    private static boolean e(AudioManager audioManager, int i8) {
        return p2.m0.f15859a >= 23 ? audioManager.isStreamMute(i8) : f(audioManager, i8) == 0;
    }

    private static int f(AudioManager audioManager, int i8) {
        try {
            return audioManager.getStreamVolume(i8);
        } catch (RuntimeException e8) {
            p2.r.j("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i8, e8);
            return audioManager.getStreamMaxVolume(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f17426d, this.f17428f);
        boolean zE = e(this.f17426d, this.f17428f);
        if (this.f17429g == iF && this.f17430h == zE) {
            return;
        }
        this.f17429g = iF;
        this.f17430h = zE;
        this.f17425c.E(iF, zE);
    }

    public int c() {
        return this.f17426d.getStreamMaxVolume(this.f17428f);
    }

    public int d() {
        if (p2.m0.f15859a >= 28) {
            return this.f17426d.getStreamMinVolume(this.f17428f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.f17427e;
        if (cVar != null) {
            try {
                this.f17423a.unregisterReceiver(cVar);
            } catch (RuntimeException e8) {
                p2.r.j("StreamVolumeManager", "Error unregistering stream volume receiver", e8);
            }
            this.f17427e = null;
        }
    }

    public void h(int i8) {
        if (this.f17428f == i8) {
            return;
        }
        this.f17428f = i8;
        i();
        this.f17425c.a(i8);
    }
}
