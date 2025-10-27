package l3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.WebviewActivity;

/* loaded from: classes.dex */
public final class j extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    String f14280a;

    /* renamed from: b, reason: collision with root package name */
    String f14281b;

    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.SHOW_IN_WEBVIEW;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        Intent intent = new Intent(context, (Class<?>) WebviewActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.putExtra(Constants.a("\u0088\u0085\u007f"), this.f14280a);
        intent.putExtra(Constants.a("\u008axu\u0089|x\u008ar\u0082\u0085|z|\u0081t\u007fr\u0080\u0086z\\w"), this.f14281b);
        intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAf[bjrjXUi\\Xj"));
        context.startActivity(intent);
    }

    @Override // com.pushpole.sdk.a.a
    public final g4.j c() {
        g4.j jVarC = super.c();
        jVarC.put(Constants.a("\u0088\u0085\u007f"), this.f14280a);
        jVarC.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), this.f14281b);
        return jVarC;
    }
}
