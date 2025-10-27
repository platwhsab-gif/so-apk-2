package d7;

import b7.r0;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public final class j<E> extends s implements q<E> {

    /* renamed from: j, reason: collision with root package name */
    public final Throwable f11221j;

    @Override // d7.s
    public y A(n.b bVar) {
        return b7.n.f3007a;
    }

    @Override // d7.q
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public j<E> a() {
        return this;
    }

    @Override // d7.s
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public j<E> z() {
        return this;
    }

    public final Throwable E() {
        Throwable th = this.f11221j;
        return th == null ? new k("Channel was closed") : th;
    }

    public final Throwable F() {
        Throwable th = this.f11221j;
        return th == null ? new l("Channel was closed") : th;
    }

    @Override // d7.q
    public void g(E e8) {
    }

    @Override // d7.q
    public y h(E e8, n.b bVar) {
        return b7.n.f3007a;
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        return "Closed@" + r0.b(this) + '[' + this.f11221j + ']';
    }

    @Override // d7.s
    public void y() {
    }
}
