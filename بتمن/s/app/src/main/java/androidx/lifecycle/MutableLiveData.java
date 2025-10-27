package androidx.lifecycle;

/* loaded from: classes.dex */
public class MutableLiveData<T> extends LiveData<T> {
    public MutableLiveData() {
    }

    public MutableLiveData(T t8) {
        super(t8);
    }

    @Override // androidx.lifecycle.LiveData
    public void postValue(T t8) {
        super.postValue(t8);
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t8) {
        super.setValue(t8);
    }
}
