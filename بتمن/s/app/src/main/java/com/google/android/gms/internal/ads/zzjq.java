package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.R;

@zzadh
/* loaded from: classes.dex */
public final class zzjq {

    /* renamed from: a, reason: collision with root package name */
    private final AdSize[] f9326a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9327b;

    public zzjq(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R.styleable.AdsAttrs);
        String string = typedArrayObtainAttributes.getString(R.styleable.AdsAttrs_adSize);
        String string2 = typedArrayObtainAttributes.getString(R.styleable.AdsAttrs_adSizes);
        boolean z8 = !TextUtils.isEmpty(string);
        boolean z9 = !TextUtils.isEmpty(string2);
        if (z8 && !z9) {
            this.f9326a = b(string);
        } else {
            if (z8 || !z9) {
                if (!z8) {
                    throw new IllegalArgumentException("Required XML attribute \"adSize\" was missing.");
                }
                throw new IllegalArgumentException("Either XML attribute \"adSize\" or XML attribute \"supportedAdSizes\" should be specified, but not both.");
            }
            this.f9326a = b(string2);
        }
        String string3 = typedArrayObtainAttributes.getString(R.styleable.AdsAttrs_adUnitId);
        this.f9327b = string3;
        if (TextUtils.isEmpty(string3)) {
            throw new IllegalArgumentException("Required XML attribute \"adUnitId\" was missing.");
        }
    }

    private static AdSize[] b(String str) {
        String[] strArrSplit = str.split("\\s*,\\s*");
        int length = strArrSplit.length;
        AdSize[] adSizeArr = new AdSize[length];
        for (int i8 = 0; i8 < strArrSplit.length; i8++) {
            String strTrim = strArrSplit[i8].trim();
            if (strTrim.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$")) {
                String[] strArrSplit2 = strTrim.split("[xX]");
                strArrSplit2[0] = strArrSplit2[0].trim();
                strArrSplit2[1] = strArrSplit2[1].trim();
                try {
                    adSizeArr[i8] = new AdSize("FULL_WIDTH".equals(strArrSplit2[0]) ? -1 : Integer.parseInt(strArrSplit2[0]), "AUTO_HEIGHT".equals(strArrSplit2[1]) ? -2 : Integer.parseInt(strArrSplit2[1]));
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException(strTrim.length() != 0 ? "Could not parse XML attribute \"adSize\": ".concat(strTrim) : new String("Could not parse XML attribute \"adSize\": "));
                }
            } else if ("BANNER".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4888d;
            } else if ("LARGE_BANNER".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4890f;
            } else if ("FULL_BANNER".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4889e;
            } else if ("LEADERBOARD".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4891g;
            } else if ("MEDIUM_RECTANGLE".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4892h;
            } else if ("SMART_BANNER".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4894j;
            } else if ("WIDE_SKYSCRAPER".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4893i;
            } else if ("FLUID".equals(strTrim)) {
                adSizeArr[i8] = AdSize.f4895k;
            } else {
                if (!"ICON".equals(strTrim)) {
                    throw new IllegalArgumentException(strTrim.length() != 0 ? "Could not parse XML attribute \"adSize\": ".concat(strTrim) : new String("Could not parse XML attribute \"adSize\": "));
                }
                adSizeArr[i8] = AdSize.f4896l;
            }
        }
        if (length == 0) {
            throw new IllegalArgumentException(str.length() != 0 ? "Could not parse XML attribute \"adSize\": ".concat(str) : new String("Could not parse XML attribute \"adSize\": "));
        }
        return adSizeArr;
    }

    public final String a() {
        return this.f9327b;
    }

    public final AdSize[] c(boolean z8) {
        if (z8 || this.f9326a.length == 1) {
            return this.f9326a;
        }
        throw new IllegalArgumentException("The adSizes XML attribute is only allowed on PublisherAdViews.");
    }
}
