package l3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.WebviewActivity;
import l3.f;

/* loaded from: classes.dex */
public final class e extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    String f14268a;

    /* renamed from: b, reason: collision with root package name */
    String f14269b;

    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.DOWNLOAD_AND_WEBVIEW;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        com.pushpole.sdk.internal.log.f.m("Executing Download and webView...", new Object[0]);
        Intent intent = new Intent(context, (Class<?>) WebviewActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.putExtra(Constants.a("\u0088\u0085\u007f"), this.f14269b);
        intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAf[bjrjXUi\\Xj"));
        context.startActivity(intent);
        new f.a().a(context, this.f14268a);
    }

    @Override // com.pushpole.sdk.a.a
    public final g4.j c() {
        g4.j jVarC = super.c();
        jVarC.put(Constants.a("\u0088\u0085\u007f"), this.f14269b);
        jVarC.put(Constants.a("w\u007fr\u0088\u0085\u007f"), this.f14268a);
        return jVarC;
    }
}
