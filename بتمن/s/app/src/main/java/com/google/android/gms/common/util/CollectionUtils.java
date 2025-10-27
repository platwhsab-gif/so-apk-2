package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import m.a;
import m.b;

@KeepForSdk
/* loaded from: classes.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean a(Collection<?> collection) {
        if (collection == null) {
            return true;
        }
        return collection.isEmpty();
    }

    @KeepForSdk
    public static <K, V> Map<K, V> b(K k8, V v8, K k9, V v9, K k10, V v10) {
        Map mapF = f(3, false);
        mapF.put(k8, v8);
        mapF.put(k9, v9);
        mapF.put(k10, v10);
        return Collections.unmodifiableMap(mapF);
    }

    @KeepForSdk
    public static <K, V> Map<K, V> c(K[] kArr, V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Key and values array lengths not equal: ");
            sb.append(length);
            sb.append(" != ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length == 0) {
            return Collections.emptyMap();
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapF = f(length, false);
        for (int i8 = 0; i8 < kArr.length; i8++) {
            mapF.put(kArr[i8], vArr[i8]);
        }
        return Collections.unmodifiableMap(mapF);
    }

    @KeepForSdk
    @Deprecated
    public static <T> Set<T> d(T t8, T t9, T t10) {
        Set setG = g(3, false);
        setG.add(t8);
        setG.add(t9);
        setG.add(t10);
        return Collections.unmodifiableSet(setG);
    }

    @KeepForSdk
    @Deprecated
    public static <T> Set<T> e(T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.emptySet();
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t8 = tArr[0];
            T t9 = tArr[1];
            Set setG = g(2, false);
            setG.add(t8);
            setG.add(t9);
            return Collections.unmodifiableSet(setG);
        }
        if (length == 3) {
            return d(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setG2 = g(length, false);
            Collections.addAll(setG2, tArr);
            return Collections.unmodifiableSet(setG2);
        }
        T t10 = tArr[0];
        T t11 = tArr[1];
        T t12 = tArr[2];
        T t13 = tArr[3];
        Set setG3 = g(4, false);
        setG3.add(t10);
        setG3.add(t11);
        setG3.add(t12);
        setG3.add(t13);
        return Collections.unmodifiableSet(setG3);
    }

    private static <K, V> Map<K, V> f(int i8, boolean z8) {
        return i8 <= 256 ? new a(i8) : new HashMap(i8, 1.0f);
    }

    private static <T> Set<T> g(int i8, boolean z8) {
        return i8 <= (true != z8 ? 256 : 128) ? new b(i8) : new HashSet(i8, true != z8 ? 1.0f : 0.75f);
    }
}
