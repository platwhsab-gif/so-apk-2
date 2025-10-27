package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: b, reason: collision with root package name */
    private final File f3547b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3548c;

    /* renamed from: e, reason: collision with root package name */
    private DiskLruCache f3550e;

    /* renamed from: d, reason: collision with root package name */
    private final a f3549d = new a();

    /* renamed from: a, reason: collision with root package name */
    private final SafeKeyGenerator f3546a = new SafeKeyGenerator();

    @Deprecated
    protected DiskLruCacheWrapper(File file, long j8) {
        this.f3547b = file;
        this.f3548c = j8;
    }

    public static DiskCache c(File file, long j8) {
        return new DiskLruCacheWrapper(file, j8);
    }

    private synchronized DiskLruCache d() throws IOException {
        if (this.f3550e == null) {
            this.f3550e = DiskLruCache.V(this.f3547b, 1, 1, this.f3548c);
        }
        return this.f3550e;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void a(Key key, DiskCache.Writer writer) {
        DiskLruCache diskLruCacheD;
        String strB = this.f3546a.b(key);
        this.f3549d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + key);
            }
            try {
                diskLruCacheD = d();
            } catch (IOException e8) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e8);
                }
            }
            if (diskLruCacheD.N(strB) != null) {
                return;
            }
            DiskLruCache.Editor editorK = diskLruCacheD.K(strB);
            if (editorK == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (writer.a(editorK.f(0))) {
                    editorK.e();
                }
                editorK.b();
            } catch (Throwable th) {
                editorK.b();
                throw th;
            }
        } finally {
            this.f3549d.b(strB);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public File b(Key key) {
        String strB = this.f3546a.b(key);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + key);
        }
        try {
            DiskLruCache.Value valueN = d().N(strB);
            if (valueN != null) {
                return valueN.a(0);
            }
            return null;
        } catch (IOException e8) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e8);
            return null;
        }
    }
}
