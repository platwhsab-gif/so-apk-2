package u1;

import android.util.SparseArray;

/* loaded from: classes.dex */
final class u0<V> {

    /* renamed from: c, reason: collision with root package name */
    private final p2.h<V> f17012c;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f17011b = new SparseArray<>();

    /* renamed from: a, reason: collision with root package name */
    private int f17010a = -1;

    public u0(p2.h<V> hVar) {
        this.f17012c = hVar;
    }

    public void a(int i8, V v8) {
        if (this.f17010a == -1) {
            p2.a.f(this.f17011b.size() == 0);
            this.f17010a = 0;
        }
        if (this.f17011b.size() > 0) {
            SparseArray<V> sparseArray = this.f17011b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            p2.a.a(i8 >= iKeyAt);
            if (iKeyAt == i8) {
                p2.h<V> hVar = this.f17012c;
                SparseArray<V> sparseArray2 = this.f17011b;
                hVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f17011b.append(i8, v8);
    }

    public void b() {
        for (int i8 = 0; i8 < this.f17011b.size(); i8++) {
            this.f17012c.accept(this.f17011b.valueAt(i8));
        }
        this.f17010a = -1;
        this.f17011b.clear();
    }

    public void c(int i8) {
        for (int size = this.f17011b.size() - 1; size >= 0 && i8 < this.f17011b.keyAt(size); size--) {
            this.f17012c.accept(this.f17011b.valueAt(size));
            this.f17011b.removeAt(size);
        }
        this.f17010a = this.f17011b.size() > 0 ? Math.min(this.f17010a, this.f17011b.size() - 1) : -1;
    }

    public void d(int i8) {
        int i9 = 0;
        while (i9 < this.f17011b.size() - 1) {
            int i10 = i9 + 1;
            if (i8 < this.f17011b.keyAt(i10)) {
                return;
            }
            this.f17012c.accept(this.f17011b.valueAt(i9));
            this.f17011b.removeAt(i9);
            int i11 = this.f17010a;
            if (i11 > 0) {
                this.f17010a = i11 - 1;
            }
            i9 = i10;
        }
    }

    public V e(int i8) {
        if (this.f17010a == -1) {
            this.f17010a = 0;
        }
        while (true) {
            int i9 = this.f17010a;
            if (i9 <= 0 || i8 >= this.f17011b.keyAt(i9)) {
                break;
            }
            this.f17010a--;
        }
        while (this.f17010a < this.f17011b.size() - 1 && i8 >= this.f17011b.keyAt(this.f17010a + 1)) {
            this.f17010a++;
        }
        return this.f17011b.valueAt(this.f17010a);
    }

    public V f() {
        return this.f17011b.valueAt(r0.size() - 1);
    }

    public boolean g() {
        return this.f17011b.size() == 0;
    }
}
