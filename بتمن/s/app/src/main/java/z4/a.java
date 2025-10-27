package z4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;
import u5.e;

/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private FlutterMutatorsStack f19399g;

    /* renamed from: h, reason: collision with root package name */
    private float f19400h;

    /* renamed from: i, reason: collision with root package name */
    private int f19401i;

    /* renamed from: j, reason: collision with root package name */
    private int f19402j;

    /* renamed from: k, reason: collision with root package name */
    private int f19403k;

    /* renamed from: l, reason: collision with root package name */
    private int f19404l;

    /* renamed from: m, reason: collision with root package name */
    private final io.flutter.embedding.android.a f19405m;

    /* renamed from: n, reason: collision with root package name */
    ViewTreeObserver.OnGlobalFocusChangeListener f19406n;

    /* renamed from: z4.a$a, reason: collision with other inner class name */
    class ViewTreeObserverOnGlobalFocusChangeListenerC0239a implements ViewTreeObserver.OnGlobalFocusChangeListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View.OnFocusChangeListener f19407g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ View f19408h;

        ViewTreeObserverOnGlobalFocusChangeListenerC0239a(View.OnFocusChangeListener onFocusChangeListener, View view) {
            this.f19407g = onFocusChangeListener;
            this.f19408h = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View view, View view2) {
            View.OnFocusChangeListener onFocusChangeListener = this.f19407g;
            View view3 = this.f19408h;
            onFocusChangeListener.onFocusChange(view3, e.a(view3));
        }
    }

    public a(Context context, float f8, io.flutter.embedding.android.a aVar) {
        super(context, null);
        this.f19400h = f8;
        this.f19405m = aVar;
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f19399g.getFinalMatrix());
        float f8 = this.f19400h;
        matrix.preScale(1.0f / f8, 1.0f / f8);
        matrix.postTranslate(-this.f19401i, -this.f19402j);
        return matrix;
    }

    public void a(FlutterMutatorsStack flutterMutatorsStack, int i8, int i9, int i10, int i11) {
        this.f19399g = flutterMutatorsStack;
        this.f19401i = i8;
        this.f19402j = i9;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i10, i11);
        layoutParams.leftMargin = i8;
        layoutParams.topMargin = i9;
        setLayoutParams(layoutParams);
        setWillNotDraw(false);
    }

    public void b() {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (onGlobalFocusChangeListener = this.f19406n) == null) {
            return;
        }
        this.f19406n = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f19399g.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f19401i, -this.f19402j);
            canvas.clipPath(path);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i8;
        float f8;
        if (this.f19405m == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i9 = this.f19401i;
            this.f19403k = i9;
            i8 = this.f19402j;
            this.f19404l = i8;
            f8 = i9;
        } else {
            if (action == 2) {
                matrix.postTranslate(this.f19403k, this.f19404l);
                this.f19403k = this.f19401i;
                this.f19404l = this.f19402j;
                return this.f19405m.f(motionEvent, matrix);
            }
            f8 = this.f19401i;
            i8 = this.f19402j;
        }
        matrix.postTranslate(f8, i8);
        return this.f19405m.f(motionEvent, matrix);
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f19406n == null) {
            ViewTreeObserverOnGlobalFocusChangeListenerC0239a viewTreeObserverOnGlobalFocusChangeListenerC0239a = new ViewTreeObserverOnGlobalFocusChangeListenerC0239a(onFocusChangeListener, this);
            this.f19406n = viewTreeObserverOnGlobalFocusChangeListenerC0239a;
            viewTreeObserver.addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0239a);
        }
    }
}
