package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzpp extends zzqg implements View.OnClickListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: q, reason: collision with root package name */
    @VisibleForTesting
    static final String[] f9761q = {"2011", "1009", "3010"};

    /* renamed from: h, reason: collision with root package name */
    private final WeakReference<View> f9763h;

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    private zzoz f9767l;

    /* renamed from: m, reason: collision with root package name */
    @VisibleForTesting
    private View f9768m;

    /* renamed from: g, reason: collision with root package name */
    private final Object f9762g = new Object();

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, WeakReference<View>> f9764i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, WeakReference<View>> f9765j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    private final Map<String, WeakReference<View>> f9766k = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    private Point f9769n = new Point();

    /* renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    private Point f9770o = new Point();

    /* renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    private WeakReference<zzfp> f9771p = new WeakReference<>(null);

    public zzpp(View view, HashMap<String, View> map, HashMap<String, View> map2) {
        zzbv.B();
        zzaor.a(view, this);
        zzbv.B();
        zzaor.b(view, this);
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        this.f9763h = new WeakReference<>(view);
        for (Map.Entry<String, View> entry : map.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            if (value != null) {
                this.f9764i.put(key, new WeakReference<>(value));
                if (!"1098".equals(key) && !"3011".equals(key)) {
                    value.setOnTouchListener(this);
                    value.setClickable(true);
                    value.setOnClickListener(this);
                }
            }
        }
        this.f9766k.putAll(this.f9764i);
        for (Map.Entry<String, View> entry2 : map2.entrySet()) {
            View value2 = entry2.getValue();
            if (value2 != null) {
                this.f9765j.put(entry2.getKey(), new WeakReference<>(value2));
                value2.setOnTouchListener(this);
            }
        }
        this.f9766k.putAll(this.f9765j);
        zznk.a(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m7(zzpd zzpdVar) {
        View view;
        synchronized (this.f9762g) {
            String[] strArr = f9761q;
            int length = strArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    view = null;
                    break;
                }
                WeakReference<View> weakReference = this.f9766k.get(strArr[i8]);
                if (weakReference != null) {
                    view = weakReference.get();
                    break;
                }
                i8++;
            }
            if (!(view instanceof FrameLayout)) {
                zzpdVar.R0();
                return;
            }
            uh uhVar = new uh(this, view);
            if (zzpdVar instanceof zzoy) {
                zzpdVar.g(view, uhVar);
            } else {
                zzpdVar.N0(view, uhVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p7(String[] strArr) {
        for (String str : strArr) {
            if (this.f9764i.get(str) != null) {
                return true;
            }
        }
        for (String str2 : strArr) {
            if (this.f9765j.get(str2) != null) {
                return false;
            }
        }
        return false;
    }

    private final void q7(View view) {
        synchronized (this.f9762g) {
            zzoz zzozVarX = this.f9767l;
            if (zzozVarX != null) {
                if (zzozVarX instanceof zzoy) {
                    zzozVarX = ((zzoy) zzozVarX).x();
                }
                if (zzozVarX != null) {
                    zzozVarX.Q0(view);
                }
            }
        }
    }

    @VisibleForTesting
    private final int r7(int i8) {
        int iJ;
        synchronized (this.f9762g) {
            zzkb.b();
            iJ = zzamu.j(this.f9767l.getContext(), i8);
        }
        return iJ;
    }

    @Override // com.google.android.gms.internal.ads.zzqf
    public final void G0(IObjectWrapper iObjectWrapper) {
        int i8;
        KeyEvent.Callback callback;
        synchronized (this.f9762g) {
            q7(null);
            Object objT = ObjectWrapper.T(iObjectWrapper);
            if (!(objT instanceof zzpd)) {
                zzane.i("Not an instance of native engine. This is most likely a transient error");
                return;
            }
            zzpd zzpdVar = (zzpd) objT;
            if (!zzpdVar.K0()) {
                zzane.a("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                return;
            }
            View view = this.f9763h.get();
            if (this.f9767l != null && view != null && ((Boolean) zzkb.g().c(zznk.U2)).booleanValue()) {
                this.f9767l.G0(view, this.f9766k);
            }
            synchronized (this.f9762g) {
                zzoz zzozVar = this.f9767l;
                i8 = 0;
                if (zzozVar instanceof zzpd) {
                    zzpd zzpdVar2 = (zzpd) zzozVar;
                    View view2 = this.f9763h.get();
                    if (zzpdVar2 != null && zzpdVar2.getContext() != null && view2 != null && zzbv.C().x(view2.getContext())) {
                        zzaix zzaixVarL = zzpdVar2.l();
                        if (zzaixVarL != null) {
                            zzaixVarL.c(false);
                        }
                        zzfp zzfpVar = this.f9771p.get();
                        if (zzfpVar != null && zzaixVarL != null) {
                            zzfpVar.f(zzaixVarL);
                        }
                    }
                }
            }
            zzoz zzozVar2 = this.f9767l;
            if ((zzozVar2 instanceof zzoy) && ((zzoy) zzozVar2).w()) {
                ((zzoy) this.f9767l).v(zzpdVar);
            } else {
                this.f9767l = zzpdVar;
                if (zzpdVar instanceof zzoy) {
                    ((zzoy) zzpdVar).v(null);
                }
            }
            String[] strArr = {"1098", "3011"};
            while (true) {
                if (i8 >= 2) {
                    callback = null;
                    break;
                }
                WeakReference<View> weakReference = this.f9766k.get(strArr[i8]);
                if (weakReference != null) {
                    callback = (View) weakReference.get();
                    break;
                }
                i8++;
            }
            if (callback == null) {
                zzane.i("Ad choices asset view is not provided.");
            } else {
                ViewGroup viewGroup = callback instanceof ViewGroup ? (ViewGroup) callback : null;
                if (viewGroup != null) {
                    View viewM0 = zzpdVar.M0(this, true);
                    this.f9768m = viewM0;
                    if (viewM0 != null) {
                        this.f9766k.put("1007", new WeakReference<>(this.f9768m));
                        this.f9764i.put("1007", new WeakReference<>(this.f9768m));
                        viewGroup.removeAllViews();
                        viewGroup.addView(this.f9768m);
                    }
                }
            }
            zzpdVar.b(view, this.f9764i, this.f9765j, this, this);
            zzakk.f8052h.post(new th(this, zzpdVar));
            q7(view);
            this.f9767l.U0(view);
            synchronized (this.f9762g) {
                zzoz zzozVar3 = this.f9767l;
                if (zzozVar3 instanceof zzpd) {
                    zzpd zzpdVar3 = (zzpd) zzozVar3;
                    View view3 = this.f9763h.get();
                    if (zzpdVar3 != null && zzpdVar3.getContext() != null && view3 != null && zzbv.C().x(view3.getContext())) {
                        zzfp zzfpVar2 = this.f9771p.get();
                        if (zzfpVar2 == null) {
                            zzfpVar2 = new zzfp(view3.getContext(), view3);
                            this.f9771p = new WeakReference<>(zzfpVar2);
                        }
                        zzfpVar2.d(zzpdVar3.l());
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqf
    public final void R0(IObjectWrapper iObjectWrapper) {
        synchronized (this.f9762g) {
            this.f9767l.H0((View) ObjectWrapper.T(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqf
    public final void W5() {
        synchronized (this.f9762g) {
            this.f9768m = null;
            this.f9767l = null;
            this.f9769n = null;
            this.f9770o = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Map<String, WeakReference<View>> map;
        synchronized (this.f9762g) {
            if (this.f9767l == null) {
                return;
            }
            View view2 = this.f9763h.get();
            if (view2 == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("x", r7(this.f9769n.x));
            bundle.putFloat("y", r7(this.f9769n.y));
            bundle.putFloat("start_x", r7(this.f9770o.x));
            bundle.putFloat("start_y", r7(this.f9770o.y));
            View view3 = this.f9768m;
            if (view3 == null || !view3.equals(view)) {
                this.f9767l.F0(view, this.f9766k, bundle, view2);
            } else {
                zzoz zzozVarX = this.f9767l;
                if (!(zzozVarX instanceof zzoy)) {
                    str = "1007";
                    map = this.f9766k;
                } else if (((zzoy) zzozVarX).x() != null) {
                    zzozVarX = ((zzoy) this.f9767l).x();
                    str = "1007";
                    map = this.f9766k;
                }
                zzozVarX.J0(view, str, bundle, map, view2);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view;
        synchronized (this.f9762g) {
            if (this.f9767l != null && (view = this.f9763h.get()) != null) {
                this.f9767l.O0(view, this.f9766k);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        View view;
        synchronized (this.f9762g) {
            if (this.f9767l != null && (view = this.f9763h.get()) != null) {
                this.f9767l.O0(view, this.f9766k);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        synchronized (this.f9762g) {
            if (this.f9767l == null) {
                return false;
            }
            View view2 = this.f9763h.get();
            if (view2 == null) {
                return false;
            }
            view2.getLocationOnScreen(new int[2]);
            Point point = new Point((int) (motionEvent.getRawX() - r2[0]), (int) (motionEvent.getRawY() - r2[1]));
            this.f9769n = point;
            if (motionEvent.getAction() == 0) {
                this.f9770o = point;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(point.x, point.y);
            this.f9767l.L0(motionEventObtain);
            motionEventObtain.recycle();
            return false;
        }
    }
}
