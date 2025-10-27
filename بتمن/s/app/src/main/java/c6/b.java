package c6;

import com.google.gson.f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import x7.r;

/* loaded from: classes.dex */
public abstract class b<R, E> implements x7.d<R> {

    /* renamed from: a, reason: collision with root package name */
    private Type f3179a = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[1];

    protected b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x7.d
    public void a(x7.b<R> bVar, r<R> rVar) {
        try {
            if (rVar.e()) {
                e(bVar, rVar.a());
            } else if (rVar.b() >= 400) {
                c(bVar, new f().j(rVar.d().t(), this.f3179a));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            d(bVar, th);
        }
    }

    @Override // x7.d
    public final void b(x7.b<R> bVar, Throwable th) {
        d(bVar, th);
    }

    public abstract void c(x7.b<R> bVar, E e8);

    public abstract void d(x7.b<R> bVar, Throwable th);

    public abstract void e(x7.b<R> bVar, R r8);
}
