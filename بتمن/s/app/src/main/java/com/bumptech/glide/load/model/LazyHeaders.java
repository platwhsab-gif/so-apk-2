package com.bumptech.glide.load.model;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class LazyHeaders implements Headers {

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, List<LazyHeaderFactory>> f3768c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f3769d;

    public static final class Builder {

        /* renamed from: d, reason: collision with root package name */
        private static final String f3770d;

        /* renamed from: e, reason: collision with root package name */
        private static final Map<String, List<LazyHeaderFactory>> f3771e;

        /* renamed from: a, reason: collision with root package name */
        private boolean f3772a = true;

        /* renamed from: b, reason: collision with root package name */
        private Map<String, List<LazyHeaderFactory>> f3773b = f3771e;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3774c = true;

        static {
            String strB = b();
            f3770d = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new a(strB)));
            }
            f3771e = Collections.unmodifiableMap(map);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i8 = 0; i8 < length; i8++) {
                char cCharAt = property.charAt(i8);
                if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                    cCharAt = '?';
                }
                sb.append(cCharAt);
            }
            return sb.toString();
        }

        public LazyHeaders a() {
            this.f3772a = true;
            return new LazyHeaders(this.f3773b);
        }
    }

    static final class a implements LazyHeaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final String f3775a;

        a(String str) {
            this.f3775a = str;
        }

        @Override // com.bumptech.glide.load.model.LazyHeaderFactory
        public String a() {
            return this.f3775a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f3775a.equals(((a) obj).f3775a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3775a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f3775a + "'}";
        }
    }

    LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f3768c = Collections.unmodifiableMap(map);
    }

    private String b(List<LazyHeaderFactory> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            String strA = list.get(i8).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i8 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f3768c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // com.bumptech.glide.load.model.Headers
    public Map<String, String> a() {
        if (this.f3769d == null) {
            synchronized (this) {
                if (this.f3769d == null) {
                    this.f3769d = Collections.unmodifiableMap(c());
                }
            }
        }
        return this.f3769d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f3768c.equals(((LazyHeaders) obj).f3768c);
        }
        return false;
    }

    public int hashCode() {
        return this.f3768c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f3768c + '}';
    }
}
