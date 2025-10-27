package io.flutter.plugins.webviewflutter;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.ListPopupWindow;

/* loaded from: classes.dex */
class g2 extends WebView {

    /* renamed from: g, reason: collision with root package name */
    private View f12760g;

    /* renamed from: h, reason: collision with root package name */
    private q2 f12761h;

    /* renamed from: i, reason: collision with root package name */
    private View f12762i;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f12763g;

        a(View view) {
            this.f12763g = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g2.this.f12762i == null) {
                Log.e("InputAwareWebView", "Can't set the input connection target because there is no containerView to use as a handler.");
                return;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) g2.this.getContext().getSystemService("input_method");
            this.f12763g.onWindowFocusChanged(true);
            inputMethodManager.isActive(g2.this.f12762i);
        }
    }

    g2(Context context, View view) {
        super(context);
        this.f12762i = view;
    }

    private boolean f() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement.getClassName().equals(ListPopupWindow.class.getCanonicalName()) && stackTraceElement.getMethodName().equals("show")) {
                return true;
            }
        }
        return false;
    }

    private void g() {
        if (this.f12761h == null) {
            return;
        }
        View view = this.f12762i;
        if (view == null) {
            Log.e("InputAwareWebView", "Can't reset the input connection to the container view because there is none.");
        } else {
            setInputConnectionTarget(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        g();
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View view) {
        View view2 = this.f12760g;
        this.f12760g = view;
        if (view2 == view) {
            return super.checkInputConnectionProxy(view);
        }
        View view3 = this.f12762i;
        if (view3 == null) {
            Log.e("InputAwareWebView", "Can't create a proxy view because there's no container view. Text input may not work.");
        } else {
            q2 q2Var = new q2(view3, view, view.getHandler());
            this.f12761h = q2Var;
            setInputConnectionTarget(q2Var);
        }
        return super.checkInputConnectionProxy(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        g();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        if (Build.VERSION.SDK_INT >= 28 || !f() || z8) {
            super.onFocusChanged(z8, i8, rect);
        }
    }

    void setContainerView(View view) {
        this.f12762i = view;
        if (this.f12761h == null) {
            return;
        }
        Log.w("InputAwareWebView", "The containerView has changed while the proxyAdapterView exists.");
        if (view != null) {
            setInputConnectionTarget(this.f12761h);
        }
    }

    void setInputConnectionTarget(View view) {
        if (this.f12762i == null) {
            Log.e("InputAwareWebView", "Can't set the input connection target because there is no containerView to use as a handler.");
        } else {
            view.requestFocus();
            this.f12762i.post(new a(view));
        }
    }
}
