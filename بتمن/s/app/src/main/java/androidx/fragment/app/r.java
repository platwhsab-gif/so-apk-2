package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class r {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f2213a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, q> f2214b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private n f2215c;

    r() {
    }

    void a(Fragment fragment) {
        if (this.f2213a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f2213a) {
            this.f2213a.add(fragment);
        }
        fragment.f1972r = true;
    }

    void b() {
        this.f2214b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f2214b.get(str) != null;
    }

    void d(int i8) {
        for (q qVar : this.f2214b.values()) {
            if (qVar != null) {
                qVar.t(i8);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f2214b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (q qVar : this.f2214b.values()) {
                printWriter.print(str);
                if (qVar != null) {
                    Fragment fragmentK = qVar.k();
                    printWriter.println(fragmentK);
                    fragmentK.g(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f2213a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i8 = 0; i8 < size; i8++) {
                Fragment fragment = this.f2213a.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        q qVar = this.f2214b.get(str);
        if (qVar != null) {
            return qVar.k();
        }
        return null;
    }

    Fragment g(int i8) {
        for (int size = this.f2213a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f2213a.get(size);
            if (fragment != null && fragment.C == i8) {
                return fragment;
            }
        }
        for (q qVar : this.f2214b.values()) {
            if (qVar != null) {
                Fragment fragmentK = qVar.k();
                if (fragmentK.C == i8) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f2213a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f2213a.get(size);
                if (fragment != null && str.equals(fragment.E)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (q qVar : this.f2214b.values()) {
            if (qVar != null) {
                Fragment fragmentK = qVar.k();
                if (str.equals(fragmentK.E)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentI;
        for (q qVar : this.f2214b.values()) {
            if (qVar != null && (fragmentI = qVar.k().i(str)) != null) {
                return fragmentI;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.M;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f2213a.indexOf(fragment);
        for (int i8 = iIndexOf - 1; i8 >= 0; i8--) {
            Fragment fragment2 = this.f2213a.get(i8);
            if (fragment2.M == viewGroup && (view2 = fragment2.N) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f2213a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f2213a.get(iIndexOf);
            if (fragment3.M == viewGroup && (view = fragment3.N) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<q> k() {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.f2214b.values()) {
            if (qVar != null) {
                arrayList.add(qVar);
            }
        }
        return arrayList;
    }

    List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        Iterator<q> it = this.f2214b.values().iterator();
        while (it.hasNext()) {
            q next = it.next();
            arrayList.add(next != null ? next.k() : null);
        }
        return arrayList;
    }

    q m(String str) {
        return this.f2214b.get(str);
    }

    List<Fragment> n() {
        ArrayList arrayList;
        if (this.f2213a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f2213a) {
            arrayList = new ArrayList(this.f2213a);
        }
        return arrayList;
    }

    n o() {
        return this.f2215c;
    }

    void p(q qVar) {
        Fragment fragmentK = qVar.k();
        if (c(fragmentK.f1966l)) {
            return;
        }
        this.f2214b.put(fragmentK.f1966l, qVar);
        if (fragmentK.I) {
            if (fragmentK.H) {
                this.f2215c.a(fragmentK);
            } else {
                this.f2215c.i(fragmentK);
            }
            fragmentK.I = false;
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void q(q qVar) {
        Fragment fragmentK = qVar.k();
        if (fragmentK.H) {
            this.f2215c.i(fragmentK);
        }
        if (this.f2214b.put(fragmentK.f1966l, null) != null && FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void r() {
        Iterator<Fragment> it = this.f2213a.iterator();
        while (it.hasNext()) {
            q qVar = this.f2214b.get(it.next().f1966l);
            if (qVar != null) {
                qVar.m();
            }
        }
        for (q qVar2 : this.f2214b.values()) {
            if (qVar2 != null) {
                qVar2.m();
                Fragment fragmentK = qVar2.k();
                if (fragmentK.f1973s && !fragmentK.g0()) {
                    q(qVar2);
                }
            }
        }
    }

    void s(Fragment fragment) {
        synchronized (this.f2213a) {
            this.f2213a.remove(fragment);
        }
        fragment.f1972r = false;
    }

    void t() {
        this.f2214b.clear();
    }

    void u(List<String> list) {
        this.f2213a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    ArrayList<FragmentState> v() {
        ArrayList<FragmentState> arrayList = new ArrayList<>(this.f2214b.size());
        for (q qVar : this.f2214b.values()) {
            if (qVar != null) {
                Fragment fragmentK = qVar.k();
                FragmentState fragmentStateR = qVar.r();
                arrayList.add(fragmentStateR);
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentStateR.f2085s);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> w() {
        synchronized (this.f2213a) {
            if (this.f2213a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f2213a.size());
            Iterator<Fragment> it = this.f2213a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.f1966l);
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f1966l + "): " + next);
                }
            }
            return arrayList;
        }
    }

    void x(n nVar) {
        this.f2215c = nVar;
    }
}
