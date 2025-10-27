package b7;

/* loaded from: classes.dex */
public interface k<T> extends n6.d<T> {

    public static final class a {
        public static /* synthetic */ Object a(k kVar, Object obj, Object obj2, int i8, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i8 & 2) != 0) {
                obj2 = null;
            }
            return kVar.a(obj, obj2);
        }
    }

    Object a(T t8, Object obj);

    void c(u6.l<? super Throwable, k6.r> lVar);

    Object g(Throwable th);

    void i(T t8, u6.l<? super Throwable, k6.r> lVar);

    Object j(T t8, Object obj, u6.l<? super Throwable, k6.r> lVar);

    void k(Object obj);
}
