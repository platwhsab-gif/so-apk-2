package io.flutter.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;

@TargetApi(19)
/* loaded from: classes.dex */
public class g extends View implements h5.c {

    /* renamed from: g, reason: collision with root package name */
    private ImageReader f12371g;

    /* renamed from: h, reason: collision with root package name */
    private Image f12372h;

    /* renamed from: i, reason: collision with root package name */
    private Bitmap f12373i;

    /* renamed from: j, reason: collision with root package name */
    private h5.a f12374j;

    /* renamed from: k, reason: collision with root package name */
    private b f12375k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f12376l;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12377a;

        static {
            int[] iArr = new int[b.values().length];
            f12377a = iArr;
            try {
                iArr[b.background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12377a[b.overlay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        background,
        overlay
    }

    public g(Context context, int i8, int i9, b bVar) {
        this(context, f(i8, i9), bVar);
    }

    g(Context context, ImageReader imageReader, b bVar) {
        super(context, null);
        this.f12376l = false;
        this.f12371g = imageReader;
        this.f12375k = bVar;
        g();
    }

    private void d() {
        Image image = this.f12372h;
        if (image != null) {
            image.close();
            this.f12372h = null;
        }
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(19)
    private static ImageReader f(int i8, int i9) {
        int i10;
        int i11;
        if (i8 <= 0) {
            h("ImageReader width must be greater than 0, but given width=%d, set width=1", Integer.valueOf(i8));
            i10 = 1;
        } else {
            i10 = i8;
        }
        if (i9 <= 0) {
            h("ImageReader height must be greater than 0, but given height=%d, set height=1", Integer.valueOf(i9));
            i11 = 1;
        } else {
            i11 = i9;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i10, i11, 1, 3, 768L) : ImageReader.newInstance(i10, i11, 1, 3);
    }

    private void g() {
        setAlpha(0.0f);
    }

    private static void h(String str, Object... objArr) {
        u4.b.f("FlutterImageView", String.format(Locale.US, str, objArr));
    }

    @TargetApi(29)
    private void j() {
        if (Build.VERSION.SDK_INT >= 29) {
            HardwareBuffer hardwareBuffer = this.f12372h.getHardwareBuffer();
            this.f12373i = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
            hardwareBuffer.close();
            return;
        }
        Image.Plane[] planes = this.f12372h.getPlanes();
        if (planes.length != 1) {
            return;
        }
        Image.Plane plane = planes[0];
        int rowStride = plane.getRowStride() / plane.getPixelStride();
        int height = this.f12372h.getHeight();
        Bitmap bitmap = this.f12373i;
        if (bitmap == null || bitmap.getWidth() != rowStride || this.f12373i.getHeight() != height) {
            this.f12373i = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
        }
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        this.f12373i.copyPixelsFromBuffer(buffer);
    }

    @Override // h5.c
    public void a(h5.a aVar) {
        if (a.f12377a[this.f12375k.ordinal()] == 1) {
            aVar.x(this.f12371g.getSurface());
        }
        setAlpha(1.0f);
        this.f12374j = aVar;
        this.f12376l = true;
    }

    @Override // h5.c
    public void b() {
        if (this.f12376l) {
            setAlpha(0.0f);
            c();
            this.f12373i = null;
            d();
            invalidate();
            this.f12376l = false;
        }
    }

    @TargetApi(19)
    public boolean c() {
        if (!this.f12376l) {
            return false;
        }
        Image imageAcquireLatestImage = this.f12371g.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            d();
            this.f12372h = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public void e() {
        this.f12371g.close();
    }

    @Override // h5.c
    public h5.a getAttachedRenderer() {
        return this.f12374j;
    }

    public ImageReader getImageReader() {
        return this.f12371g;
    }

    public Surface getSurface() {
        return this.f12371g.getSurface();
    }

    public void i(int i8, int i9) {
        if (this.f12374j == null) {
            return;
        }
        if (i8 == this.f12371g.getWidth() && i9 == this.f12371g.getHeight()) {
            return;
        }
        d();
        e();
        this.f12371g = f(i8, i9);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f12372h != null) {
            j();
        }
        Bitmap bitmap = this.f12373i;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        if (!(i8 == this.f12371g.getWidth() && i9 == this.f12371g.getHeight()) && this.f12375k == b.background && this.f12376l) {
            i(i8, i9);
            this.f12374j.x(this.f12371g.getSurface());
        }
    }

    @Override // h5.c
    public void pause() {
    }
}
