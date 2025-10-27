package androidx.window.layout;

import android.app.Activity;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface WindowBackend {
    void registerLayoutChangeCallback(Activity activity, Executor executor, w.a<WindowLayoutInfo> aVar);

    void unregisterLayoutChangeCallback(w.a<WindowLayoutInfo> aVar);
}
