package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.ExifOrientationStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: g, reason: collision with root package name */
    private final Uri f3415g;

    /* renamed from: h, reason: collision with root package name */
    private final c f3416h;

    /* renamed from: i, reason: collision with root package name */
    private InputStream f3417i;

    static class a implements com.bumptech.glide.load.data.mediastore.b {

        /* renamed from: b, reason: collision with root package name */
        private static final String[] f3418b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f3419a;

        a(ContentResolver contentResolver) {
            this.f3419a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.b
        public Cursor a(Uri uri) {
            return this.f3419a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3418b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class b implements com.bumptech.glide.load.data.mediastore.b {

        /* renamed from: b, reason: collision with root package name */
        private static final String[] f3420b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f3421a;

        b(ContentResolver contentResolver) {
            this.f3421a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.b
        public Cursor a(Uri uri) {
            return this.f3421a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3420b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    ThumbFetcher(Uri uri, c cVar) {
        this.f3415g = uri;
        this.f3416h = cVar;
    }

    private static ThumbFetcher c(Context context, Uri uri, com.bumptech.glide.load.data.mediastore.b bVar) {
        return new ThumbFetcher(uri, new c(Glide.c(context).j().g(), bVar, Glide.c(context).e(), context.getContentResolver()));
    }

    public static ThumbFetcher d(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static ThumbFetcher g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws Throwable {
        InputStream inputStreamD = this.f3416h.d(this.f3415g);
        int iA = inputStreamD != null ? this.f3416h.a(this.f3415g) : -1;
        return iA != -1 ? new ExifOrientationStream(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        InputStream inputStream = this.f3417i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource e() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void f(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.f3417i = inputStreamH;
            dataCallback.d(inputStreamH);
        } catch (FileNotFoundException e8) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e8);
            }
            dataCallback.c(e8);
        }
    }
}
