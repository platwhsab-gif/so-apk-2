package u3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.pushpole.sdk.Constants;
import g4.j;
import u3.g;

/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: b, reason: collision with root package name */
    String f17050b;

    /* renamed from: c, reason: collision with root package name */
    q3.e f17051c;

    /* renamed from: d, reason: collision with root package name */
    q3.f f17052d;

    /* renamed from: e, reason: collision with root package name */
    String f17053e;

    /* renamed from: f, reason: collision with root package name */
    String f17054f;

    /* renamed from: g, reason: collision with root package name */
    String f17055g;

    /* renamed from: h, reason: collision with root package name */
    String f17056h;

    /* renamed from: i, reason: collision with root package name */
    String f17057i;

    /* renamed from: j, reason: collision with root package name */
    int f17058j;

    /* renamed from: k, reason: collision with root package name */
    String f17059k;

    /* renamed from: l, reason: collision with root package name */
    int f17060l;

    /* renamed from: m, reason: collision with root package name */
    String f17061m;

    public static class a extends h {
        public static e c(Context context, q3.c cVar, q3.d dVar) {
            e eVar = new e();
            eVar.f17050b = cVar.a();
            eVar.f17053e = Build.VERSION.RELEASE;
            eVar.f17051c = dVar.a();
            eVar.f17052d = q3.f.ANDROID;
            eVar.f17055g = Build.MODEL;
            eVar.f17054f = Build.MANUFACTURER;
            eVar.f17056h = k3.f.b(context).a();
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                eVar.f17057i = packageInfo.versionName;
                eVar.f17058j = packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                com.pushpole.sdk.internal.log.f.q("Getting application version failed", new Object[0]);
            }
            eVar.f17059k = "1.7.2";
            eVar.f17060l = 107029;
            eVar.f17061m = y3.b.e(context).d(Constants.a("vt\u0088\u0086x"), Constants.a("|\u0081|\u0087"));
            return eVar;
        }

        @Override // u3.h
        public final g a(j jVar) {
            e eVar = new e();
            h.b(eVar, jVar);
            eVar.f17050b = jVar.h(Constants.a("wx\u0089|vxr|w"), null);
            eVar.f17054f = jVar.h(Constants.a("u\u0085t\u0081w"), null);
            eVar.f17055g = jVar.h(Constants.a("\u0080\u0082wx\u007f"), null);
            eVar.f17057i = jVar.h(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), null);
            try {
                eVar.f17058j = Integer.parseInt(jVar.h(Constants.a("t\u0089rv\u0082wx"), null));
            } catch (NumberFormatException unused) {
                com.pushpole.sdk.internal.log.f.q("Invalid value for app version code: ", jVar.h(Constants.a("t\u0089rv\u0082wx"), null));
            }
            eVar.f17053e = jVar.h(Constants.a("\u0082\u0086r\u0089x\u0085\u0086|\u0082\u0081"), null);
            eVar.f17056h = jVar.h(Constants.a("\u0087\u0082~x\u0081"), null);
            eVar.f17059k = jVar.h(Constants.a("\u0083\u0088\u0086{xr\u0089x\u0085\u0086|\u0082\u0081"), null);
            try {
                eVar.f17060l = jVar.c(Constants.a("\u0083\u0089rv\u0082wx"), 0);
            } catch (Exception unused2) {
                com.pushpole.sdk.internal.log.f.q("Invalid value for pushpole version code: ", jVar.h(Constants.a("\u0083\u0089rv\u0082wx"), null));
            }
            return eVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        j jVarB = super.b();
        jVarB.put(Constants.a("wx\u0089|vxr|w"), this.f17050b);
        jVarB.put(Constants.a("u\u0085t\u0081w"), this.f17054f);
        jVarB.put(Constants.a("\u0080\u0082wx\u007f"), this.f17055g);
        jVarB.put(Constants.a("\u0082\u0086r\u0089x\u0085\u0086|\u0082\u0081"), this.f17053e);
        jVarB.put(Constants.a("\u0087\u0082~x\u0081"), this.f17056h);
        jVarB.put(Constants.a("t\u0089rv\u0082wx"), String.valueOf(this.f17058j));
        jVarB.put(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), this.f17057i);
        jVarB.put(Constants.a("\u0083\u0088\u0086{xr\u0089x\u0085\u0086|\u0082\u0081"), this.f17059k);
        jVarB.n(Constants.a("\u0083\u0089rv\u0082wx"), this.f17060l);
        jVarB.put(Constants.a("vt\u0088\u0086x"), this.f17061m);
        return jVarB;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.REGISTER;
    }
}
