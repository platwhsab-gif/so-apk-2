package n4;

import i5.k;

/* loaded from: classes.dex */
public class d extends b {

    /* renamed from: a, reason: collision with root package name */
    private final l4.d f15032a;

    /* renamed from: b, reason: collision with root package name */
    private final k.d f15033b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f15034c;

    public d(k.d dVar, l4.d dVar2, Boolean bool) {
        this.f15033b = dVar;
        this.f15032a = dVar2;
        this.f15034c = bool;
    }

    @Override // n4.g
    public void a(Object obj) {
        this.f15033b.a(obj);
    }

    @Override // n4.g
    public void b(String str, String str2, Object obj) {
        this.f15033b.b(str, str2, obj);
    }

    @Override // n4.f
    public <T> T c(String str) {
        return null;
    }

    @Override // n4.b, n4.f
    public l4.d d() {
        return this.f15032a;
    }

    @Override // n4.b, n4.f
    public Boolean f() {
        return this.f15034c;
    }
}
