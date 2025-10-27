package x7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.c0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import x7.f;

@IgnoreJRERequirement
/* loaded from: classes.dex */
final class m extends f.a {

    /* renamed from: a, reason: collision with root package name */
    static final f.a f18825a = new m();

    @IgnoreJRERequirement
    static final class a<T> implements f<c0, Optional<T>> {

        /* renamed from: a, reason: collision with root package name */
        final f<c0, T> f18826a;

        a(f<c0, T> fVar) {
            this.f18826a = fVar;
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional<T> a(c0 c0Var) throws IOException {
            return Optional.ofNullable(this.f18826a.a(c0Var));
        }
    }

    m() {
    }

    @Override // x7.f.a
    public f<c0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
        if (f.a.b(type) != Optional.class) {
            return null;
        }
        return new a(sVar.i(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
