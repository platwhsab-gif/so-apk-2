package s2;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class l {

    private static class b<T> implements k<T>, Serializable {

        /* renamed from: g, reason: collision with root package name */
        private final List<? extends k<? super T>> f16434g;

        private b(List<? extends k<? super T>> list) {
            this.f16434g = list;
        }

        @Override // s2.k
        public boolean apply(T t8) {
            for (int i8 = 0; i8 < this.f16434g.size(); i8++) {
                if (!this.f16434g.get(i8).apply(t8)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f16434g.equals(((b) obj).f16434g);
            }
            return false;
        }

        public int hashCode() {
            return this.f16434g.hashCode() + 306654252;
        }

        public String toString() {
            return l.d("and", this.f16434g);
        }
    }

    public static <T> k<T> b(k<? super T> kVar, k<? super T> kVar2) {
        return new b(c((k) j.i(kVar), (k) j.i(kVar2)));
    }

    private static <T> List<k<? super T>> c(k<? super T> kVar, k<? super T> kVar2) {
        return Arrays.asList(kVar, kVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z8 = true;
        for (Object obj : iterable) {
            if (!z8) {
                sb.append(',');
            }
            sb.append(obj);
            z8 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
