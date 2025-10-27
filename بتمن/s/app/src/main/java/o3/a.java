package o3;

import android.content.Context;
import android.content.Intent;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.activities.RequestAccessDialogActivity;

/* loaded from: classes.dex */
public final class a implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15363a;

    public a(Context context) {
        this.f15363a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        t3.a aVar = (t3.a) hVar;
        if (aVar.f16520i) {
            y3.b.e(this.f15363a).i(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), 0);
            return;
        }
        if (!g4.l.a(this.f15363a, "android.permission.READ_PHONE_STATE")) {
            g4.j jVar = new g4.j();
            jVar.put(Constants.a("|\u0080x|r\u0086\u0087t\u0087x"), Constants.a("\u0081\u0082r|\u0080x|r\u0083x\u0085\u0080|\u0086\u0086|\u0082\u0081"));
            w3.c.a(this.f15363a).d(Constants.a("\u0087EJ"), jVar);
            return;
        }
        int iA = y3.b.e(this.f15363a).a(Constants.a("rr\u0083\u0085|\u0089tv\u008cr\u0087x\u0085\u0080\u0086r\u0089x\u0085\u0086|\u0082\u0081"), -1);
        if ((q3.c.b(this.f15363a) || q3.c.d(this.f15363a)) && !aVar.f16519h && aVar.f16521j <= iA) {
            return;
        }
        Intent intent = new Intent(this.f15363a, (Class<?>) RequestAccessDialogActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.putExtra(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0080\u0086z"), aVar.f16514c);
        intent.putExtra(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0087|\u0087\u007fx"), aVar.f16515d);
        String str = aVar.f16516e;
        if (str != null && !str.isEmpty()) {
            intent.putExtra(Constants.a("|v\u0082\u0081"), aVar.f16516e);
        }
        String str2 = aVar.f16517f;
        if (str2 != null && !str2.isEmpty()) {
            intent.putExtra(Constants.a("\u0082~ru\u0087\u0081"), aVar.f16517f);
        }
        String str3 = aVar.f16518g;
        if (str3 != null && !str3.isEmpty()) {
            intent.putExtra(Constants.a("vt\u0081vx\u007fru\u0087\u0081"), aVar.f16518g);
        }
        y3.b.e(this.f15363a).i(Constants.a("rr\u0083\u0085|\u0089tv\u008cr\u0087x\u0085\u0080\u0086r\u0089x\u0085\u0086|\u0082\u0081"), aVar.f16521j);
        this.f15363a.startActivity(intent);
    }
}
