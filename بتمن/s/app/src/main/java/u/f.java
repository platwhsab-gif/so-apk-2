package u;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import w.h;

/* loaded from: classes.dex */
public class f {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f16695a;

        /* renamed from: b, reason: collision with root package name */
        private final b[] f16696b;

        @Deprecated
        public a(int i8, b[] bVarArr) {
            this.f16695a = i8;
            this.f16696b = bVarArr;
        }

        static a a(int i8, b[] bVarArr) {
            return new a(i8, bVarArr);
        }

        public b[] b() {
            return this.f16696b;
        }

        public int c() {
            return this.f16695a;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f16697a;

        /* renamed from: b, reason: collision with root package name */
        private final int f16698b;

        /* renamed from: c, reason: collision with root package name */
        private final int f16699c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f16700d;

        /* renamed from: e, reason: collision with root package name */
        private final int f16701e;

        @Deprecated
        public b(Uri uri, int i8, int i9, boolean z8, int i10) {
            this.f16697a = (Uri) h.d(uri);
            this.f16698b = i8;
            this.f16699c = i9;
            this.f16700d = z8;
            this.f16701e = i10;
        }

        static b a(Uri uri, int i8, int i9, boolean z8, int i10) {
            return new b(uri, i8, i9, z8, i10);
        }

        public int b() {
            return this.f16701e;
        }

        public int c() {
            return this.f16698b;
        }

        public Uri d() {
            return this.f16697a;
        }

        public int e() {
            return this.f16699c;
        }

        public boolean f() {
            return this.f16700d;
        }
    }

    public static class c {
        public void a(int i8) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, d dVar, int i8, boolean z8, int i9, Handler handler, c cVar) {
        u.a aVar = new u.a(cVar, handler);
        return z8 ? e.e(context, dVar, aVar, i8, i9) : e.d(context, dVar, i8, null, aVar);
    }
}
