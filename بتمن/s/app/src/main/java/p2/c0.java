package p2;

import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f15803a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f15804b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c, reason: collision with root package name */
    private int f15805c = Integer.MIN_VALUE;

    public void a(int i8) {
        synchronized (this.f15803a) {
            this.f15804b.add(Integer.valueOf(i8));
            this.f15805c = Math.max(this.f15805c, i8);
        }
    }

    public void b(int i8) {
        synchronized (this.f15803a) {
            this.f15804b.remove(Integer.valueOf(i8));
            this.f15805c = this.f15804b.isEmpty() ? Integer.MIN_VALUE : ((Integer) m0.j(this.f15804b.peek())).intValue();
            this.f15803a.notifyAll();
        }
    }
}
