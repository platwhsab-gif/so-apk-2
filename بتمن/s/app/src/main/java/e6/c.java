package e6;

import android.content.Context;
import e6.k;
import ir.tapsell.sdk.CacheSize;
import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.models.suggestions.DirectAdSuggestion;
import java.util.Calendar;

/* loaded from: classes.dex */
public class c extends j<TapsellAd, DirectAdSuggestion> {

    /* renamed from: k, reason: collision with root package name */
    private String f11358k;

    class a implements i<DirectAdSuggestion> {
        a() {
        }

        @Override // e6.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DirectAdSuggestion directAdSuggestion) {
            c.this.q(directAdSuggestion);
        }

        @Override // e6.i
        public void onFailed(String str) {
            c.this.o(str);
        }
    }

    public c(Context context, String str, CacheSize cacheSize) {
        super(context, str, cacheSize);
        this.f11358k = "DirectRepositoryManager";
    }

    @Override // e6.j
    public void l(k kVar) {
        b6.b.t(false, this.f11358k, "request ad ...");
        if (kVar == null) {
            kVar = new k.a().e(this.f11369b).b(AdTypeEnum.DIRECT_AD).d(SdkPlatformEnum.TAPSELL).g();
        }
        e6.a.a(this.f11376i, kVar, new a());
    }

    public void q(DirectAdSuggestion directAdSuggestion) {
        b6.b.t(false, this.f11358k, "successful ad request");
        this.f11375h.release();
        TapsellAd tapsellAd = new TapsellAd();
        tapsellAd.setAdSuggestion(directAdSuggestion);
        tapsellAd.setCacheTime(Long.valueOf(Calendar.getInstance().getTimeInMillis()));
        tapsellAd.setZoneId(this.f11369b);
        h(tapsellAd);
        n();
        j();
    }
}
