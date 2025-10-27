package ir.tapsell.sdk.advertiser;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper;
import ir.tapsell.sdk.utils.WebViewDefaultInterface;
import java.lang.Thread;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class TapsellAdActivity extends Activity implements NoProguard {
    public static final String AD_ID = "AD_ID";
    private static final String AD_SHOW_FINISHED_CALLED = "AD_SHOW_FINISHED_CALLED";
    private static final String AD_STATE_WAS_UPDATED = "STATE_UPDATED";
    public static final String BACK_DISABLED = "BACK_DISABLED";
    private static final String CURRENT_DISPLAY = "CURRENT_DISPLAY";
    public static final int DISPLAY_VIDEO = 1;
    public static final int DISPLAY_WEBVIEW_ACTION = 3;
    public static final int DISPLAY_WEBVIEW_BANNER = 2;
    public static final String EXTRA_DATA = "EXTRA_DATA";
    public static final String IMMERSIVE_MODE = "IMMERSIVE_MODE";
    public static final String LOAD_STATE = "LOAD_STATE";
    public static final int LOAD_STATE_FIRST_CREATE = 1;
    public static final int LOAD_STATE_SAVE_INSTANCE = 2;
    private static final String RESULT_RETURNED = "RESULT_RETURNED";
    public static final String ROTATION_MODE = "ROTATION_MODE";
    public static final String TAG = "TapsellAdActivity";
    public static final String ZONE_ID = "ZONE_ID";
    private Thread.UncaughtExceptionHandler defaultHandler;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    public int loadState = 0;
    private Integer rotationMode = null;
    private Boolean immersiveMode = null;
    private Boolean backDisabled = null;
    private TapsellAd ad = null;
    private int current_display = 1;
    private boolean isResultReturned = false;
    private boolean isAdShowFinishedACalled = false;
    private boolean isStateUpdated = false;
    private ir.tapsell.sdk.advertiser.b videoAdManager = new ir.tapsell.sdk.advertiser.b();
    private ir.tapsell.sdk.advertiser.a bannerAdManager = new ir.tapsell.sdk.advertiser.a();
    final DialogInterface.OnClickListener listener = new a();

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i8) throws IllegalStateException {
            if (i8 == -2) {
                dialogInterface.dismiss();
                if (TapsellAdActivity.this.actionIsWebView()) {
                    TapsellAdActivity.this.showActionWebView();
                    return;
                }
                return;
            }
            if (i8 != -1) {
                return;
            }
            dialogInterface.dismiss();
            TapsellAdActivity.this.videoAdManager.J();
            TapsellAdActivity.this.initImmersiveMode();
        }
    }

    class b implements ir.tapsell.sdk.advertiser.c {
        b() {
        }

        @Override // ir.tapsell.sdk.advertiser.c
        public void a() {
            TapsellAdActivity.this.skip();
        }
    }

    class c implements MediaPlayer.OnPreparedListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            TapsellAdActivity.this.videoAdManager.G();
        }
    }

    class d implements MediaPlayer.OnCompletionListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            TapsellAdActivity.this.completion();
        }
    }

    class e implements MediaPlayer.OnErrorListener {
        e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i8, int i9) {
            return TapsellAdActivity.this.error(i8);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException, SecurityException {
            if (TapsellAdActivity.this.ad == null || !TapsellAdActivity.this.ad.isVideoAd() || TapsellAdActivity.this.videoAdManager.D() == null || TapsellAdActivity.this.videoAdManager.D().isPlaying()) {
                return;
            }
            TapsellAdActivity.this.videoAdManager.A().f(false);
            TapsellAdActivity.this.startShowingVideo(true);
            TapsellAdActivity.this.videoAdManager.v().h(TapsellAdActivity.this.ad);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b6.b.l(false, TapsellAdActivity.TAG, "onClosed");
            TapsellAdActivity.this.finishActivity();
        }
    }

    class h implements Runnable {
        h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (!TapsellAdActivity.this.isResultReturned && TapsellAdActivity.this.ad != null && TapsellAdActivity.this.ad.getAd() != null && TapsellAdActivity.this.ad.getAd().getCreative() != 0 && ((DirectCreativeWrapper) TapsellAdActivity.this.ad.getAd().getCreative()).getCtaType() == AdTypeEnum.INTERSTITIAL_BANNER) {
                TapsellAdActivity.this.onAdShowStoppedOrFinished(false);
            }
            TapsellAdActivity.this.finishActivity();
        }
    }

    class i implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13026g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f13027h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f13028i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f13029j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f13030k;

        i(String str, String str2, String str3, String str4, String str5) {
            this.f13026g = str;
            this.f13027h = str2;
            this.f13028i = str3;
            this.f13029j = str4;
            this.f13030k = str5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (!TapsellAdActivity.this.isResultReturned && TapsellAdActivity.this.ad != null && TapsellAdActivity.this.ad.getAd() != null && TapsellAdActivity.this.ad.getAd().getCreative() != 0 && ((DirectCreativeWrapper) TapsellAdActivity.this.ad.getAd().getCreative()).getCtaType() == AdTypeEnum.INTERSTITIAL_BANNER) {
                TapsellAdActivity.this.onAdShowStoppedOrFinished(true);
            }
            try {
                Intent intent = new Intent(this.f13026g, Uri.parse(this.f13027h));
                String str = this.f13028i;
                if (str != null && str.length() >= WebViewDefaultInterface.MIN_PACKAGE_LENGTH.intValue()) {
                    intent.setPackage(this.f13028i);
                }
                if (Boolean.parseBoolean(this.f13029j)) {
                    TapsellAdActivity.this.startService(intent);
                    return;
                }
                if (!this.f13030k.equals(WebViewDefaultInterface.REQUEST_CODE_TO_BE_IGNORED)) {
                    TapsellAdActivity.this.startActivityForResult(intent, Integer.parseInt(this.f13030k));
                    return;
                }
                if ("android.intent.action.VIEW".equalsIgnoreCase(this.f13026g)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("Referer", "tapsell");
                    bundle.putString("Referrer", "tapsell");
                    intent.putExtra("com.android.browser.headers", bundle);
                }
                TapsellAdActivity.this.startActivity(intent);
            } catch (Exception unused) {
                b6.b.e(TapsellAdActivity.TAG, "Can't start cta uri.");
                ir.tapsell.sdk.utils.i.c(TapsellAdActivity.this.getBaseContext(), ir.tapsell.sdk.utils.i.a(this.f13027h));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean actionIsWebView() {
        TapsellAd tapsellAd = this.ad;
        return (tapsellAd == null || tapsellAd.getAd() == null || this.ad.getAd().getCreative() == 0 || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getAction() == null || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getAction().getType() == null || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getAction().getType().intValue() != 1 || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getAction().getActionUrl() == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean backIsEnabled() {
        TapsellAd tapsellAd = this.ad;
        if (tapsellAd == null || tapsellAd.getAd() == null) {
            return true;
        }
        if (!this.ad.isBannerAd()) {
            if (!this.ad.isVideoAd() || this.videoAdManager.A().q() || this.ad.getAd().getCreative() == 0 || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getCtaType() == null) {
                return true;
            }
            if (!this.ad.isRewardedAd()) {
                if (((DirectCreativeWrapper) this.ad.getAd().getCreative()).getCtaType() != AdTypeEnum.INTERSTITIAL_VIDEO || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getSkipStartPercentage() == null || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getSkipStartPercentage().getSkipStartPercentage() == null || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getSkipStartPercentage().getType() == null || ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getSkipStartPercentage().getType().intValue() != 1 || !this.videoAdManager.F() || this.videoAdManager.D().getDuration() == 0) {
                    return true;
                }
                return ((DirectCreativeWrapper) this.ad.getAd().getCreative()).getSkipStartPercentage().getSkipStartPercentage().intValue() <= (this.videoAdManager.D().getCurrentPosition() / this.videoAdManager.D().getDuration()) * 100;
            }
        }
        return !this.backDisabled.booleanValue();
    }

    private void callShowBanner() {
        if (this.bannerAdManager.l() != null) {
            this.bannerAdManager.h(isModalOk());
        } else {
            finishActivity();
        }
    }

    private static int compare(String str, String str2) {
        return normalisedVersion(str).compareTo(normalisedVersion(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completion() {
        if (this.videoAdManager.D().getDuration() > 0) {
            this.videoAdManager.A().f(true);
        }
        this.videoAdManager.A().i(this.videoAdManager.A().h());
        this.videoAdManager.A().d(100);
        if (!this.videoAdManager.A().q() && !this.isResultReturned && this.videoAdManager.D().getDuration() > 0) {
            onAdShowStoppedOrFinished(true);
        }
        if (this.videoAdManager.D().getDuration() > 0) {
            this.videoAdManager.A().m(true);
        }
        if (this.isStateUpdated) {
            this.isStateUpdated = false;
        }
        if (actionIsWebView()) {
            showActionWebView();
        } else {
            b6.b.e(TAG, "Operation not supported in this version");
            finishActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean error(int i8) {
        d6.b.a(this, "Error occurs in videoView", SdkErrorTypeEnum.TAPSELL_VIDEO);
        if (i8 == 100) {
            try {
                this.videoAdManager.D().v();
                startShowingVideo(false);
            } catch (Throwable unused) {
            }
        }
        if (!this.isResultReturned) {
            if (this.videoAdManager.D().getDuration() > 0) {
                onAdShowStoppedOrFinished(this.videoAdManager.A().o() || this.videoAdManager.A().q());
            } else {
                onAdShowStoppedOrFinished(false);
            }
        }
        if (this.isStateUpdated) {
            this.isStateUpdated = false;
        }
        finishActivity();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity() {
        if (this.isStateUpdated && !this.videoAdManager.A().o()) {
            this.isStateUpdated = false;
        }
        TapsellAd tapsellAd = this.ad;
        if (tapsellAd != null && tapsellAd.isVideoAd()) {
            try {
                if (this.videoAdManager.F()) {
                    this.videoAdManager.D().v();
                }
            } catch (Throwable unused) {
            }
        }
        if (!this.isResultReturned && this.ad != null) {
            this.isResultReturned = true;
            onAdShowStoppedOrFinished(this.videoAdManager.A().o() || this.videoAdManager.A().q());
        }
        if (this.ad != null) {
            TapsellShowListenerManager.getInstance().notifyAdClosed(this.ad);
        }
        if (!this.isAdShowFinishedACalled) {
            this.isAdShowFinishedACalled = true;
            TapsellShowListenerManager.getInstance().adShowFinished(this.ad, this.videoAdManager.A().q() | this.videoAdManager.A().o());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            finishAfterTransition();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initImmersiveMode() {
        Boolean bool = this.immersiveMode;
        if (bool == null || !bool.booleanValue() || Build.VERSION.SDK_INT < 19 || getWindow() == null || getWindow().getDecorView() == null) {
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private void initializeScreenOrientation() {
        int i8;
        Integer num = this.rotationMode;
        if (num == null) {
            setRequestedOrientation(4);
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            i8 = Build.VERSION.SDK_INT >= 18 ? 12 : 7;
        } else if (iIntValue == 2) {
            i8 = Build.VERSION.SDK_INT >= 18 ? 11 : 6;
        } else if (iIntValue == 4) {
            i8 = 8;
        } else {
            if (iIntValue != 5) {
                setRequestedOrientation(4);
                return;
            }
            i8 = 9;
        }
        setRequestedOrientation(i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void initializeView() {
        /*
            r3 = this;
            android.widget.RelativeLayout r0 = new android.widget.RelativeLayout
            r0.<init>(r3)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r0.setLayoutParams(r1)
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setBackgroundColor(r1)
            ir.tapsell.sdk.TapsellAd r1 = r3.ad
            if (r1 == 0) goto L70
            boolean r1 = r1.isVideoAd()
            if (r1 == 0) goto L70
            ir.tapsell.sdk.advertiser.b r1 = r3.videoAdManager
            r1.B(r3)
            ir.tapsell.sdk.advertiser.b r1 = r3.videoAdManager
            android.widget.RelativeLayout r1 = r1.p()
            r0.addView(r1)
            boolean r1 = r3.actionIsWebView()
            if (r1 == 0) goto Lc1
            boolean r1 = r3.initializeWebViewIsSuccessful()
            if (r1 != 0) goto L38
            return
        L38:
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            r1.v()
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            r1.q()
            ir.tapsell.sdk.TapsellAd r1 = r3.ad
            ir.tapsell.sdk.models.suggestions.DirectAdSuggestion r1 = r1.getAd()
            ir.tapsell.sdk.models.creatives.BaseCreativeModel r1 = r1.getCreative()
            ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper r1 = (ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper) r1
            ir.tapsell.sdk.models.responseModels.subModels.ActionModel r1 = r1.getAction()
            java.lang.String r1 = r1.getActionUrl()
            boolean r2 = r3.isWebViewUrlInvalid(r1)
            if (r2 == 0) goto L5d
            return
        L5d:
            ir.tapsell.sdk.advertiser.a r2 = r3.bannerAdManager
            r2.f(r3)
            ir.tapsell.sdk.advertiser.a r2 = r3.bannerAdManager
            r2.g(r1)
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            android.webkit.WebView r1 = r1.l()
            if (r1 == 0) goto Lc1
            goto Lb4
        L70:
            ir.tapsell.sdk.TapsellAd r1 = r3.ad
            if (r1 == 0) goto Lbe
            boolean r1 = r1.isBannerAd()
            if (r1 == 0) goto Lbe
            boolean r1 = r3.initializeWebViewIsSuccessful()
            if (r1 != 0) goto L81
            return
        L81:
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            r1.v()
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            r1.p()
            ir.tapsell.sdk.TapsellAd r1 = r3.ad
            ir.tapsell.sdk.models.suggestions.DirectAdSuggestion r1 = r1.getAd()
            ir.tapsell.sdk.models.creatives.BaseCreativeModel r1 = r1.getCreative()
            ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper r1 = (ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper) r1
            java.lang.String r1 = r1.getCtaUrl()
            boolean r2 = r3.isWebViewUrlInvalid(r1)
            if (r2 == 0) goto La2
            return
        La2:
            ir.tapsell.sdk.advertiser.a r2 = r3.bannerAdManager
            r2.f(r3)
            ir.tapsell.sdk.advertiser.a r2 = r3.bannerAdManager
            r2.g(r1)
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            android.webkit.WebView r1 = r1.l()
            if (r1 == 0) goto Lc1
        Lb4:
            ir.tapsell.sdk.advertiser.a r1 = r3.bannerAdManager
            android.webkit.WebView r1 = r1.l()
            r0.addView(r1)
            goto Lc1
        Lbe:
            r3.finishActivity()
        Lc1:
            r3.setContentView(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.tapsell.sdk.advertiser.TapsellAdActivity.initializeView():void");
    }

    private boolean initializeWebViewIsSuccessful() {
        try {
            this.bannerAdManager.d(this);
            return true;
        } catch (Throwable th) {
            d6.b.a(this, "web view error " + th.getMessage(), SdkErrorTypeEnum.TAPSELL_BANNER);
            b6.b.p("web view error");
            finishActivity();
            return false;
        }
    }

    private boolean isModalOk() {
        return compare(getPackageManager().getPackageInfo("com.farsitel.bazaar", 0).versionName, "11.1.0") >= 0;
    }

    private boolean isWebViewUrlInvalid(String str) {
        if (!str.startsWith("http://") || !ir.tapsell.sdk.c.G().J().isForceHttps()) {
            return false;
        }
        Log.e("web view", "can't load http url");
        finishActivity();
        return true;
    }

    private void loadVariablesFromBundle(Bundle bundle) {
        String string;
        if (bundle.containsKey(LOAD_STATE)) {
            this.loadState = bundle.getInt(LOAD_STATE);
        }
        if (bundle.containsKey(EXTRA_DATA)) {
            this.ad = (TapsellAd) bundle.getSerializable(EXTRA_DATA);
        } else {
            if (bundle.containsKey(ZONE_ID) && bundle.containsKey(AD_ID)) {
                String string2 = bundle.getString(ZONE_ID);
                String string3 = bundle.getString(AD_ID);
                if (string2 == null || string3 == null) {
                    finishActivity();
                } else {
                    TapsellAd tapsellAd = (TapsellAd) e6.h.a(this).c(string2, string3);
                    this.ad = tapsellAd;
                    if (tapsellAd == null) {
                        TapsellShowListenerManager.getInstance().notifyAdError(string3);
                        string = "in TapsellAdActivity LoadVariablesFromBundle, repository manager was null. zoneId? " + string2 + ", adId? " + string3 + ", load state is " + this.loadState + ". This is a bug report.";
                    }
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("in TapsellAdActivity LoadVariablesFromBundle, extra didn't contain EXTRA_DATA or ZONE_ID and AD_ID (in else branch). contains zoneId? ");
                sb.append(bundle.containsKey(ZONE_ID));
                sb.append(", contains adId? ");
                sb.append(bundle.containsKey(AD_ID));
                sb.append(", ad is null? ");
                sb.append(this.ad == null);
                sb.append(", load state is ");
                sb.append(this.loadState);
                sb.append(". This is a bug report.");
                string = sb.toString();
            }
            f6.c.h().d(this, string, f6.a.INFO);
            finishActivity();
        }
        this.immersiveMode = Boolean.valueOf(bundle.getBoolean(IMMERSIVE_MODE, false));
        this.rotationMode = Integer.valueOf(bundle.getInt(ROTATION_MODE, 3));
        this.backDisabled = Boolean.valueOf(bundle.getBoolean(BACK_DISABLED, false));
        this.isStateUpdated = bundle.getBoolean(AD_STATE_WAS_UPDATED, false);
        this.isResultReturned = bundle.getBoolean(RESULT_RETURNED, false);
        this.isAdShowFinishedACalled = bundle.getBoolean(AD_SHOW_FINISHED_CALLED, false);
        this.current_display = bundle.getInt(CURRENT_DISPLAY, 1);
        this.videoAdManager.h(bundle);
        this.videoAdManager.r(bundle);
        this.bannerAdManager.e(bundle);
    }

    public static String normalisedVersion(String str) {
        return normalisedVersion(str, ".", 4);
    }

    public static String normalisedVersion(String str, String str2, int i8) {
        String[] strArrSplit = Pattern.compile(str2, 16).split(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrSplit) {
            sb.append(String.format("%" + i8 + 's', str3));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdShowStoppedOrFinished(boolean z8) {
        this.isResultReturned = true;
        if (!this.isAdShowFinishedACalled) {
            this.isAdShowFinishedACalled = true;
            TapsellShowListenerManager.getInstance().adShowFinished(this.ad, z8);
        }
        this.videoAdManager.v().c(this.ad, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showActionWebView() {
        this.videoAdManager.K();
        this.current_display = 3;
        this.videoAdManager.p().setVisibility(4);
        callShowBanner();
    }

    private void showAd() throws IllegalStateException, SecurityException {
        TapsellAd tapsellAd = this.ad;
        if (tapsellAd == null) {
            return;
        }
        if (!tapsellAd.isVideoAd()) {
            if (this.ad.isBannerAd()) {
                startShowingBanner();
            }
        } else if (!this.videoAdManager.A().q()) {
            startShowingVideo(false);
        } else if (actionIsWebView()) {
            showActionWebView();
        } else {
            b6.b.e(TAG, "Operation not supported in this version");
            finishActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skip() {
        try {
            this.videoAdManager.n(false);
        } catch (Throwable th) {
            b6.b.g(TAG, th);
        }
        this.videoAdManager.v().k(this.ad);
        if (actionIsWebView()) {
            showActionWebView();
        } else {
            b6.b.e(TAG, "Operation not supported in this version");
            finishActivity();
        }
    }

    private void startShowingBanner() {
        this.current_display = 2;
        callShowBanner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startShowingVideo(boolean z8) throws IllegalStateException, SecurityException {
        this.current_display = 1;
        if (z8) {
            this.videoAdManager.H();
        }
        this.videoAdManager.i(this.ad);
        this.isStateUpdated = true;
        this.bannerAdManager.m();
        this.videoAdManager.j(this.ad, new b());
        if (!z8 && this.videoAdManager.A().k() == null) {
            this.videoAdManager.D().setOnPreparedListener(new c());
            this.videoAdManager.A().e(g6.f.b(getApplicationContext()).p(((DirectCreativeWrapper) this.ad.getAd().getCreative()).getCtaUrl()));
            this.videoAdManager.D().setVideoPath(this.videoAdManager.A().k());
        }
        this.videoAdManager.p().setVisibility(0);
        this.videoAdManager.D().setOnCompletionListener(new d());
        this.videoAdManager.D().setOnErrorListener(new e());
    }

    public int getCurrentDisplay() {
        return this.current_display;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        TapsellAd tapsellAd = this.ad;
        if (tapsellAd == null) {
            finishActivity();
            return;
        }
        if (tapsellAd.isVideoAd() && this.videoAdManager.A().q()) {
            finishActivity();
            return;
        }
        if (backIsEnabled()) {
            if (this.ad.isBannerAd()) {
                finishActivity();
                return;
            }
            if (!this.ad.isRewardedAd() || this.videoAdManager.A().a() == null || !this.videoAdManager.A().a().booleanValue()) {
                if (this.ad.isVideoAd() && this.bannerAdManager.o()) {
                    finishActivity();
                }
                if (actionIsWebView() && !this.bannerAdManager.o()) {
                    showActionWebView();
                }
                if (this.bannerAdManager.l() == null) {
                    finishActivity();
                    return;
                }
                return;
            }
            if (!this.videoAdManager.F()) {
                finishActivity();
                return;
            }
            try {
                this.videoAdManager.n(false);
                this.videoAdManager.g(this.listener, this);
            } catch (Throwable th) {
                b6.b.g(TAG, th);
                if (actionIsWebView()) {
                    showActionWebView();
                }
            }
        }
        this.videoAdManager.f(this);
    }

    public void onClose() {
        this.mainHandler.post(new g());
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws IllegalStateException, SecurityException {
        setTheme(R.style.Theme.Black.NoTitleBar.Fullscreen);
        super.onCreate(bundle);
        if (getIntent() == null || getIntent().getExtras() == null) {
            if (bundle != null) {
            }
            initializeScreenOrientation();
            initImmersiveMode();
            initializeView();
            showAd();
        }
        bundle = getIntent().getExtras();
        loadVariablesFromBundle(bundle);
        initializeScreenOrientation();
        initImmersiveMode();
        initializeView();
        showAd();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.videoAdManager.b();
        this.mainHandler.removeCallbacksAndMessages(null);
        this.bannerAdManager.t();
    }

    public void onDismiss() {
        this.mainHandler.post(new h());
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (i8 == 24) {
            this.videoAdManager.M();
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() throws IllegalStateException {
        super.onPause();
        if (this.videoAdManager.D() != null && this.videoAdManager.D().isPlaying()) {
            this.videoAdManager.n(true);
        }
        this.bannerAdManager.s();
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (bundle != null) {
            loadVariablesFromBundle(bundle);
        }
    }

    @Override // android.app.Activity
    protected void onResume() throws IllegalStateException {
        super.onResume();
        initImmersiveMode();
        this.videoAdManager.I();
        this.bannerAdManager.u();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            Boolean bool = this.immersiveMode;
            if (bool != null) {
                bundle.putBoolean(IMMERSIVE_MODE, bool.booleanValue());
            }
            Integer num = this.rotationMode;
            if (num != null) {
                bundle.putInt(ROTATION_MODE, num.intValue());
            }
            TapsellAd tapsellAd = this.ad;
            if (tapsellAd != null) {
                bundle.putSerializable(EXTRA_DATA, tapsellAd);
            }
            Boolean bool2 = this.backDisabled;
            if (bool2 != null) {
                bundle.putBoolean(BACK_DISABLED, bool2.booleanValue());
            }
            bundle.putInt(CURRENT_DISPLAY, this.current_display);
            bundle.putBoolean(AD_STATE_WAS_UPDATED, this.isStateUpdated);
            bundle.putBoolean(RESULT_RETURNED, this.isResultReturned);
            bundle.putBoolean(AD_SHOW_FINISHED_CALLED, this.isAdShowFinishedACalled);
            bundle.putInt(LOAD_STATE, 2);
            this.videoAdManager.u(bundle);
            this.videoAdManager.z(bundle);
            this.bannerAdManager.i(bundle);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultHandler;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            this.defaultHandler = null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        if (z8) {
            initImmersiveMode();
        }
    }

    public void playableIsReady() {
        this.bannerAdManager.r();
    }

    public void replayVideo() {
        this.mainHandler.post(new f());
    }

    public void startIntent(String str, String str2, String str3, String str4, String str5) {
        this.mainHandler.post(new i(str, str2, str5, str3, str4));
    }
}
