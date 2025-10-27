package androidx.media;

import android.media.VolumeProvider;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private final int f2499a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2500b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2501c;

    /* renamed from: d, reason: collision with root package name */
    private int f2502d;

    /* renamed from: e, reason: collision with root package name */
    private d f2503e;

    /* renamed from: f, reason: collision with root package name */
    private VolumeProvider f2504f;

    class a extends VolumeProvider {
        a(int i8, int i9, int i10, String str) {
            super(i8, i9, i10, str);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i8) {
            i.this.e(i8);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i8) {
            i.this.f(i8);
        }
    }

    class b extends VolumeProvider {
        b(int i8, int i9, int i10) {
            super(i8, i9, i10);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i8) {
            i.this.e(i8);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i8) {
            i.this.f(i8);
        }
    }

    private static class c {
        static void a(VolumeProvider volumeProvider, int i8) {
            volumeProvider.setCurrentVolume(i8);
        }
    }

    public static abstract class d {
        public abstract void a(i iVar);
    }

    public i(int i8, int i9, int i10) {
        this(i8, i9, i10, null);
    }

    public i(int i8, int i9, int i10, String str) {
        this.f2499a = i8;
        this.f2500b = i9;
        this.f2502d = i10;
        this.f2501c = str;
    }

    public final int a() {
        return this.f2502d;
    }

    public final int b() {
        return this.f2500b;
    }

    public final int c() {
        return this.f2499a;
    }

    public Object d() {
        VolumeProvider bVar;
        if (this.f2504f == null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 30) {
                bVar = new a(this.f2499a, this.f2500b, this.f2502d, this.f2501c);
            } else if (i8 >= 21) {
                bVar = new b(this.f2499a, this.f2500b, this.f2502d);
            }
            this.f2504f = bVar;
        }
        return this.f2504f;
    }

    public abstract void e(int i8);

    public abstract void f(int i8);

    public void g(d dVar) {
        this.f2503e = dVar;
    }

    public final void h(int i8) {
        this.f2502d = i8;
        if (Build.VERSION.SDK_INT >= 21) {
            c.a((VolumeProvider) d(), i8);
        }
        d dVar = this.f2503e;
        if (dVar != null) {
            dVar.a(this);
        }
    }
}
