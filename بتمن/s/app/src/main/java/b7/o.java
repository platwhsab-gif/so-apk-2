package b7;

/* loaded from: classes.dex */
public final class o {
    public static final <T> m<T> a(n6.d<? super T> dVar) {
        if (!(dVar instanceof kotlinx.coroutines.internal.f)) {
            return new m<>(dVar, 1);
        }
        m<T> mVarN = ((kotlinx.coroutines.internal.f) dVar).n();
        if (mVarN == null || !mVarN.G()) {
            mVarN = null;
        }
        return mVarN == null ? new m<>(dVar, 2) : mVarN;
    }
}
