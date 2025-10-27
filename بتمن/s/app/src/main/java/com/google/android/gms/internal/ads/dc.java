package com.google.android.gms.internal.ads;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
class dc<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: g, reason: collision with root package name */
    private final int f6557g;

    /* renamed from: h, reason: collision with root package name */
    private List<kc> f6558h;

    /* renamed from: i, reason: collision with root package name */
    private Map<K, V> f6559i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6560j;

    /* renamed from: k, reason: collision with root package name */
    private volatile mc f6561k;

    /* renamed from: l, reason: collision with root package name */
    private Map<K, V> f6562l;

    /* renamed from: m, reason: collision with root package name */
    private volatile gc f6563m;

    private dc(int i8) {
        this.f6557g = i8;
        this.f6558h = Collections.emptyList();
        this.f6559i = Collections.emptyMap();
        this.f6562l = Collections.emptyMap();
    }

    /* synthetic */ dc(int i8, ec ecVar) {
        this(i8);
    }

    private final int b(K k8) {
        int size = this.f6558h.size() - 1;
        if (size >= 0) {
            int iCompareTo = k8.compareTo((Comparable) this.f6558h.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i8 = 0;
        while (i8 <= size) {
            int i9 = (i8 + size) / 2;
            int iCompareTo2 = k8.compareTo((Comparable) this.f6558h.get(i9).getKey());
            if (iCompareTo2 < 0) {
                size = i9 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i9;
                }
                i8 = i9 + 1;
            }
        }
        return -(i8 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (this.f6560j) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> k() {
        j();
        if (this.f6559i.isEmpty() && !(this.f6559i instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6559i = treeMap;
            this.f6562l = treeMap.descendingMap();
        }
        return (SortedMap) this.f6559i;
    }

    static <FieldDescriptorType extends zzbbi<FieldDescriptorType>> dc<FieldDescriptorType, Object> n(int i8) {
        return new ec(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V p(int i8) {
        j();
        V v8 = (V) this.f6558h.remove(i8).getValue();
        if (!this.f6559i.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = k().entrySet().iterator();
            this.f6558h.add(new kc(this, it.next()));
            it.remove();
        }
        return v8;
    }

    public final boolean a() {
        return this.f6560j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.f6558h.isEmpty()) {
            this.f6558h.clear();
        }
        if (this.f6559i.isEmpty()) {
            return;
        }
        this.f6559i.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return b(comparable) >= 0 || this.f6559i.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final V put(K k8, V v8) {
        j();
        int iB = b(k8);
        if (iB >= 0) {
            return (V) this.f6558h.get(iB).setValue(v8);
        }
        j();
        if (this.f6558h.isEmpty() && !(this.f6558h instanceof ArrayList)) {
            this.f6558h = new ArrayList(this.f6557g);
        }
        int i8 = -(iB + 1);
        if (i8 >= this.f6557g) {
            return k().put(k8, v8);
        }
        int size = this.f6558h.size();
        int i9 = this.f6557g;
        if (size == i9) {
            kc kcVarRemove = this.f6558h.remove(i9 - 1);
            k().put((Comparable) kcVarRemove.getKey(), kcVarRemove.getValue());
        }
        this.f6558h.add(i8, new kc(this, k8, v8));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f6561k == null) {
            this.f6561k = new mc(this, null);
        }
        return this.f6561k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc)) {
            return super.equals(obj);
        }
        dc dcVar = (dc) obj;
        int size = size();
        if (size != dcVar.size()) {
            return false;
        }
        int iG = g();
        if (iG != dcVar.g()) {
            return entrySet().equals(dcVar.entrySet());
        }
        for (int i8 = 0; i8 < iG; i8++) {
            if (!o(i8).equals(dcVar.o(i8))) {
                return false;
            }
        }
        if (iG != size) {
            return this.f6559i.equals(dcVar.f6559i);
        }
        return true;
    }

    public void f() {
        if (this.f6560j) {
            return;
        }
        this.f6559i = this.f6559i.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6559i);
        this.f6562l = this.f6562l.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6562l);
        this.f6560j = true;
    }

    public final int g() {
        return this.f6558h.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iB = b(comparable);
        return iB >= 0 ? (V) this.f6558h.get(iB).getValue() : this.f6559i.get(comparable);
    }

    public final Iterable<Map.Entry<K, V>> h() {
        return this.f6559i.isEmpty() ? hc.a() : this.f6559i.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iG = g();
        int iHashCode = 0;
        for (int i8 = 0; i8 < iG; i8++) {
            iHashCode += this.f6558h.get(i8).hashCode();
        }
        return this.f6559i.size() > 0 ? iHashCode + this.f6559i.hashCode() : iHashCode;
    }

    final Set<Map.Entry<K, V>> i() {
        if (this.f6563m == null) {
            this.f6563m = new gc(this, null);
        }
        return this.f6563m;
    }

    public final Map.Entry<K, V> o(int i8) {
        return this.f6558h.get(i8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int iB = b(comparable);
        if (iB >= 0) {
            return p(iB);
        }
        if (this.f6559i.isEmpty()) {
            return null;
        }
        return this.f6559i.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f6558h.size() + this.f6559i.size();
    }
}
