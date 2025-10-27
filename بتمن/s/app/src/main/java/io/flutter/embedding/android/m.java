package io.flutter.embedding.android;

import android.view.KeyEvent;
import android.view.View;
import java.util.HashSet;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    protected final c[] f12424a;

    /* renamed from: b, reason: collision with root package name */
    private final HashSet<KeyEvent> f12425b = new HashSet<>();

    /* renamed from: c, reason: collision with root package name */
    private final io.flutter.plugin.editing.e f12426c;

    /* renamed from: d, reason: collision with root package name */
    private final View f12427d;

    private class b {

        /* renamed from: a, reason: collision with root package name */
        final KeyEvent f12428a;

        /* renamed from: b, reason: collision with root package name */
        int f12429b;

        /* renamed from: c, reason: collision with root package name */
        boolean f12430c = false;

        private class a implements c.a {

            /* renamed from: a, reason: collision with root package name */
            boolean f12432a;

            private a() {
                this.f12432a = false;
            }

            @Override // io.flutter.embedding.android.m.c.a
            public void a(boolean z8) {
                if (this.f12432a) {
                    throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
                }
                this.f12432a = true;
                b bVar = b.this;
                int i8 = bVar.f12429b - 1;
                bVar.f12429b = i8;
                boolean z9 = z8 | bVar.f12430c;
                bVar.f12430c = z9;
                if (i8 != 0 || z9) {
                    return;
                }
                m.this.d(bVar.f12428a);
            }
        }

        b(KeyEvent keyEvent) {
            this.f12429b = m.this.f12424a.length;
            this.f12428a = keyEvent;
        }

        public c.a a() {
            return new a();
        }
    }

    interface c {

        public interface a {
            void a(boolean z8);
        }

        void a(KeyEvent keyEvent, a aVar);
    }

    public m(View view, io.flutter.plugin.editing.e eVar, c[] cVarArr) {
        this.f12427d = view;
        this.f12426c = eVar;
        this.f12424a = cVarArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(KeyEvent keyEvent) {
        if (this.f12426c.r(keyEvent) || this.f12427d == null) {
            return;
        }
        this.f12425b.add(keyEvent);
        this.f12427d.getRootView().dispatchKeyEvent(keyEvent);
        if (this.f12425b.remove(keyEvent)) {
            u4.b.f("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
        }
    }

    public void b() {
        int size = this.f12425b.size();
        if (size > 0) {
            u4.b.f("KeyboardManager", "A KeyboardManager was destroyed with " + String.valueOf(size) + " unhandled redispatch event(s).");
        }
    }

    public boolean c(KeyEvent keyEvent) {
        if (this.f12425b.remove(keyEvent)) {
            return false;
        }
        if (this.f12424a.length <= 0) {
            d(keyEvent);
            return true;
        }
        b bVar = new b(keyEvent);
        for (c cVar : this.f12424a) {
            cVar.a(keyEvent, bVar.a());
        }
        return true;
    }
}
