package a1;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class i implements r {

    /* renamed from: n, reason: collision with root package name */
    private static final int[] f163n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};

    /* renamed from: o, reason: collision with root package name */
    private static final a f164o = new a(new a.InterfaceC0004a() { // from class: a1.h
        @Override // a1.i.a.InterfaceC0004a
        public final Constructor a() {
            return i.f();
        }
    });

    /* renamed from: p, reason: collision with root package name */
    private static final a f165p = new a(new a.InterfaceC0004a() { // from class: a1.g
        @Override // a1.i.a.InterfaceC0004a
        public final Constructor a() {
            return i.g();
        }
    });

    /* renamed from: b, reason: collision with root package name */
    private boolean f166b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f167c;

    /* renamed from: d, reason: collision with root package name */
    private int f168d;

    /* renamed from: e, reason: collision with root package name */
    private int f169e;

    /* renamed from: f, reason: collision with root package name */
    private int f170f;

    /* renamed from: g, reason: collision with root package name */
    private int f171g;

    /* renamed from: h, reason: collision with root package name */
    private int f172h;

    /* renamed from: i, reason: collision with root package name */
    private int f173i;

    /* renamed from: j, reason: collision with root package name */
    private int f174j;

    /* renamed from: l, reason: collision with root package name */
    private int f176l;

    /* renamed from: k, reason: collision with root package name */
    private int f175k = 1;

    /* renamed from: m, reason: collision with root package name */
    private int f177m = 112800;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final InterfaceC0004a f178a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f179b = new AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        private Constructor<? extends l> f180c;

        /* renamed from: a1.i$a$a, reason: collision with other inner class name */
        public interface InterfaceC0004a {
            Constructor<? extends l> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0004a interfaceC0004a) {
            this.f178a = interfaceC0004a;
        }

        private Constructor<? extends l> b() {
            synchronized (this.f179b) {
                if (this.f179b.get()) {
                    return this.f180c;
                }
                try {
                    return this.f178a.a();
                } catch (ClassNotFoundException unused) {
                    this.f179b.set(true);
                    return this.f180c;
                } catch (Exception e8) {
                    throw new RuntimeException("Error instantiating extension", e8);
                }
            }
        }

        public l a(Object... objArr) {
            Constructor<? extends l> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e8) {
                throw new IllegalStateException("Unexpected error creating extractor", e8);
            }
        }
    }

    private void e(int i8, List<l> list) {
        l bVar;
        switch (i8) {
            case 0:
                bVar = new k1.b();
                break;
            case 1:
                bVar = new k1.e();
                break;
            case 2:
                bVar = new k1.h((this.f167c ? 2 : 0) | this.f168d | (this.f166b ? 1 : 0));
                break;
            case 3:
                bVar = new b1.b((this.f167c ? 2 : 0) | this.f169e | (this.f166b ? 1 : 0));
                break;
            case 4:
                bVar = f164o.a(Integer.valueOf(this.f170f));
                if (bVar == null) {
                    bVar = new d1.d(this.f170f);
                    break;
                }
                break;
            case 5:
                bVar = new e1.c();
                break;
            case 6:
                bVar = new g1.e(this.f171g);
                break;
            case 7:
                bVar = new h1.f((this.f167c ? 2 : 0) | this.f174j | (this.f166b ? 1 : 0));
                break;
            case 8:
                list.add(new i1.g(this.f173i));
                bVar = new i1.k(this.f172h);
                break;
            case 9:
                bVar = new j1.d();
                break;
            case 10:
                bVar = new k1.a0();
                break;
            case 11:
                bVar = new k1.h0(this.f175k, this.f176l, this.f177m);
                break;
            case 12:
                bVar = new l1.b();
                break;
            case 13:
            default:
                return;
            case 14:
                bVar = new f1.a();
                break;
            case 15:
                bVar = f165p.a(new Object[0]);
                if (bVar == null) {
                    return;
                }
                break;
            case 16:
                bVar = new c1.b();
                break;
        }
        list.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends l> f() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(l.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends l> g() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(l.class).getConstructor(new Class[0]);
    }

    @Override // a1.r
    public synchronized l[] a() {
        return b(Uri.EMPTY, new HashMap());
    }

    @Override // a1.r
    public synchronized l[] b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr = f163n;
        arrayList = new ArrayList(iArr.length);
        int iB = p2.k.b(map);
        if (iB != -1) {
            e(iB, arrayList);
        }
        int iC = p2.k.c(uri);
        if (iC != -1 && iC != iB) {
            e(iC, arrayList);
        }
        for (int i8 : iArr) {
            if (i8 != iB && i8 != iC) {
                e(i8, arrayList);
            }
        }
        return (l[]) arrayList.toArray(new l[arrayList.size()]);
    }
}
