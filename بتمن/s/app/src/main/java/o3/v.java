package o3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.WebviewActivity;
import t3.h;

/* loaded from: classes.dex */
public final class v implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15402a;

    public v(Context context) {
        this.f15402a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        if (h.a.WEBVIEW_NOT_SHOW_NOTIFICATION.equals(hVar.c()) && !y3.b.e(this.f15402a).g(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), false)) {
            t3.w wVar = (t3.w) hVar;
            if (!wVar.f16584c || t3.o.d(this.f15402a)) {
                if (!wVar.h() || wVar.f(this.f15402a)) {
                    Intent intent = new Intent(this.f15402a, (Class<?>) WebviewActivity.class);
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.putExtra(Constants.a("\u0088\u0085\u007f"), wVar.f16592e);
                    intent.putExtra(Constants.a("\u008axu\u0089|x\u008ar\u0082\u0085|z|\u0081t\u007fr\u0080\u0086z\\w"), wVar.f16593f);
                    intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAf[bjrjXUi\\Xj"));
                    this.f15402a.startActivity(intent);
                }
            }
        }
    }
}
