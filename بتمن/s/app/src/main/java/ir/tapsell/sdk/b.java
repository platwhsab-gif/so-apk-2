package ir.tapsell.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import e6.h;
import e6.k;
import ir.tapsell.sdk.advertiser.TapsellAdActivity;
import ir.tapsell.sdk.advertiser.TapsellShowListenerManager;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.requestModels.ApplicationsState;
import ir.tapsell.sdk.models.responseModels.DefaultErrorModel;
import ir.tapsell.sdk.models.responseModels.SdkConfigurationResponseModel;
import ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper;
import ir.tapsell.sdk.utils.g;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.Executors;
import y5.f;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static String f13162a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f13163b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f13164c = false;

    /* renamed from: d, reason: collision with root package name */
    private static ir.tapsell.sdk.i.e f13165d;

    /* renamed from: e, reason: collision with root package name */
    private static Application f13166e;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13167g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Application f13168h;

        a(String str, Application application) {
            this.f13167g = str;
            this.f13168h = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            ir.tapsell.sdk.c.G().s(this.f13167g, this.f13168h);
            y5.b.I().k();
            b.r(this.f13168h);
            x5.b.a(this.f13168h.getApplicationContext());
            x5.b.b(this.f13168h.getApplicationContext());
            b6.b.t(false, "TapsellPlatformController", "Tapsell SDK v. 4.7.5-rc01 initialized successfully.");
            g.c();
        }
    }

    /* renamed from: ir.tapsell.sdk.b$b, reason: collision with other inner class name */
    class RunnableC0149b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f13169g;

        /* renamed from: ir.tapsell.sdk.b$b$a */
        class a extends c6.b<Void, DefaultErrorModel> {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ApplicationsState f13170b;

            a(ApplicationsState applicationsState) {
                this.f13170b = applicationsState;
            }

            @Override // c6.b
            public void d(x7.b<Void> bVar, Throwable th) {
            }

            @Override // c6.b
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public void c(x7.b<Void> bVar, DefaultErrorModel defaultErrorModel) {
            }

            @Override // c6.b
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void e(x7.b<Void> bVar, Void r32) {
                if (this.f13170b.getCurPackages() != null) {
                    ir.tapsell.sdk.c.G().l(this.f13170b.getCurPackages(), RunnableC0149b.this.f13169g);
                }
            }
        }

        RunnableC0149b(Context context) {
            this.f13169g = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ApplicationsState applicationsStateH = y5.a.e(this.f13169g).h();
            if (applicationsStateH.hasDifferences()) {
                d6.b.c(applicationsStateH, new a(applicationsStateH));
            }
        }
    }

    class c extends c6.b<SdkConfigurationResponseModel, DefaultErrorModel> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f13172b;

        c(Context context) {
            this.f13172b = context;
        }

        @Override // c6.b
        public void d(x7.b<SdkConfigurationResponseModel> bVar, Throwable th) {
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<SdkConfigurationResponseModel> bVar, DefaultErrorModel defaultErrorModel) {
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<SdkConfigurationResponseModel> bVar, SdkConfigurationResponseModel sdkConfigurationResponseModel) {
            ir.tapsell.sdk.c.G().e(sdkConfigurationResponseModel, this.f13172b);
            ir.tapsell.sdk.c.G().N();
            ir.tapsell.sdk.c.G().f(sdkConfigurationResponseModel.getDisableLocation(), this.f13172b);
            g.c();
            if (sdkConfigurationResponseModel.isIabEnabled()) {
                ir.tapsell.sdk.i.e unused = b.f13165d = new ir.tapsell.sdk.i.e(b.f13166e);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ TapsellAdRequestOptions f13173g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ TapsellAdRequestListener f13174h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f13175i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ HashMap f13176j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ Context f13177k;

        d(TapsellAdRequestOptions tapsellAdRequestOptions, TapsellAdRequestListener tapsellAdRequestListener, String str, HashMap map, Context context) {
            this.f13173g = tapsellAdRequestOptions;
            this.f13174h = tapsellAdRequestListener;
            this.f13175i = str;
            this.f13176j = map;
            this.f13177k = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellAdRequestOptions tapsellAdRequestOptions = this.f13173g;
            if (tapsellAdRequestOptions == null) {
                tapsellAdRequestOptions = new TapsellAdRequestOptions();
            }
            h.a(this.f13177k).d(new k.a().a(this.f13174h).e(this.f13175i).b(AdTypeEnum.DIRECT_AD).c(tapsellAdRequestOptions.getCacheType()).d(tapsellAdRequestOptions.getSdkPlatform()).f(this.f13176j).g());
        }
    }

    class e implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f13178g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f13179h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f13180i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TapsellAdShowListener f13181j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ TapsellShowOptions f13182k;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TapsellAdShowListener tapsellAdShowListener = e.this.f13181j;
                if (tapsellAdShowListener != null) {
                    tapsellAdShowListener.onError("Ad is Expired/Invalid.");
                }
            }
        }

        /* renamed from: ir.tapsell.sdk.b$e$b, reason: collision with other inner class name */
        class RunnableC0150b implements Runnable {
            RunnableC0150b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TapsellAdShowListener tapsellAdShowListener = e.this.f13181j;
                if (tapsellAdShowListener != null) {
                    tapsellAdShowListener.onError("Ad is already shown.");
                }
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TapsellAdShowListener tapsellAdShowListener = e.this.f13181j;
                if (tapsellAdShowListener != null) {
                    tapsellAdShowListener.onError("This type of ad is not supported with this version of sdk.");
                }
            }
        }

        class d implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Intent f13186g;

            d(Intent intent) {
                this.f13186g = intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context = e.this.f13178g;
                if (!(context instanceof Activity)) {
                    this.f13186g.setFlags(268435456);
                    context = e.this.f13178g;
                }
                context.startActivity(this.f13186g);
            }
        }

        e(Context context, String str, String str2, TapsellAdShowListener tapsellAdShowListener, TapsellShowOptions tapsellShowOptions) {
            this.f13178g = context;
            this.f13179h = str;
            this.f13180i = str2;
            this.f13181j = tapsellAdShowListener;
            this.f13182k = tapsellShowOptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            TapsellAd tapsellAd = (TapsellAd) h.a(this.f13178g).c(this.f13179h, this.f13180i);
            if (!b.o(tapsellAd)) {
                b6.b.e("TapsellPlatformController", "Ad is Expired/Invalid.");
                x5.c.b(new a());
                return;
            }
            if (tapsellAd.getAdSuggestion().isDoingReported()) {
                b6.b.e("TapsellPlatformController", "Ad is already shown.");
                x5.c.b(new RunnableC0150b());
                return;
            }
            if (tapsellAd.getAdSuggestion().getCreative() == 0 || !((DirectCreativeWrapper) tapsellAd.getAdSuggestion().getCreative()).isSupported()) {
                b6.b.e("TapsellPlatformController", "This type of ad is not supported with this version of sdk.");
                x5.c.b(new c());
                return;
            }
            tapsellAd.getAdSuggestion().reportAdIsDoing();
            TapsellShowListenerManager.getInstance().subscribeAdShowCallbacks(tapsellAd.getAdSuggestion().getSuggestionId().toString(), this.f13181j);
            b6.b.t(false, "TapsellPlatformController", "Showing Ad");
            TapsellShowListenerManager.getInstance().notifyAdOpened(tapsellAd);
            Intent intent = new Intent(this.f13178g, (Class<?>) TapsellAdActivity.class);
            intent.putExtra(TapsellAdActivity.ROTATION_MODE, this.f13182k.getRotationMode());
            intent.putExtra(TapsellAdActivity.IMMERSIVE_MODE, this.f13182k.isImmersiveMode());
            intent.putExtra(TapsellAdActivity.BACK_DISABLED, this.f13182k.isBackDisabled());
            intent.putExtra("SHOW_DIALOG", this.f13182k.isShowDialog());
            if (this.f13182k.getWarnBackPressedDialogMessage() != null) {
                intent.putExtra("BACK_DIAlOG_MESSAGE", this.f13182k.getWarnBackPressedDialogMessage());
            }
            if (this.f13182k.getWarnBackPressedDialogMessageTextColor() != null) {
                intent.putExtra("BACK_DIAlOG_MESSAGE_TEXT_COLOR", this.f13182k.getWarnBackPressedDialogMessageTextColor());
            }
            if (this.f13182k.getWarnBackPressedDialogPositiveButtonText() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_POSITIVE_TEXT", this.f13182k.getWarnBackPressedDialogPositiveButtonText());
            }
            if (this.f13182k.getWarnBackPressedDialogNegativeButtonText() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_NEGATIVE_TEXT", this.f13182k.getWarnBackPressedDialogNegativeButtonText());
            }
            if (this.f13182k.getWarnBackPressedDialogPositiveButtonBackgroundResId() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_POSITIVE_BACKGROUND_RES_ID", this.f13182k.getWarnBackPressedDialogPositiveButtonBackgroundResId());
            }
            if (this.f13182k.getWarnBackPressedDialogNegativeButtonBackgroundResId() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_NEGATIVE_BACKGROUND_RES_ID", this.f13182k.getWarnBackPressedDialogNegativeButtonBackgroundResId());
            }
            if (this.f13182k.getWarnBackPressedDialogPositiveButtonTextColor() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_POSITIVE_TEXT_COLOR", this.f13182k.getWarnBackPressedDialogPositiveButtonTextColor());
            }
            if (this.f13182k.getWarnBackPressedDialogNegativeButtonTextColor() != null) {
                intent.putExtra("BACK_DIAlOG_BTN_NEGATIVE_TEXT_COLOR", this.f13182k.getWarnBackPressedDialogNegativeButtonTextColor());
            }
            if (this.f13182k.getWarnBackPressedDialogBackgroundResId() != null) {
                intent.putExtra("BACK_DIAlOG_BACKGROUND_RES_ID", this.f13182k.getWarnBackPressedDialogBackgroundResId());
            }
            if (this.f13182k.getBackDisabledToastMessage() != null) {
                intent.putExtra("BACK_DISABLED_TOAST_MESSAGE", this.f13182k.getBackDisabledToastMessage());
            }
            intent.putExtra(TapsellAdActivity.ZONE_ID, this.f13179h);
            intent.putExtra(TapsellAdActivity.AD_ID, this.f13180i);
            intent.putExtra(TapsellAdActivity.LOAD_STATE, 1);
            new Handler(Looper.getMainLooper()).post(new d(intent));
        }
    }

    public static String c(String str, HashMap<String, String> map) {
        String str2;
        if (!f13164c) {
            str2 = "Tapsell must be initialized before requesting ad";
        } else {
            if (ir.tapsell.sdk.utils.c.a().c(map)) {
                String strA = d6.a.a(str);
                try {
                    return strA + g.b(f.a(map));
                } catch (UnsupportedEncodingException e8) {
                    b6.b.f("TapsellPlatformController", e8.getMessage(), e8);
                    return strA;
                }
            }
            str2 = "ExtraParams is not valid.";
        }
        b6.b.p(str2);
        return null;
    }

    private static void d(Application application, String str, String str2) {
        f13162a = str2;
        if (f13164c) {
            return;
        }
        f6.c.h().c(application);
        ir.tapsell.sdk.c.G().E(application);
        y5.b.l(application, str);
        f13164c = true;
        x5.c.e(new a(str, application));
    }

    public static void e(Application application, String str, String str2, String str3) {
        if (application == null) {
            b6.b.p("Context is Null");
            return;
        }
        f13166e = application;
        d(application, str, str2);
        s(str3);
    }

    private static void g(Context context, String str) {
        d6.b.g(str, new c(context));
    }

    public static void h(Context context, String str, TapsellAdRequestOptions tapsellAdRequestOptions, TapsellAdRequestListener tapsellAdRequestListener) {
        j(context, str, null, tapsellAdRequestOptions, tapsellAdRequestListener);
    }

    public static void i(Context context, String str, String str2, TapsellShowOptions tapsellShowOptions, TapsellAdShowListener tapsellAdShowListener) {
        if (context != null) {
            x5.c.e(new e(context, str, str2, tapsellAdShowListener, tapsellShowOptions));
            return;
        }
        b6.b.e("TapsellPlatformController", "Context is null.");
        if (tapsellAdShowListener != null) {
            tapsellAdShowListener.onError("Context is null.");
        }
    }

    public static void j(Context context, String str, HashMap<String, String> map, TapsellAdRequestOptions tapsellAdRequestOptions, TapsellAdRequestListener tapsellAdRequestListener) {
        if (!f13164c) {
            b6.b.p("Tapsell must be initialized before requesting ad");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("Tapsell must be initialized before requesting ad");
                return;
            }
            return;
        }
        if (context == null) {
            b6.b.p("context is null");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("context is null");
                return;
            }
            return;
        }
        if (y5.b.I().A().isEmpty()) {
            b6.b.p("Tapsell must be initialized before requesting ad");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("Tapsell must be initialized before requesting ad");
                return;
            }
            return;
        }
        if (str == null || str.isEmpty()) {
            b6.b.p("zoneId is invalid.");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("zoneId is invalid.");
                return;
            }
            return;
        }
        if (ir.tapsell.sdk.utils.c.a().c(map)) {
            x5.c.e(new d(tapsellAdRequestOptions, tapsellAdRequestListener, str, map, context));
            return;
        }
        b6.b.p("ExtraParams is not valid.");
        if (tapsellAdRequestListener != null) {
            tapsellAdRequestListener.onError("ExtraParams is not valid.");
        }
    }

    public static void k(Context context, boolean z8) {
        ir.tapsell.sdk.c.G().E(context.getApplicationContext());
        ir.tapsell.sdk.c.G().d(context, z8);
        b6.b.h(z8);
    }

    public static void l(String str) {
        ir.tapsell.sdk.c.G().B(str);
    }

    static void m(boolean z8, Context context) {
        if (!f13164c) {
            f13163b = z8;
        } else {
            ir.tapsell.sdk.c.G().m(z8, context);
            y5.b.I().p();
        }
    }

    private static void n(StackTraceElement[] stackTraceElementArr) {
        ir.tapsell.sdk.utils.f.a().e(stackTraceElementArr);
    }

    public static boolean o(TapsellAd tapsellAd) {
        if (tapsellAd == null || tapsellAd.getAdSuggestion() == null) {
            return false;
        }
        if (tapsellAd.getAdSuggestion().getExpirationTimeInMillis() == null) {
            return true;
        }
        return tapsellAd.getCacheTime() != null && tapsellAd.getCacheTime().longValue() + tapsellAd.getAdSuggestion().getExpirationTimeInMillis().longValue() >= Calendar.getInstance().getTimeInMillis();
    }

    public static String p() {
        return "4.7.5-rc01";
    }

    public static void q(Application application, String str, String str2) {
        if (application.getApplicationContext() == null) {
            b6.b.p("Context is Null");
            return;
        }
        f13166e = application;
        d(application, str, str2);
        n(Thread.currentThread().getStackTrace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(Context context) {
        SdkConfigurationResponseModel sdkConfigurationResponseModelI = g.i();
        if (sdkConfigurationResponseModelI == null) {
            g(context, y5.b.I().A());
            return;
        }
        if (sdkConfigurationResponseModelI.isIabEnabled()) {
            f13165d = new ir.tapsell.sdk.i.e(f13166e);
        }
        if (sdkConfigurationResponseModelI.getEnableAppData().booleanValue()) {
            Executors.newSingleThreadExecutor().execute(new RunnableC0149b(context));
        }
    }

    private static void s(String str) {
        ir.tapsell.sdk.utils.f.a().c(str);
    }

    public static boolean t(Context context) {
        return ir.tapsell.sdk.c.G().n(context);
    }
}
