package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import k6.l;
import k6.m;
import k6.r;

/* loaded from: classes.dex */
public abstract class a implements n6.d<Object>, e, Serializable {
    private final n6.d<Object> completion;

    public a(n6.d<Object> dVar) {
        this.completion = dVar;
    }

    public n6.d<r> create(Object obj, n6.d<?> completion) {
        kotlin.jvm.internal.i.e(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public n6.d<r> create(n6.d<?> completion) {
        kotlin.jvm.internal.i.e(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public e getCallerFrame() {
        n6.d<Object> dVar = this.completion;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    public final n6.d<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n6.d
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        n6.d dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            n6.d dVar2 = aVar.completion;
            kotlin.jvm.internal.i.c(dVar2);
            try {
                objInvokeSuspend = aVar.invokeSuspend(obj);
            } catch (Throwable th) {
                l.a aVar2 = l.f14028g;
                obj = l.a(m.a(th));
            }
            if (objInvokeSuspend == o6.d.d()) {
                return;
            }
            l.a aVar3 = l.f14028g;
            obj = l.a(objInvokeSuspend);
            aVar.releaseIntercepted();
            if (!(dVar2 instanceof a)) {
                dVar2.resumeWith(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
