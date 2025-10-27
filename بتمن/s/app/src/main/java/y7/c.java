package y7;

import com.google.gson.m;
import com.google.gson.v;
import java.io.IOException;
import okhttp3.c0;
import x7.f;

/* loaded from: classes.dex */
final class c<T> implements f<c0, T> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f19172a;

    /* renamed from: b, reason: collision with root package name */
    private final v<T> f19173b;

    c(com.google.gson.f fVar, v<T> vVar) {
        this.f19172a = fVar;
        this.f19173b = vVar;
    }

    @Override // x7.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(c0 c0Var) throws IOException {
        j3.a aVarO = this.f19172a.o(c0Var.b());
        try {
            T tB = this.f19173b.b(aVarO);
            if (aVarO.a0() == j3.b.END_DOCUMENT) {
                return tB;
            }
            throw new m("JSON document was not fully consumed.");
        } finally {
            c0Var.close();
        }
    }
}
