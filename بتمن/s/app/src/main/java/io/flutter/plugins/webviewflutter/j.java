package io.flutter.plugins.webviewflutter;

import android.content.Context;
import i5.r;

/* loaded from: classes.dex */
class j extends l5.e {

    /* renamed from: b, reason: collision with root package name */
    private final i2 f12785b;

    j(i2 i2Var) {
        super(r.f12325a);
        this.f12785b = i2Var;
    }

    @Override // l5.e
    public l5.d a(Context context, int i8, Object obj) {
        l5.d dVar = (l5.d) this.f12785b.h(((Integer) obj).intValue());
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("Unable to find WebView instance: " + obj);
    }
}
