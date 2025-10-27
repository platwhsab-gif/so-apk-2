package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public class b {

    private static class a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final ActivityOptions f1614a;

        a(ActivityOptions activityOptions) {
            this.f1614a = activityOptions;
        }

        @Override // androidx.core.app.b
        public Bundle b() {
            return this.f1614a.toBundle();
        }
    }

    protected b() {
    }

    public static b a(Context context, int i8, int i9) {
        return Build.VERSION.SDK_INT >= 16 ? new a(ActivityOptions.makeCustomAnimation(context, i8, i9)) : new b();
    }

    public Bundle b() {
        return null;
    }
}
