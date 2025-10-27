package n4;

import i5.j;
import i5.k;

/* loaded from: classes.dex */
public class e extends n4.a {

    /* renamed from: a, reason: collision with root package name */
    final j f15035a;

    /* renamed from: b, reason: collision with root package name */
    final a f15036b;

    class a implements g {

        /* renamed from: a, reason: collision with root package name */
        final k.d f15037a;

        a(k.d dVar) {
            this.f15037a = dVar;
        }

        @Override // n4.g
        public void a(Object obj) {
            this.f15037a.a(obj);
        }

        @Override // n4.g
        public void b(String str, String str2, Object obj) {
            this.f15037a.b(str, str2, obj);
        }
    }

    public e(j jVar, k.d dVar) {
        this.f15035a = jVar;
        this.f15036b = new a(dVar);
    }

    @Override // n4.f
    public <T> T c(String str) {
        return (T) this.f15035a.a(str);
    }

    @Override // n4.a
    public g k() {
        return this.f15036b;
    }
}
