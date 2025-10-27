package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: h0, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f4069h0;

    /* renamed from: i0, reason: collision with root package name */
    private final RequestManagerTreeNode f4070i0;

    /* renamed from: j0, reason: collision with root package name */
    private final Set<SupportRequestManagerFragment> f4071j0;

    /* renamed from: k0, reason: collision with root package name */
    private SupportRequestManagerFragment f4072k0;

    /* renamed from: l0, reason: collision with root package name */
    private RequestManager f4073l0;

    /* renamed from: m0, reason: collision with root package name */
    private Fragment f4074m0;

    private class a implements RequestManagerTreeNode {
        a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        public Set<RequestManager> a() {
            Set<SupportRequestManagerFragment> setX1 = SupportRequestManagerFragment.this.X1();
            HashSet hashSet = new HashSet(setX1.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : setX1) {
                if (supportRequestManagerFragment.a2() != null) {
                    hashSet.add(supportRequestManagerFragment.a2());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new com.bumptech.glide.manager.a());
    }

    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(com.bumptech.glide.manager.a aVar) {
        this.f4070i0 = new a();
        this.f4071j0 = new HashSet();
        this.f4069h0 = aVar;
    }

    private void W1(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f4071j0.add(supportRequestManagerFragment);
    }

    private Fragment Z1() {
        Fragment fragmentF = F();
        return fragmentF != null ? fragmentF : this.f4074m0;
    }

    private static FragmentManager c2(Fragment fragment) {
        while (fragment.F() != null) {
            fragment = fragment.F();
        }
        return fragment.z();
    }

    private boolean d2(Fragment fragment) {
        Fragment fragmentZ1 = Z1();
        while (true) {
            Fragment fragmentF = fragment.F();
            if (fragmentF == null) {
                return false;
            }
            if (fragmentF.equals(fragmentZ1)) {
                return true;
            }
            fragment = fragment.F();
        }
    }

    private void e2(Context context, FragmentManager fragmentManager) {
        i2();
        SupportRequestManagerFragment supportRequestManagerFragmentK = Glide.c(context).k().k(fragmentManager);
        this.f4072k0 = supportRequestManagerFragmentK;
        if (equals(supportRequestManagerFragmentK)) {
            return;
        }
        this.f4072k0.W1(this);
    }

    private void f2(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f4071j0.remove(supportRequestManagerFragment);
    }

    private void i2() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f4072k0;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.f2(this);
            this.f4072k0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void B0() {
        super.B0();
        this.f4069h0.c();
        i2();
    }

    @Override // androidx.fragment.app.Fragment
    public void E0() {
        super.E0();
        this.f4074m0 = null;
        i2();
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        super.T0();
        this.f4069h0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        super.U0();
        this.f4069h0.e();
    }

    Set<SupportRequestManagerFragment> X1() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f4072k0;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f4071j0);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f4072k0.X1()) {
            if (d2(supportRequestManagerFragment2.Z1())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.manager.a Y1() {
        return this.f4069h0;
    }

    public RequestManager a2() {
        return this.f4073l0;
    }

    public RequestManagerTreeNode b2() {
        return this.f4070i0;
    }

    void g2(Fragment fragment) {
        FragmentManager fragmentManagerC2;
        this.f4074m0 = fragment;
        if (fragment == null || fragment.r() == null || (fragmentManagerC2 = c2(fragment)) == null) {
            return;
        }
        e2(fragment.r(), fragmentManagerC2);
    }

    public void h2(RequestManager requestManager) {
        this.f4073l0 = requestManager;
    }

    @Override // androidx.fragment.app.Fragment
    public void t0(Context context) {
        super.t0(context);
        FragmentManager fragmentManagerC2 = c2(this);
        if (fragmentManagerC2 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                e2(r(), fragmentManagerC2);
            } catch (IllegalStateException e8) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e8);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + Z1() + "}";
    }
}
