package e6;

import ir.tapsell.sdk.TapsellAdRequestListener;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.CacheTypeEnum;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import java.util.HashMap;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private String f11381a;

    /* renamed from: b, reason: collision with root package name */
    private AdTypeEnum f11382b;

    /* renamed from: c, reason: collision with root package name */
    private TapsellAdRequestListener f11383c;

    /* renamed from: d, reason: collision with root package name */
    private CacheTypeEnum f11384d;

    /* renamed from: e, reason: collision with root package name */
    private SdkPlatformEnum f11385e;

    /* renamed from: f, reason: collision with root package name */
    private HashMap<String, String> f11386f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f11387a;

        /* renamed from: b, reason: collision with root package name */
        private AdTypeEnum f11388b;

        /* renamed from: c, reason: collision with root package name */
        private TapsellAdRequestListener f11389c;

        /* renamed from: d, reason: collision with root package name */
        private CacheTypeEnum f11390d;

        /* renamed from: e, reason: collision with root package name */
        private SdkPlatformEnum f11391e;

        /* renamed from: f, reason: collision with root package name */
        private HashMap<String, String> f11392f;

        public a a(TapsellAdRequestListener tapsellAdRequestListener) {
            this.f11389c = tapsellAdRequestListener;
            return this;
        }

        public a b(AdTypeEnum adTypeEnum) {
            this.f11388b = adTypeEnum;
            return this;
        }

        public a c(CacheTypeEnum cacheTypeEnum) {
            this.f11390d = cacheTypeEnum;
            return this;
        }

        public a d(SdkPlatformEnum sdkPlatformEnum) {
            this.f11391e = sdkPlatformEnum;
            return this;
        }

        public a e(String str) {
            this.f11387a = str;
            return this;
        }

        public a f(HashMap<String, String> map) {
            this.f11392f = map;
            return this;
        }

        public k g() {
            return new k(this.f11387a, this.f11388b, this.f11389c, this.f11390d, this.f11391e, this.f11392f);
        }
    }

    public k(String str, AdTypeEnum adTypeEnum, TapsellAdRequestListener tapsellAdRequestListener, CacheTypeEnum cacheTypeEnum, SdkPlatformEnum sdkPlatformEnum, HashMap<String, String> map) {
        this.f11381a = str;
        this.f11382b = adTypeEnum;
        this.f11383c = tapsellAdRequestListener;
        this.f11384d = cacheTypeEnum;
        this.f11385e = sdkPlatformEnum;
        this.f11386f = map;
    }

    public TapsellAdRequestListener a() {
        return this.f11383c;
    }

    public AdTypeEnum b() {
        return this.f11382b;
    }

    public CacheTypeEnum c() {
        return this.f11384d;
    }

    public HashMap<String, String> d() {
        return this.f11386f;
    }

    public SdkPlatformEnum e() {
        return this.f11385e;
    }

    public String f() {
        return this.f11381a;
    }
}
