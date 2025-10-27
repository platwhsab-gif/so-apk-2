package j4;

import i5.d;

/* loaded from: classes.dex */
public class e implements d.b {

    /* renamed from: a, reason: collision with root package name */
    private d.b f13539a;

    class a implements d.InterfaceC0132d {
        a() {
        }

        @Override // i5.d.InterfaceC0132d
        public void a(Object obj, d.b bVar) {
            e.this.f13539a = bVar;
        }

        @Override // i5.d.InterfaceC0132d
        public void b(Object obj) {
            e.this.f13539a = null;
        }
    }

    public e(i5.c cVar, String str) {
        new i5.d(cVar, str).d(new a());
    }

    @Override // i5.d.b
    public void a(Object obj) {
        d.b bVar = this.f13539a;
        if (bVar != null) {
            bVar.a(obj);
        }
    }

    @Override // i5.d.b
    public void b(String str, String str2, Object obj) {
        d.b bVar = this.f13539a;
        if (bVar != null) {
            bVar.b(str, str2, obj);
        }
    }

    @Override // i5.d.b
    public void c() {
        d.b bVar = this.f13539a;
        if (bVar != null) {
            bVar.c();
        }
    }
}
