package t;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f16493a;

    h(LocaleList localeList) {
        this.f16493a = localeList;
    }

    @Override // t.g
    public Object a() {
        return this.f16493a;
    }

    public boolean equals(Object obj) {
        return this.f16493a.equals(((g) obj).a());
    }

    @Override // t.g
    public Locale get(int i8) {
        return this.f16493a.get(i8);
    }

    public int hashCode() {
        return this.f16493a.hashCode();
    }

    public String toString() {
        return this.f16493a.toString();
    }
}
