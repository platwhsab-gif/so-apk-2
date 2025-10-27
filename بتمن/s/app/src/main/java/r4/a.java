package r4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import q4.c;
import s4.e;
import s4.f;

/* loaded from: classes.dex */
public class a extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f16350a;

    /* renamed from: b, reason: collision with root package name */
    private Bitmap f16351b;

    /* renamed from: c, reason: collision with root package name */
    private final RectF f16352c;

    /* renamed from: d, reason: collision with root package name */
    private final RectF f16353d;

    /* renamed from: e, reason: collision with root package name */
    private float f16354e;

    /* renamed from: f, reason: collision with root package name */
    private float f16355f;

    /* renamed from: g, reason: collision with root package name */
    private final int f16356g;

    /* renamed from: h, reason: collision with root package name */
    private final int f16357h;

    /* renamed from: i, reason: collision with root package name */
    private final Bitmap.CompressFormat f16358i;

    /* renamed from: j, reason: collision with root package name */
    private final int f16359j;

    /* renamed from: k, reason: collision with root package name */
    private final String f16360k;

    /* renamed from: l, reason: collision with root package name */
    private final String f16361l;

    /* renamed from: m, reason: collision with root package name */
    private final Uri f16362m;

    /* renamed from: n, reason: collision with root package name */
    private final Uri f16363n;

    /* renamed from: o, reason: collision with root package name */
    private final q4.b f16364o;

    /* renamed from: p, reason: collision with root package name */
    private final p4.a f16365p;

    /* renamed from: q, reason: collision with root package name */
    private int f16366q;

    /* renamed from: r, reason: collision with root package name */
    private int f16367r;

    /* renamed from: s, reason: collision with root package name */
    private int f16368s;

    /* renamed from: t, reason: collision with root package name */
    private int f16369t;

    public a(Context context, Bitmap bitmap, c cVar, q4.a aVar, p4.a aVar2) {
        this.f16350a = new WeakReference<>(context);
        this.f16351b = bitmap;
        this.f16352c = cVar.a();
        this.f16353d = cVar.c();
        this.f16354e = cVar.d();
        this.f16355f = cVar.b();
        this.f16356g = aVar.h();
        this.f16357h = aVar.i();
        this.f16358i = aVar.a();
        this.f16359j = aVar.b();
        this.f16360k = aVar.f();
        this.f16361l = aVar.g();
        this.f16362m = aVar.c();
        this.f16363n = aVar.d();
        this.f16364o = aVar.e();
        this.f16365p = aVar2;
    }

    private void a(Context context) throws Throwable {
        boolean zH = s4.a.h(this.f16362m);
        boolean zH2 = s4.a.h(this.f16363n);
        if (zH && zH2) {
            if (Build.VERSION.SDK_INT >= 21) {
                f.c(context, this.f16366q, this.f16367r, this.f16362m, this.f16363n);
                return;
            }
        } else if (zH) {
            f.d(context, this.f16366q, this.f16367r, this.f16362m, this.f16361l);
            return;
        } else if (!zH2) {
            f.b(new a0.a(this.f16360k), this.f16366q, this.f16367r, this.f16361l);
            return;
        } else if (Build.VERSION.SDK_INT >= 21) {
            f.e(context, new a0.a(this.f16360k), this.f16366q, this.f16367r, this.f16363n);
            return;
        }
        Log.e("BitmapCropTask", "It is not possible to write exif info into file represented by \"content\" Uri if Android < LOLLIPOP");
    }

    private boolean b() throws Throwable {
        Context context = this.f16350a.get();
        if (context == null) {
            return false;
        }
        if (this.f16356g > 0 && this.f16357h > 0) {
            float fWidth = this.f16352c.width() / this.f16354e;
            float fHeight = this.f16352c.height() / this.f16354e;
            int i8 = this.f16356g;
            if (fWidth > i8 || fHeight > this.f16357h) {
                float fMin = Math.min(i8 / fWidth, this.f16357h / fHeight);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.f16351b, Math.round(r3.getWidth() * fMin), Math.round(this.f16351b.getHeight() * fMin), false);
                Bitmap bitmap = this.f16351b;
                if (bitmap != bitmapCreateScaledBitmap) {
                    bitmap.recycle();
                }
                this.f16351b = bitmapCreateScaledBitmap;
                this.f16354e /= fMin;
            }
        }
        if (this.f16355f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f16355f, this.f16351b.getWidth() / 2, this.f16351b.getHeight() / 2);
            Bitmap bitmap2 = this.f16351b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.f16351b.getHeight(), matrix, true);
            Bitmap bitmap3 = this.f16351b;
            if (bitmap3 != bitmapCreateBitmap) {
                bitmap3.recycle();
            }
            this.f16351b = bitmapCreateBitmap;
        }
        this.f16368s = Math.round((this.f16352c.left - this.f16353d.left) / this.f16354e);
        this.f16369t = Math.round((this.f16352c.top - this.f16353d.top) / this.f16354e);
        this.f16366q = Math.round(this.f16352c.width() / this.f16354e);
        int iRound = Math.round(this.f16352c.height() / this.f16354e);
        this.f16367r = iRound;
        boolean zF = f(this.f16366q, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zF);
        if (!zF) {
            e.a(context, this.f16362m, this.f16363n);
            return false;
        }
        e(Bitmap.createBitmap(this.f16351b, this.f16368s, this.f16369t, this.f16366q, this.f16367r));
        if (!this.f16358i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        a(context);
        return true;
    }

    private void e(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStreamOpenOutputStream;
        Context context = this.f16350a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(this.f16363n);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e8) {
                e = e8;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e9) {
            e = e9;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            bitmap.compress(this.f16358i, this.f16359j, byteArrayOutputStream);
            outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
            bitmap.recycle();
            s4.a.c(outputStreamOpenOutputStream);
        } catch (IOException e10) {
            e = e10;
            outputStream = outputStreamOpenOutputStream;
            try {
                Log.e("BitmapCropTask", e.getLocalizedMessage());
                s4.a.c(outputStream);
                s4.a.c(byteArrayOutputStream);
            } catch (Throwable th3) {
                th = th3;
                s4.a.c(outputStream);
                s4.a.c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = outputStreamOpenOutputStream;
            s4.a.c(outputStream);
            s4.a.c(byteArrayOutputStream);
            throw th;
        }
        s4.a.c(byteArrayOutputStream);
    }

    private boolean f(int i8, int i9) {
        int iRound = Math.round(Math.max(i8, i9) / 1000.0f) + 1;
        if (this.f16356g > 0 && this.f16357h > 0) {
            return true;
        }
        float f8 = iRound;
        return Math.abs(this.f16352c.left - this.f16353d.left) > f8 || Math.abs(this.f16352c.top - this.f16353d.top) > f8 || Math.abs(this.f16352c.bottom - this.f16353d.bottom) > f8 || Math.abs(this.f16352c.right - this.f16353d.right) > f8 || this.f16355f != 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f16351b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f16353d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        if (this.f16363n == null) {
            return new NullPointerException("ImageOutputUri is null");
        }
        try {
            b();
            this.f16351b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        p4.a aVar = this.f16365p;
        if (aVar != null) {
            if (th != null) {
                aVar.b(th);
            } else {
                this.f16365p.a(s4.a.h(this.f16363n) ? this.f16363n : Uri.fromFile(new File(this.f16361l)), this.f16368s, this.f16369t, this.f16366q, this.f16367r);
            }
        }
    }
}
