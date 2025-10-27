package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* loaded from: classes.dex */
final class q2 extends View {

    /* renamed from: g, reason: collision with root package name */
    final Handler f12864g;

    /* renamed from: h, reason: collision with root package name */
    final IBinder f12865h;

    /* renamed from: i, reason: collision with root package name */
    final View f12866i;

    /* renamed from: j, reason: collision with root package name */
    final View f12867j;

    /* renamed from: k, reason: collision with root package name */
    final View f12868k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f12869l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12870m;

    /* renamed from: n, reason: collision with root package name */
    private InputConnection f12871n;

    q2(View view, View view2, Handler handler) {
        super(view.getContext());
        this.f12869l = true;
        this.f12870m = false;
        this.f12864g = handler;
        this.f12866i = view;
        this.f12868k = view2;
        this.f12865h = view.getWindowToken();
        this.f12867j = view.getRootView();
        setFocusable(true);
        setFocusableInTouchMode(true);
        setVisibility(0);
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View view) {
        return true;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f12864g;
    }

    @Override // android.view.View
    public View getRootView() {
        return this.f12867j;
    }

    @Override // android.view.View
    public IBinder getWindowToken() {
        return this.f12865h;
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return true;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return true;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        this.f12869l = false;
        InputConnection inputConnectionOnCreateInputConnection = this.f12870m ? this.f12871n : this.f12868k.onCreateInputConnection(editorInfo);
        this.f12869l = true;
        this.f12871n = inputConnectionOnCreateInputConnection;
        return inputConnectionOnCreateInputConnection;
    }
}
