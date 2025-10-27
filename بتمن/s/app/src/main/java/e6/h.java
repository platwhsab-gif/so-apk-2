package e6;

import android.content.Context;
import android.os.Bundle;
import ir.tapsell.sdk.CacheSize;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.suggestions.BaseAdSuggestion;
import ir.tapsell.sdk.models.tapsellModel.TapsellAdModel;
import java.util.HashMap;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private static h f11364c;

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, j> f11365a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private Context f11366b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11367a;

        static {
            int[] iArr = new int[AdTypeEnum.values().length];
            f11367a = iArr;
            try {
                iArr[AdTypeEnum.NATIVE_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11367a[AdTypeEnum.DIRECT_AD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11367a[AdTypeEnum.INTERSTITIAL_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11367a[AdTypeEnum.INTERSTITIAL_BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11367a[AdTypeEnum.REWARDED_VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private h(Context context) {
        this.f11366b = context;
    }

    public static h a(Context context) {
        if (f11364c == null) {
            h(context);
        }
        return f11364c;
    }

    private <T extends TapsellAdModel, E extends BaseAdSuggestion> j<T, E> b(String str, AdTypeEnum adTypeEnum) {
        j<T, E> jVar = this.f11365a.get(str);
        return jVar == null ? g(str, adTypeEnum, CacheSize.NONE) : jVar;
    }

    private <T extends TapsellAdModel, E extends BaseAdSuggestion> j<T, E> g(String str, AdTypeEnum adTypeEnum, CacheSize cacheSize) {
        j<T, E> fVar;
        if (adTypeEnum == null) {
            return null;
        }
        int i8 = a.f11367a[adTypeEnum.ordinal()];
        if (i8 == 1) {
            fVar = new f(this.f11366b, str, cacheSize);
        } else {
            if (i8 != 2 && i8 != 3 && i8 != 4 && i8 != 5) {
                return null;
            }
            fVar = new c(this.f11366b, str, cacheSize);
        }
        this.f11365a.put(str, fVar);
        return fVar;
    }

    private static synchronized void h(Context context) {
        if (f11364c == null) {
            f11364c = new h(context.getApplicationContext());
        }
    }

    public <T extends TapsellAdModel, E extends BaseAdSuggestion> T c(String str, String str2) {
        j<T, E> jVarB;
        if (str == null || str2 == null || (jVarB = b(str, null)) == null) {
            return null;
        }
        return (T) jVarB.c(str2);
    }

    public <T extends TapsellAdModel, E extends BaseAdSuggestion> void d(k kVar) {
        b(kVar.f(), kVar.b()).f(kVar);
    }

    public void e(String str, Bundle bundle) {
        b(str, null).e(bundle);
    }

    public void f(String str, AdTypeEnum adTypeEnum, CacheSize cacheSize) {
        if (this.f11365a.containsKey(str)) {
            return;
        }
        g(str, adTypeEnum, cacheSize);
    }

    public void i(String str, Bundle bundle) {
        this.f11365a.get(str).k(bundle);
    }
}
