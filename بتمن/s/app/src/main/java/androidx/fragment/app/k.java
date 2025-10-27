package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;

/* loaded from: classes.dex */
class k implements LayoutInflater.Factory2 {

    /* renamed from: g, reason: collision with root package name */
    final FragmentManager f2190g;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ q f2191g;

        a(q qVar) {
            this.f2191g = qVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f2191g.k();
            this.f2191g.m();
            y.n((ViewGroup) fragmentK.N.getParent(), k.this.f2190g).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    k(FragmentManager fragmentManager) {
        this.f2190g = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        q qVarW;
        StringBuilder sb;
        String str2;
        if (g.class.getName().equals(str)) {
            return new g(context, attributeSet, this.f2190g);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R.styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !i.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentH0 = resourceId != -1 ? this.f2190g.h0(resourceId) : null;
        if (fragmentH0 == null && string != null) {
            fragmentH0 = this.f2190g.i0(string);
        }
        if (fragmentH0 == null && id != -1) {
            fragmentH0 = this.f2190g.h0(id);
        }
        if (fragmentH0 == null) {
            fragmentH0 = this.f2190g.q0().a(context.getClassLoader(), attributeValue);
            fragmentH0.f1974t = true;
            fragmentH0.C = resourceId != 0 ? resourceId : id;
            fragmentH0.D = id;
            fragmentH0.E = string;
            fragmentH0.f1975u = true;
            FragmentManager fragmentManager = this.f2190g;
            fragmentH0.f1979y = fragmentManager;
            fragmentH0.f1980z = fragmentManager.t0();
            fragmentH0.I0(this.f2190g.t0().h(), attributeSet, fragmentH0.f1962h);
            qVarW = this.f2190g.g(fragmentH0);
            if (FragmentManager.F0(2)) {
                sb = new StringBuilder();
                sb.append("Fragment ");
                sb.append(fragmentH0);
                str2 = " has been inflated via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
                Log.v("FragmentManager", sb.toString());
            }
        } else {
            if (fragmentH0.f1975u) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentH0.f1975u = true;
            FragmentManager fragmentManager2 = this.f2190g;
            fragmentH0.f1979y = fragmentManager2;
            fragmentH0.f1980z = fragmentManager2.t0();
            fragmentH0.I0(this.f2190g.t0().h(), attributeSet, fragmentH0.f1962h);
            qVarW = this.f2190g.w(fragmentH0);
            if (FragmentManager.F0(2)) {
                sb = new StringBuilder();
                sb.append("Retained Fragment ");
                sb.append(fragmentH0);
                str2 = " has been re-attached via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
                Log.v("FragmentManager", sb.toString());
            }
        }
        fragmentH0.M = (ViewGroup) view;
        qVarW.m();
        qVarW.j();
        View view2 = fragmentH0.N;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentH0.N.getTag() == null) {
            fragmentH0.N.setTag(string);
        }
        fragmentH0.N.addOnAttachStateChangeListener(new a(qVarW));
        return fragmentH0.N;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
