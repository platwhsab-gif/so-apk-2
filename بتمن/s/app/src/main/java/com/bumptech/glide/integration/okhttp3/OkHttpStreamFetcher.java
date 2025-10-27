package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d;
import okhttp3.e;
import okhttp3.z;

/* loaded from: classes.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, e {

    /* renamed from: g, reason: collision with root package name */
    private final d.a f3359g;

    /* renamed from: h, reason: collision with root package name */
    private final GlideUrl f3360h;

    /* renamed from: i, reason: collision with root package name */
    private InputStream f3361i;

    /* renamed from: j, reason: collision with root package name */
    private c0 f3362j;

    /* renamed from: k, reason: collision with root package name */
    private DataFetcher.DataCallback<? super InputStream> f3363k;

    /* renamed from: l, reason: collision with root package name */
    private volatile d f3364l;

    public OkHttpStreamFetcher(d.a aVar, GlideUrl glideUrl) {
        this.f3359g = aVar;
        this.f3360h = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        try {
            InputStream inputStream = this.f3361i;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        c0 c0Var = this.f3362j;
        if (c0Var != null) {
            c0Var.close();
        }
        this.f3363k = null;
    }

    @Override // okhttp3.e
    public void c(d dVar, b0 b0Var) {
        this.f3362j = b0Var.a();
        if (!b0Var.r()) {
            this.f3363k.c(new HttpException(b0Var.t(), b0Var.e()));
            return;
        }
        InputStream inputStreamB = ContentLengthInputStream.b(this.f3362j.a(), ((c0) Preconditions.d(this.f3362j)).f());
        this.f3361i = inputStreamB;
        this.f3363k.d(inputStreamB);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        d dVar = this.f3364l;
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // okhttp3.e
    public void d(d dVar, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f3363k.c(iOException);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource e() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void f(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) {
        z.a aVarH = new z.a().h(this.f3360h.h());
        for (Map.Entry<String, String> entry : this.f3360h.e().entrySet()) {
            aVarH.a(entry.getKey(), entry.getValue());
        }
        z zVarB = aVarH.b();
        this.f3363k = dataCallback;
        this.f3364l = this.f3359g.c(zVarB);
        this.f3364l.l(this);
    }
}
