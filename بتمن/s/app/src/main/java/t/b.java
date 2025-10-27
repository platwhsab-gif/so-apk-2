package t;

import android.os.Build;
import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f16480a;

    /* renamed from: b, reason: collision with root package name */
    private a f16481b;

    /* renamed from: c, reason: collision with root package name */
    private Object f16482c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16483d;

    public interface a {
        void a();
    }

    private void d() {
        while (this.f16483d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (this.f16480a) {
                return;
            }
            this.f16480a = true;
            this.f16483d = true;
            a aVar = this.f16481b;
            Object obj = this.f16482c;
            if (aVar != null) {
                try {
                    aVar.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f16483d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f16483d = false;
                notifyAll();
            }
        }
    }

    public boolean b() {
        boolean z8;
        synchronized (this) {
            z8 = this.f16480a;
        }
        return z8;
    }

    public void c(a aVar) {
        synchronized (this) {
            d();
            if (this.f16481b == aVar) {
                return;
            }
            this.f16481b = aVar;
            if (this.f16480a && aVar != null) {
                aVar.a();
            }
        }
    }
}
