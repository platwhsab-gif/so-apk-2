package o3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class u implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15399a;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g4.j f15400b;

        a(g4.j jVar) {
            this.f15400b = jVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            new w3.d(context).a(this.f15400b);
        }
    }

    public u(Context context) {
        this.f15399a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        g4.d dVar = new g4.d();
        dVar.add(b());
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0087G"), dVar);
        jVar.put(Constants.a(Constants.a("\u0080x\u0086\u0086tzxr|w")), g4.b.b(15));
        b4.e.e(this.f15399a).g(new a(jVar));
    }

    public final g4.j b() {
        String strF;
        new q3.d(this.f15399a);
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0082\u0086r\u0089x\u0085\u0086|\u0082\u0081"), Build.VERSION.RELEASE);
        try {
            PackageInfo packageInfo = this.f15399a.getPackageManager().getPackageInfo(this.f15399a.getPackageName(), 0);
            jVar.put(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), packageInfo.versionName);
            jVar.n(Constants.a("t\u0089rv\u0082wx"), packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            com.pushpole.sdk.internal.log.f.q("Getting application version failed", new Object[0]);
        }
        jVar.put(Constants.a("\u0083\u0088\u0086{xr\u0089x\u0085\u0086|\u0082\u0081"), "1.7.2");
        jVar.n(Constants.a("\u0083\u0089rv\u0082wx"), 107029);
        jVar.put(Constants.a("z\u0083\u007ft\u008cr\u0089x\u0085\u0086|\u0082\u0081"), com.pushpole.sdk.a.c(this.f15399a));
        jVar.put(Constants.a("\u0082\u0083x\u0085t\u0087\u0082\u0085"), ((TelephonyManager) this.f15399a.getSystemService("phone")).getSimOperatorName());
        String strB = g4.f.b(this.f15399a);
        if (strB != null && !strB.isEmpty()) {
            jVar.put(Constants.a("\u0082\u0083x\u0085t\u0087\u0082\u0085rE"), g4.f.b(this.f15399a));
        }
        String strC = new q3.b(this.f15399a).c();
        if (strC != null) {
            jVar.put(Constants.a("|\u0081\u0086\u0087t\u007f\u007fx\u0085"), strC);
        } else {
            jVar.put(Constants.a("|\u0081\u0086\u0087t\u007f\u007fx\u0085"), Constants.a("w|\u0085xv\u0087"));
        }
        try {
            strF = q3.c.f(this.f15399a);
        } catch (Exception unused2) {
            strF = "";
        }
        if (!strF.isEmpty()) {
            jVar.put(Constants.a("twr|w"), strF);
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVar;
    }
}
