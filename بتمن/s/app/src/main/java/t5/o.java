package t5;

import i5.d;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
final class o implements d.b {

    /* renamed from: a, reason: collision with root package name */
    private d.b f16632a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<Object> f16633b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private boolean f16634c = false;

    private static class b {
        private b() {
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        String f16635a;

        /* renamed from: b, reason: collision with root package name */
        String f16636b;

        /* renamed from: c, reason: collision with root package name */
        Object f16637c;

        c(String str, String str2, Object obj) {
            this.f16635a = str;
            this.f16636b = str2;
            this.f16637c = obj;
        }
    }

    o() {
    }

    private void d(Object obj) {
        if (this.f16634c) {
            return;
        }
        this.f16633b.add(obj);
    }

    private void e() {
        if (this.f16632a == null) {
            return;
        }
        Iterator<Object> it = this.f16633b.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof b) {
                this.f16632a.c();
            } else if (next instanceof c) {
                c cVar = (c) next;
                this.f16632a.b(cVar.f16635a, cVar.f16636b, cVar.f16637c);
            } else {
                this.f16632a.a(next);
            }
        }
        this.f16633b.clear();
    }

    @Override // i5.d.b
    public void a(Object obj) {
        d(obj);
        e();
    }

    @Override // i5.d.b
    public void b(String str, String str2, Object obj) {
        d(new c(str, str2, obj));
        e();
    }

    @Override // i5.d.b
    public void c() {
        d(new b());
        e();
        this.f16634c = true;
    }

    public void f(d.b bVar) {
        this.f16632a = bVar;
        e();
    }
}
