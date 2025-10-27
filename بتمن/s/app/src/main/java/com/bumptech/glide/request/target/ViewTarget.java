package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {

    /* renamed from: m, reason: collision with root package name */
    private static boolean f4207m;

    /* renamed from: n, reason: collision with root package name */
    private static int f4208n = R.id.glide_custom_view_target_tag;

    /* renamed from: h, reason: collision with root package name */
    protected final T f4209h;

    /* renamed from: i, reason: collision with root package name */
    private final a f4210i;

    /* renamed from: j, reason: collision with root package name */
    private View.OnAttachStateChangeListener f4211j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4212k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4213l;

    static final class a {

        /* renamed from: e, reason: collision with root package name */
        static Integer f4214e;

        /* renamed from: a, reason: collision with root package name */
        private final View f4215a;

        /* renamed from: b, reason: collision with root package name */
        private final List<SizeReadyCallback> f4216b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        boolean f4217c;

        /* renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0067a f4218d;

        /* renamed from: com.bumptech.glide.request.target.ViewTarget$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0067a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: g, reason: collision with root package name */
            private final WeakReference<a> f4219g;

            ViewTreeObserverOnPreDrawListenerC0067a(a aVar) {
                this.f4219g = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f4219g.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f4215a = view;
        }

        private static int c(Context context) {
            if (f4214e == null) {
                Display defaultDisplay = ((WindowManager) Preconditions.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f4214e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f4214e.intValue();
        }

        private int e(int i8, int i9, int i10) {
            int i11 = i9 - i10;
            if (i11 > 0) {
                return i11;
            }
            if (this.f4217c && this.f4215a.isLayoutRequested()) {
                return 0;
            }
            int i12 = i8 - i10;
            if (i12 > 0) {
                return i12;
            }
            if (this.f4215a.isLayoutRequested() || i9 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f4215a.getContext());
        }

        private int f() {
            int paddingTop = this.f4215a.getPaddingTop() + this.f4215a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f4215a.getLayoutParams();
            return e(this.f4215a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f4215a.getPaddingLeft() + this.f4215a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f4215a.getLayoutParams();
            return e(this.f4215a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i8) {
            return i8 > 0 || i8 == Integer.MIN_VALUE;
        }

        private boolean i(int i8, int i9) {
            return h(i8) && h(i9);
        }

        private void j(int i8, int i9) {
            Iterator it = new ArrayList(this.f4216b).iterator();
            while (it.hasNext()) {
                ((SizeReadyCallback) it.next()).e(i8, i9);
            }
        }

        void a() {
            if (this.f4216b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f4215a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f4218d);
            }
            this.f4218d = null;
            this.f4216b.clear();
        }

        void d(SizeReadyCallback sizeReadyCallback) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                sizeReadyCallback.e(iG, iF);
                return;
            }
            if (!this.f4216b.contains(sizeReadyCallback)) {
                this.f4216b.add(sizeReadyCallback);
            }
            if (this.f4218d == null) {
                ViewTreeObserver viewTreeObserver = this.f4215a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0067a viewTreeObserverOnPreDrawListenerC0067a = new ViewTreeObserverOnPreDrawListenerC0067a(this);
                this.f4218d = viewTreeObserverOnPreDrawListenerC0067a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0067a);
            }
        }

        void k(SizeReadyCallback sizeReadyCallback) {
            this.f4216b.remove(sizeReadyCallback);
        }
    }

    public ViewTarget(T t8) {
        this.f4209h = (T) Preconditions.d(t8);
        this.f4210i = new a(t8);
    }

    private Object h() {
        return this.f4209h.getTag(f4208n);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f4211j;
        if (onAttachStateChangeListener == null || this.f4213l) {
            return;
        }
        this.f4209h.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f4213l = true;
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f4211j;
        if (onAttachStateChangeListener == null || !this.f4213l) {
            return;
        }
        this.f4209h.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f4213l = false;
    }

    private void n(Object obj) {
        f4207m = true;
        this.f4209h.setTag(f4208n, obj);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void a(SizeReadyCallback sizeReadyCallback) {
        this.f4210i.k(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void c(Request request) {
        n(request);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void g(Drawable drawable) {
        super.g(drawable);
        l();
    }

    public T getView() {
        return this.f4209h;
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public Request i() {
        Object objH = h();
        if (objH == null) {
            return null;
        }
        if (objH instanceof Request) {
            return (Request) objH;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void j(Drawable drawable) {
        super.j(drawable);
        this.f4210i.b();
        if (this.f4212k) {
            return;
        }
        m();
    }

    @Override // com.bumptech.glide.request.target.Target
    public void k(SizeReadyCallback sizeReadyCallback) {
        this.f4210i.d(sizeReadyCallback);
    }

    public String toString() {
        return "Target for: " + this.f4209h;
    }
}
