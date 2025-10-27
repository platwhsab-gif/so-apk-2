package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: g, reason: collision with root package name */
    private final Uri f3409g;

    /* renamed from: h, reason: collision with root package name */
    private final ContentResolver f3410h;

    /* renamed from: i, reason: collision with root package name */
    private T f3411i;

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f3410h = contentResolver;
        this.f3409g = uri;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        T t8 = this.f3411i;
        if (t8 != null) {
            try {
                c(t8);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(T t8) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract T d(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public final void f(Priority priority, DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            T tD = d(this.f3409g, this.f3410h);
            this.f3411i = tD;
            dataCallback.d(tD);
        } catch (FileNotFoundException e8) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e8);
            }
            dataCallback.c(e8);
        }
    }
}
