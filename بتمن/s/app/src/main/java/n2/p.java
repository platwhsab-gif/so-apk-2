package n2;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements Executor {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Handler f15003g;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f15003g.post(runnable);
    }
}
