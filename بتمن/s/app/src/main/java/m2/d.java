package m2;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    private int f14629f;

    /* renamed from: h, reason: collision with root package name */
    private int f14631h;

    /* renamed from: o, reason: collision with root package name */
    private float f14638o;

    /* renamed from: a, reason: collision with root package name */
    private String f14624a = "";

    /* renamed from: b, reason: collision with root package name */
    private String f14625b = "";

    /* renamed from: c, reason: collision with root package name */
    private Set<String> f14626c = Collections.emptySet();

    /* renamed from: d, reason: collision with root package name */
    private String f14627d = "";

    /* renamed from: e, reason: collision with root package name */
    private String f14628e = null;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14630g = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14632i = false;

    /* renamed from: j, reason: collision with root package name */
    private int f14633j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f14634k = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f14635l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f14636m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f14637n = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f14639p = -1;

    /* renamed from: q, reason: collision with root package name */
    private boolean f14640q = false;

    private static int B(int i8, String str, String str2, int i9) {
        if (str.isEmpty() || i8 == -1) {
            return i8;
        }
        if (str.equals(str2)) {
            return i8 + i9;
        }
        return -1;
    }

    public d A(boolean z8) {
        this.f14634k = z8 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f14632i) {
            return this.f14631h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f14640q;
    }

    public int c() {
        if (this.f14630g) {
            return this.f14629f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f14628e;
    }

    public float e() {
        return this.f14638o;
    }

    public int f() {
        return this.f14637n;
    }

    public int g() {
        return this.f14639p;
    }

    public int h(String str, String str2, Set<String> set, String str3) {
        if (this.f14624a.isEmpty() && this.f14625b.isEmpty() && this.f14626c.isEmpty() && this.f14627d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f14624a, str, 1073741824), this.f14625b, str2, 2), this.f14627d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f14626c)) {
            return 0;
        }
        return iB + (this.f14626c.size() * 4);
    }

    public int i() {
        int i8 = this.f14635l;
        if (i8 == -1 && this.f14636m == -1) {
            return -1;
        }
        return (i8 == 1 ? 1 : 0) | (this.f14636m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f14632i;
    }

    public boolean k() {
        return this.f14630g;
    }

    public boolean l() {
        return this.f14633j == 1;
    }

    public boolean m() {
        return this.f14634k == 1;
    }

    public d n(int i8) {
        this.f14631h = i8;
        this.f14632i = true;
        return this;
    }

    public d o(boolean z8) {
        this.f14635l = z8 ? 1 : 0;
        return this;
    }

    public d p(boolean z8) {
        this.f14640q = z8;
        return this;
    }

    public d q(int i8) {
        this.f14629f = i8;
        this.f14630g = true;
        return this;
    }

    public d r(String str) {
        this.f14628e = str == null ? null : s2.b.e(str);
        return this;
    }

    public d s(float f8) {
        this.f14638o = f8;
        return this;
    }

    public d t(int i8) {
        this.f14637n = i8;
        return this;
    }

    public d u(boolean z8) {
        this.f14636m = z8 ? 1 : 0;
        return this;
    }

    public d v(int i8) {
        this.f14639p = i8;
        return this;
    }

    public void w(String[] strArr) {
        this.f14626c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f14624a = str;
    }

    public void y(String str) {
        this.f14625b = str;
    }

    public void z(String str) {
        this.f14627d = str;
    }
}
