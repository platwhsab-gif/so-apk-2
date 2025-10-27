package e6;

import android.content.Context;
import android.os.Bundle;
import ir.tapsell.sdk.CacheSize;
import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.TapsellAdRequestListener;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.suggestions.BaseAdSuggestion;
import ir.tapsell.sdk.models.tapsellModel.TapsellAdModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public abstract class j<T extends TapsellAdModel, E extends BaseAdSuggestion> {

    /* renamed from: a, reason: collision with root package name */
    private final String f11368a;

    /* renamed from: b, reason: collision with root package name */
    protected final String f11369b;

    /* renamed from: e, reason: collision with root package name */
    private int f11372e;

    /* renamed from: f, reason: collision with root package name */
    private k f11373f;

    /* renamed from: g, reason: collision with root package name */
    private TapsellAdRequestListener f11374g;

    /* renamed from: i, reason: collision with root package name */
    protected Context f11376i;

    /* renamed from: h, reason: collision with root package name */
    protected Semaphore f11375h = new Semaphore(1);

    /* renamed from: j, reason: collision with root package name */
    protected String f11377j = "RepositoryManager";

    /* renamed from: c, reason: collision with root package name */
    private d<T> f11370c = new d<>();

    /* renamed from: d, reason: collision with root package name */
    private List<String> f11371d = new ArrayList();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.f11371d.isEmpty()) {
                return;
            }
            String str = (String) j.this.f11371d.remove(0);
            if (j.this.f11374g == null || str == null) {
                return;
            }
            j.this.f11374g.onAdAvailable(str);
            TapsellAdModel tapsellAdModelC = h.a(j.this.f11376i).c(j.this.f11369b, str);
            if (tapsellAdModelC != null && (tapsellAdModelC.getAdSuggestion().getZoneType() == AdTypeEnum.DIRECT_AD || tapsellAdModelC.getAdSuggestion().getZoneType() == AdTypeEnum.REWARDED_VIDEO || tapsellAdModelC.getAdSuggestion().getZoneType() == AdTypeEnum.INTERSTITIAL_BANNER || tapsellAdModelC.getAdSuggestion().getZoneType() == AdTypeEnum.INTERSTITIAL_VIDEO)) {
                j.this.f11374g.onAdAvailable((TapsellAd) tapsellAdModelC);
            }
            j.this.f11374g = null;
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f11379g;

        b(String str) {
            this.f11379g = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.f11374g != null) {
                j.this.f11374g.onError(this.f11379g);
                b6.b.t(false, j.this.f11377j, "call failed callback");
            }
        }
    }

    public j(Context context, String str, CacheSize cacheSize) {
        this.f11376i = context;
        this.f11369b = str;
        this.f11368a = "STORE_" + str;
        b6.b.l(false, this.f11377j, "create repository");
        g(cacheSize);
    }

    private void g(CacheSize cacheSize) {
        if (cacheSize != CacheSize.SMALL && cacheSize != CacheSize.MEDIUM) {
            this.f11372e = 0;
            b6.b.t(false, this.f11377j, "set cache size 0");
        } else {
            this.f11372e = 1;
            b6.b.t(false, this.f11377j, "set cache size 1");
            j();
        }
    }

    private void m(String str) {
        x5.c.b(new b(str));
    }

    private void p() {
        if (this.f11375h.tryAcquire()) {
            l(this.f11373f);
        } else {
            b6.b.q(this.f11377j, "previous request is still trying ...");
        }
    }

    public T c(String str) {
        return (T) this.f11370c.a(str);
    }

    public void e(Bundle bundle) {
        b6.b.t(false, this.f11377j, "restore cache from save state");
        this.f11370c.d((ArrayList) bundle.getSerializable(this.f11368a));
    }

    public void f(k kVar) {
        this.f11373f = kVar;
        this.f11374g = kVar.a();
        if (this.f11371d.isEmpty()) {
            b6.b.t(false, this.f11377j, "unusedAds is empty");
            p();
        }
        n();
        j();
    }

    protected void h(T t8) {
        b6.b.t(false, this.f11377j, "new ad stored in cache");
        this.f11370c.c(t8);
        this.f11371d.add(t8.getAdSuggestion().getSuggestionId().toString());
    }

    protected void j() {
        if (this.f11371d.size() < this.f11372e) {
            b6.b.t(false, this.f11377j, "request ad to fill cache up to minimumCacheSize");
            p();
        }
    }

    public void k(Bundle bundle) {
        b6.b.t(false, this.f11377j, "put cache in save state");
        bundle.putSerializable(this.f11368a, this.f11370c.b());
    }

    public abstract void l(k kVar);

    protected void n() {
        x5.c.b(new a());
    }

    protected void o(String str) {
        b6.b.e(this.f11377j, "request failed " + str);
        this.f11375h.release();
        m(str);
        j();
    }
}
