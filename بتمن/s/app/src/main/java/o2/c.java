package o2;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class c extends g {

    /* renamed from: e, reason: collision with root package name */
    private final AssetManager f15146e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f15147f;

    /* renamed from: g, reason: collision with root package name */
    private InputStream f15148g;

    /* renamed from: h, reason: collision with root package name */
    private long f15149h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f15150i;

    public static final class a extends m {
        public a(Throwable th, int i8) {
            super(th, i8);
        }
    }

    public c(Context context) {
        super(false);
        this.f15146e = context.getAssets();
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15147f;
    }

    @Override // o2.l
    public void close() throws a {
        this.f15147f = null;
        try {
            try {
                InputStream inputStream = this.f15148g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e8) {
                throw new a(e8, 2000);
            }
        } finally {
            this.f15148g = null;
            if (this.f15150i) {
                this.f15150i = false;
                p();
            }
        }
    }

    @Override // o2.l
    public long j(p pVar) throws a {
        try {
            Uri uri = pVar.f15246a;
            this.f15147f = uri;
            String strSubstring = (String) p2.a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            q(pVar);
            InputStream inputStreamOpen = this.f15146e.open(strSubstring, 1);
            this.f15148g = inputStreamOpen;
            if (inputStreamOpen.skip(pVar.f15252g) < pVar.f15252g) {
                throw new a(null, 2008);
            }
            long j8 = pVar.f15253h;
            if (j8 != -1) {
                this.f15149h = j8;
            } else {
                long jAvailable = this.f15148g.available();
                this.f15149h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f15149h = -1L;
                }
            }
            this.f15150i = true;
            r(pVar);
            return this.f15149h;
        } catch (a e8) {
            throw e8;
        } catch (IOException e9) {
            throw new a(e9, e9 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f15149h;
        if (j8 == 0) {
            return -1;
        }
        if (j8 != -1) {
            try {
                i9 = (int) Math.min(j8, i9);
            } catch (IOException e8) {
                throw new a(e8, 2000);
            }
        }
        int i10 = ((InputStream) p2.m0.j(this.f15148g)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        long j9 = this.f15149h;
        if (j9 != -1) {
            this.f15149h = j9 - i10;
        }
        o(i10);
        return i10;
    }
}
