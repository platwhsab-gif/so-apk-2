package c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public abstract class a<I, O> {

    /* renamed from: c.a$a, reason: collision with other inner class name */
    public static final class C0050a<T> {

        /* renamed from: a, reason: collision with root package name */
        @SuppressLint({"UnknownNullness"})
        private final T f3063a;

        public C0050a(@SuppressLint({"UnknownNullness"}) T t8) {
            this.f3063a = t8;
        }

        @SuppressLint({"UnknownNullness"})
        public T a() {
            return this.f3063a;
        }
    }

    public abstract Intent a(Context context, @SuppressLint({"UnknownNullness"}) I i8);

    public C0050a<O> b(Context context, @SuppressLint({"UnknownNullness"}) I i8) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract O c(int i8, Intent intent);
}
