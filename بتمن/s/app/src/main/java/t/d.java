package t;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class d {

    private static class a implements Executor {

        /* renamed from: g, reason: collision with root package name */
        private final Handler f16484g;

        a(Handler handler) {
            this.f16484g = (Handler) w.h.d(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f16484g.post((Runnable) w.h.d(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f16484g + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
