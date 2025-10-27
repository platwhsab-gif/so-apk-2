package io.flutter.embedding.engine.systemchannels;

import android.os.Build;
import i5.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final i5.k f12509a;

    /* renamed from: b, reason: collision with root package name */
    private b f12510b;

    /* renamed from: c, reason: collision with root package name */
    public final k.c f12511c;

    class a implements k.c {
        a() {
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            if (f.this.f12510b == null) {
                return;
            }
            String str = jVar.f12313a;
            str.hashCode();
            if (!str.equals("Localization.getStringResource")) {
                dVar.c();
                return;
            }
            JSONObject jSONObject = (JSONObject) jVar.b();
            try {
                dVar.a(f.this.f12510b.a(jSONObject.getString("key"), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
            } catch (JSONException e8) {
                dVar.b("error", e8.getMessage(), null);
            }
        }
    }

    public interface b {
        String a(String str, String str2);
    }

    public f(w4.a aVar) {
        a aVar2 = new a();
        this.f12511c = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/localization", i5.g.f12312a);
        this.f12509a = kVar;
        kVar.e(aVar2);
    }

    public void b(List<Locale> list) {
        u4.b.e("LocalizationChannel", "Sending Locales to Flutter.");
        ArrayList arrayList = new ArrayList();
        for (Locale locale : list) {
            u4.b.e("LocalizationChannel", "Locale (Language: " + locale.getLanguage() + ", Country: " + locale.getCountry() + ", Variant: " + locale.getVariant() + ")");
            arrayList.add(locale.getLanguage());
            arrayList.add(locale.getCountry());
            arrayList.add(Build.VERSION.SDK_INT >= 21 ? locale.getScript() : "");
            arrayList.add(locale.getVariant());
        }
        this.f12509a.c("setLocale", arrayList);
    }

    public void c(b bVar) {
        this.f12510b = bVar;
    }
}
