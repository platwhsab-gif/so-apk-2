package me.appeditor.libs.tapsell;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ir.batmans.R;
import i5.c;
import i5.j;
import i5.k;
import ir.tapsell.sdk.AdRequestCallback;
import ir.tapsell.sdk.bannerads.TapsellBannerType;
import ir.tapsell.sdk.bannerads.TapsellBannerView;
import ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener;
import ir.tapsell.sdk.nativeads.TapsellNativeBannerManager;
import ir.tapsell.sdk.nativeads.TapsellNativeBannerViewManager;
import java.util.HashMap;
import l5.d;

/* loaded from: classes.dex */
public class TapsellView implements d, k.c {

    /* renamed from: g, reason: collision with root package name */
    private ViewGroup f14715g;

    /* renamed from: h, reason: collision with root package name */
    private TapsellBannerView f14716h;

    /* renamed from: i, reason: collision with root package name */
    private final k f14717i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f14718j;

    /* renamed from: k, reason: collision with root package name */
    private TapsellNativeBannerViewManager f14719k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14720l;

    TapsellView(c cVar, Context context, int i8, HashMap<String, Object> map, View view, h7.a aVar) {
        this.f14720l = true;
        this.f14718j = context;
        if (map != null && map.containsKey("isNative")) {
            this.f14720l = ((Boolean) map.get("isNative")).booleanValue();
        }
        if (this.f14720l) {
            f(aVar);
        } else {
            g(map);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("me.appeditor.libs/tapsell");
        sb.append(this.f14720l ? "Native" : "");
        sb.append("View");
        sb.append(i8);
        k kVar = new k(cVar, sb.toString());
        this.f14717i = kVar;
        kVar.e(this);
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        if (jVar.f12313a.equals("requestNativeAd")) {
            e(jVar);
            dVar.a(Boolean.TRUE);
        }
        if (jVar.f12313a.equals("showNativeAd")) {
            h(jVar);
            dVar.a(Boolean.TRUE);
        }
        if (jVar.f12313a.equals("loadWebAd")) {
            this.f14716h.loadAd(this.f14718j, (String) jVar.a("zoneId"), TapsellBannerType.fromValue(((Integer) jVar.a("bannerSize")).intValue()));
            dVar.a(Boolean.TRUE);
        }
    }

    @Override // l5.d
    public /* synthetic */ void b(View view) {
        l5.c.a(this, view);
    }

    @Override // l5.d
    public void c() {
        if (this.f14715g != null) {
            this.f14715g = null;
        }
        if (this.f14716h != null) {
            this.f14716h = null;
        }
    }

    @Override // l5.d
    public /* synthetic */ void d() {
        l5.c.b(this);
    }

    void e(j jVar) {
        TapsellNativeBannerManager.getAd(this.f14718j, (String) jVar.a("zoneId"), new AdRequestCallback() { // from class: me.appeditor.libs.tapsell.TapsellView.2

            /* renamed from: me.appeditor.libs.tapsell.TapsellView$2$a */
            class a extends HashMap<String, Object> {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ String[] f14721g;

                a(String[] strArr) {
                    this.f14721g = strArr;
                    put("adId", strArr[0]);
                }
            }

            /* renamed from: me.appeditor.libs.tapsell.TapsellView$2$b */
            class b extends HashMap<String, Object> {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ String f14723g;

                b(String str) {
                    this.f14723g = str;
                    put("message", str);
                }
            }

            @Override // ir.tapsell.sdk.AdRequestCallback
            public void onFailed(String str) {
                TapsellView.this.f14717i.c("onNativeFailed", new b(str));
            }

            @Override // ir.tapsell.sdk.AdRequestCallback
            public void onResponse(String[] strArr) {
                TapsellView.this.f14717i.c("onNativeResponse", new a(strArr));
            }
        });
    }

    void f(h7.a aVar) {
        this.f14715g = (ViewGroup) aVar.f12033k.getLayoutInflater().inflate(R.layout.tapsellview, (ViewGroup) null);
        this.f14719k = new TapsellNativeBannerManager.Builder().setParentView(this.f14715g).setContentViewTemplate(R.layout.tapsell_native_view).setAppInstallationViewTemplate(R.layout.tapsell_native_view).inflateTemplate(this.f14718j);
    }

    void g(HashMap<String, Object> map) {
        TapsellBannerView tapsellBannerView = new TapsellBannerView(this.f14718j, ((Integer) map.get("bannerSize")).intValue(), (String) map.get("zoneId"));
        this.f14716h = tapsellBannerView;
        tapsellBannerView.setEventListener(new TapsellBannerViewEventListener() { // from class: me.appeditor.libs.tapsell.TapsellView.1
            @Override // ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener
            public void onError(String str) {
                TapsellView.this.f14717i.c("onError", str);
            }

            @Override // ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener
            public void onHideBannerView() {
                TapsellView.this.f14717i.c("onHideBannerView", null);
            }

            @Override // ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener
            public void onNoAdAvailable() {
                TapsellView.this.f14717i.c("onNoAdAvailable", null);
            }

            @Override // ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener
            public void onNoNetwork() {
                TapsellView.this.f14717i.c("onNoNetwork", null);
            }

            @Override // ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener
            public void onRequestFilled() {
                TapsellView.this.f14717i.c("onRequestFilled", null);
            }
        });
    }

    @Override // l5.d
    public View getView() {
        return this.f14720l ? this.f14715g : this.f14716h;
    }

    void h(j jVar) {
        TapsellNativeBannerManager.bindAd(this.f14718j, this.f14719k, (String) jVar.a("zoneId"), (String) jVar.a("adId"));
    }
}
