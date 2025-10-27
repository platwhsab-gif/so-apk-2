package l3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.PopupDialogActivity;
import g4.k;

/* loaded from: classes.dex */
public final class c extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    g4.j f14267a;

    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.DIALOG;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        if (PopupDialogActivity.g()) {
            return;
        }
        PopupDialogActivity.f(true);
        Intent intent = new Intent(context, (Class<?>) PopupDialogActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.putExtras(k.a(this.f14267a));
        intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAbcXarW\\T_bZ"));
        context.startActivity(intent);
    }

    @Override // com.pushpole.sdk.a.a
    public final g4.j c() {
        g4.j jVarC = super.c();
        jVarC.putAll(this.f14267a);
        return jVarC;
    }
}
