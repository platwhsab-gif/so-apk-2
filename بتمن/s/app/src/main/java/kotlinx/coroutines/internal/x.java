package kotlinx.coroutines.internal;

import b7.q0;
import java.util.ArrayDeque;
import java.util.Iterator;
import k6.l;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14125a;

    /* renamed from: b, reason: collision with root package name */
    private static final String f14126b;

    static {
        Object objA;
        Object objA2;
        try {
            l.a aVar = k6.l.f14028g;
            objA = k6.l.a(Class.forName("kotlin.coroutines.jvm.internal.a").getCanonicalName());
        } catch (Throwable th) {
            l.a aVar2 = k6.l.f14028g;
            objA = k6.l.a(k6.m.a(th));
        }
        if (k6.l.b(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f14125a = (String) objA;
        try {
            l.a aVar3 = k6.l.f14028g;
            objA2 = k6.l.a(x.class.getCanonicalName());
        } catch (Throwable th2) {
            l.a aVar4 = k6.l.f14028g;
            objA2 = k6.l.a(k6.m.a(th2));
        }
        if (k6.l.b(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f14126b = (String) objA2;
    }

    public static final StackTraceElement b(String str) {
        return new StackTraceElement(kotlin.jvm.internal.i.k("\b\b\b(", str), "\b", "\b", -1);
    }

    private static final <E extends Throwable> k6.k<E, StackTraceElement[]> c(E e8) {
        boolean z8;
        Throwable cause = e8.getCause();
        if (cause == null || !kotlin.jvm.internal.i.a(cause.getClass(), e8.getClass())) {
            return k6.o.a(e8, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int length = stackTrace.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                z8 = false;
                break;
            }
            if (h(stackTrace[i8])) {
                z8 = true;
                break;
            }
            i8++;
        }
        return z8 ? k6.o.a(cause, stackTrace) : k6.o.a(e8, new StackTraceElement[0]);
    }

    private static final <E extends Throwable> E d(E e8, E e9, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(b("Coroutine boundary"));
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int iG = g(stackTrace, f14125a);
        int i8 = 0;
        if (iG == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            e9.setStackTrace((StackTraceElement[]) array);
            return e9;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iG];
        if (iG > 0) {
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                stackTraceElementArr[i9] = stackTrace[i9];
                if (i10 >= iG) {
                    break;
                }
                i9 = i10;
            }
        }
        Iterator<StackTraceElement> it = arrayDeque.iterator();
        while (it.hasNext()) {
            int i11 = i8 + 1;
            stackTraceElementArr[i8 + iG] = it.next();
            i8 = i11;
        }
        e9.setStackTrace(stackTraceElementArr);
        return e9;
    }

    private static final ArrayDeque<StackTraceElement> e(kotlin.coroutines.jvm.internal.e eVar) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = eVar.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            eVar = eVar.getCallerFrame();
            if (eVar == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElement2 = eVar.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
    }

    private static final boolean f(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && kotlin.jvm.internal.i.a(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && kotlin.jvm.internal.i.a(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && kotlin.jvm.internal.i.a(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final int g(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (kotlin.jvm.internal.i.a(str, stackTraceElementArr[i8].getClassName())) {
                return i8;
            }
        }
        return -1;
    }

    public static final boolean h(StackTraceElement stackTraceElement) {
        return a7.m.o(stackTraceElement.getClassName(), "\b\b\b", false, 2, null);
    }

    private static final void i(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            } else if (h(stackTraceElementArr[i8])) {
                break;
            } else {
                i8++;
            }
        }
        int i9 = i8 + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i9 > length2) {
            return;
        }
        while (true) {
            int i10 = length2 - 1;
            if (f(stackTraceElementArr[length2], arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i9) {
                return;
            } else {
                length2 = i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> E j(E e8, kotlin.coroutines.jvm.internal.e eVar) {
        k6.k kVarC = c(e8);
        Throwable th = (Throwable) kVarC.a();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) kVarC.b();
        Throwable thM = m(th);
        if (thM == null) {
            return e8;
        }
        ArrayDeque<StackTraceElement> arrayDequeE = e(eVar);
        if (arrayDequeE.isEmpty()) {
            return e8;
        }
        if (th != e8) {
            i(stackTraceElementArr, arrayDequeE);
        }
        return (E) d(th, thM, arrayDequeE);
    }

    public static final <E extends Throwable> E k(E e8) {
        Throwable thM;
        return (q0.d() && (thM = m(e8)) != null) ? (E) l(thM) : e8;
    }

    private static final <E extends Throwable> E l(E e8) {
        StackTraceElement[] stackTrace = e8.getStackTrace();
        int length = stackTrace.length;
        int iG = g(stackTrace, f14126b);
        int i8 = iG + 1;
        int iG2 = g(stackTrace, f14125a);
        int i9 = 0;
        int i10 = (length - iG) - (iG2 == -1 ? 0 : length - iG2);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
        while (i9 < i10) {
            stackTraceElementArr[i9] = i9 == 0 ? b("Coroutine boundary") : stackTrace[(i8 + i9) - 1];
            i9++;
        }
        e8.setStackTrace(stackTraceElementArr);
        return e8;
    }

    private static final <E extends Throwable> E m(E e8) {
        E e9 = (E) h.e(e8);
        if (e9 == null) {
            return null;
        }
        if ((e8 instanceof b7.e0) || kotlin.jvm.internal.i.a(e9.getMessage(), e8.getMessage())) {
            return e9;
        }
        return null;
    }

    public static final <E extends Throwable> E n(E e8) {
        E e9 = (E) e8.getCause();
        if (e9 != null && kotlin.jvm.internal.i.a(e9.getClass(), e8.getClass())) {
            StackTraceElement[] stackTrace = e8.getStackTrace();
            int length = stackTrace.length;
            boolean z8 = false;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if (h(stackTrace[i8])) {
                    z8 = true;
                    break;
                }
                i8++;
            }
            if (z8) {
                return e9;
            }
        }
        return e8;
    }
}
