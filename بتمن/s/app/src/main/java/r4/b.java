package r4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import okhttp3.b0;
import okhttp3.w;
import okhttp3.z;
import v7.e;
import v7.l;
import v7.r;

/* loaded from: classes.dex */
public class b extends AsyncTask<Void, Void, a> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f16370a;

    /* renamed from: b, reason: collision with root package name */
    private Uri f16371b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f16372c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16373d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16374e;

    /* renamed from: f, reason: collision with root package name */
    private final p4.b f16375f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        Bitmap f16376a;

        /* renamed from: b, reason: collision with root package name */
        q4.b f16377b;

        /* renamed from: c, reason: collision with root package name */
        Exception f16378c;

        public a(Bitmap bitmap, q4.b bVar) {
            this.f16376a = bitmap;
            this.f16377b = bVar;
        }

        public a(Exception exc) {
            this.f16378c = exc;
        }
    }

    public b(Context context, Uri uri, Uri uri2, int i8, int i9, p4.b bVar) {
        this.f16370a = new WeakReference<>(context);
        this.f16371b = uri;
        this.f16372c = uri2;
        this.f16373d = i8;
        this.f16374e = i9;
        this.f16375f = bVar;
    }

    private boolean a(Bitmap bitmap, BitmapFactory.Options options) {
        if ((bitmap != null ? bitmap.getByteCount() : 0) <= 104857600) {
            return false;
        }
        options.inSampleSize *= 2;
        return true;
    }

    private void c(Uri uri, Uri uri2) throws Throwable {
        Closeable closeable;
        b0 b0Var;
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        Context context = this.f16370a.get();
        if (context == null) {
            throw new NullPointerException("Context is null");
        }
        w wVarA = o4.a.f15404b.a();
        e eVar = null;
        try {
            b0 b0VarE = wVarA.c(new z.a().h(uri.toString()).b()).e();
            try {
                e eVarR = b0VarE.a().r();
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri2);
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    r rVarD = l.d(outputStreamOpenOutputStream);
                    eVarR.O(rVarD);
                    s4.a.c(eVarR);
                    s4.a.c(rVarD);
                    s4.a.c(b0VarE.a());
                    wVarA.m().a();
                    this.f16371b = this.f16372c;
                } catch (Throwable th) {
                    th = th;
                    b0Var = b0VarE;
                    closeable = null;
                    eVar = eVarR;
                    s4.a.c(eVar);
                    s4.a.c(closeable);
                    if (b0Var != null) {
                        s4.a.c(b0Var.a());
                    }
                    wVarA.m().a();
                    this.f16371b = this.f16372c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                b0Var = b0VarE;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            b0Var = null;
        }
    }

    private void e() throws IOException, NullPointerException {
        String scheme = this.f16371b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                c(this.f16371b, this.f16372c);
                return;
            } catch (IOException | NullPointerException e8) {
                Log.e("BitmapWorkerTask", "Downloading failed", e8);
                throw e8;
            }
        }
        if ("file".equals(scheme) || "content".equals(scheme)) {
            return;
        }
        Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
        throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a doInBackground(Void... voidArr) {
        InputStream inputStreamOpenInputStream;
        Context context = this.f16370a.get();
        if (context == null) {
            return new a(new NullPointerException("context is null"));
        }
        if (this.f16371b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            e();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inSampleSize = s4.a.a(options, this.f16373d, this.f16374e);
            boolean z8 = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z8) {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(this.f16371b);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    } finally {
                        s4.a.c(inputStreamOpenInputStream);
                    }
                } catch (IOException e8) {
                    Log.e("BitmapWorkerTask", "doInBackground: ImageDecoder.createSource: ", e8);
                    return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f16371b + "]", e8));
                } catch (OutOfMemoryError e9) {
                    Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e9);
                    options.inSampleSize *= 2;
                }
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f16371b + "]"));
                }
                s4.a.c(inputStreamOpenInputStream);
                if (!a(bitmapDecodeStream, options)) {
                    z8 = true;
                }
            }
            if (bitmapDecodeStream == null) {
                return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f16371b + "]"));
            }
            int iG = s4.a.g(context, this.f16371b);
            int iE = s4.a.e(iG);
            int iF = s4.a.f(iG);
            q4.b bVar = new q4.b(iG, iE, iF);
            Matrix matrix = new Matrix();
            if (iE != 0) {
                matrix.preRotate(iE);
            }
            if (iF != 1) {
                matrix.postScale(iF, 1.0f);
            }
            return !matrix.isIdentity() ? new a(s4.a.i(bitmapDecodeStream, matrix), bVar) : new a(bitmapDecodeStream, bVar);
        } catch (IOException | NullPointerException e10) {
            return new a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(a aVar) {
        Exception exc = aVar.f16378c;
        if (exc == null) {
            this.f16375f.b(aVar.f16376a, aVar.f16377b, this.f16371b, this.f16372c);
        } else {
            this.f16375f.a(exc);
        }
    }
}
