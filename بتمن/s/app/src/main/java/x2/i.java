package x2;

/* loaded from: classes.dex */
abstract class i implements b {
    i() {
    }

    @Override // x2.b
    public <T> T a(Class<T> cls) {
        b3.a<T> aVarB = b(cls);
        if (aVarB == null) {
            return null;
        }
        return aVarB.get();
    }
}
