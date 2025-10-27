package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

/* loaded from: classes.dex */
public final class InternalCacheDiskCacheFactory extends DiskLruCacheFactory {

    class a implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f3551a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3552b;

        a(Context context, String str) {
            this.f3551a = context;
            this.f3552b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            File cacheDir = this.f3551a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f3552b != null ? new File(cacheDir, this.f3552b) : cacheDir;
        }
    }

    public InternalCacheDiskCacheFactory(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public InternalCacheDiskCacheFactory(Context context, String str, long j8) {
        super(new a(context, str), j8);
    }
}
