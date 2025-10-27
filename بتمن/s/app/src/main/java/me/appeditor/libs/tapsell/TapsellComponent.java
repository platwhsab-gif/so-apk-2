package me.appeditor.libs.tapsell;

import i5.j;
import i5.k;
import ir.tapsell.sdk.Tapsell;
import ir.tapsell.sdk.TapsellAdRequestListener;
import ir.tapsell.sdk.TapsellAdRequestOptions;
import ir.tapsell.sdk.TapsellAdShowListener;
import ir.tapsell.sdk.TapsellShowOptions;

/* loaded from: classes.dex */
public class TapsellComponent {

    /* renamed from: a, reason: collision with root package name */
    private final h7.a f14713a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14714b = false;

    public TapsellComponent(h7.a aVar) {
        this.f14713a = aVar;
    }

    private void b(String str, k.d dVar) {
        if (!this.f14714b) {
            Tapsell.initialize(this.f14713a.f12033k.getApplication(), str);
        }
        this.f14714b = true;
        dVar.a(Boolean.TRUE);
    }

    private void c(j jVar, k.d dVar) {
        String str = (String) jVar.a("zoneId");
        String str2 = (String) jVar.a("cacheType");
        TapsellAdRequestOptions tapsellAdRequestOptions = new TapsellAdRequestOptions();
        if (str2 != null) {
            if (str2.equals("CACHED")) {
                tapsellAdRequestOptions.setCacheType(TapsellAdRequestOptions.CACHE_TYPE_CACHED);
            }
            if (str2.equals("STREAMED")) {
                tapsellAdRequestOptions.setCacheType(TapsellAdRequestOptions.CACHE_TYPE_STREAMED);
            }
        }
        Tapsell.requestAd(this.f14713a.f12033k, str, tapsellAdRequestOptions, new TapsellAdRequestListener() { // from class: me.appeditor.libs.tapsell.TapsellComponent.1
            @Override // ir.tapsell.sdk.TapsellAdRequestListener
            public void onAdAvailable(String str3) {
                TapsellComponent.this.f14713a.f12040r.c("onAdAvailable", str3);
            }

            @Override // ir.tapsell.sdk.TapsellAdRequestListener
            public void onError(String str3) {
                TapsellComponent.this.f14713a.f12040r.c("onAdError", str3);
            }
        });
        dVar.a(Boolean.TRUE);
    }

    private void e(j jVar, k.d dVar) {
        String str = (String) jVar.a("zoneId");
        String str2 = (String) jVar.a("adId");
        Boolean bool = (Boolean) jVar.a("backDisabled");
        Boolean bool2 = (Boolean) jVar.a("immersiveMode");
        Boolean bool3 = (Boolean) jVar.a("showDialog");
        String str3 = (String) jVar.a("rotationMode");
        TapsellShowOptions tapsellShowOptions = new TapsellShowOptions();
        if (bool != null) {
            tapsellShowOptions.setBackDisabled(bool.booleanValue());
        }
        if (bool2 != null) {
            tapsellShowOptions.setImmersiveMode(bool2.booleanValue());
        }
        if (bool3 != null) {
            tapsellShowOptions.setShowDialog(bool3.booleanValue());
        }
        if (str3 != null) {
            if (str3.equals("ROTATION_LOCKED_PORTRAIT")) {
                tapsellShowOptions.setRotationMode(1);
            }
            if (str3.equals("ROTATION_LOCKED_LANDSCAPE")) {
                tapsellShowOptions.setRotationMode(2);
            }
            if (str3.equals("ROTATION_UNLOCKED")) {
                tapsellShowOptions.setRotationMode(3);
            }
            if (str3.equals("ROTATION_LOCKED_REVERSED_PORTRAIT")) {
                tapsellShowOptions.setRotationMode(5);
            }
            if (str3.equals("ROTATION_LOCKED_REVERSED_LANDSCAPE")) {
                tapsellShowOptions.setRotationMode(4);
            }
        }
        Tapsell.showAd(this.f14713a.f12033k, str, str2, tapsellShowOptions, new TapsellAdShowListener() { // from class: me.appeditor.libs.tapsell.TapsellComponent.2
            @Override // ir.tapsell.sdk.TapsellAdShowListener
            public void onClosed() {
                TapsellComponent.this.f14713a.f12040r.c("tapsellOnClosed", null);
            }

            @Override // ir.tapsell.sdk.TapsellAdShowListener
            public void onError(String str4) {
                TapsellComponent.this.f14713a.f12040r.c("tapsellOnError", str4);
            }

            @Override // ir.tapsell.sdk.TapsellAdShowListener
            public void onOpened() {
                TapsellComponent.this.f14713a.f12040r.c("tapsellOnOpened", null);
            }

            @Override // ir.tapsell.sdk.TapsellAdShowListener
            public void onRewarded(boolean z8) {
                TapsellComponent.this.f14713a.f12040r.c("tapsellOnRewarded", Boolean.valueOf(z8));
            }
        });
        dVar.a(Boolean.TRUE);
    }

    public void d(j jVar, k.d dVar) {
        String str = (String) jVar.a("method");
        str.hashCode();
        switch (str) {
            case "showAd":
                e(jVar, dVar);
                break;
            case "requestAd":
                c(jVar, dVar);
                break;
            case "initialize":
                b((String) jVar.a("key"), dVar);
                break;
            default:
                dVar.a(null);
                break;
        }
    }
}
