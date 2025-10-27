package j5;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import io.flutter.embedding.engine.systemchannels.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final f f13547a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f13548b;

    /* renamed from: c, reason: collision with root package name */
    final f.b f13549c;

    /* renamed from: j5.a$a, reason: collision with other inner class name */
    class C0161a implements f.b {
        C0161a() {
        }

        @Override // io.flutter.embedding.engine.systemchannels.f.b
        public String a(String str, String str2) {
            Locale locale;
            Context contextCreateConfigurationContext = a.this.f13548b;
            if (str2 != null) {
                Locale localeB = a.b(str2);
                if (Build.VERSION.SDK_INT >= 17) {
                    Configuration configuration = new Configuration(a.this.f13548b.getResources().getConfiguration());
                    configuration.setLocale(localeB);
                    contextCreateConfigurationContext = a.this.f13548b.createConfigurationContext(configuration);
                    locale = null;
                } else {
                    Resources resources = a.this.f13548b.getResources();
                    Configuration configuration2 = resources.getConfiguration();
                    locale = configuration2.locale;
                    configuration2.locale = localeB;
                    resources.updateConfiguration(configuration2, null);
                }
            } else {
                locale = null;
            }
            int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", a.this.f13548b.getPackageName());
            String string = identifier != 0 ? contextCreateConfigurationContext.getResources().getString(identifier) : null;
            if (str2 != null && Build.VERSION.SDK_INT < 17) {
                Resources resources2 = a.this.f13548b.getResources();
                Configuration configuration3 = resources2.getConfiguration();
                configuration3.locale = locale;
                resources2.updateConfiguration(configuration3, null);
            }
            return string;
        }
    }

    public a(Context context, f fVar) {
        C0161a c0161a = new C0161a();
        this.f13549c = c0161a;
        this.f13548b = context;
        this.f13547a = fVar;
        fVar.c(c0161a);
    }

    public static Locale b(String str) {
        String str2;
        String[] strArrSplit = str.replace('_', '-').split("-", -1);
        String str3 = strArrSplit[0];
        String str4 = "";
        int i8 = 1;
        if (strArrSplit.length <= 1 || strArrSplit[1].length() != 4) {
            str2 = "";
        } else {
            str2 = strArrSplit[1];
            i8 = 2;
        }
        if (strArrSplit.length > i8 && strArrSplit[i8].length() >= 2 && strArrSplit[i8].length() <= 3) {
            str4 = strArrSplit[i8];
        }
        return new Locale(str3, str4, str2);
    }

    public Locale c(List<Locale> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            ArrayList arrayList = new ArrayList();
            LocaleList locales = this.f13548b.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i9 = 0; i9 < size; i9++) {
                Locale locale = locales.get(i9);
                String language = locale.getLanguage();
                if (!locale.getScript().isEmpty()) {
                    language = language + "-" + locale.getScript();
                }
                if (!locale.getCountry().isEmpty()) {
                    language = language + "-" + locale.getCountry();
                }
                arrayList.add(new Locale.LanguageRange(language));
                arrayList.add(new Locale.LanguageRange(locale.getLanguage()));
                arrayList.add(new Locale.LanguageRange(locale.getLanguage() + "-*"));
            }
            Locale localeLookup = Locale.lookup(arrayList, list);
            if (localeLookup != null) {
                return localeLookup;
            }
        } else if (i8 >= 24) {
            LocaleList locales2 = this.f13548b.getResources().getConfiguration().getLocales();
            for (int i10 = 0; i10 < locales2.size(); i10++) {
                Locale locale2 = locales2.get(i10);
                for (Locale locale3 : list) {
                    if (locale2.equals(locale3)) {
                        return locale3;
                    }
                }
                for (Locale locale4 : list) {
                    if (locale2.getLanguage().equals(locale4.toLanguageTag())) {
                        return locale4;
                    }
                }
                for (Locale locale5 : list) {
                    if (locale2.getLanguage().equals(locale5.getLanguage())) {
                        return locale5;
                    }
                }
            }
        } else {
            Locale locale6 = this.f13548b.getResources().getConfiguration().locale;
            if (locale6 != null) {
                for (Locale locale7 : list) {
                    if (locale6.equals(locale7)) {
                        return locale7;
                    }
                }
                for (Locale locale8 : list) {
                    if (locale6.getLanguage().equals(locale8.toString())) {
                        return locale8;
                    }
                }
            }
        }
        return list.get(0);
    }

    public void d(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList locales = configuration.getLocales();
            int size = locales.size();
            for (int i8 = 0; i8 < size; i8++) {
                arrayList.add(locales.get(i8));
            }
        } else {
            arrayList.add(configuration.locale);
        }
        this.f13547a.b(arrayList);
    }
}
