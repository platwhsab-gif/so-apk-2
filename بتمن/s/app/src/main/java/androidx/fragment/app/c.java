package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;

/* loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: h0, reason: collision with root package name */
    private Handler f2131h0;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f2140q0;

    /* renamed from: s0, reason: collision with root package name */
    private Dialog f2142s0;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f2143t0;

    /* renamed from: u0, reason: collision with root package name */
    private boolean f2144u0;

    /* renamed from: v0, reason: collision with root package name */
    private boolean f2145v0;

    /* renamed from: i0, reason: collision with root package name */
    private Runnable f2132i0 = new a();

    /* renamed from: j0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f2133j0 = new b();

    /* renamed from: k0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f2134k0 = new DialogInterfaceOnDismissListenerC0032c();

    /* renamed from: l0, reason: collision with root package name */
    private int f2135l0 = 0;

    /* renamed from: m0, reason: collision with root package name */
    private int f2136m0 = 0;

    /* renamed from: n0, reason: collision with root package name */
    private boolean f2137n0 = true;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f2138o0 = true;

    /* renamed from: p0, reason: collision with root package name */
    private int f2139p0 = -1;

    /* renamed from: r0, reason: collision with root package name */
    private Observer<LifecycleOwner> f2141r0 = new d();

    /* renamed from: w0, reason: collision with root package name */
    private boolean f2146w0 = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            c.this.f2134k0.onDismiss(c.this.f2142s0);
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (c.this.f2142s0 != null) {
                c cVar = c.this;
                cVar.onCancel(cVar.f2142s0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC0032c implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC0032c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (c.this.f2142s0 != null) {
                c cVar = c.this;
                cVar.onDismiss(cVar.f2142s0);
            }
        }
    }

    class d implements Observer<LifecycleOwner> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner == null || !c.this.f2138o0) {
                return;
            }
            View viewY1 = c.this.y1();
            if (viewY1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (c.this.f2142s0 != null) {
                if (FragmentManager.F0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + c.this.f2142s0);
                }
                c.this.f2142s0.setContentView(viewY1);
            }
        }
    }

    class e extends f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f2151a;

        e(f fVar) {
            this.f2151a = fVar;
        }

        @Override // androidx.fragment.app.f
        public View d(int i8) {
            return this.f2151a.e() ? this.f2151a.d(i8) : c.this.c2(i8);
        }

        @Override // androidx.fragment.app.f
        public boolean e() {
            return this.f2151a.e() || c.this.d2();
        }
    }

    private void Z1(boolean z8, boolean z9) {
        if (this.f2144u0) {
            return;
        }
        this.f2144u0 = true;
        this.f2145v0 = false;
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f2142s0.dismiss();
            if (!z9) {
                if (Looper.myLooper() == this.f2131h0.getLooper()) {
                    onDismiss(this.f2142s0);
                } else {
                    this.f2131h0.post(this.f2132i0);
                }
            }
        }
        this.f2143t0 = true;
        if (this.f2139p0 >= 0) {
            G().U0(this.f2139p0, 1);
            this.f2139p0 = -1;
            return;
        }
        s sVarM = G().m();
        sVarM.k(this);
        if (z8) {
            sVarM.g();
        } else {
            sVarM.f();
        }
    }

    private void e2(Bundle bundle) {
        if (this.f2138o0 && !this.f2146w0) {
            try {
                this.f2140q0 = true;
                Dialog dialogB2 = b2(bundle);
                this.f2142s0 = dialogB2;
                if (this.f2138o0) {
                    g2(dialogB2, this.f2135l0);
                    Context contextR = r();
                    if (contextR instanceof Activity) {
                        this.f2142s0.setOwnerActivity((Activity) contextR);
                    }
                    this.f2142s0.setCancelable(this.f2137n0);
                    this.f2142s0.setOnCancelListener(this.f2133j0);
                    this.f2142s0.setOnDismissListener(this.f2134k0);
                    this.f2146w0 = true;
                } else {
                    this.f2142s0 = null;
                }
            } finally {
                this.f2140q0 = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void D0() {
        super.D0();
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            this.f2143t0 = true;
            dialog.setOnDismissListener(null);
            this.f2142s0.dismiss();
            if (!this.f2144u0) {
                onDismiss(this.f2142s0);
            }
            this.f2142s0 = null;
            this.f2146w0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void E0() {
        super.E0();
        if (!this.f2145v0 && !this.f2144u0) {
            this.f2144u0 = true;
        }
        Y().removeObserver(this.f2141r0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater F0(Bundle bundle) {
        StringBuilder sb;
        String str;
        LayoutInflater layoutInflaterF0 = super.F0(bundle);
        if (this.f2138o0 && !this.f2140q0) {
            e2(bundle);
            if (FragmentManager.F0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f2142s0;
            return dialog != null ? layoutInflaterF0.cloneInContext(dialog.getContext()) : layoutInflaterF0;
        }
        if (FragmentManager.F0(2)) {
            String str2 = "getting layout inflater for DialogFragment " + this;
            if (this.f2138o0) {
                sb = new StringBuilder();
                str = "mCreatingDialog = true: ";
            } else {
                sb = new StringBuilder();
                str = "mShowsDialog = false: ";
            }
            sb.append(str);
            sb.append(str2);
            Log.d("FragmentManager", sb.toString());
        }
        return layoutInflaterF0;
    }

    @Override // androidx.fragment.app.Fragment
    public void S0(Bundle bundle) {
        super.S0(bundle);
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i8 = this.f2135l0;
        if (i8 != 0) {
            bundle.putInt("android:style", i8);
        }
        int i9 = this.f2136m0;
        if (i9 != 0) {
            bundle.putInt("android:theme", i9);
        }
        boolean z8 = this.f2137n0;
        if (!z8) {
            bundle.putBoolean("android:cancelable", z8);
        }
        boolean z9 = this.f2138o0;
        if (!z9) {
            bundle.putBoolean("android:showsDialog", z9);
        }
        int i10 = this.f2139p0;
        if (i10 != -1) {
            bundle.putInt("android:backStackId", i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        super.T0();
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            this.f2143t0 = false;
            dialog.show();
            View decorView = this.f2142s0.getWindow().getDecorView();
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            androidx.savedstate.c.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        super.U0();
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void W0(Bundle bundle) {
        Bundle bundle2;
        super.W0(bundle);
        if (this.f2142s0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f2142s0.onRestoreInstanceState(bundle2);
    }

    public int a2() {
        return this.f2136m0;
    }

    public Dialog b2(Bundle bundle) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(x1(), a2());
    }

    View c2(int i8) {
        Dialog dialog = this.f2142s0;
        if (dialog != null) {
            return dialog.findViewById(i8);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    void d1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.d1(layoutInflater, viewGroup, bundle);
        if (this.N != null || this.f2142s0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f2142s0.onRestoreInstanceState(bundle2);
    }

    boolean d2() {
        return this.f2146w0;
    }

    @Override // androidx.fragment.app.Fragment
    f e() {
        return new e(super.e());
    }

    public void f2(boolean z8) {
        this.f2138o0 = z8;
    }

    public void g2(Dialog dialog, int i8) {
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void h2(FragmentManager fragmentManager, String str) {
        this.f2144u0 = false;
        this.f2145v0 = true;
        s sVarM = fragmentManager.m();
        sVarM.d(this, str);
        sVarM.f();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f2143t0) {
            return;
        }
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        Z1(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void t0(Context context) {
        super.t0(context);
        Y().observeForever(this.f2141r0);
        if (this.f2145v0) {
            return;
        }
        this.f2144u0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void w0(Bundle bundle) {
        super.w0(bundle);
        this.f2131h0 = new Handler();
        this.f2138o0 = this.D == 0;
        if (bundle != null) {
            this.f2135l0 = bundle.getInt("android:style", 0);
            this.f2136m0 = bundle.getInt("android:theme", 0);
            this.f2137n0 = bundle.getBoolean("android:cancelable", true);
            this.f2138o0 = bundle.getBoolean("android:showsDialog", this.f2138o0);
            this.f2139p0 = bundle.getInt("android:backStackId", -1);
        }
    }
}
