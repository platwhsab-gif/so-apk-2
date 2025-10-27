package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final m.a<String, Method> f2888a;

    /* renamed from: b, reason: collision with root package name */
    protected final m.a<String, Method> f2889b;

    /* renamed from: c, reason: collision with root package name */
    protected final m.a<String, Class> f2890c;

    /* renamed from: androidx.versionedparcelable.a$a, reason: collision with other inner class name */
    class C0047a extends ObjectInputStream {
        C0047a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    public a(m.a<String, Method> aVar, m.a<String, Method> aVar2, m.a<String, Class> aVar3) {
        this.f2888a = aVar;
        this.f2889b = aVar2;
        this.f2890c = aVar3;
    }

    private <T> void T(Collection<T> collection) throws IllegalArgumentException {
        if (collection == null) {
            X(-1);
        }
        int size = collection.size();
        X(size);
        if (size > 0) {
            int iE = e(collection.iterator().next());
            X(iE);
            switch (iE) {
                case 1:
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        l0((i0.b) it.next());
                    }
                    break;
                case 2:
                    Iterator<T> it2 = collection.iterator();
                    while (it2.hasNext()) {
                        c0((Parcelable) it2.next());
                    }
                    break;
                case 3:
                    Iterator<T> it3 = collection.iterator();
                    while (it3.hasNext()) {
                        e0((Serializable) it3.next());
                    }
                    break;
                case 4:
                    Iterator<T> it4 = collection.iterator();
                    while (it4.hasNext()) {
                        g0((String) it4.next());
                    }
                    break;
                case 5:
                    Iterator<T> it5 = collection.iterator();
                    while (it5.hasNext()) {
                        i0((IBinder) it5.next());
                    }
                    break;
                case 7:
                    Iterator<T> it6 = collection.iterator();
                    while (it6.hasNext()) {
                        X(((Integer) it6.next()).intValue());
                    }
                    break;
                case 8:
                    Iterator<T> it7 = collection.iterator();
                    while (it7.hasNext()) {
                        V(((Float) it7.next()).floatValue());
                    }
                    break;
            }
        }
    }

    private <T> void U(Collection<T> collection, int i8) throws IllegalArgumentException {
        J(i8);
        T(collection);
    }

    private Class c(Class<? extends i0.b> cls) throws ClassNotFoundException {
        Class cls2 = this.f2890c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f2890c.put(cls.getName(), cls3);
        return cls3;
    }

    private Method d(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        Method method = this.f2888a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
        this.f2888a.put(str, declaredMethod);
        return declaredMethod;
    }

    private <T> int e(T t8) {
        if (t8 instanceof String) {
            return 4;
        }
        if (t8 instanceof Parcelable) {
            return 2;
        }
        if (t8 instanceof i0.b) {
            return 1;
        }
        if (t8 instanceof Serializable) {
            return 3;
        }
        if (t8 instanceof IBinder) {
            return 5;
        }
        if (t8 instanceof Integer) {
            return 7;
        }
        if (t8 instanceof Float) {
            return 8;
        }
        throw new IllegalArgumentException(t8.getClass().getName() + " cannot be VersionedParcelled");
    }

    private void e0(Serializable serializable) {
        if (serializable == null) {
            g0(null);
            return;
        }
        String name = serializable.getClass().getName();
        g0(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            P(byteArrayOutputStream.toByteArray());
        } catch (IOException e8) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + ")", e8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method f(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method = this.f2889b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsC = c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsC.getDeclaredMethod("write", cls, a.class);
        this.f2889b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void n0(i0.b bVar) {
        try {
            g0(c(bVar.getClass()).getName());
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException(bVar.getClass().getSimpleName() + " does not have a Parcelizer", e8);
        }
    }

    private <T, S extends Collection<T>> S p(S s8) {
        int iU = u();
        if (iU < 0) {
            return null;
        }
        if (iU != 0) {
            int iU2 = u();
            if (iU < 0) {
                return null;
            }
            if (iU2 == 1) {
                while (iU > 0) {
                    s8.add(H());
                    iU--;
                }
            } else if (iU2 == 2) {
                while (iU > 0) {
                    s8.add(z());
                    iU--;
                }
            } else if (iU2 == 3) {
                while (iU > 0) {
                    s8.add(B());
                    iU--;
                }
            } else if (iU2 == 4) {
                while (iU > 0) {
                    s8.add(D());
                    iU--;
                }
            } else if (iU2 == 5) {
                while (iU > 0) {
                    s8.add(F());
                    iU--;
                }
            }
        }
        return s8;
    }

    public <T extends Parcelable> T A(T t8, int i8) {
        return !q(i8) ? t8 : (T) z();
    }

    protected Serializable B() {
        String strD = D();
        if (strD == null) {
            return null;
        }
        try {
            return (Serializable) new C0047a(new ByteArrayInputStream(l())).readObject();
        } catch (IOException e8) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + strD + ")", e8);
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + strD + ")", e9);
        }
    }

    public <T> Set<T> C(Set<T> set, int i8) {
        return !q(i8) ? set : (Set) p(new m.b());
    }

    protected abstract String D();

    public String E(String str, int i8) {
        return !q(i8) ? str : D();
    }

    protected abstract IBinder F();

    public IBinder G(IBinder iBinder, int i8) {
        return !q(i8) ? iBinder : F();
    }

    protected <T extends i0.b> T H() {
        String strD = D();
        if (strD == null) {
            return null;
        }
        return (T) t(strD, b());
    }

    public <T extends i0.b> T I(T t8, int i8) {
        return !q(i8) ? t8 : (T) H();
    }

    protected abstract void J(int i8);

    public void K(boolean z8, boolean z9) {
    }

    protected abstract void L(boolean z8);

    public void M(boolean z8, int i8) {
        J(i8);
        L(z8);
    }

    protected abstract void N(Bundle bundle);

    public void O(Bundle bundle, int i8) {
        J(i8);
        N(bundle);
    }

    protected abstract void P(byte[] bArr);

    public void Q(byte[] bArr, int i8) {
        J(i8);
        P(bArr);
    }

    protected abstract void R(CharSequence charSequence);

    public void S(CharSequence charSequence, int i8) {
        J(i8);
        R(charSequence);
    }

    protected abstract void V(float f8);

    public void W(float f8, int i8) {
        J(i8);
        V(f8);
    }

    protected abstract void X(int i8);

    public void Y(int i8, int i9) {
        J(i9);
        X(i8);
    }

    public <T> void Z(List<T> list, int i8) throws IllegalArgumentException {
        U(list, i8);
    }

    protected abstract void a();

    protected abstract void a0(long j8);

    protected abstract a b();

    public void b0(long j8, int i8) {
        J(i8);
        a0(j8);
    }

    protected abstract void c0(Parcelable parcelable);

    public void d0(Parcelable parcelable, int i8) {
        J(i8);
        c0(parcelable);
    }

    public <T> void f0(Set<T> set, int i8) throws IllegalArgumentException {
        U(set, i8);
    }

    public boolean g() {
        return false;
    }

    protected abstract void g0(String str);

    protected abstract boolean h();

    public void h0(String str, int i8) {
        J(i8);
        g0(str);
    }

    public boolean i(boolean z8, int i8) {
        return !q(i8) ? z8 : h();
    }

    protected abstract void i0(IBinder iBinder);

    protected abstract Bundle j();

    public void j0(IBinder iBinder, int i8) {
        J(i8);
        i0(iBinder);
    }

    public Bundle k(Bundle bundle, int i8) {
        return !q(i8) ? bundle : j();
    }

    protected <T extends i0.b> void k0(T t8, a aVar) throws IllegalArgumentException {
        try {
            f(t8.getClass()).invoke(null, t8, aVar);
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e8);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e10);
        } catch (InvocationTargetException e11) {
            if (!(e11.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e11);
            }
            throw ((RuntimeException) e11.getCause());
        }
    }

    protected abstract byte[] l();

    protected void l0(i0.b bVar) throws IllegalArgumentException {
        if (bVar == null) {
            g0(null);
            return;
        }
        n0(bVar);
        a aVarB = b();
        k0(bVar, aVarB);
        aVarB.a();
    }

    public byte[] m(byte[] bArr, int i8) {
        return !q(i8) ? bArr : l();
    }

    public void m0(i0.b bVar, int i8) throws IllegalArgumentException {
        J(i8);
        l0(bVar);
    }

    protected abstract CharSequence n();

    public CharSequence o(CharSequence charSequence, int i8) {
        return !q(i8) ? charSequence : n();
    }

    protected abstract boolean q(int i8);

    protected abstract float r();

    public float s(float f8, int i8) {
        return !q(i8) ? f8 : r();
    }

    protected <T extends i0.b> T t(String str, a aVar) {
        try {
            return (T) d(str).invoke(null, aVar);
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e8);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e9);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e10);
        } catch (InvocationTargetException e11) {
            if (e11.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e11.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e11);
        }
    }

    protected abstract int u();

    public int v(int i8, int i9) {
        return !q(i9) ? i8 : u();
    }

    public <T> List<T> w(List<T> list, int i8) {
        return !q(i8) ? list : (List) p(new ArrayList());
    }

    protected abstract long x();

    public long y(long j8, int i8) {
        return !q(i8) ? j8 : x();
    }

    protected abstract <T extends Parcelable> T z();
}
