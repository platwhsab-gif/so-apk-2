package b7;

import n6.g;

/* loaded from: classes.dex */
public final class l0 extends n6.a {

    /* renamed from: h, reason: collision with root package name */
    public static final a f2998h = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private final String f2999g;

    public static final class a implements g.c<l0> {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public final String M() {
        return this.f2999g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && kotlin.jvm.internal.i.a(this.f2999g, ((l0) obj).f2999g);
    }

    public int hashCode() {
        return this.f2999g.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f2999g + ')';
    }
}
