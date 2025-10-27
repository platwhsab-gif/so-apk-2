package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f620a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayDeque<b> f621b = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, androidx.activity.a {

        /* renamed from: g, reason: collision with root package name */
        private final Lifecycle f622g;

        /* renamed from: h, reason: collision with root package name */
        private final b f623h;

        /* renamed from: i, reason: collision with root package name */
        private androidx.activity.a f624i;

        LifecycleOnBackPressedCancellable(Lifecycle lifecycle, b bVar) {
            this.f622g = lifecycle;
            this.f623h = bVar;
            lifecycle.addObserver(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f622g.removeObserver(this);
            this.f623h.e(this);
            androidx.activity.a aVar = this.f624i;
            if (aVar != null) {
                aVar.cancel();
                this.f624i = null;
            }
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f624i = OnBackPressedDispatcher.this.b(this.f623h);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar = this.f624i;
                if (aVar != null) {
                    aVar.cancel();
                }
            }
        }
    }

    private class a implements androidx.activity.a {

        /* renamed from: g, reason: collision with root package name */
        private final b f626g;

        a(b bVar) {
            this.f626g = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f621b.remove(this.f626g);
            this.f626g.e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f620a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(LifecycleOwner lifecycleOwner, b bVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        bVar.a(new LifecycleOnBackPressedCancellable(lifecycle, bVar));
    }

    androidx.activity.a b(b bVar) {
        this.f621b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public void c() {
        Iterator<b> itDescendingIterator = this.f621b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.c()) {
                next.b();
                return;
            }
        }
        Runnable runnable = this.f620a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
