package io.flutter.embedding.android;

import android.app.Activity;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.WindowLayoutInfo;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    final WindowInfoTrackerCallbackAdapter f12439a;

    public s(WindowInfoTrackerCallbackAdapter windowInfoTrackerCallbackAdapter) {
        this.f12439a = windowInfoTrackerCallbackAdapter;
    }

    public void a(Activity activity, Executor executor, w.a<WindowLayoutInfo> aVar) {
        this.f12439a.addWindowLayoutInfoListener(activity, executor, aVar);
    }

    public void b(w.a<WindowLayoutInfo> aVar) {
        this.f12439a.removeWindowLayoutInfoListener(aVar);
    }
}
