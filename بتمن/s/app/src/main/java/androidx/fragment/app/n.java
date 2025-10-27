package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
final class n extends ViewModel {

    /* renamed from: h, reason: collision with root package name */
    private static final ViewModelProvider.Factory f2197h = new a();

    /* renamed from: d, reason: collision with root package name */
    private final boolean f2201d;

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<String, Fragment> f2198a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, n> f2199b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, ViewModelStore> f2200c = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private boolean f2202e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2203f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2204g = false;

    class a implements ViewModelProvider.Factory {
        a() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            return new n(true);
        }
    }

    n(boolean z8) {
        this.f2201d = z8;
    }

    static n e(ViewModelStore viewModelStore) {
        return (n) new ViewModelProvider(viewModelStore, f2197h).get(n.class);
    }

    void a(Fragment fragment) {
        if (this.f2204g) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2198a.containsKey(fragment.f1966l)) {
                return;
            }
            this.f2198a.put(fragment.f1966l, fragment);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void b(Fragment fragment) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        n nVar = this.f2199b.get(fragment.f1966l);
        if (nVar != null) {
            nVar.onCleared();
            this.f2199b.remove(fragment.f1966l);
        }
        ViewModelStore viewModelStore = this.f2200c.get(fragment.f1966l);
        if (viewModelStore != null) {
            viewModelStore.clear();
            this.f2200c.remove(fragment.f1966l);
        }
    }

    Fragment c(String str) {
        return this.f2198a.get(str);
    }

    n d(Fragment fragment) {
        n nVar = this.f2199b.get(fragment.f1966l);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this.f2201d);
        this.f2199b.put(fragment.f1966l, nVar2);
        return nVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2198a.equals(nVar.f2198a) && this.f2199b.equals(nVar.f2199b) && this.f2200c.equals(nVar.f2200c);
    }

    Collection<Fragment> f() {
        return new ArrayList(this.f2198a.values());
    }

    ViewModelStore g(Fragment fragment) {
        ViewModelStore viewModelStore = this.f2200c.get(fragment.f1966l);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        this.f2200c.put(fragment.f1966l, viewModelStore2);
        return viewModelStore2;
    }

    boolean h() {
        return this.f2202e;
    }

    public int hashCode() {
        return (((this.f2198a.hashCode() * 31) + this.f2199b.hashCode()) * 31) + this.f2200c.hashCode();
    }

    void i(Fragment fragment) {
        if (this.f2204g) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f2198a.remove(fragment.f1966l) != null) && FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void j(boolean z8) {
        this.f2204g = z8;
    }

    boolean k(Fragment fragment) {
        if (this.f2198a.containsKey(fragment.f1966l)) {
            return this.f2201d ? this.f2202e : !this.f2203f;
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f2202e = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f2198a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f2199b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f2200c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
