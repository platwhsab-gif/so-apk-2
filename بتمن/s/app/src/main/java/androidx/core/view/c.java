package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final f f1775a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final InterfaceC0029c f1776a;

        public a(ClipData clipData, int i8) {
            this.f1776a = Build.VERSION.SDK_INT >= 31 ? new b(clipData, i8) : new d(clipData, i8);
        }

        public c a() {
            return this.f1776a.a();
        }

        public a b(Bundle bundle) {
            this.f1776a.setExtras(bundle);
            return this;
        }

        public a c(int i8) {
            this.f1776a.c(i8);
            return this;
        }

        public a d(Uri uri) {
            this.f1776a.b(uri);
            return this;
        }
    }

    private static final class b implements InterfaceC0029c {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f1777a;

        b(ClipData clipData, int i8) {
            this.f1777a = new ContentInfo.Builder(clipData, i8);
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public c a() {
            return new c(new e(this.f1777a.build()));
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void b(Uri uri) {
            this.f1777a.setLinkUri(uri);
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void c(int i8) {
            this.f1777a.setFlags(i8);
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void setExtras(Bundle bundle) {
            this.f1777a.setExtras(bundle);
        }
    }

    /* renamed from: androidx.core.view.c$c, reason: collision with other inner class name */
    private interface InterfaceC0029c {
        c a();

        void b(Uri uri);

        void c(int i8);

        void setExtras(Bundle bundle);
    }

    private static final class d implements InterfaceC0029c {

        /* renamed from: a, reason: collision with root package name */
        ClipData f1778a;

        /* renamed from: b, reason: collision with root package name */
        int f1779b;

        /* renamed from: c, reason: collision with root package name */
        int f1780c;

        /* renamed from: d, reason: collision with root package name */
        Uri f1781d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f1782e;

        d(ClipData clipData, int i8) {
            this.f1778a = clipData;
            this.f1779b = i8;
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public c a() {
            return new c(new g(this));
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void b(Uri uri) {
            this.f1781d = uri;
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void c(int i8) {
            this.f1780c = i8;
        }

        @Override // androidx.core.view.c.InterfaceC0029c
        public void setExtras(Bundle bundle) {
            this.f1782e = bundle;
        }
    }

    private static final class e implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo f1783a;

        e(ContentInfo contentInfo) {
            this.f1783a = (ContentInfo) w.h.d(contentInfo);
        }

        @Override // androidx.core.view.c.f
        public int K0() {
            return this.f1783a.getFlags();
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f1783a.getClip();
        }

        @Override // androidx.core.view.c.f
        public ContentInfo b() {
            return this.f1783a;
        }

        @Override // androidx.core.view.c.f
        public int c() {
            return this.f1783a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f1783a + "}";
        }
    }

    private interface f {
        int K0();

        ClipData a();

        ContentInfo b();

        int c();
    }

    private static final class g implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ClipData f1784a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1785b;

        /* renamed from: c, reason: collision with root package name */
        private final int f1786c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f1787d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f1788e;

        g(d dVar) {
            this.f1784a = (ClipData) w.h.d(dVar.f1778a);
            this.f1785b = w.h.a(dVar.f1779b, 0, 5, "source");
            this.f1786c = w.h.c(dVar.f1780c, 1);
            this.f1787d = dVar.f1781d;
            this.f1788e = dVar.f1782e;
        }

        @Override // androidx.core.view.c.f
        public int K0() {
            return this.f1786c;
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f1784a;
        }

        @Override // androidx.core.view.c.f
        public ContentInfo b() {
            return null;
        }

        @Override // androidx.core.view.c.f
        public int c() {
            return this.f1785b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f1784a.getDescription());
            sb.append(", source=");
            sb.append(c.e(this.f1785b));
            sb.append(", flags=");
            sb.append(c.a(this.f1786c));
            if (this.f1787d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f1787d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f1788e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    c(f fVar) {
        this.f1775a = fVar;
    }

    static String a(int i8) {
        return (i8 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i8);
    }

    static String e(int i8) {
        return i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? String.valueOf(i8) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static c g(ContentInfo contentInfo) {
        return new c(new e(contentInfo));
    }

    public ClipData b() {
        return this.f1775a.a();
    }

    public int c() {
        return this.f1775a.K0();
    }

    public int d() {
        return this.f1775a.c();
    }

    public ContentInfo f() {
        return this.f1775a.b();
    }

    public String toString() {
        return this.f1775a.toString();
    }
}
