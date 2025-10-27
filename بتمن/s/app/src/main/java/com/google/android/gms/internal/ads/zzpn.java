package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzpn extends zzqb implements View.OnClickListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: s, reason: collision with root package name */
    @VisibleForTesting
    private static final String[] f9748s = {"2011", "1009", "3010"};

    /* renamed from: h, reason: collision with root package name */
    private final FrameLayout f9750h;

    /* renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    private FrameLayout f9751i;

    /* renamed from: j, reason: collision with root package name */
    private View f9752j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f9753k;

    /* renamed from: m, reason: collision with root package name */
    @VisibleForTesting
    private View f9755m;

    /* renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    private zzoz f9756n;

    /* renamed from: g, reason: collision with root package name */
    private final Object f9749g = new Object();

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    private Map<String, WeakReference<View>> f9754l = Collections.synchronizedMap(new HashMap());

    /* renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    private boolean f9757o = false;

    /* renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    private Point f9758p = new Point();

    /* renamed from: q, reason: collision with root package name */
    @VisibleForTesting
    private Point f9759q = new Point();

    /* renamed from: r, reason: collision with root package name */
    @VisibleForTesting
    private WeakReference<zzfp> f9760r = new WeakReference<>(null);

    @TargetApi(21)
    public zzpn(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.f9750h = frameLayout;
        this.f9751i = frameLayout2;
        zzbv.B();
        zzaor.a(frameLayout, this);
        zzbv.B();
        zzaor.b(frameLayout, this);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
        if (frameLayout2 != null && PlatformVersion.i()) {
            frameLayout2.setElevation(Float.MAX_VALUE);
        }
        zznk.a(frameLayout.getContext());
        this.f9753k = ((Boolean) zzkb.g().c(zznk.f9464d3)).booleanValue();
    }

    private final void m7() {
        FrameLayout frameLayout;
        synchronized (this.f9749g) {
            if (!this.f9753k && this.f9757o) {
                int measuredWidth = this.f9750h.getMeasuredWidth();
                int measuredHeight = this.f9750h.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0 && (frameLayout = this.f9751i) != null) {
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(measuredWidth, measuredHeight));
                    this.f9757o = false;
                }
            }
        }
    }

    private final void n7(View view) {
        zzoz zzozVarX = this.f9756n;
        if (zzozVarX != null) {
            if (zzozVarX instanceof zzoy) {
                zzozVarX = ((zzoy) zzozVarX).x();
            }
            if (zzozVarX != null) {
                zzozVarX.Q0(view);
            }
        }
    }

    @VisibleForTesting
    private final int o7(int i8) {
        zzkb.b();
        return zzamu.j(this.f9756n.getContext(), i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff A[Catch: all -> 0x0247, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000f, B:8:0x0014, B:10:0x0016, B:12:0x001b, B:14:0x001f, B:15:0x002c, B:17:0x0035, B:19:0x0047, B:20:0x0050, B:22:0x0056, B:24:0x005a, B:26:0x0060, B:28:0x0070, B:30:0x0076, B:31:0x0079, B:34:0x0085, B:35:0x0088, B:37:0x008e, B:39:0x0096, B:43:0x00aa, B:45:0x00ae, B:47:0x00b0, B:49:0x00c2, B:50:0x00c7, B:52:0x00d2, B:54:0x00d6, B:56:0x00e4, B:58:0x00f0, B:61:0x00fb, B:63:0x00ff, B:69:0x0109, B:71:0x0112, B:73:0x0116, B:75:0x0124, B:76:0x012d, B:78:0x0147, B:79:0x014a, B:81:0x0159, B:83:0x015d, B:84:0x0172, B:86:0x017c, B:87:0x0183, B:96:0x01a0, B:98:0x01a4, B:99:0x01ab, B:100:0x01ad, B:119:0x01ec, B:121:0x0203, B:123:0x0207, B:125:0x020d, B:127:0x021d, B:129:0x0227, B:130:0x023b, B:131:0x0242, B:135:0x0246, B:90:0x0189, B:92:0x0192, B:93:0x0198, B:59:0x00f7, B:40:0x009e, B:42:0x00a4, B:101:0x01ae, B:103:0x01b7, B:105:0x01bc, B:107:0x01c8, B:108:0x01cf, B:109:0x01d2, B:111:0x01d6, B:112:0x01d9, B:114:0x01db, B:116:0x01e4, B:117:0x01e8), top: B:143:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0112 A[Catch: all -> 0x0247, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000f, B:8:0x0014, B:10:0x0016, B:12:0x001b, B:14:0x001f, B:15:0x002c, B:17:0x0035, B:19:0x0047, B:20:0x0050, B:22:0x0056, B:24:0x005a, B:26:0x0060, B:28:0x0070, B:30:0x0076, B:31:0x0079, B:34:0x0085, B:35:0x0088, B:37:0x008e, B:39:0x0096, B:43:0x00aa, B:45:0x00ae, B:47:0x00b0, B:49:0x00c2, B:50:0x00c7, B:52:0x00d2, B:54:0x00d6, B:56:0x00e4, B:58:0x00f0, B:61:0x00fb, B:63:0x00ff, B:69:0x0109, B:71:0x0112, B:73:0x0116, B:75:0x0124, B:76:0x012d, B:78:0x0147, B:79:0x014a, B:81:0x0159, B:83:0x015d, B:84:0x0172, B:86:0x017c, B:87:0x0183, B:96:0x01a0, B:98:0x01a4, B:99:0x01ab, B:100:0x01ad, B:119:0x01ec, B:121:0x0203, B:123:0x0207, B:125:0x020d, B:127:0x021d, B:129:0x0227, B:130:0x023b, B:131:0x0242, B:135:0x0246, B:90:0x0189, B:92:0x0192, B:93:0x0198, B:59:0x00f7, B:40:0x009e, B:42:0x00a4, B:101:0x01ae, B:103:0x01b7, B:105:0x01bc, B:107:0x01c8, B:108:0x01cf, B:109:0x01d2, B:111:0x01d6, B:112:0x01d9, B:114:0x01db, B:116:0x01e4, B:117:0x01e8), top: B:143:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159 A[Catch: all -> 0x0247, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000f, B:8:0x0014, B:10:0x0016, B:12:0x001b, B:14:0x001f, B:15:0x002c, B:17:0x0035, B:19:0x0047, B:20:0x0050, B:22:0x0056, B:24:0x005a, B:26:0x0060, B:28:0x0070, B:30:0x0076, B:31:0x0079, B:34:0x0085, B:35:0x0088, B:37:0x008e, B:39:0x0096, B:43:0x00aa, B:45:0x00ae, B:47:0x00b0, B:49:0x00c2, B:50:0x00c7, B:52:0x00d2, B:54:0x00d6, B:56:0x00e4, B:58:0x00f0, B:61:0x00fb, B:63:0x00ff, B:69:0x0109, B:71:0x0112, B:73:0x0116, B:75:0x0124, B:76:0x012d, B:78:0x0147, B:79:0x014a, B:81:0x0159, B:83:0x015d, B:84:0x0172, B:86:0x017c, B:87:0x0183, B:96:0x01a0, B:98:0x01a4, B:99:0x01ab, B:100:0x01ad, B:119:0x01ec, B:121:0x0203, B:123:0x0207, B:125:0x020d, B:127:0x021d, B:129:0x0227, B:130:0x023b, B:131:0x0242, B:135:0x0246, B:90:0x0189, B:92:0x0192, B:93:0x0198, B:59:0x00f7, B:40:0x009e, B:42:0x00a4, B:101:0x01ae, B:103:0x01b7, B:105:0x01bc, B:107:0x01c8, B:108:0x01cf, B:109:0x01d2, B:111:0x01d6, B:112:0x01d9, B:114:0x01db, B:116:0x01e4, B:117:0x01e8), top: B:143:0x0004, inners: #0, #2 }] */
    @Override // com.google.android.gms.internal.ads.zzqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G0(com.google.android.gms.dynamic.IObjectWrapper r12) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpn.G0(com.google.android.gms.dynamic.IObjectWrapper):void");
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final IObjectWrapper H3(String str) {
        synchronized (this.f9749g) {
            Map<String, WeakReference<View>> map = this.f9754l;
            View view = null;
            if (map == null) {
                return null;
            }
            WeakReference<View> weakReference = map.get(str);
            if (weakReference != null) {
                view = weakReference.get();
            }
            return ObjectWrapper.Z(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void I6(IObjectWrapper iObjectWrapper, int i8) {
        WeakReference<zzfp> weakReference;
        zzfp zzfpVar;
        if (zzbv.C().x(this.f9750h.getContext()) && (weakReference = this.f9760r) != null && (zzfpVar = weakReference.get()) != null) {
            zzfpVar.i();
        }
        m7();
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void R0(IObjectWrapper iObjectWrapper) {
        this.f9756n.H0((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void destroy() {
        synchronized (this.f9749g) {
            FrameLayout frameLayout = this.f9751i;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            this.f9751i = null;
            this.f9754l = null;
            this.f9755m = null;
            this.f9756n = null;
            this.f9758p = null;
            this.f9759q = null;
            this.f9760r = null;
            this.f9752j = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Map<String, WeakReference<View>> map;
        FrameLayout frameLayout;
        synchronized (this.f9749g) {
            zzoz zzozVar = this.f9756n;
            if (zzozVar == null) {
                return;
            }
            zzozVar.d0();
            Bundle bundle = new Bundle();
            bundle.putFloat("x", o7(this.f9758p.x));
            bundle.putFloat("y", o7(this.f9758p.y));
            bundle.putFloat("start_x", o7(this.f9759q.x));
            bundle.putFloat("start_y", o7(this.f9759q.y));
            View view2 = this.f9755m;
            if (view2 == null || !view2.equals(view)) {
                this.f9756n.F0(view, this.f9754l, bundle, this.f9750h);
            } else {
                zzoz zzozVarX = this.f9756n;
                if (!(zzozVarX instanceof zzoy)) {
                    str = "1007";
                    map = this.f9754l;
                    frameLayout = this.f9750h;
                } else if (((zzoy) zzozVarX).x() != null) {
                    zzozVarX = ((zzoy) this.f9756n).x();
                    str = "1007";
                    map = this.f9754l;
                    frameLayout = this.f9750h;
                }
                zzozVarX.J0(view, str, bundle, map, frameLayout);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        synchronized (this.f9749g) {
            m7();
            zzoz zzozVar = this.f9756n;
            if (zzozVar != null) {
                zzozVar.O0(this.f9750h, this.f9754l);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        synchronized (this.f9749g) {
            zzoz zzozVar = this.f9756n;
            if (zzozVar != null) {
                zzozVar.O0(this.f9750h, this.f9754l);
            }
            m7();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        synchronized (this.f9749g) {
            if (this.f9756n == null) {
                return false;
            }
            this.f9750h.getLocationOnScreen(new int[2]);
            Point point = new Point((int) (motionEvent.getRawX() - r0[0]), (int) (motionEvent.getRawY() - r0[1]));
            this.f9758p = point;
            if (motionEvent.getAction() == 0) {
                this.f9759q = point;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(point.x, point.y);
            this.f9756n.L0(motionEventObtain);
            motionEventObtain.recycle();
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void p3(String str, IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.T(iObjectWrapper);
        synchronized (this.f9749g) {
            Map<String, WeakReference<View>> map = this.f9754l;
            if (map == null) {
                return;
            }
            if (view != null) {
                map.put(str, new WeakReference<>(view));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view.setOnTouchListener(this);
                    view.setClickable(true);
                    view.setOnClickListener(this);
                }
                return;
            }
            map.remove(str);
        }
    }
}
