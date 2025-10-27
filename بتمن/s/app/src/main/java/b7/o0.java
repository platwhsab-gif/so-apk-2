package b7;

/* loaded from: classes.dex */
public enum o0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3010a;

        static {
            int[] iArr = new int[o0.values().length];
            iArr[o0.DEFAULT.ordinal()] = 1;
            iArr[o0.ATOMIC.ordinal()] = 2;
            iArr[o0.UNDISPATCHED.ordinal()] = 3;
            iArr[o0.LAZY.ordinal()] = 4;
            f3010a = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(u6.l<? super n6.d<? super T>, ? extends Object> lVar, n6.d<? super T> dVar) throws Throwable {
        int i8 = a.f3010a[ordinal()];
        if (i8 == 1) {
            g7.a.d(lVar, dVar);
            return;
        }
        if (i8 == 2) {
            n6.f.a(lVar, dVar);
        } else if (i8 == 3) {
            g7.b.a(lVar, dVar);
        } else if (i8 != 4) {
            throw new k6.j();
        }
    }

    public final <R, T> void invoke(u6.p<? super R, ? super n6.d<? super T>, ? extends Object> pVar, R r8, n6.d<? super T> dVar) throws Throwable {
        int i8 = a.f3010a[ordinal()];
        if (i8 == 1) {
            g7.a.f(pVar, r8, dVar, null, 4, null);
            return;
        }
        if (i8 == 2) {
            n6.f.b(pVar, r8, dVar);
        } else if (i8 == 3) {
            g7.b.b(pVar, r8, dVar);
        } else if (i8 != 4) {
            throw new k6.j();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
