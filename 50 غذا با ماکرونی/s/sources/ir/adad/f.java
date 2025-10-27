package ir.adad;

import android.content.Context;
import android.webkit.WebView;

/* loaded from: classes.dex */
final class f extends WebView {
    final /* synthetic */ AdadActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(AdadActivity adadActivity, Context context) {
        super(context);
        this.a = adadActivity;
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        super.loadUrl(l.INSTANCE.a(str, this.a.j, this.a.i));
    }
}
