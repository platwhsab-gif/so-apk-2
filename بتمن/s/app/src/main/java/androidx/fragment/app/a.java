package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import java.io.PrintWriter;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class a extends s implements FragmentManager.n {

    /* renamed from: t, reason: collision with root package name */
    final FragmentManager f2086t;

    /* renamed from: u, reason: collision with root package name */
    boolean f2087u;

    /* renamed from: v, reason: collision with root package name */
    int f2088v;

    a(FragmentManager fragmentManager) {
        super(fragmentManager.q0(), fragmentManager.t0() != null ? fragmentManager.t0().h().getClassLoader() : null);
        this.f2088v = -1;
        this.f2086t = fragmentManager;
    }

    private static boolean w(s.a aVar) {
        Fragment fragment = aVar.f2236b;
        return (fragment == null || !fragment.f1972r || fragment.N == null || fragment.G || fragment.F || !fragment.j0()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment A(java.util.ArrayList<androidx.fragment.app.Fragment> r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.s$a> r0 = r5.f2218c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<androidx.fragment.app.s$a> r2 = r5.f2218c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.s$a r2 = (androidx.fragment.app.s.a) r2
            int r3 = r2.f2235a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.Lifecycle$State r3 = r2.f2241g
            r2.f2242h = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f2236b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f2236b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f2236b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.A(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.FragmentManager.n
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f2224i) {
            return true;
        }
        this.f2086t.e(this);
        return true;
    }

    @Override // androidx.fragment.app.s
    public int f() {
        return n(false);
    }

    @Override // androidx.fragment.app.s
    public int g() {
        return n(true);
    }

    @Override // androidx.fragment.app.s
    public void h() {
        i();
        this.f2086t.c0(this, true);
    }

    @Override // androidx.fragment.app.s
    void j(int i8, Fragment fragment, String str, int i9) {
        super.j(i8, fragment, str, i9);
        fragment.f1979y = this.f2086t;
    }

    @Override // androidx.fragment.app.s
    public s k(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f1979y;
        if (fragmentManager == null || fragmentManager == this.f2086t) {
            return super.k(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void m(int i8) {
        if (this.f2224i) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i8);
            }
            int size = this.f2218c.size();
            for (int i9 = 0; i9 < size; i9++) {
                s.a aVar = this.f2218c.get(i9);
                Fragment fragment = aVar.f2236b;
                if (fragment != null) {
                    fragment.f1978x += i8;
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f2236b + " to " + aVar.f2236b.f1978x);
                    }
                }
            }
        }
    }

    int n(boolean z8) {
        if (this.f2087u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new x("FragmentManager"));
            o("  ", printWriter);
            printWriter.close();
        }
        this.f2087u = true;
        this.f2088v = this.f2224i ? this.f2086t.j() : -1;
        this.f2086t.Z(this, z8);
        return this.f2088v;
    }

    public void o(String str, PrintWriter printWriter) {
        p(str, printWriter, true);
    }

    public void p(String str, PrintWriter printWriter, boolean z8) {
        String str2;
        if (z8) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f2226k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2088v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f2087u);
            if (this.f2223h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f2223h));
            }
            if (this.f2219d != 0 || this.f2220e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2219d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2220e));
            }
            if (this.f2221f != 0 || this.f2222g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2221f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2222g));
            }
            if (this.f2227l != 0 || this.f2228m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2227l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f2228m);
            }
            if (this.f2229n != 0 || this.f2230o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2229n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f2230o);
            }
        }
        if (this.f2218c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2218c.size();
        for (int i8 = 0; i8 < size; i8++) {
            s.a aVar = this.f2218c.get(i8);
            switch (aVar.f2235a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f2235a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i8);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f2236b);
            if (z8) {
                if (aVar.f2237c != 0 || aVar.f2238d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2237c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2238d));
                }
                if (aVar.f2239e != 0 || aVar.f2240f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2239e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2240f));
                }
            }
        }
    }

    void q() {
        int size = this.f2218c.size();
        for (int i8 = 0; i8 < size; i8++) {
            s.a aVar = this.f2218c.get(i8);
            Fragment fragment = aVar.f2236b;
            if (fragment != null) {
                fragment.M1(false);
                fragment.K1(this.f2223h);
                fragment.P1(this.f2231p, this.f2232q);
            }
            switch (aVar.f2235a) {
                case 1:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, false);
                    this.f2086t.g(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2235a);
                case 3:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.a1(fragment);
                    break;
                case 4:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.C0(fragment);
                    break;
                case 5:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, false);
                    this.f2086t.m1(fragment);
                    break;
                case 6:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.y(fragment);
                    break;
                case 7:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, false);
                    this.f2086t.l(fragment);
                    break;
                case 8:
                    this.f2086t.k1(fragment);
                    break;
                case 9:
                    this.f2086t.k1(null);
                    break;
                case 10:
                    this.f2086t.j1(fragment, aVar.f2242h);
                    break;
            }
            if (!this.f2233r && aVar.f2235a != 1 && fragment != null && !FragmentManager.P) {
                this.f2086t.N0(fragment);
            }
        }
        if (this.f2233r || FragmentManager.P) {
            return;
        }
        FragmentManager fragmentManager = this.f2086t;
        fragmentManager.O0(fragmentManager.f2028q, true);
    }

    void r(boolean z8) {
        for (int size = this.f2218c.size() - 1; size >= 0; size--) {
            s.a aVar = this.f2218c.get(size);
            Fragment fragment = aVar.f2236b;
            if (fragment != null) {
                fragment.M1(true);
                fragment.K1(FragmentManager.f1(this.f2223h));
                fragment.P1(this.f2232q, this.f2231p);
            }
            switch (aVar.f2235a) {
                case 1:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, true);
                    this.f2086t.a1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2235a);
                case 3:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.g(fragment);
                    break;
                case 4:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.m1(fragment);
                    break;
                case 5:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, true);
                    this.f2086t.C0(fragment);
                    break;
                case 6:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.l(fragment);
                    break;
                case 7:
                    fragment.D1(aVar.f2237c, aVar.f2238d, aVar.f2239e, aVar.f2240f);
                    this.f2086t.i1(fragment, true);
                    this.f2086t.y(fragment);
                    break;
                case 8:
                    this.f2086t.k1(null);
                    break;
                case 9:
                    this.f2086t.k1(fragment);
                    break;
                case 10:
                    this.f2086t.j1(fragment, aVar.f2241g);
                    break;
            }
            if (!this.f2233r && aVar.f2235a != 3 && fragment != null && !FragmentManager.P) {
                this.f2086t.N0(fragment);
            }
        }
        if (this.f2233r || !z8 || FragmentManager.P) {
            return;
        }
        FragmentManager fragmentManager = this.f2086t;
        fragmentManager.O0(fragmentManager.f2028q, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment s(java.util.ArrayList<androidx.fragment.app.Fragment> r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<androidx.fragment.app.s$a> r5 = r0.f2218c
            int r5 = r5.size()
            if (r4 >= r5) goto Lba
            java.util.ArrayList<androidx.fragment.app.s$a> r5 = r0.f2218c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.s$a r5 = (androidx.fragment.app.s.a) r5
            int r6 = r5.f2235a
            r7 = 0
            r8 = 1
            if (r6 == r8) goto Lb2
            r9 = 2
            r10 = 3
            r11 = 9
            if (r6 == r9) goto L58
            if (r6 == r10) goto L41
            r9 = 6
            if (r6 == r9) goto L41
            r7 = 7
            if (r6 == r7) goto Lb2
            r7 = 8
            if (r6 == r7) goto L31
            goto Lb7
        L31:
            java.util.ArrayList<androidx.fragment.app.s$a> r6 = r0.f2218c
            androidx.fragment.app.s$a r7 = new androidx.fragment.app.s$a
            r7.<init>(r11, r3)
            r6.add(r4, r7)
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f2236b
            goto Lb7
        L41:
            androidx.fragment.app.Fragment r6 = r5.f2236b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f2236b
            if (r5 != r3) goto Lb7
            java.util.ArrayList<androidx.fragment.app.s$a> r3 = r0.f2218c
            androidx.fragment.app.s$a r6 = new androidx.fragment.app.s$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r7
            goto Lb7
        L58:
            androidx.fragment.app.Fragment r6 = r5.f2236b
            int r9 = r6.D
            int r12 = r17.size()
            int r12 = r12 - r8
            r13 = 0
        L62:
            if (r12 < 0) goto La2
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.D
            if (r15 != r9) goto L9f
            if (r14 != r6) goto L72
            r13 = 1
            goto L9f
        L72:
            if (r14 != r3) goto L81
            java.util.ArrayList<androidx.fragment.app.s$a> r3 = r0.f2218c
            androidx.fragment.app.s$a r15 = new androidx.fragment.app.s$a
            r15.<init>(r11, r14)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r7
        L81:
            androidx.fragment.app.s$a r15 = new androidx.fragment.app.s$a
            r15.<init>(r10, r14)
            int r2 = r5.f2237c
            r15.f2237c = r2
            int r2 = r5.f2239e
            r15.f2239e = r2
            int r2 = r5.f2238d
            r15.f2238d = r2
            int r2 = r5.f2240f
            r15.f2240f = r2
            java.util.ArrayList<androidx.fragment.app.s$a> r2 = r0.f2218c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r8
        L9f:
            int r12 = r12 + (-1)
            goto L62
        La2:
            if (r13 == 0) goto Lac
            java.util.ArrayList<androidx.fragment.app.s$a> r2 = r0.f2218c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lb7
        Lac:
            r5.f2235a = r8
            r1.add(r6)
            goto Lb7
        Lb2:
            androidx.fragment.app.Fragment r2 = r5.f2236b
            r1.add(r2)
        Lb7:
            int r4 = r4 + r8
            goto L7
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.s(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    public String t() {
        return this.f2226k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2088v >= 0) {
            sb.append(" #");
            sb.append(this.f2088v);
        }
        if (this.f2226k != null) {
            sb.append(" ");
            sb.append(this.f2226k);
        }
        sb.append("}");
        return sb.toString();
    }

    boolean u(int i8) {
        int size = this.f2218c.size();
        for (int i9 = 0; i9 < size; i9++) {
            Fragment fragment = this.f2218c.get(i9).f2236b;
            int i10 = fragment != null ? fragment.D : 0;
            if (i10 != 0 && i10 == i8) {
                return true;
            }
        }
        return false;
    }

    boolean v(ArrayList<a> arrayList, int i8, int i9) {
        if (i9 == i8) {
            return false;
        }
        int size = this.f2218c.size();
        int i10 = -1;
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = this.f2218c.get(i11).f2236b;
            int i12 = fragment != null ? fragment.D : 0;
            if (i12 != 0 && i12 != i10) {
                for (int i13 = i8; i13 < i9; i13++) {
                    a aVar = arrayList.get(i13);
                    int size2 = aVar.f2218c.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        Fragment fragment2 = aVar.f2218c.get(i14).f2236b;
                        if ((fragment2 != null ? fragment2.D : 0) == i12) {
                            return true;
                        }
                    }
                }
                i10 = i12;
            }
        }
        return false;
    }

    boolean x() {
        for (int i8 = 0; i8 < this.f2218c.size(); i8++) {
            if (w(this.f2218c.get(i8))) {
                return true;
            }
        }
        return false;
    }

    public void y() {
        if (this.f2234s != null) {
            for (int i8 = 0; i8 < this.f2234s.size(); i8++) {
                this.f2234s.get(i8).run();
            }
            this.f2234s = null;
        }
    }

    void z(Fragment.h hVar) {
        for (int i8 = 0; i8 < this.f2218c.size(); i8++) {
            s.a aVar = this.f2218c.get(i8);
            if (w(aVar)) {
                aVar.f2236b.L1(hVar);
            }
        }
    }
}
