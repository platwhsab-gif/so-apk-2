package aria.photoshop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ThumbnailUtils;
import android.util.Log;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import aria.photoshop.blur.Blurr;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.IntBuffer;
import java.util.Random;

@BA.ShortName("AriaPhotoshp")
/* loaded from: classes.dex */
public class Photoshop {
    private static final int COLOR_MAX = 255;
    private static final int COLOR_MIN = 0;
    private static final double FULL_CIRCLE_DEGREE = 360.0d;
    private static final double HALF_CIRCLE_DEGREE = 180.0d;
    private static final double PI = 3.14159d;
    private static final double RANGE = 256.0d;
    private BA ba;
    private String eventName;

    public void Initialize(BA ba, String str) {
        this.ba = ba;
        this.eventName = str.toLowerCase(BA.cul);
        Log.i("B4A", "AriaPhotoshop has been initialized.");
    }

    public Bitmap GetCircleBitmap(Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmap, iMin, iMin);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapExtractThumbnail.getWidth(), bitmapExtractThumbnail.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmapExtractThumbnail.getWidth(), bitmapExtractThumbnail.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-65536);
        canvas.drawOval(rectF, paint);
        paint.setColor(Colors.Blue);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapExtractThumbnail, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public Bitmap Invert(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int pixel = bitmap.getPixel(i2, i);
                bitmapCreateBitmap.setPixel(i2, i, Color.argb(Color.alpha(pixel), 255 - Color.red(pixel), 255 - Color.green(pixel), 255 - Color.blue(pixel)));
            }
        }
        return bitmapCreateBitmap;
    }

    public void Blur(final BA ba, final Bitmap bitmap, final int i) {
        final Context context = ba.context;
        new Thread(new Runnable() { // from class: aria.photoshop.Photoshop.1
            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmapFastblur = Blurr.fastblur(context, bitmap, i);
                CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
                bitmapWrapper.setObject(bitmapFastblur);
                ba.raiseEventFromDifferentThread(null, null, 0, Photoshop.this.eventName.toLowerCase() + "_blurend", false, new Object[]{bitmapWrapper});
            }
        }).start();
    }

    public Bitmap Blend(Bitmap bitmap, Bitmap bitmap2, float f, float f2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap2, f, f2, (Paint) null);
        return bitmapCreateBitmap;
    }

    public Bitmap Highlight(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + 96, bitmap.getHeight() + 96, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Paint paint = new Paint();
        paint.setMaskFilter(new BlurMaskFilter(15.0f, BlurMaskFilter.Blur.NORMAL));
        Bitmap bitmapExtractAlpha = bitmap.extractAlpha(paint, new int[2]);
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        canvas.drawBitmap(bitmapExtractAlpha, r3[0], r3[1], paint2);
        bitmapExtractAlpha.recycle();
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public Bitmap GreyScale(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (int i = 0; i < width; i++) {
            for (int i2 = 0; i2 < height; i2++) {
                int pixel = bitmap.getPixel(i, i2);
                int iAlpha = Color.alpha(pixel);
                int iGreen = (int) ((Color.green(pixel) * 0.587d) + (0.299d * Color.red(pixel)) + (0.114d * Color.blue(pixel)));
                bitmapCreateBitmap.setPixel(i, i2, Color.argb(iAlpha, iGreen, iGreen, iGreen));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap GammaCorrection(Bitmap bitmap, double d, double d2, double d3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[63];
        int[] iArr2 = new int[63];
        int[] iArr3 = new int[63];
        for (int i = 0; i < 256; i++) {
            iArr[i] = Math.min(255, (int) ((255.0d * Math.pow(i / 255.0d, 1.0d / d)) + 0.5d));
            iArr2[i] = Math.min(255, (int) ((255.0d * Math.pow(i / 255.0d, 1.0d / d2)) + 0.5d));
            iArr3[i] = Math.min(255, (int) ((255.0d * Math.pow(i / 255.0d, 1.0d / d3)) + 0.5d));
        }
        for (int i2 = 0; i2 < width; i2++) {
            for (int i3 = 0; i3 < height; i3++) {
                int pixel = bitmap.getPixel(i2, i3);
                bitmapCreateBitmap.setPixel(i2, i3, Color.argb(Color.alpha(pixel), iArr[Color.red(pixel)], iArr2[Color.green(pixel)], iArr3[Color.blue(pixel)]));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap ColorFilter(Bitmap bitmap, double d, double d2, double d3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        for (int i = 0; i < width; i++) {
            for (int i2 = 0; i2 < height; i2++) {
                bitmapCreateBitmap.setPixel(i, i2, Color.argb(Color.alpha(bitmap.getPixel(i, i2)), (int) (Color.red(r5) * d), (int) (Color.green(r5) * d2), (int) (Color.blue(r5) * d3)));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap SepiaToning(Bitmap bitmap, int i, double d, double d2, double d3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        for (int i2 = 0; i2 < width; i2++) {
            for (int i3 = 0; i3 < height; i3++) {
                int iAlpha = Color.alpha(bitmap.getPixel(i2, i3));
                int iGreen = (int) ((Color.green(r0) * 0.59d) + (0.3d * Color.red(r0)) + (0.11d * Color.blue(r0)));
                int i4 = (int) (iGreen + (i * d));
                int i5 = i4 > 255 ? 255 : i4;
                int i6 = (int) (iGreen + (i * d2));
                int i7 = i6 > 255 ? 255 : i6;
                int i8 = (int) (iGreen + (i * d3));
                if (i8 > 255) {
                    i8 = 255;
                }
                bitmapCreateBitmap.setPixel(i2, i3, Color.argb(iAlpha, i5, i7, i8));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap DecreaseColorDepth(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        for (int i2 = 0; i2 < width; i2++) {
            for (int i3 = 0; i3 < height; i3++) {
                int pixel = bitmap.getPixel(i2, i3);
                int iAlpha = Color.alpha(pixel);
                int iRed = Color.red(pixel);
                int iGreen = Color.green(pixel);
                int iBlue = Color.blue(pixel);
                int i4 = (((i / 2) + iRed) - ((iRed + (i / 2)) % i)) - 1;
                if (i4 < 0) {
                    i4 = 0;
                }
                int i5 = (((i / 2) + iGreen) - ((iGreen + (i / 2)) % i)) - 1;
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = (((i / 2) + iBlue) - ((iBlue + (i / 2)) % i)) - 1;
                if (i6 < 0) {
                    i6 = 0;
                }
                bitmapCreateBitmap.setPixel(i2, i3, Color.argb(iAlpha, i4, i5, i6));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap Contrast(Bitmap bitmap, double d) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        double dPow = Math.pow((100.0d + d) / 100.0d, 2.0d);
        for (int i = 0; i < width; i++) {
            for (int i2 = 0; i2 < height; i2++) {
                int iAlpha = Color.alpha(bitmap.getPixel(i, i2));
                int iRed = (int) (((((Color.red(r3) / 255.0d) - 0.5d) * dPow) + 0.5d) * 255.0d);
                if (iRed < 0) {
                    iRed = 0;
                } else if (iRed > 255) {
                    iRed = 255;
                }
                int iRed2 = (int) (((((Color.red(r3) / 255.0d) - 0.5d) * dPow) + 0.5d) * 255.0d);
                if (iRed2 < 0) {
                    iRed2 = 0;
                } else if (iRed2 > 255) {
                    iRed2 = 255;
                }
                int iRed3 = (int) (((((Color.red(r3) / 255.0d) - 0.5d) * dPow) + 0.5d) * 255.0d);
                if (iRed3 < 0) {
                    iRed3 = 0;
                } else if (iRed3 > 255) {
                    iRed3 = 255;
                }
                bitmapCreateBitmap.setPixel(i, i2, Color.argb(iAlpha, iRed, iRed2, iRed3));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap Rotate(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public Bitmap Brightness(Bitmap bitmap, int i) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        for (int i4 = 0; i4 < width; i4++) {
            for (int i5 = 0; i5 < height; i5++) {
                int pixel = bitmap.getPixel(i4, i5);
                int iAlpha = Color.alpha(pixel);
                int iRed = Color.red(pixel);
                int iGreen = Color.green(pixel);
                int iBlue = Color.blue(pixel);
                int i6 = iRed + i;
                if (i6 > 255) {
                    i2 = 255;
                } else {
                    i2 = i6 < 0 ? 0 : i6;
                }
                int i7 = iGreen + i;
                if (i7 > 255) {
                    i3 = 255;
                } else {
                    i3 = i7 < 0 ? 0 : i7;
                }
                int i8 = iBlue + i;
                if (i8 > 255) {
                    i8 = 255;
                } else if (i8 < 0) {
                    i8 = 0;
                }
                bitmapCreateBitmap.setPixel(i4, i5, Color.argb(iAlpha, i2, i3, i8));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap Sharpen(Bitmap bitmap, double d) {
        ConvolutionMatrix convolutionMatrix = new ConvolutionMatrix(3);
        convolutionMatrix.applyConfig(new double[][]{new double[]{0.0d, -2.0d, 0.0d}, new double[]{-2.0d, d, -2.0d}, new double[]{0.0d, -2.0d, 0.0d}});
        convolutionMatrix.Factor = d - 8.0d;
        return ConvolutionMatrix.computeConvolution3x3(bitmap, convolutionMatrix);
    }

    public Bitmap MeanRemoval(Bitmap bitmap) {
        ConvolutionMatrix convolutionMatrix = new ConvolutionMatrix(3);
        convolutionMatrix.applyConfig(new double[][]{new double[]{-1.0d, -1.0d, -1.0d}, new double[]{-1.0d, 9.0d, -1.0d}, new double[]{-1.0d, -1.0d, -1.0d}});
        convolutionMatrix.Factor = 1.0d;
        convolutionMatrix.Offset = 0.0d;
        return ConvolutionMatrix.computeConvolution3x3(bitmap, convolutionMatrix);
    }

    public Bitmap Smooth(Bitmap bitmap, double d) {
        ConvolutionMatrix convolutionMatrix = new ConvolutionMatrix(3);
        convolutionMatrix.setAll(1.0d);
        convolutionMatrix.Matrix[1][1] = d;
        convolutionMatrix.Factor = 8.0d + d;
        convolutionMatrix.Offset = 1.0d;
        return ConvolutionMatrix.computeConvolution3x3(bitmap, convolutionMatrix);
    }

    public Bitmap Emboss(Bitmap bitmap) {
        ConvolutionMatrix convolutionMatrix = new ConvolutionMatrix(3);
        convolutionMatrix.applyConfig(new double[][]{new double[]{-1.0d, 0.0d, -1.0d}, new double[]{0.0d, 4.0d, 0.0d}, new double[]{-1.0d, 0.0d, -1.0d}});
        convolutionMatrix.Factor = 1.0d;
        convolutionMatrix.Offset = 127.0d;
        return ConvolutionMatrix.computeConvolution3x3(bitmap, convolutionMatrix);
    }

    public Bitmap Engrave(Bitmap bitmap) {
        ConvolutionMatrix convolutionMatrix = new ConvolutionMatrix(3);
        convolutionMatrix.setAll(0.0d);
        convolutionMatrix.Matrix[0][0] = -2.0d;
        convolutionMatrix.Matrix[1][1] = 2.0d;
        convolutionMatrix.Factor = 1.0d;
        convolutionMatrix.Offset = 95.0d;
        return ConvolutionMatrix.computeConvolution3x3(bitmap, convolutionMatrix);
    }

    public Bitmap ColorBoost(Bitmap bitmap, int i, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        for (int i2 = 0; i2 < width; i2++) {
            for (int i3 = 0; i3 < height; i3++) {
                int pixel = bitmap.getPixel(i2, i3);
                int iAlpha = Color.alpha(pixel);
                int iRed = Color.red(pixel);
                int iGreen = Color.green(pixel);
                int iBlue = Color.blue(pixel);
                if (i == 1) {
                    iRed = (int) (iRed * (1.0f + f));
                    if (iRed > 255) {
                        iRed = 255;
                    }
                } else if (i == 2) {
                    iGreen = (int) (iGreen * (1.0f + f));
                    if (iGreen > 255) {
                        iGreen = 255;
                    }
                } else if (i == 3 && (iBlue = (int) (iBlue * (1.0f + f))) > 255) {
                    iBlue = 255;
                }
                bitmapCreateBitmap.setPixel(i2, i3, Color.argb(iAlpha, iRed, iGreen, iBlue));
            }
        }
        return bitmapCreateBitmap;
    }

    public Bitmap RoundCorner(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-16777216);
        Rect rect = new Rect(0, 0, width, height);
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public Bitmap Watermark(Bitmap bitmap, String str, float f, float f2, int i, int i2, int i3, boolean z) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setAlpha(i2);
        paint.setTextSize(i3);
        paint.setAntiAlias(true);
        paint.setUnderlineText(z);
        canvas.drawText(str, f, f2, paint);
        return bitmapCreateBitmap;
    }

    public Bitmap Flip(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, -1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public Bitmap Mirror(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public Bitmap ReplaceColor(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] == i ? i2 : iArr[i3];
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap TintColor(Bitmap bitmap, int i) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        double d = (PI * i) / HALF_CIRCLE_DEGREE;
        int iSin = (int) (RANGE * Math.sin(d));
        int iCos = (int) (Math.cos(d) * RANGE);
        for (int i4 = 0; i4 < height; i4++) {
            for (int i5 = 0; i5 < width; i5++) {
                int i6 = (i4 * width) + i5;
                int i7 = (iArr[i6] >> 16) & 255;
                int i8 = (iArr[i6] >> 8) & 255;
                int i9 = iArr[i6] & 255;
                int i10 = (((i7 * 70) - (i8 * 59)) - (i9 * 11)) / 100;
                int i11 = (((i7 * (-30)) + (i8 * 41)) - (i9 * 11)) / 100;
                int i12 = (((i7 * (-30)) - (i8 * 59)) + (i9 * 89)) / 100;
                int i13 = (((i7 * 30) + (i8 * 59)) + (i9 * 11)) / 100;
                int i14 = ((iSin * i12) + (iCos * i10)) / 256;
                int i15 = ((iCos * i12) - (iSin * i10)) / 256;
                int i16 = ((i14 * (-51)) - (i15 * 19)) / 100;
                int i17 = i14 + i13;
                if (i17 > 255) {
                    i2 = 255;
                } else {
                    i2 = i17 < 0 ? 0 : i17;
                }
                int i18 = i13 + i16;
                if (i18 > 255) {
                    i3 = 255;
                } else {
                    i3 = i18 < 0 ? 0 : i18;
                }
                int i19 = i13 + i15;
                if (i19 > 255) {
                    i19 = 255;
                } else if (i19 < 0) {
                    i19 = 0;
                }
                iArr[i6] = i19 | (i3 << 8) | (i2 << 16) | (-16777216);
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap Noise(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Random random = new Random();
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int i3 = (i * width) + i2;
                iArr[i3] = Color.rgb(random.nextInt(255), random.nextInt(255), random.nextInt(255)) | iArr[i3];
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap BlackFilter(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Random random = new Random();
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int i3 = (i * width) + i2;
                int iRed = Color.red(iArr[i3]);
                int iGreen = Color.green(iArr[i3]);
                int iBlue = Color.blue(iArr[i3]);
                int iNextInt = random.nextInt(255);
                if (iRed < iNextInt && iGreen < iNextInt && iBlue < iNextInt) {
                    iArr[i3] = Color.rgb(0, 0, 0);
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap Snow(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Random random = new Random();
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int i3 = (i * width) + i2;
                int iRed = Color.red(iArr[i3]);
                int iGreen = Color.green(iArr[i3]);
                int iBlue = Color.blue(iArr[i3]);
                int iNextInt = random.nextInt(255);
                if (iRed > iNextInt && iGreen > iNextInt && iBlue > iNextInt) {
                    iArr[i3] = Color.rgb(255, 255, 255);
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap ShadingFilter(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                iArr[i4] = iArr[i4] & i;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap SaturationFilter(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        float[] fArr = new float[3];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                Color.colorToHSV(iArr[i4], fArr);
                fArr[1] = fArr[1] * i;
                fArr[1] = (float) Math.max(0.0d, Math.min(fArr[1], 1.0d));
                iArr[i4] = iArr[i4] | Color.HSVToColor(fArr);
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public Bitmap HueFilter(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        float[] fArr = new float[3];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                Color.colorToHSV(iArr[i4], fArr);
                fArr[0] = fArr[0] * i;
                fArr[0] = (float) Math.max(0.0d, Math.min(fArr[0], FULL_CIRCLE_DEGREE));
                iArr[i4] = iArr[i4] | Color.HSVToColor(fArr);
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    private int colordodge(int i, int i2) {
        float fMin = i2;
        if (fMin != 255.0f) {
            fMin = Math.min(255.0f, (i << 8) / (255.0f - fMin));
        }
        return (int) fMin;
    }

    public Bitmap ColorDodgeBlend(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Bitmap bitmapCopy2 = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
        IntBuffer intBufferAllocate = IntBuffer.allocate(bitmapCopy.getWidth() * bitmapCopy.getHeight());
        bitmapCopy.copyPixelsToBuffer(intBufferAllocate);
        intBufferAllocate.rewind();
        IntBuffer intBufferAllocate2 = IntBuffer.allocate(bitmapCopy2.getWidth() * bitmapCopy2.getHeight());
        bitmapCopy2.copyPixelsToBuffer(intBufferAllocate2);
        intBufferAllocate2.rewind();
        IntBuffer intBufferAllocate3 = IntBuffer.allocate(bitmapCopy.getWidth() * bitmapCopy.getHeight());
        intBufferAllocate3.rewind();
        while (intBufferAllocate3.position() < intBufferAllocate3.limit()) {
            int i = intBufferAllocate2.get();
            int i2 = intBufferAllocate.get();
            int iRed = Color.red(i);
            int iGreen = Color.green(i);
            int iBlue = Color.blue(i);
            intBufferAllocate3.put(Color.argb(255, colordodge(iRed, Color.red(i2)), colordodge(iGreen, Color.green(i2)), colordodge(iBlue, Color.blue(i2))));
        }
        intBufferAllocate3.rewind();
        bitmapCopy.copyPixelsFromBuffer(intBufferAllocate3);
        bitmapCopy2.recycle();
        return bitmapCopy;
    }

    public void writeBitmapToFile(Bitmap bitmap, String str, String str2, int i) {
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, i, new FileOutputStream(new File(str, str2)));
        } catch (IOException e) {
            Log.v("B4A", "error saving");
            e.printStackTrace();
        }
    }
}
