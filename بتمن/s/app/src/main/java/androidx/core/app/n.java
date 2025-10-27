package androidx.core.app;

import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    CharSequence f1732a;

    /* renamed from: b, reason: collision with root package name */
    IconCompat f1733b;

    /* renamed from: c, reason: collision with root package name */
    String f1734c;

    /* renamed from: d, reason: collision with root package name */
    String f1735d;

    /* renamed from: e, reason: collision with root package name */
    boolean f1736e;

    /* renamed from: f, reason: collision with root package name */
    boolean f1737f;

    public IconCompat a() {
        return this.f1733b;
    }

    public String b() {
        return this.f1735d;
    }

    public CharSequence c() {
        return this.f1732a;
    }

    public String d() {
        return this.f1734c;
    }

    public boolean e() {
        return this.f1736e;
    }

    public boolean f() {
        return this.f1737f;
    }

    public String g() {
        String str = this.f1734c;
        if (str != null) {
            return str;
        }
        if (this.f1732a == null) {
            return "";
        }
        return "name:" + ((Object) this.f1732a);
    }

    public Person h() {
        return new Person.Builder().setName(c()).setIcon(a() != null ? a().w() : null).setUri(d()).setKey(b()).setBot(e()).setImportant(f()).build();
    }
}
