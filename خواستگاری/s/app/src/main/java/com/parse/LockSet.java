package com.parse;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
class LockSet {
    private final Set<Lock> locks = new TreeSet(new Comparator<Lock>() { // from class: com.parse.LockSet.1
        @Override // java.util.Comparator
        public int compare(Lock lhs, Lock rhs) {
            Long lhsId = LockSet.getStableId(lhs);
            Long rhsId = LockSet.getStableId(rhs);
            return lhsId.compareTo(rhsId);
        }
    });
    private static WeakHashMap<Lock, Long> stableIds = new WeakHashMap<>();
    private static long nextStableId = 0;

    public LockSet(Collection<Lock> locks) {
        this.locks.addAll(locks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long getStableId(Lock lock) {
        Long lValueOf;
        synchronized (stableIds) {
            if (stableIds.containsKey(lock)) {
                lValueOf = stableIds.get(lock);
            } else {
                long id = nextStableId;
                nextStableId = 1 + id;
                stableIds.put(lock, Long.valueOf(id));
                lValueOf = Long.valueOf(id);
            }
        }
        return lValueOf;
    }

    public void lock() {
        for (Lock l : this.locks) {
            l.lock();
        }
    }

    public void unlock() {
        for (Lock l : this.locks) {
            l.unlock();
        }
    }
}
