package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1772a;

    /* renamed from: b, reason: collision with root package name */
    private a f1773b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0028b f1774c;

    public interface a {
    }

    /* renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0028b {
        void onActionProviderVisibilityChanged(boolean z8);
    }

    public b(Context context) {
        this.f1772a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(SubMenu subMenu) {
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f1774c = null;
        this.f1773b = null;
    }

    public void i(a aVar) {
        this.f1773b = aVar;
    }

    public void j(InterfaceC0028b interfaceC0028b) {
        if (this.f1774c != null && interfaceC0028b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f1774c = interfaceC0028b;
    }
}
