package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.ViewModelStoreOwner;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final j<?> f2183a;

    private h(j<?> jVar) {
        this.f2183a = jVar;
    }

    public static h b(j<?> jVar) {
        return new h((j) w.h.e(jVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        j<?> jVar = this.f2183a;
        jVar.f2189k.k(jVar, jVar, fragment);
    }

    public void c() {
        this.f2183a.f2189k.z();
    }

    public void d(Configuration configuration) {
        this.f2183a.f2189k.B(configuration);
    }

    public boolean e(MenuItem menuItem) {
        return this.f2183a.f2189k.C(menuItem);
    }

    public void f() {
        this.f2183a.f2189k.D();
    }

    public boolean g(Menu menu, MenuInflater menuInflater) {
        return this.f2183a.f2189k.E(menu, menuInflater);
    }

    public void h() {
        this.f2183a.f2189k.F();
    }

    public void i() {
        this.f2183a.f2189k.H();
    }

    public void j(boolean z8) {
        this.f2183a.f2189k.I(z8);
    }

    public boolean k(MenuItem menuItem) {
        return this.f2183a.f2189k.K(menuItem);
    }

    public void l(Menu menu) {
        this.f2183a.f2189k.L(menu);
    }

    public void m() {
        this.f2183a.f2189k.N();
    }

    public void n(boolean z8) {
        this.f2183a.f2189k.O(z8);
    }

    public boolean o(Menu menu) {
        return this.f2183a.f2189k.P(menu);
    }

    public void p() {
        this.f2183a.f2189k.R();
    }

    public void q() {
        this.f2183a.f2189k.S();
    }

    public void r() {
        this.f2183a.f2189k.U();
    }

    public boolean s() {
        return this.f2183a.f2189k.b0(true);
    }

    public FragmentManager t() {
        return this.f2183a.f2189k;
    }

    public void u() {
        this.f2183a.f2189k.R0();
    }

    public View v(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2183a.f2189k.u0().onCreateView(view, str, context, attributeSet);
    }

    public void w(Parcelable parcelable) {
        j<?> jVar = this.f2183a;
        if (!(jVar instanceof ViewModelStoreOwner)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        jVar.f2189k.e1(parcelable);
    }

    public Parcelable x() {
        return this.f2183a.f2189k.g1();
    }
}
