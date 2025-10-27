package o3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.PopupDialogActivity;
import t3.h;

/* loaded from: classes.dex */
public final class g implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15372a;

    public g(Context context) {
        this.f15372a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        if (h.a.DIALOG_NOT_SHOW_NOTIFICATION.equals(hVar.c()) && !y3.b.e(this.f15372a).g(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), false)) {
            t3.g gVar = (t3.g) hVar;
            if (!gVar.f16584c || t3.o.d(this.f15372a)) {
                if ((!gVar.h() || gVar.f(this.f15372a)) && !PopupDialogActivity.g()) {
                    PopupDialogActivity.f(true);
                    Intent intent = new Intent(this.f15372a, (Class<?>) PopupDialogActivity.class);
                    intent.addFlags(268435456);
                    intent.addFlags(1073741824);
                    intent.putExtras(g4.k.a(gVar.f16523e));
                    intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAbcXarW\\T_bZ"));
                    this.f15372a.startActivity(intent);
                }
            }
        }
    }
}
