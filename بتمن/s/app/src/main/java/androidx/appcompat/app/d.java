package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b1;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: g, reason: collision with root package name */
    private static int f748g = -100;

    /* renamed from: h, reason: collision with root package name */
    private static final m.b<WeakReference<d>> f749h = new m.b<>();

    /* renamed from: i, reason: collision with root package name */
    private static final Object f750i = new Object();

    d() {
    }

    public static void A(boolean z8) {
        b1.b(z8);
    }

    static void c(d dVar) {
        synchronized (f750i) {
            y(dVar);
            f749h.add(new WeakReference<>(dVar));
        }
    }

    public static d g(Activity activity, d.a aVar) {
        return new e(activity, aVar);
    }

    public static d h(Dialog dialog, d.a aVar) {
        return new e(dialog, aVar);
    }

    public static int j() {
        return f748g;
    }

    static void x(d dVar) {
        synchronized (f750i) {
            y(dVar);
        }
    }

    private static void y(d dVar) {
        synchronized (f750i) {
            Iterator<WeakReference<d>> it = f749h.iterator();
            while (it.hasNext()) {
                d dVar2 = it.next().get();
                if (dVar2 == dVar || dVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract void B(int i8);

    public abstract void C(View view);

    public abstract void D(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void E(Toolbar toolbar);

    public void F(int i8) {
    }

    public abstract void G(CharSequence charSequence);

    public abstract void d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    public void e(Context context) {
    }

    public Context f(Context context) {
        e(context);
        return context;
    }

    public abstract <T extends View> T i(int i8);

    public int k() {
        return -100;
    }

    public abstract MenuInflater l();

    public abstract a m();

    public abstract void n();

    public abstract void o();

    public abstract void p(Configuration configuration);

    public abstract void q(Bundle bundle);

    public abstract void r();

    public abstract void s(Bundle bundle);

    public abstract void t();

    public abstract void u(Bundle bundle);

    public abstract void v();

    public abstract void w();

    public abstract boolean z(int i8);
}
