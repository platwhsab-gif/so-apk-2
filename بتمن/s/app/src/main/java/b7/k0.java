package b7;

import n6.g;

/* loaded from: classes.dex */
public final class k0 extends n6.a implements f2<String> {

    /* renamed from: h, reason: collision with root package name */
    public static final a f2994h = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private final long f2995g;

    public static final class a implements g.c<k0> {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public k0(long j8) {
        super(f2994h);
        this.f2995g = j8;
    }

    public final long M() {
        return this.f2995g;
    }

    @Override // b7.f2
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public void K(n6.g gVar, String str) {
        Thread.currentThread().setName(str);
    }

    @Override // b7.f2
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public String y(n6.g gVar) {
        String strM;
        l0 l0Var = (l0) gVar.get(l0.f2998h);
        String str = "coroutine";
        if (l0Var != null && (strM = l0Var.M()) != null) {
            str = strM;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iF = a7.n.F(name, " @", 0, false, 6, null);
        if (iF < 0) {
            iF = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + iF + 10);
        if (name == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = name.substring(0, iF);
        kotlin.jvm.internal.i.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(" @");
        sb.append(str);
        sb.append('#');
        sb.append(M());
        k6.r rVar = k6.r.f14034a;
        String string = sb.toString();
        kotlin.jvm.internal.i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.f2995g == ((k0) obj).f2995g;
    }

    public int hashCode() {
        return j0.a(this.f2995g);
    }

    public String toString() {
        return "CoroutineId(" + this.f2995g + ')';
    }
}
