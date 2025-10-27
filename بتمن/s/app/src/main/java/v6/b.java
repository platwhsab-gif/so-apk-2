package v6;

import java.util.Random;
import kotlin.jvm.internal.i;

/* loaded from: classes.dex */
public final class b extends v6.a {

    /* renamed from: i, reason: collision with root package name */
    private final a f17930i = new a();

    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // v6.a
    public Random c() {
        Random random = this.f17930i.get();
        i.d(random, "implStorage.get()");
        return random;
    }
}
