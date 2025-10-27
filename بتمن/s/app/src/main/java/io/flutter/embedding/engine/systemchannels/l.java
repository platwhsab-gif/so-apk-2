package io.flutter.embedding.engine.systemchannels;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final i5.a<Object> f12579a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final i5.a<Object> f12580a;

        /* renamed from: b, reason: collision with root package name */
        private Map<String, Object> f12581b = new HashMap();

        a(i5.a<Object> aVar) {
            this.f12580a = aVar;
        }

        public void a() {
            u4.b.e("SettingsChannel", "Sending message: \ntextScaleFactor: " + this.f12581b.get("textScaleFactor") + "\nalwaysUse24HourFormat: " + this.f12581b.get("alwaysUse24HourFormat") + "\nplatformBrightness: " + this.f12581b.get("platformBrightness"));
            this.f12580a.c(this.f12581b);
        }

        public a b(boolean z8) {
            this.f12581b.put("brieflyShowPassword", Boolean.valueOf(z8));
            return this;
        }

        public a c(b bVar) {
            this.f12581b.put("platformBrightness", bVar.name);
            return this;
        }

        public a d(float f8) {
            this.f12581b.put("textScaleFactor", Float.valueOf(f8));
            return this;
        }

        public a e(boolean z8) {
            this.f12581b.put("alwaysUse24HourFormat", Boolean.valueOf(z8));
            return this;
        }
    }

    public enum b {
        light("light"),
        dark("dark");

        public String name;

        b(String str) {
            this.name = str;
        }
    }

    public l(w4.a aVar) {
        this.f12579a = new i5.a<>(aVar, "flutter/settings", i5.f.f12311a);
    }

    public a a() {
        return new a(this.f12579a);
    }
}
