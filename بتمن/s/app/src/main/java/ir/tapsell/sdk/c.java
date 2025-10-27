package ir.tapsell.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;
import ir.tapsell.sdk.models.responseModels.SdkConfigurationResponseModel;
import ir.tapsell.sdk.models.responseModels.subModels.SspAssetModel;
import ir.tapsell.sdk.utils.GsonHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c {

    /* renamed from: h, reason: collision with root package name */
    private static final Long f13207h = Long.valueOf(TimeUnit.MINUTES.toMillis(15));

    /* renamed from: i, reason: collision with root package name */
    private static c f13208i;

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f13209a;

    /* renamed from: b, reason: collision with root package name */
    private final Boolean f13210b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f13211c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13212d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13213e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13214f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13215g;

    class a extends i3.a<List<AppInfo>> {
        a() {
        }
    }

    public c() {
        Boolean bool = Boolean.TRUE;
        this.f13210b = bool;
        this.f13211c = bool;
        this.f13212d = true;
        this.f13213e = true;
        this.f13214f = "";
        this.f13215g = "";
    }

    public static c G() {
        if (f13208i == null) {
            M();
        }
        return f13208i;
    }

    private SharedPreferences I() {
        SharedPreferences sharedPreferences = this.f13209a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        throw new RuntimeException("pref is null");
    }

    private static synchronized void M() {
        if (f13208i == null) {
            f13208i = new c();
        }
    }

    private Long a(String str, Long l8) {
        return Long.valueOf(I().getLong(str, l8.longValue()));
    }

    private String c(String str) {
        return I().getString(str, "");
    }

    private void g(String str, long j8) {
        SharedPreferences.Editor editorEdit = I().edit();
        editorEdit.putLong(str, j8);
        editorEdit.apply();
    }

    private void j(String str, String str2, Context context) {
        E(context);
        t(str, str2);
    }

    private void k(String str, boolean z8) {
        SharedPreferences.Editor editorEdit = I().edit();
        editorEdit.putBoolean(str, z8);
        editorEdit.apply();
    }

    private boolean o(String str, boolean z8, Context context) {
        E(context);
        return I().getBoolean(str, z8);
    }

    private void t(String str, String str2) {
        SharedPreferences.Editor editorEdit = I().edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    private void u(String str, boolean z8, Context context) {
        E(context);
        k(str, z8);
    }

    public String A() {
        return c("app-set-scope");
    }

    public void B(String str) {
        t("user_advertising_id", str);
    }

    public boolean C(Context context) {
        return o("limit-ad-tracking-enabled", false, context);
    }

    public String D() {
        return c("authorization");
    }

    public void E(Context context) {
        if (this.f13209a != null) {
            return;
        }
        this.f13209a = context.getSharedPreferences("TapseelPreferences", 0);
    }

    public String F() {
        return c("gdprLocation");
    }

    public List<AppInfo> H() {
        String strC = c("tapsell_lialk");
        if (strC == null || strC.equals("")) {
            return new ArrayList();
        }
        try {
            return (List) GsonHelper.getCustomGson().j(strC, new a().e());
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public SdkConfigurationResponseModel J() {
        SdkConfigurationResponseModel sdkConfigurationResponseModel = (SdkConfigurationResponseModel) GsonHelper.getCustomGson().i(c("sdk-configuration-key"), SdkConfigurationResponseModel.class);
        if (sdkConfigurationResponseModel != null) {
            return sdkConfigurationResponseModel;
        }
        SdkConfigurationResponseModel sdkConfigurationResponseModel2 = new SdkConfigurationResponseModel();
        sdkConfigurationResponseModel2.setEnableAppData(this.f13210b);
        sdkConfigurationResponseModel2.setEnable(this.f13211c);
        sdkConfigurationResponseModel2.setAppKey(null);
        sdkConfigurationResponseModel2.setTapsellLatestSdkVersion("4.7.5-rc01");
        sdkConfigurationResponseModel2.setStackTraceEnabled(true);
        sdkConfigurationResponseModel2.setIabEnabled(true);
        sdkConfigurationResponseModel2.setSspAsset(new SspAssetModel("", ""));
        return sdkConfigurationResponseModel2;
    }

    public String K() {
        return c("tapsell-user-id");
    }

    public boolean L() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        return a("config-expire", lValueOf).longValue() <= lValueOf.longValue();
    }

    public void N() {
        g("config-expire", System.currentTimeMillis() + f13207h.longValue());
    }

    public String b() {
        return c("advertising-client-id");
    }

    public void d(Context context, boolean z8) {
        u("debug-mode-key", z8, context);
    }

    public void e(SdkConfigurationResponseModel sdkConfigurationResponseModel, Context context) {
        j("sdk-configuration-key", GsonHelper.getCustomGson().r(sdkConfigurationResponseModel), context);
    }

    void f(Boolean bool, Context context) {
        u("disable-location", bool.booleanValue(), context);
    }

    public void h(String str, Context context) {
        j("advertising-client-id", str, context);
    }

    public void i(String str, String str2) {
        t("app-set-id", str);
        t("app-set-scope", str2);
    }

    public void l(List<AppInfo> list, Context context) {
        j("tapsell_lialk", GsonHelper.getCustomGson().r(list), context);
    }

    public void m(boolean z8, Context context) {
        u("gdprConsent", z8, context);
    }

    public boolean n(Context context) {
        return o("debug-mode-key", false, context);
    }

    public Boolean p(Context context) {
        return Boolean.valueOf(o("disable-location", false, context));
    }

    public String q() {
        return c("app-set-id");
    }

    public void r(String str) {
        t("authorization", str);
    }

    public void s(String str, Context context) {
        j("developer-key", str, context);
    }

    public void v(boolean z8, Context context) {
        u("limit-ad-tracking-enabled", z8, context);
    }

    public int w() {
        String strC = c("app-set-scope");
        if (strC.equals("developer")) {
            return 2;
        }
        return strC.equals("app") ? 1 : 0;
    }

    public void x(String str) {
        t("gdprLocation", str);
    }

    public void y(String str, Context context) {
        j("tapsell-user-id", str, context);
        y5.b.I().m(str);
    }

    public boolean z(Context context) {
        return o("gdprConsent", false, context);
    }
}
