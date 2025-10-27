package d2;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import v0.i;

/* loaded from: classes.dex */
public final class b implements v0.i {

    /* renamed from: x, reason: collision with root package name */
    public static final b f11128x = new C0099b().o("").a();

    /* renamed from: y, reason: collision with root package name */
    public static final i.a<b> f11129y = new i.a() { // from class: d2.a
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return b.c(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f11130g;

    /* renamed from: h, reason: collision with root package name */
    public final Layout.Alignment f11131h;

    /* renamed from: i, reason: collision with root package name */
    public final Layout.Alignment f11132i;

    /* renamed from: j, reason: collision with root package name */
    public final Bitmap f11133j;

    /* renamed from: k, reason: collision with root package name */
    public final float f11134k;

    /* renamed from: l, reason: collision with root package name */
    public final int f11135l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11136m;

    /* renamed from: n, reason: collision with root package name */
    public final float f11137n;

    /* renamed from: o, reason: collision with root package name */
    public final int f11138o;

    /* renamed from: p, reason: collision with root package name */
    public final float f11139p;

    /* renamed from: q, reason: collision with root package name */
    public final float f11140q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f11141r;

    /* renamed from: s, reason: collision with root package name */
    public final int f11142s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11143t;

    /* renamed from: u, reason: collision with root package name */
    public final float f11144u;

    /* renamed from: v, reason: collision with root package name */
    public final int f11145v;

    /* renamed from: w, reason: collision with root package name */
    public final float f11146w;

    /* renamed from: d2.b$b, reason: collision with other inner class name */
    public static final class C0099b {

        /* renamed from: a, reason: collision with root package name */
        private CharSequence f11147a;

        /* renamed from: b, reason: collision with root package name */
        private Bitmap f11148b;

        /* renamed from: c, reason: collision with root package name */
        private Layout.Alignment f11149c;

        /* renamed from: d, reason: collision with root package name */
        private Layout.Alignment f11150d;

        /* renamed from: e, reason: collision with root package name */
        private float f11151e;

        /* renamed from: f, reason: collision with root package name */
        private int f11152f;

        /* renamed from: g, reason: collision with root package name */
        private int f11153g;

        /* renamed from: h, reason: collision with root package name */
        private float f11154h;

        /* renamed from: i, reason: collision with root package name */
        private int f11155i;

        /* renamed from: j, reason: collision with root package name */
        private int f11156j;

        /* renamed from: k, reason: collision with root package name */
        private float f11157k;

        /* renamed from: l, reason: collision with root package name */
        private float f11158l;

        /* renamed from: m, reason: collision with root package name */
        private float f11159m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f11160n;

        /* renamed from: o, reason: collision with root package name */
        private int f11161o;

        /* renamed from: p, reason: collision with root package name */
        private int f11162p;

        /* renamed from: q, reason: collision with root package name */
        private float f11163q;

        public C0099b() {
            this.f11147a = null;
            this.f11148b = null;
            this.f11149c = null;
            this.f11150d = null;
            this.f11151e = -3.4028235E38f;
            this.f11152f = Integer.MIN_VALUE;
            this.f11153g = Integer.MIN_VALUE;
            this.f11154h = -3.4028235E38f;
            this.f11155i = Integer.MIN_VALUE;
            this.f11156j = Integer.MIN_VALUE;
            this.f11157k = -3.4028235E38f;
            this.f11158l = -3.4028235E38f;
            this.f11159m = -3.4028235E38f;
            this.f11160n = false;
            this.f11161o = -16777216;
            this.f11162p = Integer.MIN_VALUE;
        }

        private C0099b(b bVar) {
            this.f11147a = bVar.f11130g;
            this.f11148b = bVar.f11133j;
            this.f11149c = bVar.f11131h;
            this.f11150d = bVar.f11132i;
            this.f11151e = bVar.f11134k;
            this.f11152f = bVar.f11135l;
            this.f11153g = bVar.f11136m;
            this.f11154h = bVar.f11137n;
            this.f11155i = bVar.f11138o;
            this.f11156j = bVar.f11143t;
            this.f11157k = bVar.f11144u;
            this.f11158l = bVar.f11139p;
            this.f11159m = bVar.f11140q;
            this.f11160n = bVar.f11141r;
            this.f11161o = bVar.f11142s;
            this.f11162p = bVar.f11145v;
            this.f11163q = bVar.f11146w;
        }

        public b a() {
            return new b(this.f11147a, this.f11149c, this.f11150d, this.f11148b, this.f11151e, this.f11152f, this.f11153g, this.f11154h, this.f11155i, this.f11156j, this.f11157k, this.f11158l, this.f11159m, this.f11160n, this.f11161o, this.f11162p, this.f11163q);
        }

        public C0099b b() {
            this.f11160n = false;
            return this;
        }

        public int c() {
            return this.f11153g;
        }

        public int d() {
            return this.f11155i;
        }

        public CharSequence e() {
            return this.f11147a;
        }

        public C0099b f(Bitmap bitmap) {
            this.f11148b = bitmap;
            return this;
        }

        public C0099b g(float f8) {
            this.f11159m = f8;
            return this;
        }

        public C0099b h(float f8, int i8) {
            this.f11151e = f8;
            this.f11152f = i8;
            return this;
        }

        public C0099b i(int i8) {
            this.f11153g = i8;
            return this;
        }

        public C0099b j(Layout.Alignment alignment) {
            this.f11150d = alignment;
            return this;
        }

        public C0099b k(float f8) {
            this.f11154h = f8;
            return this;
        }

        public C0099b l(int i8) {
            this.f11155i = i8;
            return this;
        }

        public C0099b m(float f8) {
            this.f11163q = f8;
            return this;
        }

        public C0099b n(float f8) {
            this.f11158l = f8;
            return this;
        }

        public C0099b o(CharSequence charSequence) {
            this.f11147a = charSequence;
            return this;
        }

        public C0099b p(Layout.Alignment alignment) {
            this.f11149c = alignment;
            return this;
        }

        public C0099b q(float f8, int i8) {
            this.f11157k = f8;
            this.f11156j = i8;
            return this;
        }

        public C0099b r(int i8) {
            this.f11162p = i8;
            return this;
        }

        public C0099b s(int i8) {
            this.f11161o = i8;
            this.f11160n = true;
            return this;
        }
    }

    private b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f8, int i8, int i9, float f9, int i10, int i11, float f10, float f11, float f12, boolean z8, int i12, int i13, float f13) {
        if (charSequence == null) {
            p2.a.e(bitmap);
        } else {
            p2.a.a(bitmap == null);
        }
        this.f11130g = charSequence instanceof Spanned ? SpannedString.valueOf(charSequence) : charSequence != null ? charSequence.toString() : null;
        this.f11131h = alignment;
        this.f11132i = alignment2;
        this.f11133j = bitmap;
        this.f11134k = f8;
        this.f11135l = i8;
        this.f11136m = i9;
        this.f11137n = f9;
        this.f11138o = i10;
        this.f11139p = f11;
        this.f11140q = f12;
        this.f11141r = z8;
        this.f11142s = i12;
        this.f11143t = i11;
        this.f11144u = f10;
        this.f11145v = i13;
        this.f11146w = f13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b c(Bundle bundle) {
        C0099b c0099b = new C0099b();
        CharSequence charSequence = bundle.getCharSequence(d(0));
        if (charSequence != null) {
            c0099b.o(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(d(1));
        if (alignment != null) {
            c0099b.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(d(2));
        if (alignment2 != null) {
            c0099b.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(d(3));
        if (bitmap != null) {
            c0099b.f(bitmap);
        }
        if (bundle.containsKey(d(4)) && bundle.containsKey(d(5))) {
            c0099b.h(bundle.getFloat(d(4)), bundle.getInt(d(5)));
        }
        if (bundle.containsKey(d(6))) {
            c0099b.i(bundle.getInt(d(6)));
        }
        if (bundle.containsKey(d(7))) {
            c0099b.k(bundle.getFloat(d(7)));
        }
        if (bundle.containsKey(d(8))) {
            c0099b.l(bundle.getInt(d(8)));
        }
        if (bundle.containsKey(d(10)) && bundle.containsKey(d(9))) {
            c0099b.q(bundle.getFloat(d(10)), bundle.getInt(d(9)));
        }
        if (bundle.containsKey(d(11))) {
            c0099b.n(bundle.getFloat(d(11)));
        }
        if (bundle.containsKey(d(12))) {
            c0099b.g(bundle.getFloat(d(12)));
        }
        if (bundle.containsKey(d(13))) {
            c0099b.s(bundle.getInt(d(13)));
        }
        if (!bundle.getBoolean(d(14), false)) {
            c0099b.b();
        }
        if (bundle.containsKey(d(15))) {
            c0099b.r(bundle.getInt(d(15)));
        }
        if (bundle.containsKey(d(16))) {
            c0099b.m(bundle.getFloat(d(16)));
        }
        return c0099b.a();
    }

    private static String d(int i8) {
        return Integer.toString(i8, 36);
    }

    public C0099b b() {
        return new C0099b();
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return TextUtils.equals(this.f11130g, bVar.f11130g) && this.f11131h == bVar.f11131h && this.f11132i == bVar.f11132i && ((bitmap = this.f11133j) != null ? !((bitmap2 = bVar.f11133j) == null || !bitmap.sameAs(bitmap2)) : bVar.f11133j == null) && this.f11134k == bVar.f11134k && this.f11135l == bVar.f11135l && this.f11136m == bVar.f11136m && this.f11137n == bVar.f11137n && this.f11138o == bVar.f11138o && this.f11139p == bVar.f11139p && this.f11140q == bVar.f11140q && this.f11141r == bVar.f11141r && this.f11142s == bVar.f11142s && this.f11143t == bVar.f11143t && this.f11144u == bVar.f11144u && this.f11145v == bVar.f11145v && this.f11146w == bVar.f11146w;
    }

    public int hashCode() {
        return s2.i.b(this.f11130g, this.f11131h, this.f11132i, this.f11133j, Float.valueOf(this.f11134k), Integer.valueOf(this.f11135l), Integer.valueOf(this.f11136m), Float.valueOf(this.f11137n), Integer.valueOf(this.f11138o), Float.valueOf(this.f11139p), Float.valueOf(this.f11140q), Boolean.valueOf(this.f11141r), Integer.valueOf(this.f11142s), Integer.valueOf(this.f11143t), Float.valueOf(this.f11144u), Integer.valueOf(this.f11145v), Float.valueOf(this.f11146w));
    }
}
