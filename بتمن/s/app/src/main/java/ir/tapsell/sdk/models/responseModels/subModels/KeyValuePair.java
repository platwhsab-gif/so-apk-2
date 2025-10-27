package ir.tapsell.sdk.models.responseModels.subModels;

import java.io.Serializable;

/* loaded from: classes.dex */
public class KeyValuePair<K, V> implements Serializable {
    private K first;
    private V second;

    public K getFirst() {
        return this.first;
    }

    public V getSecond() {
        return this.second;
    }

    public void setFirst(K k8) {
        this.first = k8;
    }

    public void setSecond(V v8) {
        this.second = v8;
    }
}
