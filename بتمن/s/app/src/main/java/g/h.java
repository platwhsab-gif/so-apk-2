package g;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f11700c;

    /* renamed from: d, reason: collision with root package name */
    b0 f11701d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11702e;

    /* renamed from: b, reason: collision with root package name */
    private long f11699b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final c0 f11703f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList<a0> f11698a = new ArrayList<>();

    class a extends c0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f11704a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f11705b = 0;

        a() {
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            int i8 = this.f11705b + 1;
            this.f11705b = i8;
            if (i8 == h.this.f11698a.size()) {
                b0 b0Var = h.this.f11701d;
                if (b0Var != null) {
                    b0Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.c0, androidx.core.view.b0
        public void c(View view) {
            if (this.f11704a) {
                return;
            }
            this.f11704a = true;
            b0 b0Var = h.this.f11701d;
            if (b0Var != null) {
                b0Var.c(null);
            }
        }

        void d() {
            this.f11705b = 0;
            this.f11704a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f11702e) {
            Iterator<a0> it = this.f11698a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f11702e = false;
        }
    }

    void b() {
        this.f11702e = false;
    }

    public h c(a0 a0Var) {
        if (!this.f11702e) {
            this.f11698a.add(a0Var);
        }
        return this;
    }

    public h d(a0 a0Var, a0 a0Var2) {
        this.f11698a.add(a0Var);
        a0Var2.h(a0Var.c());
        this.f11698a.add(a0Var2);
        return this;
    }

    public h e(long j8) {
        if (!this.f11702e) {
            this.f11699b = j8;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f11702e) {
            this.f11700c = interpolator;
        }
        return this;
    }

    public h g(b0 b0Var) {
        if (!this.f11702e) {
            this.f11701d = b0Var;
        }
        return this;
    }

    public void h() {
        if (this.f11702e) {
            return;
        }
        Iterator<a0> it = this.f11698a.iterator();
        while (it.hasNext()) {
            a0 next = it.next();
            long j8 = this.f11699b;
            if (j8 >= 0) {
                next.d(j8);
            }
            Interpolator interpolator = this.f11700c;
            if (interpolator != null) {
                next.e(interpolator);
            }
            if (this.f11701d != null) {
                next.f(this.f11703f);
            }
            next.j();
        }
        this.f11702e = true;
    }
}
