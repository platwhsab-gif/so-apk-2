package q7;

import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public interface l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f16318a = new a();

    class a implements l {
        a() {
        }

        @Override // q7.l
        public boolean a(int i8, v7.e eVar, int i9, boolean z8) throws IOException {
            eVar.skip(i9);
            return true;
        }

        @Override // q7.l
        public boolean b(int i8, List<c> list) {
            return true;
        }

        @Override // q7.l
        public void c(int i8, b bVar) {
        }

        @Override // q7.l
        public boolean d(int i8, List<c> list, boolean z8) {
            return true;
        }
    }

    boolean a(int i8, v7.e eVar, int i9, boolean z8) throws IOException;

    boolean b(int i8, List<c> list);

    void c(int i8, b bVar);

    boolean d(int i8, List<c> list, boolean z8);
}
