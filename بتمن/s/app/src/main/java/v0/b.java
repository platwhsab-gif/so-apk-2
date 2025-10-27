package v0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f17115a;

    /* renamed from: b, reason: collision with root package name */
    private final a f17116b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17117c;

    private final class a extends BroadcastReceiver implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final InterfaceC0214b f17118g;

        /* renamed from: h, reason: collision with root package name */
        private final Handler f17119h;

        public a(Handler handler, InterfaceC0214b interfaceC0214b) {
            this.f17119h = handler;
            this.f17118g = interfaceC0214b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f17119h.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f17117c) {
                this.f17118g.o();
            }
        }
    }

    /* renamed from: v0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0214b {
        void o();
    }

    public b(Context context, Handler handler, InterfaceC0214b interfaceC0214b) {
        this.f17115a = context.getApplicationContext();
        this.f17116b = new a(handler, interfaceC0214b);
    }

    public void b(boolean z8) {
        boolean z9;
        if (z8 && !this.f17117c) {
            this.f17115a.registerReceiver(this.f17116b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            z9 = true;
        } else {
            if (z8 || !this.f17117c) {
                return;
            }
            this.f17115a.unregisterReceiver(this.f17116b);
            z9 = false;
        }
        this.f17117c = z9;
    }
}
