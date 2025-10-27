package y5;

import android.content.Context;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;

/* loaded from: classes.dex */
public class b {

    /* renamed from: e, reason: collision with root package name */
    private static b f19159e;

    /* renamed from: a, reason: collision with root package name */
    private Context f19160a;

    /* renamed from: b, reason: collision with root package name */
    private String f19161b;

    /* renamed from: c, reason: collision with root package name */
    private String f19162c;

    /* renamed from: d, reason: collision with root package name */
    private UserExtraInfo f19163d;

    private b(Context context, String str) {
        this.f19160a = context;
        this.f19161b = str;
    }

    public static b I() {
        return f19159e;
    }

    private void j() {
    }

    public static void l(Context context, String str) {
        if (f19159e == null) {
            f19159e = new b(context, str);
        }
    }

    private boolean n(Context context) {
        if (ir.tapsell.sdk.c.G().z(context)) {
            return false;
        }
        String strF = ir.tapsell.sdk.c.G().F();
        if (strF != null && !strF.isEmpty()) {
            return !strF.equals("GDPR_OUTSIDE_EU");
        }
        e6.g.a();
        return true;
    }

    private void o() {
        c.m(this.f19163d);
        c.r(this.f19160a, this.f19163d);
        c.l(this.f19160a, this.f19163d, true);
        a.e(this.f19160a).f(this.f19163d);
        g.b(this.f19163d);
        this.f19163d.setDataAvailability(e.a(this.f19160a));
        this.f19163d.setDeviceLanguage(c.g());
        this.f19163d.setNpa(true);
    }

    public String A() {
        return g.d();
    }

    String B() {
        return g.f();
    }

    String C() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getDeviceBrand();
    }

    String D() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getDeviceLanguage();
    }

    String E() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getDeviceManufacturer();
    }

    String F() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getDeviceModel();
    }

    String G() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getOs();
    }

    String H() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getImei();
    }

    public Boolean J() {
        if (this.f19163d.getAdInfo() == null) {
            return null;
        }
        return this.f19163d.getAdInfo().getLimitAdTrackingEnabled();
    }

    public String K() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : String.valueOf(userExtraInfo.getNetworkType());
    }

    int L() {
        return c.n();
    }

    public String M() {
        return this.f19160a.getPackageName();
    }

    String a() {
        return g.h();
    }

    float b() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return 0.0f;
        }
        return userExtraInfo.getScreenDensity();
    }

    int c() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return 0;
        }
        return userExtraInfo.getScreenHeight();
    }

    int d() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return 0;
        }
        return userExtraInfo.getScreenOrientation();
    }

    int e() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return 0;
        }
        return userExtraInfo.getScreenWidth();
    }

    String f() {
        return g.i();
    }

    public String g() {
        String str = this.f19162c;
        return str == null ? "" : str;
    }

    public UserExtraInfo h() {
        j();
        return this.f19163d;
    }

    String i() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getUserId();
    }

    public void k() {
        this.f19163d = new UserExtraInfo();
        this.f19162c = c.t();
        g.g(this.f19161b);
        if (ir.tapsell.sdk.b.f13163b && n(this.f19160a)) {
            o();
            return;
        }
        c.k(this.f19160a, this.f19163d);
        c.u(this.f19160a, this.f19163d);
        c.m(this.f19163d);
        c.r(this.f19160a, this.f19163d);
        c.l(this.f19160a, this.f19163d, false);
        a.e(this.f19160a).f(this.f19163d);
        g.b(this.f19163d);
        this.f19163d.setDataAvailability(e.a(this.f19160a));
        this.f19163d.setDeviceLanguage(c.g());
        this.f19163d.setNpa(false);
        if (ir.tapsell.sdk.c.G().p(this.f19160a).booleanValue()) {
            return;
        }
        new h(this.f19160a).a();
    }

    public void m(String str) {
        this.f19163d.setUserId(str);
    }

    public void p() {
        k();
    }

    String q() {
        return this.f19163d.getAdInfo() == null ? "" : this.f19163d.getAdInfo().getAdvertisingId();
    }

    public String r() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getAndroidId();
    }

    String s() {
        return (this.f19163d.getAdInfo() == null || this.f19163d.getAdInfo().getAppSetId() == null || this.f19163d.getAdInfo().getAppSetId().isEmpty()) ? "" : this.f19163d.getAdInfo().getAppSetId();
    }

    String t() {
        return (this.f19163d.getAdInfo() == null || this.f19163d.getAdInfo().getAppSetScope() == null || this.f19163d.getAdInfo().getAppSetScope().isEmpty()) ? "" : this.f19163d.getAdInfo().getAppSetScope();
    }

    int u() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return 0;
        }
        return userExtraInfo.getAppVersionCode();
    }

    String v() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getAppVersionName();
    }

    String w() {
        return g.a();
    }

    String x() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getCarrier();
    }

    String y() {
        UserExtraInfo userExtraInfo = this.f19163d;
        return userExtraInfo == null ? "" : userExtraInfo.getCustomerUserId();
    }

    boolean z() {
        UserExtraInfo userExtraInfo = this.f19163d;
        if (userExtraInfo == null) {
            return false;
        }
        return userExtraInfo.getDataAvailability();
    }
}
