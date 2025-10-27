package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class a implements y6.b, Serializable {
    public static final Object NO_RECEIVER = C0165a.f14043g;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient y6.b reflected;
    private final String signature;

    /* renamed from: kotlin.jvm.internal.a$a, reason: collision with other inner class name */
    private static class C0165a implements Serializable {

        /* renamed from: g, reason: collision with root package name */
        private static final C0165a f14043g = new C0165a();

        private C0165a() {
        }
    }

    public a() {
        this(NO_RECEIVER);
    }

    protected a(Object obj) {
        this(obj, null, null, null, false);
    }

    protected a(Object obj, Class cls, String str, String str2, boolean z8) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z8;
    }

    @Override // y6.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // y6.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public y6.b compute() {
        y6.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        y6.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    protected abstract y6.b computeReflected();

    @Override // y6.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public y6.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? l.c(cls) : l.b(cls);
    }

    @Override // y6.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected y6.b getReflected() {
        y6.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new t6.b();
    }

    @Override // y6.b
    public y6.f getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // y6.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // y6.b
    public y6.g getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // y6.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // y6.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // y6.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // y6.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
