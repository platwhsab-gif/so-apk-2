package androidx.fragment.app;

import android.app.Application;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;

/* loaded from: classes.dex */
class w implements HasDefaultViewModelProviderFactory, androidx.savedstate.b, ViewModelStoreOwner {

    /* renamed from: g, reason: collision with root package name */
    private final Fragment f2314g;

    /* renamed from: h, reason: collision with root package name */
    private final ViewModelStore f2315h;

    /* renamed from: i, reason: collision with root package name */
    private ViewModelProvider.Factory f2316i;

    /* renamed from: j, reason: collision with root package name */
    private LifecycleRegistry f2317j = null;

    /* renamed from: k, reason: collision with root package name */
    private androidx.savedstate.a f2318k = null;

    w(Fragment fragment, ViewModelStore viewModelStore) {
        this.f2314g = fragment;
        this.f2315h = viewModelStore;
    }

    void a(Lifecycle.Event event) {
        this.f2317j.handleLifecycleEvent(event);
    }

    void b() {
        if (this.f2317j == null) {
            this.f2317j = new LifecycleRegistry(this);
            this.f2318k = androidx.savedstate.a.a(this);
        }
    }

    boolean c() {
        return this.f2317j != null;
    }

    void d(Bundle bundle) {
        this.f2318k.c(bundle);
    }

    void e(Bundle bundle) {
        this.f2318k.d(bundle);
    }

    void g(Lifecycle.State state) {
        this.f2317j.setCurrentState(state);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.f2314g.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f2314g.f1956b0)) {
            this.f2316i = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f2316i == null) {
            Application application = null;
            Object applicationContext = this.f2314g.x1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f2316i = new SavedStateViewModelFactory(application, this, this.f2314g.o());
        }
        return this.f2316i;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        b();
        return this.f2317j;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        b();
        return this.f2315h;
    }

    @Override // androidx.savedstate.b
    public SavedStateRegistry q() {
        b();
        return this.f2318k.b();
    }
}
