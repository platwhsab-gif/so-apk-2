package d7;

import b7.q0;
import b7.r0;
import d7.i;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public abstract class c<E> implements t<E> {

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f11205d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "onCloseHandler");

    /* renamed from: b, reason: collision with root package name */
    protected final u6.l<E, k6.r> f11206b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.internal.l f11207c = new kotlinx.coroutines.internal.l();
    private volatile /* synthetic */ Object onCloseHandler = null;

    public static final class a<E> extends s {

        /* renamed from: j, reason: collision with root package name */
        public final E f11208j;

        public a(E e8) {
            this.f11208j = e8;
        }

        @Override // d7.s
        public y A(n.b bVar) {
            return b7.n.f3007a;
        }

        @Override // kotlinx.coroutines.internal.n
        public String toString() {
            return "SendBuffered@" + r0.b(this) + '(' + this.f11208j + ')';
        }

        @Override // d7.s
        public void y() {
        }

        @Override // d7.s
        public Object z() {
            return this.f11208j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(u6.l<? super E, k6.r> lVar) {
        this.f11206b = lVar;
    }

    private final int b() {
        kotlinx.coroutines.internal.l lVar = this.f11207c;
        int i8 = 0;
        for (kotlinx.coroutines.internal.n nVarP = (kotlinx.coroutines.internal.n) lVar.o(); !kotlin.jvm.internal.i.a(nVarP, lVar); nVarP = nVarP.p()) {
            if (nVarP instanceof kotlinx.coroutines.internal.n) {
                i8++;
            }
        }
        return i8;
    }

    private final String f() {
        kotlinx.coroutines.internal.n nVarP = this.f11207c.p();
        if (nVarP == this.f11207c) {
            return "EmptyQueue";
        }
        String string = nVarP instanceof j ? nVarP.toString() : nVarP instanceof o ? "ReceiveQueued" : nVarP instanceof s ? "SendQueued" : kotlin.jvm.internal.i.k("UNEXPECTED:", nVarP);
        kotlinx.coroutines.internal.n nVarQ = this.f11207c.q();
        if (nVarQ == nVarP) {
            return string;
        }
        String str = string + ",queueSize=" + b();
        if (!(nVarQ instanceof j)) {
            return str;
        }
        return str + ",closedForSend=" + nVarQ;
    }

    private final void g(j<?> jVar) {
        Object objB = kotlinx.coroutines.internal.k.b(null, 1, null);
        while (true) {
            kotlinx.coroutines.internal.n nVarQ = jVar.q();
            o oVar = nVarQ instanceof o ? (o) nVarQ : null;
            if (oVar == null) {
                break;
            } else if (oVar.u()) {
                objB = kotlinx.coroutines.internal.k.c(objB, oVar);
            } else {
                oVar.r();
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i8 = size - 1;
                        ((o) arrayList.get(size)).z(jVar);
                        if (i8 < 0) {
                            break;
                        } else {
                            size = i8;
                        }
                    }
                }
            } else {
                ((o) objB).z(jVar);
            }
        }
        j(jVar);
    }

    private final Throwable h(j<?> jVar) {
        g(jVar);
        return jVar.F();
    }

    @Override // d7.t
    public final Object a(E e8) {
        i.b bVar;
        j<?> jVarD;
        Object objI = i(e8);
        if (objI == b.f11200b) {
            return i.f11218a.c(k6.r.f14034a);
        }
        if (objI == b.f11201c) {
            jVarD = d();
            if (jVarD == null) {
                return i.f11218a.b();
            }
            bVar = i.f11218a;
        } else {
            if (!(objI instanceof j)) {
                throw new IllegalStateException(kotlin.jvm.internal.i.k("trySend returned ", objI).toString());
            }
            bVar = i.f11218a;
            jVarD = (j) objI;
        }
        return bVar.a(h(jVarD));
    }

    protected String c() {
        return "";
    }

    protected final j<?> d() {
        kotlinx.coroutines.internal.n nVarQ = this.f11207c.q();
        j<?> jVar = nVarQ instanceof j ? (j) nVarQ : null;
        if (jVar == null) {
            return null;
        }
        g(jVar);
        return jVar;
    }

    protected final kotlinx.coroutines.internal.l e() {
        return this.f11207c;
    }

    protected Object i(E e8) {
        q<E> qVarL;
        y yVarH;
        do {
            qVarL = l();
            if (qVarL == null) {
                return b.f11201c;
            }
            yVarH = qVarL.h(e8, null);
        } while (yVarH == null);
        if (q0.a()) {
            if (!(yVarH == b7.n.f3007a)) {
                throw new AssertionError();
            }
        }
        qVarL.g(e8);
        return qVarL.a();
    }

    protected void j(kotlinx.coroutines.internal.n nVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final q<?> k(E e8) {
        kotlinx.coroutines.internal.n nVarQ;
        kotlinx.coroutines.internal.l lVar = this.f11207c;
        a aVar = new a(e8);
        do {
            nVarQ = lVar.q();
            if (nVarQ instanceof q) {
                return (q) nVarQ;
            }
        } while (!nVarQ.j(aVar, lVar));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.n] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected d7.q<E> l() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.l r0 = r4.f11207c
        L2:
            java.lang.Object r1 = r0.o()
            kotlinx.coroutines.internal.n r1 = (kotlinx.coroutines.internal.n) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof d7.q
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            d7.q r2 = (d7.q) r2
            boolean r2 = r2 instanceof d7.j
            if (r2 == 0) goto L20
            boolean r2 = r1.t()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.n r2 = r1.v()
            if (r2 != 0) goto L29
        L26:
            d7.q r1 = (d7.q) r1
            return r1
        L29:
            r2.s()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.c.l():d7.q");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final d7.s m() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.l r0 = r4.f11207c
        L2:
            java.lang.Object r1 = r0.o()
            kotlinx.coroutines.internal.n r1 = (kotlinx.coroutines.internal.n) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof d7.s
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            d7.s r2 = (d7.s) r2
            boolean r2 = r2 instanceof d7.j
            if (r2 == 0) goto L20
            boolean r2 = r1.t()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.n r2 = r1.v()
            if (r2 != 0) goto L29
        L26:
            d7.s r1 = (d7.s) r1
            return r1
        L29:
            r2.s()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.c.m():d7.s");
    }

    public String toString() {
        return r0.a(this) + '@' + r0.b(this) + '{' + f() + '}' + c();
    }
}
