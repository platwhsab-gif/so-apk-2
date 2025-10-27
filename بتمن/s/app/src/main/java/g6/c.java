package g6;

import java.io.File;

/* loaded from: classes.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    public final File f11813a;

    /* renamed from: b, reason: collision with root package name */
    public final h6.c f11814b;

    /* renamed from: c, reason: collision with root package name */
    public final h6.a f11815c;

    /* renamed from: d, reason: collision with root package name */
    public final j6.c f11816d;

    /* renamed from: e, reason: collision with root package name */
    public final i6.b f11817e;

    c(File file, h6.c cVar, h6.a aVar, j6.c cVar2, i6.b bVar) {
        this.f11813a = file;
        this.f11814b = cVar;
        this.f11815c = aVar;
        this.f11816d = cVar2;
        this.f11817e = bVar;
    }

    File a(String str) {
        return new File(this.f11813a, this.f11814b.b(str));
    }
}
