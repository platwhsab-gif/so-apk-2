package kotlin.jvm.internal;

/* loaded from: classes.dex */
public class m {
    public y6.e a(g gVar) {
        return gVar;
    }

    public y6.c b(Class cls) {
        return new c(cls);
    }

    public y6.d c(Class cls, String str) {
        return new k(cls, str);
    }

    public String d(f fVar) {
        String string = fVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String e(j jVar) {
        return d(jVar);
    }
}
