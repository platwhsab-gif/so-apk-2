package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public class zzpd implements zzoz {

    /* renamed from: b, reason: collision with root package name */
    private final zzpa f9727b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f9728c;

    /* renamed from: d, reason: collision with root package name */
    private final zzok f9729d;

    /* renamed from: e, reason: collision with root package name */
    private final JSONObject f9730e;

    /* renamed from: f, reason: collision with root package name */
    private final zzacm f9731f;

    /* renamed from: g, reason: collision with root package name */
    private final zzpb f9732g;

    /* renamed from: h, reason: collision with root package name */
    private final zzci f9733h;

    /* renamed from: i, reason: collision with root package name */
    private final zzang f9734i;

    /* renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    boolean f9735j;

    /* renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    boolean f9736k;

    /* renamed from: l, reason: collision with root package name */
    private String f9737l;

    /* renamed from: m, reason: collision with root package name */
    private zzaix f9738m;

    /* renamed from: a, reason: collision with root package name */
    private final Object f9726a = new Object();

    /* renamed from: n, reason: collision with root package name */
    private WeakReference<View> f9739n = null;

    public zzpd(Context context, zzpa zzpaVar, zzacm zzacmVar, zzci zzciVar, JSONObject jSONObject, zzpb zzpbVar, zzang zzangVar, String str) {
        this.f9728c = context;
        this.f9727b = zzpaVar;
        this.f9731f = zzacmVar;
        this.f9733h = zzciVar;
        this.f9730e = jSONObject;
        this.f9732g = zzpbVar;
        this.f9734i = zzangVar;
        this.f9737l = str;
        this.f9729d = new zzok(zzacmVar);
    }

    private final JSONObject a(Map<String, WeakReference<View>> map, View view) {
        JSONObject jSONObjectF;
        JSONObject jSONObject = new JSONObject();
        if (map == null || view == null) {
            return jSONObject;
        }
        int[] iArrN = n(view);
        synchronized (map) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view2 = entry.getValue().get();
                if (view2 != null) {
                    int[] iArrN2 = n(view2);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("width", t(view2.getMeasuredWidth()));
                        jSONObject3.put("height", t(view2.getMeasuredHeight()));
                        jSONObject3.put("x", t(iArrN2[0] - iArrN[0]));
                        jSONObject3.put("y", t(iArrN2[1] - iArrN[1]));
                        jSONObject3.put("relative_to", "ad_view");
                        jSONObject2.put("frame", jSONObject3);
                        Rect rect = new Rect();
                        if (view2.getLocalVisibleRect(rect)) {
                            jSONObjectF = f(rect);
                        } else {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("width", 0);
                            jSONObject4.put("height", 0);
                            jSONObject4.put("x", t(iArrN2[0] - iArrN[0]));
                            jSONObject4.put("y", t(iArrN2[1] - iArrN[1]));
                            jSONObject4.put("relative_to", "ad_view");
                            jSONObjectF = jSONObject4;
                        }
                        jSONObject2.put("visible_bounds", jSONObjectF);
                        if (view2 instanceof TextView) {
                            TextView textView = (TextView) view2;
                            jSONObject2.put("text_color", textView.getCurrentTextColor());
                            jSONObject2.put("font_size", textView.getTextSize());
                            jSONObject2.put("text", textView.getText());
                        }
                        jSONObject.put(entry.getKey(), jSONObject2);
                    } catch (JSONException unused) {
                        zzane.i("Unable to get asset views information");
                    }
                }
            }
        }
        return jSONObject;
    }

    private final void c(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6) {
        Preconditions.f("Invalid call from a non-UI thread.");
        try {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("ad", this.f9730e);
            if (jSONObject2 != null) {
                jSONObject7.put("asset_view_signal", jSONObject2);
            }
            if (jSONObject != null) {
                jSONObject7.put("ad_view_signal", jSONObject);
            }
            if (jSONObject5 != null) {
                jSONObject7.put("click_signal", jSONObject5);
            }
            if (jSONObject3 != null) {
                jSONObject7.put("scroll_view_signal", jSONObject3);
            }
            if (jSONObject4 != null) {
                jSONObject7.put("lock_screen_signal", jSONObject4);
            }
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("asset_id", str);
            jSONObject8.put("template", this.f9732g.u3());
            zzbv.h();
            jSONObject8.put("is_privileged_process", zzakq.u());
            boolean z8 = true;
            if (((Boolean) zzkb.g().c(zznk.f9476f3)).booleanValue() && this.f9729d.d() != null && this.f9730e.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject8.put("custom_one_point_five_click_eligible", true);
            }
            jSONObject8.put("timestamp", zzbv.m().b());
            jSONObject8.put("has_custom_click_handler", this.f9727b.b6(this.f9732g.y()) != null);
            if (this.f9727b.b6(this.f9732g.y()) == null) {
                z8 = false;
            }
            jSONObject7.put("has_custom_click_handler", z8);
            try {
                JSONObject jSONObjectOptJSONObject = this.f9730e.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObject8.put("click_signals", this.f9733h.f().a(this.f9728c, jSONObjectOptJSONObject.optString("click_string"), view));
            } catch (Exception e8) {
                zzane.d("Exception obtaining click signals", e8);
            }
            jSONObject7.put("click", jSONObject8);
            if (jSONObject6 != null) {
                jSONObject7.put("provided_signals", jSONObject6);
            }
            jSONObject7.put("ads_id", this.f9737l);
            zzanm.a(this.f9731f.V(jSONObject7), "NativeAdEngineImpl.performClick");
        } catch (JSONException e9) {
            zzane.d("Unable to create click JSON.", e9);
        }
    }

    private final boolean d(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Preconditions.f("Invalid call from a non-UI thread.");
        if (this.f9735j) {
            return true;
        }
        this.f9735j = true;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f9730e);
            jSONObject6.put("ads_id", this.f9737l);
            if (jSONObject2 != null) {
                jSONObject6.put("asset_view_signal", jSONObject2);
            }
            if (jSONObject != null) {
                jSONObject6.put("ad_view_signal", jSONObject);
            }
            if (jSONObject3 != null) {
                jSONObject6.put("scroll_view_signal", jSONObject3);
            }
            if (jSONObject4 != null) {
                jSONObject6.put("lock_screen_signal", jSONObject4);
            }
            if (jSONObject5 != null) {
                jSONObject6.put("provided_signals", jSONObject5);
            }
            zzanm.a(this.f9731f.Y(jSONObject6), "NativeAdEngineImpl.recordImpression");
            this.f9727b.c5(this);
            this.f9727b.V6();
            x0();
            return true;
        } catch (JSONException e8) {
            zzane.d("Unable to create impression JSON.", e8);
            return false;
        }
    }

    private final boolean e(String str) {
        JSONObject jSONObject = this.f9730e;
        JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("allow_pub_event_reporting");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        return jSONObjectOptJSONObject.optBoolean(str, false);
    }

    private final JSONObject f(Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", t(rect.right - rect.left));
        jSONObject.put("height", t(rect.bottom - rect.top));
        jSONObject.put("x", t(rect.left));
        jSONObject.put("y", t(rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    private static boolean m(View view) {
        return view.isShown() && view.getGlobalVisibleRect(new Rect(), null);
    }

    @VisibleForTesting
    private static int[] n(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    private final JSONObject o(View view) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (view == null) {
            return jSONObject2;
        }
        try {
            int[] iArrN = n(view);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", t(view.getMeasuredWidth()));
            jSONObject3.put("height", t(view.getMeasuredHeight()));
            jSONObject3.put("x", t(iArrN[0]));
            jSONObject3.put("y", t(iArrN[1]));
            jSONObject3.put("relative_to", "window");
            jSONObject2.put("frame", jSONObject3);
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                jSONObject = f(rect);
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("width", 0);
                jSONObject.put("height", 0);
                jSONObject.put("x", t(iArrN[0]));
                jSONObject.put("y", t(iArrN[1]));
                jSONObject.put("relative_to", "window");
            }
            jSONObject2.put("visible_bounds", jSONObject);
        } catch (Exception unused) {
            zzane.i("Unable to get native ad view bounding box");
        }
        return jSONObject2;
    }

    private static JSONObject q(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            zzbv.f();
            jSONObject.put("contained_in_scroll_view", zzakk.r0(view) != -1);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private final JSONObject r(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            zzbv.f();
            jSONObject.put("can_show_on_lock_screen", zzakk.q0(view));
            zzbv.f();
            jSONObject.put("is_keyguard_locked", zzakk.J(this.f9728c));
        } catch (JSONException unused) {
            zzane.i("Unable to get lock screen information");
        }
        return jSONObject;
    }

    @VisibleForTesting
    private final int t(int i8) {
        zzkb.b();
        return zzamu.j(this.f9728c, i8);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void E0() {
        this.f9727b.E0();
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void F0(View view, Map<String, WeakReference<View>> map, Bundle bundle, View view2) {
        String str;
        Preconditions.f("Invalid call from a non-UI thread.");
        if (map != null) {
            synchronized (map) {
                for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                    if (view.equals(entry.getValue().get())) {
                        J0(view, entry.getKey(), bundle, map, view2);
                        return;
                    }
                }
            }
        }
        if ("6".equals(this.f9732g.u3())) {
            str = "3099";
        } else {
            if (!"2".equals(this.f9732g.u3())) {
                if ("1".equals(this.f9732g.u3())) {
                    J0(view, "1099", bundle, map, view2);
                    return;
                }
                return;
            }
            str = "2099";
        }
        J0(view, str, bundle, map, view2);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void G0(View view, Map<String, WeakReference<View>> map) {
        if (((Boolean) zzkb.g().c(zznk.V2)).booleanValue()) {
            return;
        }
        view.setOnTouchListener(null);
        view.setClickable(false);
        view.setOnClickListener(null);
        if (map == null) {
            return;
        }
        synchronized (map) {
            Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = it.next().getValue().get();
                if (view2 != null) {
                    view2.setOnTouchListener(null);
                    view2.setClickable(false);
                    view2.setOnClickListener(null);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void H0(View view) {
        if (((Boolean) zzkb.g().c(zznk.f9476f3)).booleanValue()) {
            if (!this.f9730e.optBoolean("custom_one_point_five_click_enabled", false)) {
                zzane.i("Your account need to be whitelisted to use this feature.\nContact your account manager for more information.");
                return;
            }
            zzok zzokVar = this.f9729d;
            if (view != null) {
                view.setOnClickListener(zzokVar);
                view.setClickable(true);
                zzokVar.f9652l = new WeakReference<>(view);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void I0(View view, Map<String, WeakReference<View>> map) {
        d(o(view), a(map, view), q(view), r(view), null);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void J0(View view, String str, Bundle bundle, Map<String, WeakReference<View>> map, View view2) {
        JSONObject jSONObject;
        JSONObject jSONObjectA = a(map, view2);
        JSONObject jSONObjectO = o(view2);
        JSONObject jSONObjectQ = q(view2);
        JSONObject jSONObjectR = r(view2);
        JSONObject jSONObject2 = null;
        try {
            JSONObject jSONObjectI = zzbv.f().i(bundle, null);
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("click_point", jSONObjectI);
                jSONObject3.put("asset_id", str);
                jSONObject = jSONObject3;
            } catch (Exception e8) {
                e = e8;
                jSONObject2 = jSONObject3;
                zzane.d("Error occurred while grabbing click signals.", e);
                jSONObject = jSONObject2;
                c(view, jSONObjectO, jSONObjectA, jSONObjectQ, jSONObjectR, str, jSONObject, null);
            }
        } catch (Exception e9) {
            e = e9;
        }
        c(view, jSONObjectO, jSONObjectA, jSONObjectQ, jSONObjectR, str, jSONObject, null);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public boolean K0() {
        JSONObject jSONObject = this.f9730e;
        return jSONObject != null && jSONObject.optBoolean("allow_pub_owned_ad_view", false);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void L0(MotionEvent motionEvent) {
        this.f9733h.d(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public View M0(View.OnClickListener onClickListener, boolean z8) {
        zzoj zzojVarD4 = this.f9732g.d4();
        if (zzojVarD4 == null) {
            return null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (!z8) {
            int iR7 = zzojVarD4.r7();
            if (iR7 != 0) {
                if (iR7 == 2) {
                    layoutParams.addRule(12);
                } else if (iR7 != 3) {
                    layoutParams.addRule(10);
                } else {
                    layoutParams.addRule(12);
                }
                layoutParams.addRule(11);
            } else {
                layoutParams.addRule(10);
            }
            layoutParams.addRule(9);
        }
        zzom zzomVar = new zzom(this.f9728c, zzojVarD4, layoutParams);
        zzomVar.setOnClickListener(onClickListener);
        zzomVar.setContentDescription((CharSequence) zzkb.g().c(zznk.Z2));
        return zzomVar;
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void N0(View view, zzox zzoxVar) {
        if (g(view, zzoxVar)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ((FrameLayout) view).removeAllViews();
        zzpb zzpbVar = this.f9732g;
        if (zzpbVar instanceof zzpc) {
            zzpc zzpcVar = (zzpc) zzpbVar;
            if (zzpcVar.a() == null || zzpcVar.a().size() <= 0) {
                return;
            }
            Object obj = zzpcVar.a().get(0);
            zzpw zzpwVarM7 = obj instanceof IBinder ? zzpx.m7((IBinder) obj) : null;
            if (zzpwVarM7 != null) {
                try {
                    IObjectWrapper iObjectWrapperS2 = zzpwVarM7.S2();
                    if (iObjectWrapperS2 != null) {
                        Drawable drawable = (Drawable) ObjectWrapper.T(iObjectWrapperS2);
                        ImageView imageView = new ImageView(this.f9728c);
                        imageView.setImageDrawable(drawable);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        ((FrameLayout) view).addView(imageView, layoutParams);
                    }
                } catch (RemoteException unused) {
                    zzane.i("Could not get drawable from image");
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void O0(View view, Map<String, WeakReference<View>> map) {
        synchronized (this.f9726a) {
            if (this.f9735j) {
                return;
            }
            if (m(view)) {
                I0(view, map);
                return;
            }
            if (((Boolean) zzkb.g().c(zznk.f9470e3)).booleanValue() && map != null) {
                synchronized (map) {
                    Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        View view2 = it.next().getValue().get();
                        if (view2 != null && m(view2)) {
                            I0(view, map);
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void P0() {
        Preconditions.f("Invalid call from a non-UI thread.");
        if (this.f9736k) {
            return;
        }
        this.f9736k = true;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f9730e);
            jSONObject.put("ads_id", this.f9737l);
            zzanm.a(this.f9731f.X(jSONObject), "NativeAdEngineImpl.recordDownloadedImpression");
        } catch (JSONException e8) {
            zzane.d("", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void Q0(View view) {
        this.f9739n = new WeakReference<>(view);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void R0() {
        this.f9727b.k3();
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public boolean S0() {
        zzoj zzojVarD4 = this.f9732g.d4();
        return zzojVarD4 != null && zzojVarD4.s7();
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final View T0() {
        WeakReference<View> weakReference = this.f9739n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void U0(View view) {
        zzci zzciVar;
        zzce zzceVarF;
        if (!((Boolean) zzkb.g().c(zznk.f9559t2)).booleanValue() || (zzciVar = this.f9733h) == null || (zzceVarF = zzciVar.f()) == null) {
            return;
        }
        zzceVarF.c(view);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void V0() {
        this.f9731f.U();
    }

    public void b(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        if (((Boolean) zzkb.g().c(zznk.W2)).booleanValue()) {
            view.setOnTouchListener(onTouchListener);
            view.setClickable(true);
            view.setOnClickListener(onClickListener);
            if (map != null) {
                synchronized (map) {
                    Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        View view2 = it.next().getValue().get();
                        if (view2 != null) {
                            view2.setOnTouchListener(onTouchListener);
                            view2.setClickable(true);
                            view2.setOnClickListener(onClickListener);
                        }
                    }
                }
            }
            if (map2 != null) {
                synchronized (map2) {
                    Iterator<Map.Entry<String, WeakReference<View>>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        View view3 = it2.next().getValue().get();
                        if (view3 != null) {
                            view3.setOnTouchListener(onTouchListener);
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void d0() {
        if (((Boolean) zzkb.g().c(zznk.f9476f3)).booleanValue()) {
            if (this.f9730e.optBoolean("custom_one_point_five_click_enabled", false)) {
                this.f9729d.a();
            } else {
                zzane.i("Your account need to be whitelisted to use this feature.\nContact your account manager for more information.");
            }
        }
    }

    public final boolean g(View view, zzox zzoxVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        View viewK1 = this.f9732g.K1();
        if (viewK1 == null) {
            return false;
        }
        ViewParent parent = viewK1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(viewK1);
        }
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(viewK1, layoutParams);
        this.f9727b.y3(zzoxVar);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final Context getContext() {
        return this.f9728c;
    }

    public final void h(Map<String, WeakReference<View>> map) {
        if (this.f9732g.K1() != null) {
            if ("2".equals(this.f9732g.u3())) {
                zzbv.j().z().k(this.f9727b.M0(), this.f9732g.u3(), map.containsKey("2011"));
            } else if ("1".equals(this.f9732g.u3())) {
                zzbv.j().z().k(this.f9727b.M0(), this.f9732g.u3(), map.containsKey("1009"));
            }
        }
    }

    public final void i(View view) {
        this.f9727b.m5(view);
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void j(Bundle bundle) {
        if (bundle == null) {
            zzane.f("Click data is null. No click is reported.");
        } else if (e("click_reporting")) {
            c(null, null, null, null, null, bundle.getBundle("click_signal").getString("asset_id"), null, zzbv.f().i(bundle, null));
        } else {
            zzane.a("The ad slot cannot handle external click events. You must be whitelisted to be able to report your click events.");
        }
    }

    public zzaqw k() throws zzarg {
        JSONObject jSONObject = this.f9730e;
        if (jSONObject == null || jSONObject.optJSONObject("overlay") == null) {
            return null;
        }
        zzbv.g();
        Context context = this.f9728c;
        zzjn zzjnVarY = zzjn.y(context);
        zzaqw zzaqwVarB = zzarc.b(context, zzasi.b(zzjnVarY), zzjnVarY.f9315g, false, false, this.f9733h, this.f9734i, null, null, null, zzhs.f());
        if (zzaqwVarB != null) {
            zzaqwVarB.getView().setVisibility(8);
            new mh(zzaqwVarB).c(this.f9731f);
        }
        return zzaqwVarB;
    }

    public final zzaix l() {
        if (!zzbv.C().x(this.f9728c)) {
            return null;
        }
        if (this.f9738m == null) {
            this.f9738m = new zzaix(this.f9728c, this.f9727b.M0());
        }
        return this.f9738m;
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final boolean p(Bundle bundle) {
        if (e("impression_reporting")) {
            return d(null, null, null, null, zzbv.f().i(bundle, null));
        }
        zzane.a("The ad slot cannot handle external impression events. You must be whitelisted to whitelisted to be able to report your impression events.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public final void s(Bundle bundle) {
        if (bundle == null) {
            zzane.f("Touch event data is null. No touch event is reported.");
            return;
        }
        if (!e("touch_reporting")) {
            zzane.a("The ad slot cannot handle external touch events. You must be whitelisted to be able to report your touch events.");
            return;
        }
        this.f9733h.f().d((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void w0(zzro zzroVar) {
        if (((Boolean) zzkb.g().c(zznk.f9476f3)).booleanValue()) {
            if (this.f9730e.optBoolean("custom_one_point_five_click_enabled", false)) {
                this.f9729d.c(zzroVar);
            } else {
                zzane.i("Your account need to be whitelisted to use this feature.\nContact your account manager for more information.");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzoz
    public void x0() {
        this.f9727b.x0();
    }
}
