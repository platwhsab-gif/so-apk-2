package o3;

import android.content.Context;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class t implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15398a;

    public t(Context context) {
        this.f15398a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        t3.u uVar = (t3.u) hVar;
        com.pushpole.sdk.internal.log.f.h("Handling PushPole message using sentry. DSN:" + uVar.f16590c, new Object[0]);
        y3.b.e(this.f15398a).k("user_sentry_report_dsn", uVar.f16590c);
        y3.b.e(this.f15398a).i(Constants.a("\u0088\u0086x\u0085r\u0086x\u0081\u0087\u0085\u008cr\u0085x\u0083\u0082\u0085\u0087r\u0083x\u0085vx\u0081\u0087"), uVar.f16591d);
        com.pushpole.sdk.internal.log.f.h("Changing sentry error percent to " + uVar.f16591d, new Object[0]);
        com.pushpole.sdk.internal.log.g.e(this.f15398a, uVar.f16590c);
        com.pushpole.sdk.internal.log.a.f(this.f15398a);
    }
}
