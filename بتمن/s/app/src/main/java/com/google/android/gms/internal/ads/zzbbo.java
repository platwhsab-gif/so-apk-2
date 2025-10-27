package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import com.google.android.gms.internal.ads.zzbbo.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zzbbo<MessageType extends zzbbo<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzazy<MessageType, BuilderType> {
    private static Map<Object, zzbbo<?, ?>> zzdtv = new ConcurrentHashMap();
    protected zzbef zzdtt = zzbef.f();
    private int zzdtu = -1;

    public static abstract class zza<MessageType extends zzbbo<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzazz<MessageType, BuilderType> {

        /* renamed from: g, reason: collision with root package name */
        private final MessageType f8561g;

        /* renamed from: h, reason: collision with root package name */
        protected MessageType f8562h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f8563i = false;

        protected zza(MessageType messagetype) {
            this.f8561g = messagetype;
            this.f8562h = (MessageType) messagetype.n(zze.f8568d, null, null);
        }

        private static void p(MessageType messagetype, MessageType messagetype2) {
            ub.b().a(messagetype).b(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.internal.ads.zzazz
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.f8561g.n(zze.f8569e, null, null);
            if (!this.f8563i) {
                MessageType messagetype = this.f8562h;
                ub.b().a(messagetype).i(messagetype);
                this.f8563i = true;
            }
            zzaVar.k(this.f8562h);
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.ads.zzbcw
        public final /* synthetic */ zzbcu j() {
            return this.f8561g;
        }

        @Override // com.google.android.gms.internal.ads.zzazz
        /* renamed from: m */
        public final /* synthetic */ zzazz clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.ads.zzazz
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public final BuilderType k(MessageType messagetype) {
            q();
            p(this.f8562h, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.ads.zzbcv
        public final /* synthetic */ zzbcu o() {
            if (this.f8563i) {
                return this.f8562h;
            }
            MessageType messagetype = this.f8562h;
            ub.b().a(messagetype).i(messagetype);
            this.f8563i = true;
            return this.f8562h;
        }

        protected final void q() {
            if (this.f8563i) {
                MessageType messagetype = (MessageType) this.f8562h.n(zze.f8568d, null, null);
                p(messagetype, this.f8562h);
                this.f8562h = messagetype;
                this.f8563i = false;
            }
        }

        public final MessageType s() {
            boolean zC = true;
            if (!this.f8563i) {
                MessageType messagetype = this.f8562h;
                ub.b().a(messagetype).i(messagetype);
                this.f8563i = true;
            }
            MessageType messagetype2 = this.f8562h;
            byte bByteValue = ((Byte) messagetype2.n(zze.f8565a, null, null)).byteValue();
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zC = false;
                } else {
                    zC = ub.b().a(messagetype2).c(messagetype2);
                    messagetype2.n(zze.f8566b, zC ? messagetype2 : null, null);
                }
            }
            if (zC) {
                return messagetype2;
            }
            throw new zzbed(messagetype2);
        }

        @Override // com.google.android.gms.internal.ads.zzbcv
        public final /* synthetic */ zzbcu t() {
            boolean zC = true;
            if (!this.f8563i) {
                MessageType messagetype = this.f8562h;
                ub.b().a(messagetype).i(messagetype);
                this.f8563i = true;
            }
            MessageType messagetype2 = this.f8562h;
            byte bByteValue = ((Byte) messagetype2.n(zze.f8565a, null, null)).byteValue();
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zC = false;
                } else {
                    zC = ub.b().a(messagetype2).c(messagetype2);
                    messagetype2.n(zze.f8566b, zC ? messagetype2 : null, null);
                }
            }
            if (zC) {
                return messagetype2;
            }
            throw new zzbed(messagetype2);
        }
    }

    public static class zzb<T extends zzbbo<T, ?>> extends zzbaa<T> {

        /* renamed from: b, reason: collision with root package name */
        private T f8564b;

        public zzb(T t8) {
            this.f8564b = t8;
        }
    }

    public static abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType> extends zzbbo<MessageType, BuilderType> implements zzbcw {
        protected qa<Object> zzdtz = qa.l();
    }

    public static class zzd<ContainingType extends zzbcu, Type> extends zzbaz<ContainingType, Type> {
    }

    public enum zze {

        /* renamed from: a, reason: collision with root package name */
        public static final int f8565a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f8566b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f8567c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f8568d = 4;

        /* renamed from: e, reason: collision with root package name */
        public static final int f8569e = 5;

        /* renamed from: f, reason: collision with root package name */
        public static final int f8570f = 6;

        /* renamed from: g, reason: collision with root package name */
        public static final int f8571g = 7;

        /* renamed from: i, reason: collision with root package name */
        public static final int f8573i = 1;

        /* renamed from: j, reason: collision with root package name */
        public static final int f8574j = 2;

        /* renamed from: l, reason: collision with root package name */
        public static final int f8576l = 1;

        /* renamed from: m, reason: collision with root package name */
        public static final int f8577m = 2;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ int[] f8572h = {1, 2, 3, 4, 5, 6, 7};

        /* renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ int[] f8575k = {1, 2};

        /* renamed from: n, reason: collision with root package name */
        private static final /* synthetic */ int[] f8578n = {1, 2};

        public static int[] a() {
            return (int[]) f8572h.clone();
        }
    }

    protected static <T extends zzbbo<T, ?>> T e(T t8, zzbah zzbahVar) throws zzbbu {
        boolean zC;
        T t9 = (T) k(t8, zzbahVar, zzbbb.c());
        boolean zC2 = false;
        if (t9 != null) {
            byte bByteValue = ((Byte) t9.n(zze.f8565a, null, null)).byteValue();
            if (bByteValue == 1) {
                zC = true;
            } else if (bByteValue == 0) {
                zC = false;
            } else {
                zC = ub.b().a(t9).c(t9);
                t9.n(zze.f8566b, zC ? t9 : null, null);
            }
            if (!zC) {
                throw new zzbed(t9).a().i(t9);
            }
        }
        if (t9 != null) {
            byte bByteValue2 = ((Byte) t9.n(zze.f8565a, null, null)).byteValue();
            if (bByteValue2 == 1) {
                zC2 = true;
            } else if (bByteValue2 != 0) {
                zC2 = ub.b().a(t9).c(t9);
                t9.n(zze.f8566b, zC2 ? t9 : null, null);
            }
            if (!zC2) {
                throw new zzbed(t9).a().i(t9);
            }
        }
        return t9;
    }

    private static <T extends zzbbo<T, ?>> T k(T t8, zzbah zzbahVar, zzbbb zzbbbVar) throws zzbbu {
        try {
            zzbaq zzbaqVarI = zzbahVar.i();
            T t9 = (T) l(t8, zzbaqVarI, zzbbbVar);
            try {
                zzbaqVarI.w(0);
                return t9;
            } catch (zzbbu e8) {
                throw e8.i(t9);
            }
        } catch (zzbbu e9) {
            throw e9;
        }
    }

    private static <T extends zzbbo<T, ?>> T l(T t8, zzbaq zzbaqVar, zzbbb zzbbbVar) throws zzbbu {
        T t9 = (T) t8.n(zze.f8568d, null, null);
        try {
            ub.b().a(t9).e(t9, ha.O(zzbaqVar), zzbbbVar);
            ub.b().a(t9).i(t9);
            return t9;
        } catch (IOException e8) {
            if (e8.getCause() instanceof zzbbu) {
                throw ((zzbbu) e8.getCause());
            }
            throw new zzbbu(e8.getMessage()).i(t9);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof zzbbu) {
                throw ((zzbbu) e9.getCause());
            }
            throw e9;
        }
    }

    private static <T extends zzbbo<T, ?>> T m(T t8, byte[] bArr) throws zzbbu {
        T t9 = (T) t8.n(zze.f8568d, null, null);
        try {
            ub.b().a(t9).a(t9, bArr, 0, bArr.length, new v9());
            ub.b().a(t9).i(t9);
            if (t9.zzdpf == 0) {
                return t9;
            }
            throw new RuntimeException();
        } catch (IOException e8) {
            if (e8.getCause() instanceof zzbbu) {
                throw ((zzbbu) e8.getCause());
            }
            throw new zzbbu(e8.getMessage()).i(t9);
        } catch (IndexOutOfBoundsException unused) {
            throw zzbbu.a().i(t9);
        }
    }

    protected static Object p(zzbcu zzbcuVar, String str, Object[] objArr) {
        return new wb(zzbcuVar, str, objArr);
    }

    static Object q(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e8) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e8);
        } catch (InvocationTargetException e9) {
            Throwable cause = e9.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static <T extends zzbbo<?, ?>> void r(Class<T> cls, T t8) {
        zzdtv.put(cls, t8);
    }

    protected static <E> zzbbt<E> s() {
        return vb.b();
    }

    protected static <T extends zzbbo<T, ?>> T u(T t8, byte[] bArr) throws zzbbu {
        T t9 = (T) m(t8, bArr);
        if (t9 != null) {
            byte bByteValue = ((Byte) t9.n(zze.f8565a, null, null)).byteValue();
            boolean zC = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zC = false;
                } else {
                    zC = ub.b().a(t9).c(t9);
                    t9.n(zze.f8566b, zC ? t9 : null, null);
                }
            }
            if (!zC) {
                throw new zzbed(t9).a().i(t9);
            }
        }
        return t9;
    }

    static <T extends zzbbo<?, ?>> T v(Class<T> cls) {
        T t8 = (T) zzdtv.get(cls);
        if (t8 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t8 = (T) zzdtv.get(cls);
            } catch (ClassNotFoundException e8) {
                throw new IllegalStateException("Class initialization cannot fail.", e8);
            }
        }
        if (t8 != null) {
            return t8;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    @Override // com.google.android.gms.internal.ads.zzazy
    final int a() {
        return this.zzdtu;
    }

    @Override // com.google.android.gms.internal.ads.zzazy
    final void b(int i8) {
        this.zzdtu = i8;
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final int c() {
        if (this.zzdtu == -1) {
            this.zzdtu = ub.b().a(this).d(this);
        }
        return this.zzdtu;
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final void d(zzbav zzbavVar) throws IOException {
        ub.b().c(getClass()).g(this, ja.P(zzbavVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((zzbbo) n(zze.f8570f, null, null)).getClass().isInstance(obj)) {
            return ub.b().a(this).f(this, (zzbbo) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final /* synthetic */ zzbcv f() {
        zza zzaVar = (zza) n(zze.f8569e, null, null);
        zzaVar.k(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbcu
    public final /* synthetic */ zzbcv g() {
        return (zza) n(zze.f8569e, null, null);
    }

    public int hashCode() {
        int i8 = this.zzdpf;
        if (i8 != 0) {
            return i8;
        }
        int iJ = ub.b().a(this).j(this);
        this.zzdpf = iJ;
        return iJ;
    }

    @Override // com.google.android.gms.internal.ads.zzbcw
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) n(zze.f8565a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = ub.b().a(this).c(this);
        n(zze.f8566b, zC ? this : null, null);
        return zC;
    }

    @Override // com.google.android.gms.internal.ads.zzbcw
    public final /* synthetic */ zzbcu j() {
        return (zzbbo) n(zze.f8570f, null, null);
    }

    protected abstract Object n(int i8, Object obj, Object obj2);

    public String toString() {
        return ob.a(this, super.toString());
    }
}
