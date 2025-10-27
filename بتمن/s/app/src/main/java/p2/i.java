package p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class i<E> implements Iterable<E> {

    /* renamed from: g, reason: collision with root package name */
    private final Object f15834g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private final Map<E, Integer> f15835h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Set<E> f15836i = Collections.emptySet();

    /* renamed from: j, reason: collision with root package name */
    private List<E> f15837j = Collections.emptyList();

    public void a(E e8) {
        synchronized (this.f15834g) {
            ArrayList arrayList = new ArrayList(this.f15837j);
            arrayList.add(e8);
            this.f15837j = Collections.unmodifiableList(arrayList);
            Integer num = this.f15835h.get(e8);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f15836i);
                hashSet.add(e8);
                this.f15836i = Collections.unmodifiableSet(hashSet);
            }
            this.f15835h.put(e8, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        }
    }

    public int b(E e8) {
        int iIntValue;
        synchronized (this.f15834g) {
            iIntValue = this.f15835h.containsKey(e8) ? this.f15835h.get(e8).intValue() : 0;
        }
        return iIntValue;
    }

    public void c(E e8) {
        synchronized (this.f15834g) {
            Integer num = this.f15835h.get(e8);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f15837j);
            arrayList.remove(e8);
            this.f15837j = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f15835h.remove(e8);
                HashSet hashSet = new HashSet(this.f15836i);
                hashSet.remove(e8);
                this.f15836i = Collections.unmodifiableSet(hashSet);
            } else {
                this.f15835h.put(e8, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public Set<E> h() {
        Set<E> set;
        synchronized (this.f15834g) {
            set = this.f15836i;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f15834g) {
            it = this.f15837j.iterator();
        }
        return it;
    }
}
