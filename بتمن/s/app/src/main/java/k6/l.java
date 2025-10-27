package k6;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class l<T> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final a f14028g = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public static final class b implements Serializable {

        /* renamed from: g, reason: collision with root package name */
        public final Throwable f14029g;

        public b(Throwable exception) {
            kotlin.jvm.internal.i.e(exception, "exception");
            this.f14029g = exception;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && kotlin.jvm.internal.i.a(this.f14029g, ((b) obj).f14029g);
        }

        public int hashCode() {
            return this.f14029g.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f14029g + ')';
        }
    }

    public static <T> Object a(Object obj) {
        return obj;
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f14029g;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return obj instanceof b;
    }

    public static final boolean d(Object obj) {
        return !(obj instanceof b);
    }
}
