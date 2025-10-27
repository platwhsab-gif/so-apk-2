package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f4049g;

    /* renamed from: h, reason: collision with root package name */
    private final RequestManagerTreeNode f4050h;

    /* renamed from: i, reason: collision with root package name */
    private final Set<RequestManagerFragment> f4051i;

    /* renamed from: j, reason: collision with root package name */
    private RequestManager f4052j;

    /* renamed from: k, reason: collision with root package name */
    private RequestManagerFragment f4053k;

    /* renamed from: l, reason: collision with root package name */
    private Fragment f4054l;

    private class a implements RequestManagerTreeNode {
        a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        public Set<RequestManager> a() {
            Set<RequestManagerFragment> setB = RequestManagerFragment.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (RequestManagerFragment requestManagerFragment : setB) {
                if (requestManagerFragment.e() != null) {
                    hashSet.add(requestManagerFragment.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + "}";
        }
    }

    public RequestManagerFragment() {
        this(new com.bumptech.glide.manager.a());
    }

    @SuppressLint({"ValidFragment"})
    RequestManagerFragment(com.bumptech.glide.manager.a aVar) {
        this.f4050h = new a();
        this.f4051i = new HashSet();
        this.f4049g = aVar;
    }

    private void a(RequestManagerFragment requestManagerFragment) {
        this.f4051i.add(requestManagerFragment);
    }

    @TargetApi(17)
    private Fragment d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f4054l;
    }

    @TargetApi(17)
    private boolean g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(Activity activity) {
        l();
        RequestManagerFragment requestManagerFragmentI = Glide.c(activity).k().i(activity);
        this.f4053k = requestManagerFragmentI;
        if (equals(requestManagerFragmentI)) {
            return;
        }
        this.f4053k.a(this);
    }

    private void i(RequestManagerFragment requestManagerFragment) {
        this.f4051i.remove(requestManagerFragment);
    }

    private void l() {
        RequestManagerFragment requestManagerFragment = this.f4053k;
        if (requestManagerFragment != null) {
            requestManagerFragment.i(this);
            this.f4053k = null;
        }
    }

    @TargetApi(17)
    Set<RequestManagerFragment> b() {
        if (equals(this.f4053k)) {
            return Collections.unmodifiableSet(this.f4051i);
        }
        if (this.f4053k == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.f4053k.b()) {
            if (g(requestManagerFragment.getParentFragment())) {
                hashSet.add(requestManagerFragment);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.manager.a c() {
        return this.f4049g;
    }

    public RequestManager e() {
        return this.f4052j;
    }

    public RequestManagerTreeNode f() {
        return this.f4050h;
    }

    void j(Fragment fragment) {
        this.f4054l = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(RequestManager requestManager) {
        this.f4052j = requestManager;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e8) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e8);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f4049g.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f4049g.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f4049g.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }
}
