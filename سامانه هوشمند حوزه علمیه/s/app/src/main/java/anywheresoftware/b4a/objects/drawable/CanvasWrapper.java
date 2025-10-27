package anywheresoftware.b4a.objects.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@BA.ActivityObject
@BA.ShortName("Canvas")
/* loaded from: classes.dex */
public class CanvasWrapper {
    private BitmapWrapper bw;

    @BA.Hide
    public Canvas canvas;

    @BA.Hide
    public PorterDuffXfermode eraseMode;

    @BA.Hide
    public Paint paint;
    private RectF rectF;

    public void Initialize(View Target) {
        this.paint = new Paint();
        ViewGroup.LayoutParams lp = Target.getLayoutParams();
        Bitmap bitmap = Bitmap.createBitmap(lp.width, lp.height, Bitmap.Config.ARGB_8888);
        android.graphics.drawable.BitmapDrawable bd = new android.graphics.drawable.BitmapDrawable(bitmap);
        this.canvas = new Canvas(bitmap);
        if (Target.getBackground() != null) {
            Target.getBackground().setBounds(0, 0, lp.width, lp.height);
            Target.getBackground().draw(this.canvas);
        }
        Target.setBackgroundDrawable(bd);
        this.bw = new BitmapWrapper();
        this.bw.setObject(bitmap);
    }

    public void setAntiAlias(boolean b) {
        this.paint.setAntiAlias(b);
    }

    public boolean getAntiAlias() {
        return this.paint.isAntiAlias();
    }

    @BA.Hide
    public void checkAndSetTransparent(int color) {
        if (color != 0) {
            this.paint.setXfermode(null);
            return;
        }
        if (this.eraseMode == null) {
            this.eraseMode = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        }
        this.paint.setXfermode(this.eraseMode);
    }

    public void Initialize2(Bitmap Bitmap) {
        this.paint = new Paint();
        if (!Bitmap.isMutable()) {
            throw new RuntimeException("Bitmap is not mutable.");
        }
        this.canvas = new Canvas(Bitmap);
        this.bw = new BitmapWrapper();
        this.bw.setObject(Bitmap);
    }

    public void DrawLine(float x1, float y1, float x2, float y2, int Color, float StrokeWidth) {
        checkAndSetTransparent(Color);
        this.paint.setColor(Color);
        this.paint.setStrokeWidth(StrokeWidth);
        this.canvas.drawLine(x1, y1, x2, y2, this.paint);
    }

    public void DrawColor(int Color) {
        if (Color == 0) {
            this.canvas.drawColor(Color, PorterDuff.Mode.CLEAR);
        } else {
            this.canvas.drawColor(Color);
        }
    }

    public void DrawOval(Rect Rect1, int Color, boolean Filled, float StrokeWidth) {
        checkAndSetTransparent(Color);
        this.paint.setColor(Color);
        this.paint.setStyle(Filled ? Paint.Style.FILL : Paint.Style.STROKE);
        this.paint.setStrokeWidth(StrokeWidth);
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        this.rectF.set(Rect1);
        this.canvas.drawOval(this.rectF, this.paint);
    }

    public void DrawOvalRotated(Rect Rect1, int Color, boolean Filled, float StrokeWidth, float Degrees) {
        this.canvas.save();
        try {
            this.canvas.rotate(Degrees, Rect1.centerX(), Rect1.centerY());
            DrawOval(Rect1, Color, Filled, StrokeWidth);
        } finally {
            this.canvas.restore();
        }
    }

    public void DrawRect(Rect Rect1, int Color, boolean Filled, float StrokeWidth) {
        checkAndSetTransparent(Color);
        this.paint.setColor(Color);
        this.paint.setStyle(Filled ? Paint.Style.FILL : Paint.Style.STROKE);
        this.paint.setStrokeWidth(StrokeWidth);
        this.canvas.drawRect(Rect1, this.paint);
    }

    public void DrawRectRotated(Rect Rect1, int Color, boolean Filled, float StrokeWidth, float Degrees) {
        this.canvas.save();
        try {
            this.canvas.rotate(Degrees, Rect1.centerX(), Rect1.centerY());
            DrawRect(Rect1, Color, Filled, StrokeWidth);
        } finally {
            this.canvas.restore();
        }
    }

    public void DrawCircle(float x, float y, float Radius, int Color, boolean Filled, float StrokeWidth) {
        checkAndSetTransparent(Color);
        this.paint.setColor(Color);
        this.paint.setStyle(Filled ? Paint.Style.FILL : Paint.Style.STROKE);
        this.paint.setStrokeWidth(StrokeWidth);
        this.canvas.drawCircle(x, y, Radius, this.paint);
    }

    public void DrawBitmap(Bitmap Bitmap1, Rect SrcRect, Rect DestRect) {
        this.canvas.drawBitmap(Bitmap1, SrcRect, DestRect, (Paint) null);
    }

    public void DrawBitmapRotated(Bitmap Bitmap1, Rect SrcRect, Rect DestRect, float Degrees) {
        this.canvas.save();
        try {
            this.canvas.rotate(Degrees, DestRect.centerX(), DestRect.centerY());
            DrawBitmap(Bitmap1, SrcRect, DestRect);
        } finally {
            this.canvas.restore();
        }
    }

    public void DrawBitmapFlipped(Bitmap Bitmap1, Rect SrcRect, Rect DestRect, boolean Vertically, boolean Horizontally) {
        this.canvas.save();
        try {
            this.canvas.scale(Horizontally ? -1 : 1, Vertically ? -1 : 1, DestRect.centerX(), DestRect.centerY());
            DrawBitmap(Bitmap1, SrcRect, DestRect);
        } finally {
            this.canvas.restore();
        }
    }

    public void DrawText(BA ba, String Text, float x, float y, Typeface Typeface1, float TextSize, int Color, Paint.Align Align1) {
        checkAndSetTransparent(Color);
        this.paint.setTextAlign(Align1);
        this.paint.setTextSize(ba.context.getResources().getDisplayMetrics().scaledDensity * TextSize);
        this.paint.setTypeface(Typeface1);
        this.paint.setColor(Color);
        boolean aa = this.paint.isAntiAlias();
        this.paint.setAntiAlias(true);
        this.paint.setStrokeWidth(0.0f);
        this.paint.setStyle(Paint.Style.FILL);
        this.canvas.drawText(Text, x, y, this.paint);
        this.paint.setAntiAlias(aa);
    }

    public void DrawTextRotated(BA ba, String Text, float x, float y, Typeface Typeface1, float TextSize, int Color, Paint.Align Align1, float Degree) {
        this.canvas.save();
        try {
            this.canvas.rotate(Degree, x, y);
            DrawText(ba, Text, x, y, Typeface1, TextSize, Color, Align1);
        } finally {
            this.canvas.restore();
        }
    }

    public float MeasureStringWidth(String Text, Typeface Typeface, float TextSize) {
        this.paint.setTextSize(BA.applicationContext.getResources().getDisplayMetrics().scaledDensity * TextSize);
        this.paint.setTypeface(Typeface);
        this.paint.setStrokeWidth(0.0f);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setTextAlign(Paint.Align.LEFT);
        return this.paint.measureText(Text);
    }

    public float MeasureStringHeight(String Text, Typeface Typeface, float TextSize) {
        this.paint.setTextSize(BA.applicationContext.getResources().getDisplayMetrics().scaledDensity * TextSize);
        this.paint.setTypeface(Typeface);
        this.paint.setStrokeWidth(0.0f);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setTextAlign(Paint.Align.LEFT);
        Rect r = new Rect();
        this.paint.getTextBounds(Text, 0, Text.length(), r);
        return r.height();
    }

    public void DrawPoint(float x, float y, int Color) {
        checkAndSetTransparent(Color);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(0.0f);
        this.paint.setColor(Color);
        this.canvas.drawPoint(x, y, this.paint);
    }

    public void DrawDrawable(Drawable Drawable1, Rect DestRect) {
        Rect b = Drawable1.copyBounds();
        Drawable1.setBounds(DestRect);
        Drawable1.draw(this.canvas);
        Drawable1.setBounds(b);
    }

    public void DrawDrawableRotate(Drawable Drawable1, Rect DestRect, float Degrees) {
        this.canvas.save();
        try {
            this.canvas.rotate(Degrees, DestRect.centerX(), DestRect.centerY());
            DrawDrawable(Drawable1, DestRect);
        } finally {
            this.canvas.restore();
        }
    }

    public void DrawPath(Path Path1, int Color, boolean Filled, float StrokeWidth) {
        checkAndSetTransparent(Color);
        this.paint.setColor(Color);
        this.paint.setStyle(Filled ? Paint.Style.FILL : Paint.Style.STROKE);
        this.paint.setStrokeWidth(StrokeWidth);
        this.canvas.drawPath(Path1, this.paint);
    }

    public void ClipPath(Path Path1) {
        this.canvas.clipPath(Path1);
    }

    public void RemoveClip() {
        Rect r = new Rect(0, 0, this.bw.getWidth(), this.bw.getHeight());
        this.canvas.clipRect(r, Region.Op.UNION);
    }

    public BitmapWrapper getBitmap() {
        return this.bw;
    }

    @BA.ShortName("Bitmap")
    public static class BitmapWrapper extends AbsObjectWrapper<Bitmap> {
        public void Initialize(String Dir, String FileName) throws IOException {
            File.InputStreamWrapper in = null;
            boolean shouldDownSample = false;
            try {
                File file = Common.File;
                in = File.OpenInput(Dir, FileName);
                Initialize2(in.getObject());
                in.Close();
            } catch (OutOfMemoryError e) {
                System.gc();
                in.Close();
                shouldDownSample = true;
            }
            if (shouldDownSample) {
                BA.Log("Downsampling image due to lack of memory.");
                WindowManager wm = (WindowManager) BA.applicationContext.getSystemService("window");
                Display display = wm.getDefaultDisplay();
                InitializeSample(Dir, FileName, display.getWidth() / 2, display.getHeight() / 2);
            }
        }

        public void Initialize2(InputStream InputStream) {
            Bitmap bmp = BitmapFactory.decodeStream(InputStream);
            if (bmp == null) {
                throw new RuntimeException("Error loading bitmap.");
            }
            bmp.setDensity(160);
            setObject(bmp);
        }

        public void InitializeResize(String Dir, String FileName, @BA.Pixel int Width, @BA.Pixel int Height, boolean KeepAspectRatio) throws IOException {
            setObject(initializeSampleImpl(Dir, FileName, Width, Height));
            setObject(Resize(Width, Height, KeepAspectRatio).getObject());
        }

        public BitmapWrapper Resize(float Width, float Height, boolean KeepAspectRatio) {
            if (KeepAspectRatio) {
                int bw = getObject().getWidth();
                int bh = getObject().getHeight();
                float ratioW = bw / Width;
                float ratioH = bh / Height;
                float ratio = Math.max(ratioH, ratioW);
                Width = bw / ratio;
                Height = bh / ratio;
            }
            Bitmap res = Bitmap.createScaledBitmap(getObject(), Math.round(Width), Math.round(Height), true);
            res.setDensity(Math.round(BA.applicationContext.getResources().getDisplayMetrics().density * 160.0f));
            return (BitmapWrapper) AbsObjectWrapper.ConvertToWrapper(new BitmapWrapper(), res);
        }

        public BitmapWrapper Rotate(float Degrees) {
            Matrix matrix = new Matrix();
            matrix.postRotate(Degrees);
            Bitmap res = Bitmap.createBitmap(getObject(), 0, 0, getObject().getWidth(), getObject().getHeight(), matrix, true);
            return (BitmapWrapper) AbsObjectWrapper.ConvertToWrapper(new BitmapWrapper(), res);
        }

        public BitmapWrapper Crop(int Left, int Top, int Width, int Height) {
            Bitmap res = Bitmap.createBitmap(getObject(), Left, Top, Math.min(Width, getObject().getWidth() - Left), Math.min(Height, getObject().getHeight() - Top), (Matrix) null, true);
            return (BitmapWrapper) AbsObjectWrapper.ConvertToWrapper(new BitmapWrapper(), res);
        }

        public void InitializeSample(String Dir, String FileName, @BA.Pixel int MaxWidth, @BA.Pixel int MaxHeight) throws IOException {
            setObject(initializeSampleImpl(Dir, FileName, MaxWidth, MaxHeight));
        }

        private static Bitmap initializeSampleImpl(String Dir, String FileName, int MaxWidth, int MaxHeight) throws IOException {
            File file = Common.File;
            File.InputStreamWrapper in = File.OpenInput(Dir, FileName);
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(in.getObject(), null, o);
            in.Close();
            float r1 = Math.max(o.outWidth / MaxWidth, o.outHeight / MaxHeight);
            BitmapFactory.Options o2 = null;
            if (r1 > 1.0f) {
                o2 = new BitmapFactory.Options();
                o2.inSampleSize = (int) r1;
            }
            Bitmap bmp = null;
            boolean oomFlag = false;
            for (int retries = 5; retries > 0; retries--) {
                try {
                    File file2 = Common.File;
                    in = File.OpenInput(Dir, FileName);
                    bmp = BitmapFactory.decodeStream(in.getObject(), null, o2);
                    in.Close();
                    break;
                } catch (OutOfMemoryError e) {
                    if (in != null) {
                        in.Close();
                    }
                    System.gc();
                    if (o2 == null) {
                        o2 = new BitmapFactory.Options();
                        o2.inSampleSize = 1;
                    }
                    o2.inSampleSize *= 2;
                    BA.Log("Downsampling image due to lack of memory: " + o2.inSampleSize);
                    oomFlag = true;
                }
            }
            if (bmp == null) {
                if (oomFlag) {
                    throw new RuntimeException("Error loading bitmap (OutOfMemoryError)");
                }
                throw new RuntimeException("Error loading bitmap.");
            }
            bmp.setDensity(160);
            return bmp;
        }

        public void Initialize3(Bitmap Bitmap) {
            Bitmap bmp = Bitmap.createBitmap(Bitmap);
            setObject(bmp);
        }

        public void InitializeMutable(@BA.Pixel int Width, @BA.Pixel int Height) {
            Bitmap bmp = Bitmap.createBitmap(Width, Height, Bitmap.Config.ARGB_8888);
            setObject(bmp);
        }

        public int GetPixel(int x, int y) {
            return getObject().getPixel(x, y);
        }

        public int getWidth() {
            return getObject().getWidth();
        }

        public int getHeight() {
            return getObject().getHeight();
        }

        public float getScale() {
            return getObject().getDensity() / 160.0f;
        }

        public void WriteToStream(OutputStream OutputStream, int Quality, Bitmap.CompressFormat Format) {
            getObject().compress(Format, Quality, OutputStream);
        }

        @Override // anywheresoftware.b4a.AbsObjectWrapper
        @BA.Hide
        public String toString() {
            String s = baseToString();
            return IsInitialized() ? String.valueOf(s) + ": " + getWidth() + " x " + getHeight() + ", scale = " + String.format("%.2f", Float.valueOf(getScale())) : s;
        }
    }

    @BA.ShortName("Rect")
    public static class RectWrapper extends AbsObjectWrapper<Rect> {
        public void Initialize(int Left, int Top, int Right, int Bottom) {
            Rect r = new Rect(Left, Top, Right, Bottom);
            setObject(r);
        }

        public int getLeft() {
            return getObject().left;
        }

        public void setLeft(int Left) {
            getObject().left = Left;
        }

        public int getTop() {
            return getObject().top;
        }

        public void setTop(int Top) {
            getObject().top = Top;
        }

        public int getRight() {
            return getObject().right;
        }

        public void setRight(int Right) {
            getObject().right = Right;
        }

        public int getBottom() {
            return getObject().bottom;
        }

        public void setBottom(int Bottom) {
            getObject().bottom = Bottom;
        }

        public int getWidth() {
            return getObject().right - getObject().left;
        }

        public void setWidth(int w) {
            getObject().right = getObject().left + w;
        }

        public int getHeight() {
            return getObject().bottom - getObject().top;
        }

        public void setHeight(int h) {
            getObject().bottom = getObject().top + h;
        }

        public int getCenterX() {
            return getObject().centerX();
        }

        public int getCenterY() {
            return getObject().centerY();
        }

        @Override // anywheresoftware.b4a.AbsObjectWrapper
        @BA.Hide
        public String toString() {
            String s = baseToString();
            if (IsInitialized()) {
                return String.valueOf(s) + "(" + getLeft() + ", " + getTop() + ", " + getRight() + ", " + getBottom() + ")";
            }
            return s;
        }
    }

    @BA.ShortName("Path")
    public static class PathWrapper extends AbsObjectWrapper<Path> {
        public void Initialize(float x, float y) {
            Path path = new Path();
            path.moveTo(x, y);
            setObject(path);
        }

        public void LineTo(float x, float y) {
            getObject().lineTo(x, y);
        }
    }
}
