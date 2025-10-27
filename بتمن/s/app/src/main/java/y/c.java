package y;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0237c f18957a;

    private static final class a implements InterfaceC0237c {

        /* renamed from: a, reason: collision with root package name */
        final InputContentInfo f18958a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f18958a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(Object obj) {
            this.f18958a = (InputContentInfo) obj;
        }

        @Override // y.c.InterfaceC0237c
        public Uri a() {
            return this.f18958a.getContentUri();
        }

        @Override // y.c.InterfaceC0237c
        public void b() {
            this.f18958a.requestPermission();
        }

        @Override // y.c.InterfaceC0237c
        public Uri c() {
            return this.f18958a.getLinkUri();
        }

        @Override // y.c.InterfaceC0237c
        public Object d() {
            return this.f18958a;
        }

        @Override // y.c.InterfaceC0237c
        public ClipDescription getDescription() {
            return this.f18958a.getDescription();
        }
    }

    private static final class b implements InterfaceC0237c {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f18959a;

        /* renamed from: b, reason: collision with root package name */
        private final ClipDescription f18960b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f18961c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f18959a = uri;
            this.f18960b = clipDescription;
            this.f18961c = uri2;
        }

        @Override // y.c.InterfaceC0237c
        public Uri a() {
            return this.f18959a;
        }

        @Override // y.c.InterfaceC0237c
        public void b() {
        }

        @Override // y.c.InterfaceC0237c
        public Uri c() {
            return this.f18961c;
        }

        @Override // y.c.InterfaceC0237c
        public Object d() {
            return null;
        }

        @Override // y.c.InterfaceC0237c
        public ClipDescription getDescription() {
            return this.f18960b;
        }
    }

    /* renamed from: y.c$c, reason: collision with other inner class name */
    private interface InterfaceC0237c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public c(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f18957a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    private c(InterfaceC0237c interfaceC0237c) {
        this.f18957a = interfaceC0237c;
    }

    public static c f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new c(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f18957a.a();
    }

    public ClipDescription b() {
        return this.f18957a.getDescription();
    }

    public Uri c() {
        return this.f18957a.c();
    }

    public void d() {
        this.f18957a.b();
    }

    public Object e() {
        return this.f18957a.d();
    }
}
