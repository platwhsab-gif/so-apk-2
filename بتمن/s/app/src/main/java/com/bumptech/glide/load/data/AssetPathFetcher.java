package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: g, reason: collision with root package name */
    private final String f3385g;

    /* renamed from: h, reason: collision with root package name */
    private final AssetManager f3386h;

    /* renamed from: i, reason: collision with root package name */
    private T f3387i;

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f3386h = assetManager;
        this.f3385g = str;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        T t8 = this.f3387i;
        if (t8 == null) {
            return;
        }
        try {
            c(t8);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t8) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract T d(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void f(Priority priority, DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            T tD = d(this.f3386h, this.f3385g);
            this.f3387i = tD;
            dataCallback.d(tD);
        } catch (IOException e8) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e8);
            }
            dataCallback.c(e8);
        }
    }
}
