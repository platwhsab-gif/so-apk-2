package ir.tapsell.sdk.advertiser;

import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.TapsellAdShowListener;
import ir.tapsell.sdk.TapsellRewardListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public class TapsellShowListenerManager implements NoProguard {
    private static final String TAG = "TapsellShowListenerManager";
    private static TapsellShowListenerManager instance;
    private static final Semaphore instantiation_lock = new Semaphore(1);
    static TapsellRewardListener listener;
    private final Map<String, TapsellAdShowListener> showListeners = Collections.synchronizedMap(new HashMap());

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13032g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f13033h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ TapsellAd f13034i;

        a(String str, boolean z8, TapsellAd tapsellAd) {
            this.f13032g = str;
            this.f13033h = z8;
            this.f13034i = tapsellAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellAdShowListener tapsellAdShowListener = (TapsellAdShowListener) TapsellShowListenerManager.this.showListeners.get(this.f13032g);
            if (tapsellAdShowListener != null) {
                tapsellAdShowListener.onRewarded(this.f13033h);
            }
            TapsellRewardListener tapsellRewardListener = TapsellShowListenerManager.listener;
            if (tapsellRewardListener != null) {
                tapsellRewardListener.onAdShowFinished(this.f13034i, this.f13033h);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13036g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ TapsellAd f13037h;

        b(String str, TapsellAd tapsellAd) {
            this.f13036g = str;
            this.f13037h = tapsellAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellAdShowListener tapsellAdShowListener = (TapsellAdShowListener) TapsellShowListenerManager.this.showListeners.get(this.f13036g);
            if (tapsellAdShowListener != null) {
                tapsellAdShowListener.onOpened();
                tapsellAdShowListener.onOpened(this.f13037h);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13039g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ TapsellAd f13040h;

        c(String str, TapsellAd tapsellAd) {
            this.f13039g = str;
            this.f13040h = tapsellAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellAdShowListener tapsellAdShowListener = (TapsellAdShowListener) TapsellShowListenerManager.this.showListeners.get(this.f13039g);
            if (tapsellAdShowListener != null) {
                tapsellAdShowListener.onClosed();
                tapsellAdShowListener.onClosed(this.f13040h);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13042g;

        d(String str) {
            this.f13042g = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellAdShowListener tapsellAdShowListener = (TapsellAdShowListener) TapsellShowListenerManager.this.showListeners.get(this.f13042g);
            if (tapsellAdShowListener != null) {
                tapsellAdShowListener.onError("There was an unexpected error while trying to show the ad.");
            }
        }
    }

    public static TapsellShowListenerManager getInstance() {
        if (instance == null) {
            try {
                instantiation_lock.acquire();
            } catch (Throwable th) {
                b6.b.g(TAG, th);
            }
            if (instance == null) {
                instance = new TapsellShowListenerManager();
            }
            instantiation_lock.release();
        }
        return instance;
    }

    public void adShowFinished(TapsellAd tapsellAd, boolean z8) {
        if (tapsellAd == null || tapsellAd.getAdSuggestion() == null || tapsellAd.getAdSuggestion().getSuggestionId() == null) {
            return;
        }
        String string = tapsellAd.getAdSuggestion().getSuggestionId().toString();
        if (tapsellAd.isRewardedAd() && this.showListeners.containsKey(string)) {
            x5.c.b(new a(string, z8, tapsellAd));
        }
    }

    public void notifyAdClosed(TapsellAd tapsellAd) {
        String string = tapsellAd.getAdSuggestion().getSuggestionId().toString();
        if (this.showListeners.containsKey(string)) {
            x5.c.b(new c(string, tapsellAd));
        }
    }

    public void notifyAdError(String str) {
        if (this.showListeners.containsKey(str)) {
            x5.c.b(new d(str));
        }
    }

    public void notifyAdOpened(TapsellAd tapsellAd) {
        String string = tapsellAd.getAdSuggestion().getSuggestionId().toString();
        if (this.showListeners.containsKey(string)) {
            x5.c.b(new b(string, tapsellAd));
        }
    }

    public void setAdRewardCallback(TapsellRewardListener tapsellRewardListener) {
        listener = tapsellRewardListener;
    }

    public void subscribeAdShowCallbacks(String str, TapsellAdShowListener tapsellAdShowListener) {
        if (tapsellAdShowListener != null) {
            this.showListeners.put(str, tapsellAdShowListener);
        }
    }
}
