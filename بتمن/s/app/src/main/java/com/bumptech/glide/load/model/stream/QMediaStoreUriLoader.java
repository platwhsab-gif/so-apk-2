package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3839a;

    /* renamed from: b, reason: collision with root package name */
    private final ModelLoader<File, DataT> f3840b;

    /* renamed from: c, reason: collision with root package name */
    private final ModelLoader<Uri, DataT> f3841c;

    /* renamed from: d, reason: collision with root package name */
    private final Class<DataT> f3842d;

    public static final class FileDescriptorFactory extends a<ParcelFileDescriptor> {
        public FileDescriptorFactory(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class InputStreamFactory extends a<InputStream> {
        public InputStreamFactory(Context context) {
            super(context, InputStream.class);
        }
    }

    private static abstract class a<DataT> implements ModelLoaderFactory<Uri, DataT> {

        /* renamed from: a, reason: collision with root package name */
        private final Context f3843a;

        /* renamed from: b, reason: collision with root package name */
        private final Class<DataT> f3844b;

        a(Context context, Class<DataT> cls) {
            this.f3843a = context;
            this.f3844b = cls;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public final void a() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public final ModelLoader<Uri, DataT> c(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new QMediaStoreUriLoader(this.f3843a, multiModelLoaderFactory.d(File.class, this.f3844b), multiModelLoaderFactory.d(Uri.class, this.f3844b), this.f3844b);
        }
    }

    private static final class b<DataT> implements DataFetcher<DataT> {

        /* renamed from: q, reason: collision with root package name */
        private static final String[] f3845q = {"_data"};

        /* renamed from: g, reason: collision with root package name */
        private final Context f3846g;

        /* renamed from: h, reason: collision with root package name */
        private final ModelLoader<File, DataT> f3847h;

        /* renamed from: i, reason: collision with root package name */
        private final ModelLoader<Uri, DataT> f3848i;

        /* renamed from: j, reason: collision with root package name */
        private final Uri f3849j;

        /* renamed from: k, reason: collision with root package name */
        private final int f3850k;

        /* renamed from: l, reason: collision with root package name */
        private final int f3851l;

        /* renamed from: m, reason: collision with root package name */
        private final Options f3852m;

        /* renamed from: n, reason: collision with root package name */
        private final Class<DataT> f3853n;

        /* renamed from: o, reason: collision with root package name */
        private volatile boolean f3854o;

        /* renamed from: p, reason: collision with root package name */
        private volatile DataFetcher<DataT> f3855p;

        b(Context context, ModelLoader<File, DataT> modelLoader, ModelLoader<Uri, DataT> modelLoader2, Uri uri, int i8, int i9, Options options, Class<DataT> cls) {
            this.f3846g = context.getApplicationContext();
            this.f3847h = modelLoader;
            this.f3848i = modelLoader2;
            this.f3849j = uri;
            this.f3850k = i8;
            this.f3851l = i9;
            this.f3852m = options;
            this.f3853n = cls;
        }

        private ModelLoader.LoadData<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f3847h.b(h(this.f3849j), this.f3850k, this.f3851l, this.f3852m);
            }
            return this.f3848i.b(g() ? MediaStore.setRequireOriginal(this.f3849j) : this.f3849j, this.f3850k, this.f3851l, this.f3852m);
        }

        private DataFetcher<DataT> d() throws FileNotFoundException {
            ModelLoader.LoadData<DataT> loadDataC = c();
            if (loadDataC != null) {
                return loadDataC.f3789c;
            }
            return null;
        }

        private boolean g() {
            return this.f3846g.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f3846g.getContentResolver().query(uri, f3845q, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class<DataT> a() {
            return this.f3853n;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            DataFetcher<DataT> dataFetcher = this.f3855p;
            if (dataFetcher != null) {
                dataFetcher.b();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f3854o = true;
            DataFetcher<DataT> dataFetcher = this.f3855p;
            if (dataFetcher != null) {
                dataFetcher.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource e() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void f(Priority priority, DataFetcher.DataCallback<? super DataT> dataCallback) {
            try {
                DataFetcher<DataT> dataFetcherD = d();
                if (dataFetcherD == null) {
                    dataCallback.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f3849j));
                    return;
                }
                this.f3855p = dataFetcherD;
                if (this.f3854o) {
                    cancel();
                } else {
                    dataFetcherD.f(priority, dataCallback);
                }
            } catch (FileNotFoundException e8) {
                dataCallback.c(e8);
            }
        }
    }

    QMediaStoreUriLoader(Context context, ModelLoader<File, DataT> modelLoader, ModelLoader<Uri, DataT> modelLoader2, Class<DataT> cls) {
        this.f3839a = context.getApplicationContext();
        this.f3840b = modelLoader;
        this.f3841c = modelLoader2;
        this.f3842d = cls;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.LoadData<DataT> b(Uri uri, int i8, int i9, Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(uri), new b(this.f3839a, this.f3840b, this.f3841c, uri, i8, i9, options, this.f3842d));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && MediaStoreUtil.b(uri);
    }
}
