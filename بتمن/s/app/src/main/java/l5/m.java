package l5;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.flutter.embedding.android.g;
import io.flutter.embedding.android.n;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.systemchannels.j;
import io.flutter.view.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m implements i {

    /* renamed from: b, reason: collision with root package name */
    private io.flutter.embedding.android.a f14378b;

    /* renamed from: c, reason: collision with root package name */
    private Context f14379c;

    /* renamed from: d, reason: collision with root package name */
    private io.flutter.embedding.android.j f14380d;

    /* renamed from: e, reason: collision with root package name */
    private io.flutter.view.d f14381e;

    /* renamed from: f, reason: collision with root package name */
    private io.flutter.plugin.editing.e f14382f;

    /* renamed from: g, reason: collision with root package name */
    private io.flutter.embedding.engine.systemchannels.j f14383g;

    /* renamed from: m, reason: collision with root package name */
    private int f14389m = 0;

    /* renamed from: n, reason: collision with root package name */
    private boolean f14390n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f14391o = true;

    /* renamed from: s, reason: collision with root package name */
    private boolean f14395s = false;

    /* renamed from: t, reason: collision with root package name */
    private final j.f f14396t = new a();

    /* renamed from: a, reason: collision with root package name */
    private final g f14377a = new g();

    /* renamed from: h, reason: collision with root package name */
    private final l5.a f14384h = new l5.a();

    /* renamed from: k, reason: collision with root package name */
    private final SparseArray<io.flutter.embedding.android.g> f14387k = new SparseArray<>();

    /* renamed from: p, reason: collision with root package name */
    private final HashSet<Integer> f14392p = new HashSet<>();

    /* renamed from: q, reason: collision with root package name */
    private final HashSet<Integer> f14393q = new HashSet<>();

    /* renamed from: l, reason: collision with root package name */
    private final SparseArray<h> f14388l = new SparseArray<>();

    /* renamed from: i, reason: collision with root package name */
    private final SparseArray<d> f14385i = new SparseArray<>();

    /* renamed from: j, reason: collision with root package name */
    private final SparseArray<z4.a> f14386j = new SparseArray<>();

    /* renamed from: r, reason: collision with root package name */
    private final n f14394r = n.a();

    class a implements j.f {
        a() {
        }

        private void k(int i8) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= i8) {
                return;
            }
            throw new IllegalStateException("Trying to use platform views with API " + i9 + ", required API level is: " + i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(int i8, View view, boolean z8) {
            m mVar = m.this;
            if (z8) {
                mVar.f14383g.d(i8);
            } else if (mVar.f14382f != null) {
                m.this.f14382f.l(i8);
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public void a(boolean z8) {
            m.this.f14391o = z8;
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        @TargetApi(17)
        public void b(int i8, int i9) {
            StringBuilder sb;
            String str;
            if (!m.c0(i9)) {
                throw new IllegalStateException("Trying to set unknown direction value: " + i9 + "(view id: " + i8 + ")");
            }
            d dVar = (d) m.this.f14385i.get(i8);
            if (dVar == null) {
                sb = new StringBuilder();
                str = "Setting direction to an unknown view with id: ";
            } else {
                k(20);
                View view = dVar.getView();
                if (view != null) {
                    view.setLayoutDirection(i9);
                    return;
                } else {
                    sb = new StringBuilder();
                    str = "Setting direction to a null view with id: ";
                }
            }
            sb.append(str);
            sb.append(i8);
            u4.b.b("PlatformViewsController", sb.toString());
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public void c(int i8, double d8, double d9) {
            h hVar = (h) m.this.f14388l.get(i8);
            if (hVar == null) {
                u4.b.b("PlatformViewsController", "Setting offset for unknown platform view with id: " + i8);
                return;
            }
            int iB0 = m.this.b0(d8);
            int iB02 = m.this.b0(d9);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hVar.getLayoutParams();
            layoutParams.topMargin = iB0;
            layoutParams.leftMargin = iB02;
            hVar.j(layoutParams);
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        @TargetApi(23)
        public long d(j.c cVar) {
            h hVar;
            long j8;
            final int i8 = cVar.f12542a;
            if (m.this.f14388l.get(i8) != null) {
                throw new IllegalStateException("Trying to create an already created platform view, view id: " + i8);
            }
            if (!m.c0(cVar.f12548g)) {
                throw new IllegalStateException("Trying to create a view with unknown direction value: " + cVar.f12548g + "(view id: " + i8 + ")");
            }
            if (m.this.f14381e == null) {
                throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + i8);
            }
            if (m.this.f14380d == null) {
                throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: " + i8);
            }
            e eVarB = m.this.f14377a.b(cVar.f12543b);
            if (eVarB == null) {
                throw new IllegalStateException("Trying to create a platform view of unregistered type: " + cVar.f12543b);
            }
            d dVarA = eVarB.a(m.this.f14379c, i8, cVar.f12549h != null ? eVarB.b().b(cVar.f12549h) : null);
            m.this.f14385i.put(i8, dVarA);
            if (m.this.f14395s) {
                hVar = new h(m.this.f14379c);
                j8 = -1;
            } else {
                d.c cVarA = m.this.f14381e.a();
                h hVar2 = new h(m.this.f14379c, cVarA);
                long jD = cVarA.d();
                hVar = hVar2;
                j8 = jD;
            }
            hVar.m(m.this.f14378b);
            int iB0 = m.this.b0(cVar.f12544c);
            int iB02 = m.this.b0(cVar.f12545d);
            hVar.i(iB0, iB02);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB0, iB02);
            int iB03 = m.this.b0(cVar.f12546e);
            int iB04 = m.this.b0(cVar.f12547f);
            layoutParams.topMargin = iB03;
            layoutParams.leftMargin = iB04;
            hVar.j(layoutParams);
            hVar.setLayoutDirection(cVar.f12548g);
            View view = dVarA.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            hVar.addView(view);
            hVar.k(new View.OnFocusChangeListener() { // from class: l5.l
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z8) {
                    this.f14375a.l(i8, view2, z8);
                }
            });
            m.this.f14380d.addView(hVar);
            m.this.f14388l.append(i8, hVar);
            return j8;
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public void e(int i8) {
            StringBuilder sb;
            String str;
            d dVar = (d) m.this.f14385i.get(i8);
            if (dVar == null) {
                sb = new StringBuilder();
                str = "Clearing focus on an unknown view with id: ";
            } else {
                View view = dVar.getView();
                if (view != null) {
                    view.clearFocus();
                    return;
                } else {
                    sb = new StringBuilder();
                    str = "Clearing focus on a null view with id: ";
                }
            }
            sb.append(str);
            sb.append(i8);
            u4.b.b("PlatformViewsController", sb.toString());
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        @TargetApi(19)
        public void f(j.c cVar) {
            k(19);
            if (!m.c0(cVar.f12548g)) {
                throw new IllegalStateException("Trying to create a view with unknown direction value: " + cVar.f12548g + "(view id: " + cVar.f12542a + ")");
            }
            e eVarB = m.this.f14377a.b(cVar.f12543b);
            if (eVarB != null) {
                d dVarA = eVarB.a(m.this.f14379c, cVar.f12542a, cVar.f12549h != null ? eVarB.b().b(cVar.f12549h) : null);
                dVarA.getView().setLayoutDirection(cVar.f12548g);
                m.this.f14385i.put(cVar.f12542a, dVarA);
            } else {
                throw new IllegalStateException("Trying to create a platform view of unregistered type: " + cVar.f12543b);
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public j.b g(j.d dVar) {
            int i8 = dVar.f12550a;
            h hVar = (h) m.this.f14388l.get(i8);
            if (hVar == null) {
                u4.b.b("PlatformViewsController", "Resizing unknown platform view with id: " + i8);
                return null;
            }
            int iB0 = m.this.b0(dVar.f12551b);
            int iB02 = m.this.b0(dVar.f12552c);
            if (iB0 > hVar.e() || iB02 > hVar.d()) {
                hVar.i(iB0, iB02);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hVar.getLayoutParams();
            layoutParams.width = iB0;
            layoutParams.height = iB02;
            hVar.j(layoutParams);
            return new j.b(m.this.Z(hVar.e()), m.this.Z(hVar.d()));
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public void h(int i8) {
            d dVar = (d) m.this.f14385i.get(i8);
            if (dVar != null) {
                m.this.f14385i.remove(i8);
                dVar.c();
            }
            h hVar = (h) m.this.f14388l.get(i8);
            if (hVar != null) {
                hVar.removeAllViews();
                hVar.h();
                hVar.o();
                ViewGroup viewGroup = (ViewGroup) hVar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(hVar);
                }
                m.this.f14388l.remove(i8);
                return;
            }
            z4.a aVar = (z4.a) m.this.f14386j.get(i8);
            if (aVar != null) {
                aVar.removeAllViews();
                aVar.b();
                ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(aVar);
                }
                m.this.f14386j.remove(i8);
            }
        }

        @Override // io.flutter.embedding.engine.systemchannels.j.f
        public void i(j.e eVar) {
            StringBuilder sb;
            String str;
            int i8 = eVar.f12553a;
            d dVar = (d) m.this.f14385i.get(i8);
            if (dVar == null) {
                sb = new StringBuilder();
                str = "Sending touch to an unknown view with id: ";
            } else {
                k(20);
                MotionEvent motionEventA0 = m.this.a0(m.this.f14379c.getResources().getDisplayMetrics().density, eVar);
                View view = dVar.getView();
                if (view != null) {
                    view.dispatchTouchEvent(motionEventA0);
                    return;
                } else {
                    sb = new StringBuilder();
                    str = "Sending touch to a null view with id: ";
                }
            }
            sb.append(str);
            sb.append(i8);
            u4.b.b("PlatformViewsController", sb.toString());
        }
    }

    private void E(boolean z8) {
        for (int i8 = 0; i8 < this.f14387k.size(); i8++) {
            int iKeyAt = this.f14387k.keyAt(i8);
            io.flutter.embedding.android.g gVarValueAt = this.f14387k.valueAt(i8);
            if (this.f14392p.contains(Integer.valueOf(iKeyAt))) {
                this.f14380d.j(gVarValueAt);
                z8 &= gVarValueAt.c();
            } else {
                if (!this.f14390n) {
                    gVarValueAt.b();
                }
                gVarValueAt.setVisibility(8);
            }
        }
        for (int i9 = 0; i9 < this.f14386j.size(); i9++) {
            int iKeyAt2 = this.f14386j.keyAt(i9);
            z4.a aVar = this.f14386j.get(iKeyAt2);
            if (!this.f14393q.contains(Integer.valueOf(iKeyAt2)) || (!z8 && this.f14391o)) {
                aVar.setVisibility(8);
            } else {
                aVar.setVisibility(0);
            }
        }
    }

    private void F() {
        while (this.f14385i.size() > 0) {
            this.f14396t.h(this.f14385i.keyAt(0));
        }
    }

    private float G() {
        return this.f14379c.getResources().getDisplayMetrics().density;
    }

    private void J() {
        if (!this.f14391o || this.f14390n) {
            return;
        }
        this.f14380d.m();
        this.f14390n = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(int i8, View view, boolean z8) {
        if (z8) {
            this.f14383g.d(i8);
            return;
        }
        io.flutter.plugin.editing.e eVar = this.f14382f;
        if (eVar != null) {
            eVar.l(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        E(false);
    }

    private static MotionEvent.PointerCoords T(Object obj, float f8) {
        List list = (List) obj;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
        pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
        pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
        pointerCoords.toolMajor = ((float) ((Double) list.get(3)).doubleValue()) * f8;
        pointerCoords.toolMinor = ((float) ((Double) list.get(4)).doubleValue()) * f8;
        pointerCoords.touchMajor = ((float) ((Double) list.get(5)).doubleValue()) * f8;
        pointerCoords.touchMinor = ((float) ((Double) list.get(6)).doubleValue()) * f8;
        pointerCoords.x = ((float) ((Double) list.get(7)).doubleValue()) * f8;
        pointerCoords.y = ((float) ((Double) list.get(8)).doubleValue()) * f8;
        return pointerCoords;
    }

    private static List<MotionEvent.PointerCoords> U(Object obj, float f8) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(T(it.next(), f8));
        }
        return arrayList;
    }

    private static MotionEvent.PointerProperties V(Object obj) {
        List list = (List) obj;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = ((Integer) list.get(0)).intValue();
        pointerProperties.toolType = ((Integer) list.get(1)).intValue();
        return pointerProperties;
    }

    private static List<MotionEvent.PointerProperties> W(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(V(it.next()));
        }
        return arrayList;
    }

    private void X() {
        if (this.f14380d == null) {
            u4.b.b("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            return;
        }
        for (int i8 = 0; i8 < this.f14387k.size(); i8++) {
            this.f14380d.removeView(this.f14387k.valueAt(i8));
        }
        this.f14387k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Z(double d8) {
        double dG = G();
        Double.isNaN(dG);
        return (int) Math.round(d8 / dG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b0(double d8) {
        double dG = G();
        Double.isNaN(dG);
        return (int) Math.round(d8 * dG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c0(int i8) {
        return i8 == 0 || i8 == 1;
    }

    public void A() {
        for (int i8 = 0; i8 < this.f14387k.size(); i8++) {
            io.flutter.embedding.android.g gVarValueAt = this.f14387k.valueAt(i8);
            gVarValueAt.b();
            gVarValueAt.e();
        }
    }

    public void B() {
        io.flutter.embedding.engine.systemchannels.j jVar = this.f14383g;
        if (jVar != null) {
            jVar.e(null);
        }
        A();
        this.f14383g = null;
        this.f14379c = null;
        this.f14381e = null;
    }

    public void C() {
        for (int i8 = 0; i8 < this.f14388l.size(); i8++) {
            this.f14380d.removeView(this.f14388l.get(i8));
        }
        for (int i9 = 0; i9 < this.f14386j.size(); i9++) {
            this.f14380d.removeView(this.f14386j.get(i9));
        }
        A();
        X();
        this.f14380d = null;
        this.f14390n = false;
        for (int i10 = 0; i10 < this.f14385i.size(); i10++) {
            this.f14385i.valueAt(i10).d();
        }
    }

    public void D() {
        this.f14382f = null;
    }

    public f H() {
        return this.f14377a;
    }

    void I(final int i8) {
        d dVar = this.f14385i.get(i8);
        if (dVar == null) {
            throw new IllegalStateException("Platform view hasn't been initialized from the platform view channel.");
        }
        if (this.f14386j.get(i8) != null) {
            return;
        }
        if (dVar.getView() == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (dVar.getView().getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Context context = this.f14379c;
        z4.a aVar = new z4.a(context, context.getResources().getDisplayMetrics().density, this.f14378b);
        aVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: l5.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z8) {
                this.f14372a.K(i8, view, z8);
            }
        });
        this.f14386j.put(i8, aVar);
        aVar.addView(dVar.getView());
        this.f14380d.addView(aVar);
    }

    public void M() {
    }

    public void N() {
        this.f14392p.clear();
        this.f14393q.clear();
    }

    public void O() {
        F();
    }

    public void P(int i8, int i9, int i10, int i11, int i12) {
        if (this.f14387k.get(i8) == null) {
            throw new IllegalStateException("The overlay surface (id:" + i8 + ") doesn't exist");
        }
        J();
        io.flutter.embedding.android.g gVar = this.f14387k.get(i8);
        if (gVar.getParent() == null) {
            this.f14380d.addView(gVar);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i12);
        layoutParams.leftMargin = i9;
        layoutParams.topMargin = i10;
        gVar.setLayoutParams(layoutParams);
        gVar.setVisibility(0);
        gVar.bringToFront();
        this.f14392p.add(Integer.valueOf(i8));
    }

    public void Q(int i8, int i9, int i10, int i11, int i12, int i13, int i14, FlutterMutatorsStack flutterMutatorsStack) {
        J();
        I(i8);
        z4.a aVar = this.f14386j.get(i8);
        aVar.a(flutterMutatorsStack, i9, i10, i11, i12);
        aVar.setVisibility(0);
        aVar.bringToFront();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i13, i14);
        View view = this.f14385i.get(i8).getView();
        if (view != null) {
            view.setLayoutParams(layoutParams);
            view.bringToFront();
        }
        this.f14393q.add(Integer.valueOf(i8));
    }

    public void R() {
        boolean z8 = false;
        if (this.f14390n && this.f14393q.isEmpty()) {
            this.f14390n = false;
            this.f14380d.x(new Runnable() { // from class: l5.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14374g.L();
                }
            });
        } else {
            if (this.f14390n && this.f14380d.g()) {
                z8 = true;
            }
            E(z8);
        }
    }

    public void S() {
        F();
    }

    public void Y(boolean z8) {
        this.f14395s = z8;
    }

    @Override // l5.i
    public void a(io.flutter.view.c cVar) {
        this.f14384h.a(cVar);
    }

    public MotionEvent a0(float f8, j.e eVar) {
        MotionEvent motionEventB = this.f14394r.b(n.a.c(eVar.f12568p));
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) W(eVar.f12558f).toArray(new MotionEvent.PointerProperties[eVar.f12557e]);
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) U(eVar.f12559g, f8).toArray(new MotionEvent.PointerCoords[eVar.f12557e]);
        return motionEventB != null ? MotionEvent.obtain(motionEventB.getDownTime(), motionEventB.getEventTime(), motionEventB.getAction(), eVar.f12557e, pointerPropertiesArr, pointerCoordsArr, motionEventB.getMetaState(), motionEventB.getButtonState(), motionEventB.getXPrecision(), motionEventB.getYPrecision(), motionEventB.getDeviceId(), motionEventB.getEdgeFlags(), motionEventB.getSource(), motionEventB.getFlags()) : MotionEvent.obtain(eVar.f12554b.longValue(), eVar.f12555c.longValue(), eVar.f12556d, eVar.f12557e, pointerPropertiesArr, pointerCoordsArr, eVar.f12560h, eVar.f12561i, eVar.f12562j, eVar.f12563k, eVar.f12564l, eVar.f12565m, eVar.f12566n, eVar.f12567o);
    }

    @Override // l5.i
    public View b(int i8) {
        d dVar = this.f14385i.get(i8);
        if (dVar == null) {
            return null;
        }
        return dVar.getView();
    }

    @Override // l5.i
    public void c() {
        this.f14384h.a(null);
    }

    public void u(Context context, io.flutter.view.d dVar, w4.a aVar) {
        if (this.f14379c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        this.f14379c = context;
        this.f14381e = dVar;
        io.flutter.embedding.engine.systemchannels.j jVar = new io.flutter.embedding.engine.systemchannels.j(aVar);
        this.f14383g = jVar;
        jVar.e(this.f14396t);
    }

    public void v(io.flutter.plugin.editing.e eVar) {
        this.f14382f = eVar;
    }

    public void w(h5.a aVar) {
        this.f14378b = new io.flutter.embedding.android.a(aVar, true);
    }

    public void x(io.flutter.embedding.android.j jVar) {
        this.f14380d = jVar;
        for (int i8 = 0; i8 < this.f14388l.size(); i8++) {
            this.f14380d.addView(this.f14388l.get(i8));
        }
        for (int i9 = 0; i9 < this.f14386j.size(); i9++) {
            this.f14380d.addView(this.f14386j.get(i9));
        }
        for (int i10 = 0; i10 < this.f14385i.size(); i10++) {
            this.f14385i.valueAt(i10).b(this.f14380d);
        }
    }

    @TargetApi(19)
    public FlutterOverlaySurface y() {
        return z(new io.flutter.embedding.android.g(this.f14380d.getContext(), this.f14380d.getWidth(), this.f14380d.getHeight(), g.b.overlay));
    }

    @TargetApi(19)
    public FlutterOverlaySurface z(io.flutter.embedding.android.g gVar) {
        int i8 = this.f14389m;
        this.f14389m = i8 + 1;
        this.f14387k.put(i8, gVar);
        return new FlutterOverlaySurface(i8, gVar.getSurface());
    }
}
