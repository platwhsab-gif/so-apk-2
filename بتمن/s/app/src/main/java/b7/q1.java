package b7;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class q1 extends CancellationException implements e0<q1> {

    /* renamed from: g, reason: collision with root package name */
    public final p1 f3020g;

    public q1(String str, Throwable th, p1 p1Var) {
        super(str);
        this.f3020g = p1Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // b7.e0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q1 a() {
        if (!q0.c()) {
            return null;
        }
        String message = getMessage();
        kotlin.jvm.internal.i.c(message);
        return new q1(message, this, this.f3020g);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof q1) {
                q1 q1Var = (q1) obj;
                if (!kotlin.jvm.internal.i.a(q1Var.getMessage(), getMessage()) || !kotlin.jvm.internal.i.a(q1Var.f3020g, this.f3020g) || !kotlin.jvm.internal.i.a(q1Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        if (q0.c()) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.i.c(message);
        int iHashCode = ((message.hashCode() * 31) + this.f3020g.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause == null ? 0 : cause.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f3020g;
    }
}
