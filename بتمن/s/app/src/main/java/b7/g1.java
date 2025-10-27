package b7;

import java.io.Closeable;
import n6.g;

/* loaded from: classes.dex */
public abstract class g1 extends g0 implements Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static final a f2983h = new a(null);

    public static final class a extends n6.b<g0, g1> {

        /* renamed from: b7.g1$a$a, reason: collision with other inner class name */
        static final class C0049a extends kotlin.jvm.internal.j implements u6.l<g.b, g1> {

            /* renamed from: g, reason: collision with root package name */
            public static final C0049a f2984g = new C0049a();

            C0049a() {
                super(1);
            }

            @Override // u6.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g1 invoke(g.b bVar) {
                if (bVar instanceof g1) {
                    return (g1) bVar;
                }
                return null;
            }
        }

        private a() {
            super(g0.f2981g, C0049a.f2984g);
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }
}
