package com.AB.ABExtDrawing;

import android.graphics.AvoidXfermode;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.ComposePathEffect;
import android.graphics.ComposeShader;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.DiscretePathEffect;
import android.graphics.EmbossMaskFilter;
import android.graphics.LayerRasterizer;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PathDashPathEffect;
import android.graphics.PathEffect;
import android.graphics.PixelXorXfermode;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.SumPathEffect;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.support.v4.media.TransportMediator;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import java.nio.Buffer;
import java.text.DateFormat;
import java.util.Calendar;

@BA.Version(1.7f)
@BA.Author("Alain Bailleul")
@BA.ShortName("ABExtDrawing")
/* loaded from: classes.dex */
public class ABExtDrawing {
    public static final int ALL_SAVE_FLAG = 31;
    public static final String ALPHA_8 = "ALPHA_8";
    public static final String ARGB_4444 = "ARGB_4444";
    public static final String ARGB_8888 = "ARGB_8888";
    public static final int CLIP_SAVE_FLAG = 2;
    public static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    public static final int EdgeType_AA = 0;
    public static final int EdgeType_BW = 1;
    public static final int FULL_COLOR_LAYER_SAVE_FLAG = 8;
    public static final int HAS_ALPHA_LAYER_SAVE_FLAG = 4;
    public static final int MATRIX_SAVE_FLAG = 1;
    public static final int PorterDuffMode_CLEAR = 1;
    public static final int PorterDuffMode_DARKEN = 2;
    public static final int PorterDuffMode_DST = 3;
    public static final int PorterDuffMode_DST_ATOP = 4;
    public static final int PorterDuffMode_DST_IN = 5;
    public static final int PorterDuffMode_DST_OUT = 6;
    public static final int PorterDuffMode_DST_OVER = 7;
    public static final int PorterDuffMode_LIGHTEN = 8;
    public static final int PorterDuffMode_MULTIPLY = 9;
    public static final int PorterDuffMode_SCREEN = 11;
    public static final int PorterDuffMode_SRC = 12;
    public static final int PorterDuffMode_SRC_ATOP = 13;
    public static final int PorterDuffMode_SRC_IN = 14;
    public static final int PorterDuffMode_SRC_OUT = 15;
    public static final int PorterDuffMode_SRC_OVER = 16;
    public static final int PorterDuffMode_XOR = 17;
    public static final String RGB_565 = "RGB_565";
    public static final int RegionOp_DIFFERENCE = 0;
    public static final int RegionOp_INTERSECT = 1;
    public static final int RegionOp_REPLACE = 2;
    public static final int RegionOp_REVERSE_DIFFERENCE = 3;
    public static final int RegionOp_UNION = 4;
    public static final int RegionOp_XOR = 5;
    public static final int VertexMode_TRIANGLES = 0;
    public static final int VertexMode_TRIANGLE_FAN = 1;
    public static final int VertexMode_TRIANGLE_STRIP = 2;

    public boolean clipPath(CanvasWrapper mCanvas, ABPath path, int op) {
        Region.Op op2;
        Region.Op op3 = Region.Op.DIFFERENCE;
        switch (op) {
            case 0:
                op2 = Region.Op.DIFFERENCE;
                break;
            case 1:
                op2 = Region.Op.INTERSECT;
                break;
            case 2:
                op2 = Region.Op.REPLACE;
                break;
            case 3:
                op2 = Region.Op.REVERSE_DIFFERENCE;
                break;
            case 4:
                op2 = Region.Op.UNION;
                break;
            default:
                op2 = Region.Op.XOR;
                break;
        }
        return mCanvas.canvas.clipPath(path.mPath, op2);
    }

    public boolean clipPath2(CanvasWrapper mCanvas, ABPath path) {
        return mCanvas.canvas.clipPath(path.mPath);
    }

    public boolean clipRect(CanvasWrapper mCanvas, Rect rect, int op) {
        Region.Op op2;
        Region.Op op3 = Region.Op.DIFFERENCE;
        switch (op) {
            case 0:
                op2 = Region.Op.DIFFERENCE;
                break;
            case 1:
                op2 = Region.Op.INTERSECT;
                break;
            case 2:
                op2 = Region.Op.REPLACE;
                break;
            case 3:
                op2 = Region.Op.REVERSE_DIFFERENCE;
                break;
            case 4:
                op2 = Region.Op.UNION;
                break;
            default:
                op2 = Region.Op.XOR;
                break;
        }
        return mCanvas.canvas.clipRect(rect, op2);
    }

    public boolean clipRect2(CanvasWrapper mCanvas, int left, int top, int right, int bottom) {
        return mCanvas.canvas.clipRect(left, top, right, bottom);
    }

    public boolean clipRegion(CanvasWrapper mCanvas, ABRegion region) {
        return mCanvas.canvas.clipRegion(region.mRegion);
    }

    public void concat(CanvasWrapper mCanvas, ABMatrix matrix) {
        mCanvas.canvas.concat(matrix.mMatrix);
    }

    public void drawARGB(CanvasWrapper mCanvas, int a, int r, int g, int b) {
        mCanvas.canvas.drawARGB(a, r, g, b);
    }

    public void drawArc(CanvasWrapper mCanvas, ABRectF oval, float startAngle, float sweepAngle, boolean useCenter, ABPaint paint) {
        mCanvas.canvas.drawArc(oval.mRectF, startAngle, sweepAngle, useCenter, paint.mPaint);
    }

    public void drawBitmap(CanvasWrapper mCanvas, Bitmap bitmap, Rect src, Rect dst, ABPaint paint) {
        mCanvas.canvas.drawBitmap(bitmap, src, dst, paint.mPaint);
    }

    public void drawBitmap2(CanvasWrapper mCanvas, Bitmap bitmap, float left, float top, ABPaint paint) {
        mCanvas.canvas.drawBitmap(bitmap, left, top, paint.mPaint);
    }

    public void drawBitmap3(CanvasWrapper mCanvas, int[] colors, int offset, int stride, int x, int y, int width, int height, boolean hasAlpha, ABPaint paint) {
        mCanvas.canvas.drawBitmap(colors, offset, stride, x, y, width, height, hasAlpha, paint.mPaint);
    }

    public void drawBitmap4(CanvasWrapper mCanvas, Bitmap bitmap, ABMatrix matrix, ABPaint paint) {
        mCanvas.canvas.drawBitmap(bitmap, matrix.mMatrix, paint.mPaint);
    }

    public void drawBitmapMesh(CanvasWrapper mCanvas, Bitmap bitmap, int meshWidth, int meshHeight, float[] verts, int vertOffset, int[] colors, int colorOffset, ABPaint paint) {
        mCanvas.canvas.drawBitmapMesh(bitmap, meshWidth, meshHeight, verts, vertOffset, colors, colorOffset, paint.mPaint);
    }

    public Bitmap MakeBitmapHorizontal(Bitmap src, int tgtWidth, int PartWidth) {
        int Height = src.getHeight();
        Bitmap tgt = Bitmap.createBitmap(tgtWidth, Height, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(tgt);
        Rect srcR = new Rect();
        Rect tgtR = new Rect();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        srcR.set(0, 0, PartWidth, Height);
        tgtR.set(0, 0, PartWidth, Height);
        c.drawBitmap(src, srcR, tgtR, paint);
        srcR.set(PartWidth, 0, PartWidth * 2, Height);
        int x = PartWidth;
        while (x < tgtWidth - PartWidth) {
            tgtR.set(x, 0, x + PartWidth, Height);
            c.drawBitmap(src, srcR, tgtR, paint);
            x += PartWidth;
        }
        srcR.set(PartWidth * 2, 0, PartWidth * 3, Height);
        tgtR.set(tgtWidth - PartWidth, 0, tgtWidth, Height);
        c.drawBitmap(src, srcR, tgtR, paint);
        return tgt;
    }

    public Bitmap MakeBitmapVertical(Bitmap src, int tgtHeight, int PartHeight) {
        int Width = src.getWidth();
        Bitmap tgt = Bitmap.createBitmap(Width, tgtHeight, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(tgt);
        Rect srcR = new Rect();
        Rect tgtR = new Rect();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        srcR.set(0, 0, Width, PartHeight);
        tgtR.set(0, 0, Width, PartHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        srcR.set(0, PartHeight, Width, PartHeight * 2);
        int y = PartHeight;
        while (y < tgtHeight - PartHeight) {
            tgtR.set(0, y, Width, y + PartHeight);
            c.drawBitmap(src, srcR, tgtR, paint);
            y += PartHeight;
        }
        srcR.set(0, PartHeight * 2, Width, PartHeight * 3);
        tgtR.set(0, tgtHeight - PartHeight, Width, tgtHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        return tgt;
    }

    public Bitmap MakeBitmapHorizontalVertical(Bitmap src, int tgtWidth, int tgtHeight, int PartWidth, int PartHeight) {
        Bitmap tgt = Bitmap.createBitmap(tgtWidth, tgtHeight, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(tgt);
        Rect srcR = new Rect();
        Rect tgtR = new Rect();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        srcR.set(0, 0, PartWidth, PartHeight);
        tgtR.set(0, 0, PartWidth, PartHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        srcR.set(PartWidth, 0, PartWidth * 2, PartHeight);
        int x = PartWidth;
        while (x < tgtWidth - PartWidth) {
            tgtR.set(x, 0, x + PartWidth, PartHeight);
            c.drawBitmap(src, srcR, tgtR, paint);
            x += PartWidth;
        }
        srcR.set(PartWidth * 2, 0, PartWidth * 3, PartHeight);
        tgtR.set(tgtWidth - PartWidth, 0, tgtWidth, PartHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        int y = PartHeight;
        while (y < tgtHeight - PartHeight) {
            srcR.set(0, PartHeight, PartWidth, PartHeight * 2);
            tgtR.set(0, y, PartWidth, y + PartHeight);
            c.drawBitmap(src, srcR, tgtR, paint);
            srcR.set(PartWidth, PartHeight, PartWidth * 2, PartHeight * 2);
            int x2 = PartWidth;
            while (x2 < tgtWidth - PartWidth) {
                tgtR.set(x2, y, x2 + PartWidth, y + PartHeight);
                c.drawBitmap(src, srcR, tgtR, paint);
                x2 += PartWidth;
            }
            srcR.set(PartWidth * 2, PartHeight, PartWidth * 3, PartHeight * 2);
            tgtR.set(tgtWidth - PartWidth, y, tgtWidth, y + PartHeight);
            c.drawBitmap(src, srcR, tgtR, paint);
            y += PartHeight;
        }
        srcR.set(0, PartHeight * 2, PartWidth, PartHeight * 3);
        tgtR.set(0, tgtHeight - PartHeight, PartWidth, tgtHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        srcR.set(PartWidth, PartHeight * 2, PartWidth * 2, PartHeight * 3);
        int x3 = PartWidth;
        while (x3 < tgtWidth - PartWidth) {
            tgtR.set(x3, tgtHeight - PartHeight, x3 + PartWidth, tgtHeight);
            c.drawBitmap(src, srcR, tgtR, paint);
            x3 += PartWidth;
        }
        srcR.set(PartWidth * 2, PartHeight * 2, PartWidth * 3, PartHeight * 3);
        tgtR.set(tgtWidth - PartWidth, tgtHeight - PartHeight, tgtWidth, tgtHeight);
        c.drawBitmap(src, srcR, tgtR, paint);
        return tgt;
    }

    public Bitmap MakeBitmapScaleFromRect(Bitmap bitmap, Rect rect, int newWidth, int newHeight) {
        Bitmap scaledBitmap = Bitmap.createBitmap(newWidth, newHeight, Bitmap.Config.ARGB_8888);
        Bitmap cutbitmap = Bitmap.createBitmap(newWidth, newHeight, Bitmap.Config.ARGB_8888);
        Rect tgtR = new Rect(0, 0, newWidth, newHeight);
        Canvas cutcanvas = new Canvas(cutbitmap);
        cutcanvas.drawBitmap(bitmap, rect, tgtR, new Paint(2));
        float ratioX = newWidth / cutbitmap.getWidth();
        float ratioY = newHeight / cutbitmap.getHeight();
        float middleX = newWidth / 2.0f;
        float middleY = newHeight / 2.0f;
        Matrix scaleMatrix = new Matrix();
        scaleMatrix.setScale(ratioX, ratioY, middleX, middleY);
        Canvas canvas = new Canvas(scaledBitmap);
        canvas.setMatrix(scaleMatrix);
        canvas.drawBitmap(cutbitmap, middleX - (cutbitmap.getWidth() / 2), middleY - (cutbitmap.getHeight() / 2), new Paint(2));
        return scaledBitmap;
    }

    public Bitmap MakeBitmapScale(Bitmap bitmap, int newWidth, int newHeight) {
        Bitmap scaledBitmap = Bitmap.createBitmap(newWidth, newHeight, Bitmap.Config.ARGB_8888);
        float ratioX = newWidth / bitmap.getWidth();
        float ratioY = newHeight / bitmap.getHeight();
        float middleX = newWidth / 2.0f;
        float middleY = newHeight / 2.0f;
        Matrix scaleMatrix = new Matrix();
        scaleMatrix.setScale(ratioX, ratioY, middleX, middleY);
        Canvas canvas = new Canvas(scaledBitmap);
        canvas.setMatrix(scaleMatrix);
        canvas.drawBitmap(bitmap, middleX - (bitmap.getWidth() / 2), middleY - (bitmap.getHeight() / 2), new Paint(2));
        return scaledBitmap;
    }

    public void drawCircle(CanvasWrapper mCanvas, float cx, float cy, float radius, ABPaint paint) {
        mCanvas.canvas.drawCircle(cx, cy, radius, paint.mPaint);
    }

    public void drawColor(CanvasWrapper mCanvas, int color) {
        mCanvas.canvas.drawColor(color);
    }

    public void drawColor2(CanvasWrapper mCanvas, int color, int mode) {
        PorterDuff.Mode mode2;
        switch (mode) {
            case 1:
                mode2 = PorterDuff.Mode.CLEAR;
                break;
            case 2:
                mode2 = PorterDuff.Mode.DARKEN;
                break;
            case 3:
                mode2 = PorterDuff.Mode.DST;
                break;
            case 4:
                mode2 = PorterDuff.Mode.DST_ATOP;
                break;
            case 5:
                mode2 = PorterDuff.Mode.DST_IN;
                break;
            case 6:
                mode2 = PorterDuff.Mode.DST_OUT;
                break;
            case 7:
                mode2 = PorterDuff.Mode.DST_OVER;
                break;
            case 8:
                mode2 = PorterDuff.Mode.LIGHTEN;
                break;
            case 9:
                mode2 = PorterDuff.Mode.MULTIPLY;
                break;
            case 10:
            default:
                mode2 = PorterDuff.Mode.XOR;
                break;
            case 11:
                mode2 = PorterDuff.Mode.SCREEN;
                break;
            case 12:
                mode2 = PorterDuff.Mode.SRC;
                break;
            case 13:
                mode2 = PorterDuff.Mode.SRC_ATOP;
                break;
            case 14:
                mode2 = PorterDuff.Mode.SRC_IN;
                break;
            case 15:
                mode2 = PorterDuff.Mode.SRC_OUT;
                break;
            case 16:
                mode2 = PorterDuff.Mode.SRC_OVER;
                break;
        }
        mCanvas.canvas.drawColor(color, mode2);
    }

    public void drawLine(CanvasWrapper mCanvas, float startX, float startY, float stopX, float stopY, ABPaint paint) {
        mCanvas.canvas.drawLine(startX, startY, stopX, stopY, paint.mPaint);
    }

    public void drawLines(CanvasWrapper mCanvas, float[] pts, ABPaint paint) {
        mCanvas.canvas.drawLines(pts, paint.mPaint);
    }

    public void drawLines2(CanvasWrapper mCanvas, float[] pts, int offset, int count, ABPaint paint) {
        mCanvas.canvas.drawLines(pts, offset, count, paint.mPaint);
    }

    public void drawOval(CanvasWrapper mCanvas, ABRectF oval, ABPaint paint) {
        mCanvas.canvas.drawOval(oval.mRectF, paint.mPaint);
    }

    public void drawPaint(CanvasWrapper mCanvas, ABPaint paint) {
        mCanvas.canvas.drawPaint(paint.mPaint);
    }

    public void drawPath(CanvasWrapper mCanvas, ABPath path, ABPaint paint) {
        mCanvas.canvas.drawPath(path.mPath, paint.mPaint);
    }

    public void drawPoint(CanvasWrapper mCanvas, float x, float y, ABPaint paint) {
        mCanvas.canvas.drawPoint(x, y, paint.mPaint);
    }

    public void drawPoints(CanvasWrapper mCanvas, float[] pts, int offset, int count, ABPaint paint) {
        mCanvas.canvas.drawPoints(pts, offset, count, paint.mPaint);
    }

    public void drawPoints2(CanvasWrapper mCanvas, float[] pts, ABPaint paint) {
        mCanvas.canvas.drawPoints(pts, paint.mPaint);
    }

    public void drawPosText(CanvasWrapper mCanvas, String text, float[] pos, ABPaint paint) {
        mCanvas.canvas.drawPosText(text, pos, paint.mPaint);
    }

    public void drawRGB(CanvasWrapper mCanvas, int r, int g, int b) {
        mCanvas.canvas.drawRGB(r, g, b);
    }

    public void drawRect(CanvasWrapper mCanvas, Rect rect, ABPaint paint) {
        mCanvas.canvas.drawRect(rect, paint.mPaint);
    }

    public void drawRect2(CanvasWrapper mCanvas, float left, float top, float right, float bottom, ABPaint paint) {
        mCanvas.canvas.drawRect(left, top, right, bottom, paint.mPaint);
    }

    public void drawRoundRect(CanvasWrapper mCanvas, ABRectF rect, float rx, float ry, ABPaint paint) {
        mCanvas.canvas.drawRoundRect(rect.mRectF, rx, ry, paint.mPaint);
    }

    public void drawText(CanvasWrapper mCanvas, String text, float x, float y, ABPaint paint) {
        mCanvas.canvas.drawText(text, x, y, paint.mPaint);
    }

    public void drawText2(CanvasWrapper mCanvas, String text, int start, int end, float x, float y, ABPaint paint) {
        mCanvas.canvas.drawText(text, start, end, x, y, paint.mPaint);
    }

    public void drawWrapText(CanvasWrapper mCanvas, String text, int x, int y, int width, int height, ABPaint paint) {
        TextPaint tp = new TextPaint(paint.mPaint);
        Layout.Alignment Align = Layout.Alignment.ALIGN_NORMAL;
        mCanvas.canvas.save();
        mCanvas.canvas.translate(x, y);
        if (height != -1) {
            mCanvas.canvas.clipRect(new Rect(0, 0, width, height));
        }
        StaticLayout sl = new StaticLayout(text, tp, width, Align, 1.0f, 0.0f, false);
        sl.draw(mCanvas.canvas);
        mCanvas.canvas.restore();
    }

    protected int AlignToInt(Paint.Align value) {
        if (value == Paint.Align.CENTER) {
            return 0;
        }
        if (value == Paint.Align.LEFT) {
            return 1;
        }
        return 2;
    }

    protected Paint.Align IntToAlign(int value) {
        switch (value) {
            case 0:
                return Paint.Align.CENTER;
            case 1:
                return Paint.Align.LEFT;
            default:
                return Paint.Align.RIGHT;
        }
    }

    public void drawTextOnPath(CanvasWrapper mCanvas, String text, ABPath path, float hOffset, float vOffset, ABPaint paint) {
        mCanvas.canvas.drawTextOnPath(text, path.mPath, hOffset, vOffset, paint.mPaint);
    }

    public void drawVertices(CanvasWrapper mCanvas, int mode, int vertexCount, float[] verts, int vertOffset, float[] texs, int texOffset, int[] colors, int colorOffset, short[] indices, int indexOffset, int indexCount, ABPaint paint) {
        Canvas.VertexMode mode2;
        Canvas.VertexMode vertexMode = Canvas.VertexMode.TRIANGLES;
        switch (mode) {
            case 0:
                mode2 = Canvas.VertexMode.TRIANGLES;
                break;
            case 1:
                mode2 = Canvas.VertexMode.TRIANGLE_FAN;
                break;
            default:
                mode2 = Canvas.VertexMode.TRIANGLE_STRIP;
                break;
        }
        mCanvas.canvas.drawVertices(mode2, vertexCount, verts, vertOffset, texs, texOffset, colors, colorOffset, indices, indexOffset, indexCount, paint.mPaint);
    }

    public final Rect GetClipBounds(CanvasWrapper mCanvas) {
        return mCanvas.canvas.getClipBounds();
    }

    public int GetDensity(CanvasWrapper mCanvas) {
        return mCanvas.canvas.getDensity();
    }

    public int GetHeight(CanvasWrapper mCanvas) {
        return mCanvas.canvas.getHeight();
    }

    public final ABMatrix GetMatrix(CanvasWrapper mCanvas) {
        ABMatrix tmpM = new ABMatrix();
        tmpM.Set2(mCanvas.canvas.getMatrix());
        return tmpM;
    }

    public int GetSaveCount(CanvasWrapper mCanvas) {
        return mCanvas.canvas.getSaveCount();
    }

    public int GetWidth(CanvasWrapper mCanvas) {
        return mCanvas.canvas.getWidth();
    }

    public boolean isHardwareAccelerated(CanvasWrapper mCanvas) {
        return mCanvas.canvas.isHardwareAccelerated();
    }

    public boolean isOpaque(CanvasWrapper mCanvas) {
        return mCanvas.canvas.isOpaque();
    }

    public boolean quickReject(CanvasWrapper mCanvas, ABPath path, int type) {
        Canvas.EdgeType type2 = Canvas.EdgeType.AA;
        if (type == 1) {
            type2 = Canvas.EdgeType.BW;
        }
        return mCanvas.canvas.quickReject(path.mPath, type2);
    }

    public boolean quickReject2(CanvasWrapper mCanvas, float left, float top, float right, float bottom, int type) {
        Canvas.EdgeType type2 = Canvas.EdgeType.AA;
        if (type == 1) {
            type2 = Canvas.EdgeType.BW;
        }
        return mCanvas.canvas.quickReject(left, top, right, bottom, type2);
    }

    public boolean quickReject3(CanvasWrapper mCanvas, ABRectF rect, int type) {
        Canvas.EdgeType type2 = Canvas.EdgeType.AA;
        if (type == 1) {
            type2 = Canvas.EdgeType.BW;
        }
        return mCanvas.canvas.quickReject(rect.mRectF, type2);
    }

    public void restore(CanvasWrapper mCanvas) {
        mCanvas.canvas.restore();
    }

    public void restoreToCount(CanvasWrapper mCanvas, int saveCount) {
        mCanvas.canvas.restoreToCount(saveCount);
    }

    public void rotate(CanvasWrapper mCanvas, float degrees) {
        mCanvas.canvas.rotate(degrees);
    }

    public final void rotate2(CanvasWrapper mCanvas, float degrees, float px, float py) {
        mCanvas.canvas.rotate(degrees, px, py);
    }

    public int save(CanvasWrapper mCanvas) {
        return mCanvas.canvas.save();
    }

    public int save2(CanvasWrapper mCanvas, int saveFlags) {
        return mCanvas.canvas.save(saveFlags);
    }

    public int saveLayer(CanvasWrapper mCanvas, ABRectF bounds, ABPaint paint, int saveFlags) {
        return mCanvas.canvas.saveLayer(bounds.mRectF, paint.mPaint, saveFlags);
    }

    public int saveLayer2(CanvasWrapper mCanvas, float left, float top, float right, float bottom, ABPaint paint, int saveFlags) {
        return mCanvas.canvas.saveLayer(left, top, right, bottom, paint.mPaint, saveFlags);
    }

    public int saveLayerAlpha(CanvasWrapper mCanvas, ABRectF bounds, int alpha, int saveFlags) {
        return mCanvas.canvas.saveLayerAlpha(bounds.mRectF, alpha, saveFlags);
    }

    public int saveLayerAlpha2(CanvasWrapper mCanvas, float left, float top, float right, float bottom, int alpha, int saveFlags) {
        return mCanvas.canvas.saveLayerAlpha(left, top, right, bottom, alpha, saveFlags);
    }

    public void scale(CanvasWrapper mCanvas, float sx, float sy) {
        mCanvas.canvas.scale(sx, sy);
    }

    public final void scale2(CanvasWrapper mCanvas, float sx, float sy, float px, float py) {
        mCanvas.canvas.scale(sx, sy, px, py);
    }

    public void SetBitmap(CanvasWrapper mCanvas, Bitmap bitmap) {
        mCanvas.canvas.setBitmap(bitmap);
    }

    public void SetDensity(CanvasWrapper mCanvas, int density) {
        mCanvas.canvas.setDensity(density);
    }

    public void SetPaintFlagsDrawFilter(CanvasWrapper mCanvas, int clearBits, int setBits) {
        mCanvas.canvas.setDrawFilter(new PaintFlagsDrawFilter(clearBits, setBits));
    }

    public void SetMatrix(CanvasWrapper mCanvas, ABMatrix matrix) {
        mCanvas.canvas.setMatrix(matrix.mMatrix);
    }

    public void skew(CanvasWrapper mCanvas, float sx, float sy) {
        mCanvas.canvas.skew(sx, sy);
    }

    public void translate(CanvasWrapper mCanvas, float dx, float dy) {
        mCanvas.canvas.translate(dx, dy);
    }

    public String GetFullDate(int year, int month, int day) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day);
        return DateFormat.getDateInstance(0).format(cal.getTime());
    }

    public void getPixels(Bitmap bitmap, int[] pixels, int offset, int stride, int x, int y, int width, int height) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        bitmap.getPixels(pixels, offset, stride, x, y, width, height);
    }

    public void setPixels(Bitmap bitmap, int[] pixels, int offset, int stride, int x, int y, int width, int height) throws IllegalStateException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        bitmap.setPixels(pixels, offset, stride, x, y, width, height);
    }

    public void copyPixelsFromBuffer(Bitmap bitmap, Buffer src) {
        bitmap.copyPixelsFromBuffer(src);
    }

    public void copyPixelsToBuffer(Bitmap bitmap, Buffer dst) {
        bitmap.copyPixelsToBuffer(dst);
    }

    public void GetAlphaLayer(Bitmap OrigBitmap, Bitmap AlphaGrayBitmap) {
        OrigBitmap.extractAlpha();
    }

    public Bitmap Blur(Bitmap bmp, float Level, int Speed) {
        int L = (int) (Level - Math.round(Level * 0.4d));
        switch (Speed) {
            case 0:
                Bitmap p = Resize(bmp, 50.0f);
                return InnerBlur(Resize(InnerBlur(p, L), 200.0f), 1.0f);
            case 1:
                Bitmap p2 = Resize(bmp, 25.0f);
                return InnerBlur(Resize(InnerBlur(p2, L), 400.0f), 1.0f);
            default:
                return null;
        }
    }

    private Bitmap InnerBlur(Bitmap bmp, float Level) {
        int w = bmp.getWidth();
        int h = bmp.getHeight();
        Paint paint = new Paint();
        paint.setAlpha(TransportMediator.KEYCODE_MEDIA_PAUSE);
        Bitmap t = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas tc = new Canvas(t);
        Bitmap p = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas pc = new Canvas(p);
        pc.drawBitmap(bmp, 0.0f, 0.0f, (Paint) null);
        int Lev = (int) Level;
        for (int L = Lev; L > 0; L--) {
            tc.drawBitmap(p, 0.0f, 0.0f, paint);
            pc.drawBitmap(t, -L, -L, (Paint) null);
            tc.drawBitmap(p, 0.0f, 0.0f, paint);
            pc.drawBitmap(t, -L, L, (Paint) null);
            tc.drawBitmap(p, 0.0f, 0.0f, paint);
            pc.drawBitmap(t, L, L, (Paint) null);
            tc.drawBitmap(p, 0.0f, 0.0f, paint);
            pc.drawBitmap(t, L, -L, (Paint) null);
        }
        t.recycle();
        return p;
    }

    public Bitmap Resize(Bitmap bmp, float Percentage) {
        float by = (float) (Percentage / 100.0d);
        int w = (int) (bmp.getWidth() * by);
        int h = (int) (bmp.getHeight() * by);
        return Percentage > 100.0f ? Bitmap.createScaledBitmap(bmp, w, h, true) : Bitmap.createScaledBitmap(bmp, w, h, false);
    }

    public Bitmap Saturate(Bitmap bmp, float Ammount) {
        ColorMatrix colorMatrix = new ColorMatrix();
        ColorMatrixColorFilter cmFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint cmPaint = new Paint();
        cmPaint.setColorFilter(cmFilter);
        colorMatrix.setSaturation(Ammount / 100.0f);
        ColorMatrixColorFilter cmFilter2 = new ColorMatrixColorFilter(colorMatrix);
        cmPaint.setColorFilter(cmFilter2);
        Bitmap alteredBitmap = Bitmap.createBitmap(bmp.getWidth(), bmp.getHeight(), bmp.getConfig());
        Canvas canvas = new Canvas(alteredBitmap);
        canvas.drawBitmap(bmp, 0.0f, 0.0f, cmPaint);
        return alteredBitmap;
    }

    public Bitmap.Config GetConfig(Bitmap bitmap) {
        return bitmap.getConfig();
    }

    public void Recycle(Bitmap bitmap) {
        bitmap.recycle();
    }

    @BA.ShortName("ABRegion")
    public static class ABRegion {
        public static final int RegionOp_DIFFERENCE = 0;
        public static final int RegionOp_INTERSECT = 1;
        public static final int RegionOp_REPLACE = 2;
        public static final int RegionOp_REVERSE_DIFFERENCE = 3;
        public static final int RegionOp_UNION = 4;
        public static final int RegionOp_XOR = 5;
        protected Region mRegion = new Region();

        public void Initialize() {
            this.mRegion = new Region();
        }

        public void Initialize2(ABRegion region) {
            this.mRegion = new Region(region.mRegion);
        }

        public void Initialize3(Rect rect) {
            this.mRegion = new Region(rect);
        }

        public void Initialize4(int left, int top, int right, int bottom) {
            this.mRegion = new Region(left, top, right, bottom);
        }

        public boolean contains(int x, int y) {
            return this.mRegion.contains(x, y);
        }

        public boolean equals(Object obj) {
            return this.mRegion.equals(obj);
        }

        public ABPath GetBoundaryPath() {
            ABPath path = new ABPath();
            path.Set(this.mRegion.getBoundaryPath());
            return path;
        }

        public boolean SetBoundaryPath(ABPath path) {
            return this.mRegion.getBoundaryPath(path.mPath);
        }

        public boolean SetBounds(Rect r) {
            return this.mRegion.getBounds(r);
        }

        public Rect GetBounds() {
            return this.mRegion.getBounds();
        }

        public boolean isComplex() {
            return this.mRegion.isComplex();
        }

        public boolean isEmpty() {
            return this.mRegion.isEmpty();
        }

        public boolean isRect() {
            return this.mRegion.isRect();
        }

        public boolean op(Rect r, int op) {
            Region.Op op2;
            Region.Op op3 = Region.Op.DIFFERENCE;
            switch (op) {
                case 0:
                    op2 = Region.Op.DIFFERENCE;
                    break;
                case 1:
                    op2 = Region.Op.INTERSECT;
                    break;
                case 2:
                    op2 = Region.Op.REPLACE;
                    break;
                case 3:
                    op2 = Region.Op.REVERSE_DIFFERENCE;
                    break;
                case 4:
                    op2 = Region.Op.UNION;
                    break;
                default:
                    op2 = Region.Op.XOR;
                    break;
            }
            return this.mRegion.op(r, op2);
        }

        public boolean op2(int left, int top, int right, int bottom, int op) {
            Region.Op op2;
            Region.Op op3 = Region.Op.DIFFERENCE;
            switch (op) {
                case 0:
                    op2 = Region.Op.DIFFERENCE;
                    break;
                case 1:
                    op2 = Region.Op.INTERSECT;
                    break;
                case 2:
                    op2 = Region.Op.REPLACE;
                    break;
                case 3:
                    op2 = Region.Op.REVERSE_DIFFERENCE;
                    break;
                case 4:
                    op2 = Region.Op.UNION;
                    break;
                default:
                    op2 = Region.Op.XOR;
                    break;
            }
            return this.mRegion.op(left, top, right, bottom, op2);
        }

        public boolean op3(ABRegion region, int op) {
            Region.Op op2;
            Region.Op op3 = Region.Op.DIFFERENCE;
            switch (op) {
                case 0:
                    op2 = Region.Op.DIFFERENCE;
                    break;
                case 1:
                    op2 = Region.Op.INTERSECT;
                    break;
                case 2:
                    op2 = Region.Op.REPLACE;
                    break;
                case 3:
                    op2 = Region.Op.REVERSE_DIFFERENCE;
                    break;
                case 4:
                    op2 = Region.Op.UNION;
                    break;
                default:
                    op2 = Region.Op.XOR;
                    break;
            }
            return this.mRegion.op(region.mRegion, op2);
        }

        public boolean op4(Rect rect, ABRegion region, int op) {
            Region.Op op2;
            Region.Op op3 = Region.Op.DIFFERENCE;
            switch (op) {
                case 0:
                    op2 = Region.Op.DIFFERENCE;
                    break;
                case 1:
                    op2 = Region.Op.INTERSECT;
                    break;
                case 2:
                    op2 = Region.Op.REPLACE;
                    break;
                case 3:
                    op2 = Region.Op.REVERSE_DIFFERENCE;
                    break;
                case 4:
                    op2 = Region.Op.UNION;
                    break;
                default:
                    op2 = Region.Op.XOR;
                    break;
            }
            return this.mRegion.op(rect, region.mRegion, op2);
        }

        public boolean op5(ABRegion region1, ABRegion region2, int op) {
            Region.Op op2;
            Region.Op op3 = Region.Op.DIFFERENCE;
            switch (op) {
                case 0:
                    op2 = Region.Op.DIFFERENCE;
                    break;
                case 1:
                    op2 = Region.Op.INTERSECT;
                    break;
                case 2:
                    op2 = Region.Op.REPLACE;
                    break;
                case 3:
                    op2 = Region.Op.REVERSE_DIFFERENCE;
                    break;
                case 4:
                    op2 = Region.Op.UNION;
                    break;
                default:
                    op2 = Region.Op.XOR;
                    break;
            }
            return this.mRegion.op(region1.mRegion, region2.mRegion, op2);
        }

        public boolean quickContains(int left, int top, int right, int bottom) {
            return this.mRegion.quickContains(left, top, right, bottom);
        }

        public boolean quickContains2(Rect r) {
            return this.mRegion.quickContains(r);
        }

        public boolean quickReject(int left, int top, int right, int bottom) {
            return this.mRegion.quickReject(left, top, right, bottom);
        }

        public boolean quickReject(ABRegion rgn) {
            return this.mRegion.quickReject(rgn.mRegion);
        }

        public boolean quickReject(Rect r) {
            return this.mRegion.quickReject(r);
        }

        public boolean Set(int left, int top, int right, int bottom) {
            return this.mRegion.set(left, top, right, bottom);
        }

        public boolean Set2(Rect r) {
            return this.mRegion.set(r);
        }

        public boolean set3(ABRegion region) {
            return this.mRegion.set(region.mRegion);
        }

        public void setEmpty() {
            this.mRegion.setEmpty();
        }

        public boolean setPath(ABPath path, ABRegion clip) {
            return this.mRegion.setPath(path.mPath, clip.mRegion);
        }

        public String toString() {
            return this.mRegion.toString();
        }

        public void translate(int dx, int dy) {
            this.mRegion.translate(dx, dy);
        }

        public void translate2(int dx, int dy, ABRegion dst) {
            this.mRegion.translate(dx, dy, dst.mRegion);
        }

        public final boolean union(Rect r) {
            return this.mRegion.union(r);
        }
    }

    @BA.ShortName("ABMatrix")
    public static class ABMatrix {
        public static final int MPERSP_0 = 6;
        public static final int MPERSP_1 = 7;
        public static final int MPERSP_2 = 8;
        public static final int MSCALE_X = 0;
        public static final int MSCALE_Y = 4;
        public static final int MSKEW_X = 1;
        public static final int MSKEW_Y = 3;
        public static final int MTRANS_X = 2;
        public static final int MTRANS_Y = 5;
        public static final int MatrixScaleToFit_CENTER = 0;
        public static final int MatrixScaleToFit_END = 1;
        public static final int MatrixScaleToFit_FILL = 2;
        public static final int MatrixScaleToFit_START = 3;
        protected Matrix mMatrix = new Matrix();

        public void Initialize() {
            this.mMatrix = new Matrix();
        }

        public void Initialize2(ABMatrix src) {
            this.mMatrix = new Matrix(src.mMatrix);
        }

        public boolean equals(Object obj) {
            return this.mMatrix.equals(obj);
        }

        public void getValues(float[] values) {
            this.mMatrix.getValues(values);
        }

        public boolean invert(ABMatrix inverse) {
            return this.mMatrix.invert(inverse.mMatrix);
        }

        public boolean isIdentity() {
            return this.mMatrix.isIdentity();
        }

        public void mapPoints(float[] dst, int dstIndex, float[] src, int srcIndex, int pointCount) {
            this.mMatrix.mapPoints(dst, dstIndex, src, srcIndex, pointCount);
        }

        public void mapPoints2(float[] pts) {
            this.mMatrix.mapPoints(pts);
        }

        public void mapPoints3(float[] dst, float[] src) {
            this.mMatrix.mapPoints(dst, src);
        }

        public float mapRadius(float radius) {
            return this.mMatrix.mapRadius(radius);
        }

        public boolean mapRect(ABRectF dst, ABRectF src) {
            return this.mMatrix.mapRect(dst.mRectF, src.mRectF);
        }

        public boolean mapRect(ABRectF rect) {
            return this.mMatrix.mapRect(rect.mRectF);
        }

        public void mapVectors(float[] dst, float[] src) {
            this.mMatrix.mapVectors(dst, src);
        }

        public void mapVectors2(float[] vecs) {
            this.mMatrix.mapPoints(vecs);
        }

        public void mapVectors3(float[] dst, int dstIndex, float[] src, int srcIndex, int vectorCount) {
            this.mMatrix.mapPoints(dst, dstIndex, src, srcIndex, vectorCount);
        }

        public boolean postConcat(ABMatrix other) {
            return this.mMatrix.postConcat(other.mMatrix);
        }

        public boolean postRotate(float degrees) {
            return this.mMatrix.postRotate(degrees);
        }

        public boolean postRotate(float degrees, float px, float py) {
            return this.mMatrix.postRotate(degrees, px, py);
        }

        public boolean postScale(float sx, float sy) {
            return this.mMatrix.postScale(sx, sy);
        }

        public boolean postScale(float sx, float sy, float px, float py) {
            return this.mMatrix.postScale(sx, sy, px, py);
        }

        public boolean postSkew(float kx, float ky) {
            return this.mMatrix.postSkew(kx, ky);
        }

        public boolean postSkew(float kx, float ky, float px, float py) {
            return this.mMatrix.postSkew(kx, ky, px, py);
        }

        public boolean postTranslate(float dx, float dy) {
            return this.mMatrix.postTranslate(dx, dy);
        }

        public boolean preConcat(ABMatrix other) {
            return this.mMatrix.preConcat(other.mMatrix);
        }

        public boolean preRotate(float degrees) {
            return this.mMatrix.preRotate(degrees);
        }

        public boolean preRotate(float degrees, float px, float py) {
            return this.mMatrix.preRotate(degrees, px, py);
        }

        public boolean preScale(float sx, float sy) {
            return this.mMatrix.preScale(sx, sy);
        }

        public boolean preScale(float sx, float sy, float px, float py) {
            return this.mMatrix.preScale(sx, sy, px, py);
        }

        public boolean preSkew(float kx, float ky) {
            return this.mMatrix.preSkew(kx, ky);
        }

        public boolean preSkew(float kx, float ky, float px, float py) {
            return this.mMatrix.preSkew(kx, ky, px, py);
        }

        public boolean preTranslate(float dx, float dy) {
            return this.mMatrix.preTranslate(dx, dy);
        }

        public boolean rectStaysRect() {
            return this.mMatrix.rectStaysRect();
        }

        public void reset() {
            this.mMatrix.reset();
        }

        public void Set(ABMatrix src) {
            this.mMatrix.set(src.mMatrix);
        }

        protected void Set2(Matrix src) {
            this.mMatrix.set(src);
        }

        public boolean setConcat(ABMatrix a, ABMatrix b) {
            return this.mMatrix.setConcat(a.mMatrix, b.mMatrix);
        }

        public boolean setPolyToPoly(float[] src, int srcIndex, float[] dst, int dstIndex, int pointCount) {
            return this.mMatrix.setPolyToPoly(src, srcIndex, dst, dstIndex, pointCount);
        }

        public boolean setRectToRect(ABRectF src, ABRectF dst, int stf) {
            Matrix.ScaleToFit stf2;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.CENTER;
            switch (stf) {
                case 0:
                    stf2 = Matrix.ScaleToFit.CENTER;
                    break;
                case 1:
                    stf2 = Matrix.ScaleToFit.END;
                    break;
                case 2:
                    stf2 = Matrix.ScaleToFit.FILL;
                    break;
                default:
                    stf2 = Matrix.ScaleToFit.START;
                    break;
            }
            return this.mMatrix.setRectToRect(src.mRectF, dst.mRectF, stf2);
        }

        public void setRotate(float degrees) {
            this.mMatrix.setRotate(degrees);
        }

        public void setRotate2(float degrees, float px, float py) {
            this.mMatrix.setRotate(degrees, px, py);
        }

        public void setScale(float sx, float sy) {
            this.mMatrix.setScale(sx, sy);
        }

        public void setScale2(float sx, float sy, float px, float py) {
            this.mMatrix.setScale(sx, sy, px, py);
        }

        public void setSinCos(float sinValue, float cosValue) {
            this.mMatrix.setSinCos(sinValue, cosValue);
        }

        public void setSinCos2(float sinValue, float cosValue, float px, float py) {
            this.mMatrix.setSinCos(sinValue, cosValue, px, py);
        }

        public void setSkew(float kx, float ky) {
            this.mMatrix.setSkew(kx, ky);
        }

        public void setSkew2(float kx, float ky, float px, float py) {
            this.mMatrix.setSkew(kx, ky, px, py);
        }

        public void setTranslate(float dx, float dy) {
            this.mMatrix.setTranslate(dx, dy);
        }

        public void setValues(float[] values) {
            this.mMatrix.setValues(values);
        }
    }

    @BA.ShortName("ABCamera")
    public static class ABCamera {
        private Camera mCamera = null;

        public void Initialize() {
            this.mCamera = new Camera();
        }

        public void applyToCanvas(CanvasWrapper mCanvas) {
            this.mCamera.applyToCanvas(mCanvas.canvas);
        }

        public float dotWithNormal(float dx, float dy, float dz) {
            return this.mCamera.dotWithNormal(dx, dy, dz);
        }

        public void GetMatrix(ABMatrix matrix) {
            this.mCamera.getMatrix(matrix.mMatrix);
        }

        public void restore() {
            this.mCamera.restore();
        }

        public void rotate(float x, float y, float z) {
            this.mCamera.rotate(x, y, z);
        }

        public void rotateX(float deg) {
            this.mCamera.rotateX(deg);
        }

        public void rotateY(float deg) {
            this.mCamera.rotateY(deg);
        }

        public void rotateZ(float deg) {
            this.mCamera.rotateZ(deg);
        }

        public void save() {
            this.mCamera.save();
        }

        public void SetLocation(float x, float y, float z) {
            this.mCamera.setLocation(x, y, z);
        }

        public void translate(float x, float y, float z) {
            this.mCamera.translate(x, y, z);
        }
    }

    @BA.ShortName("ABPaint")
    public static class ABPaint {
        public static final int Align_CENTER = 0;
        public static final int Align_LEFT = 1;
        public static final int Align_RIGHT = 2;
        public static final int AvoidXfermodeMode_AVOID = 0;
        public static final int AvoidXfermodeMode_TARGET = 1;
        public static final int Blur_INNER = 0;
        public static final int Blur_NORMAL = 1;
        public static final int Blur_OUTER = 2;
        public static final int Blur_SOLID = 3;
        public static final int Cap_BUTT = 0;
        public static final int Cap_ROUND = 1;
        public static final int Cap_SQUARE = 2;
        public static final int Join_BEVEL = 0;
        public static final int Join_MITER = 1;
        public static final int Join_ROUND = 2;
        public static final int PathDashPathEffectStyle_MORPH = 0;
        public static final int PathDashPathEffectStyle_ROTATE = 1;
        public static final int PathDashPathEffectStyle_TRANSLATE = 2;
        public static final int PorterDuffMode_ADD = 0;
        public static final int PorterDuffMode_CLEAR = 1;
        public static final int PorterDuffMode_DARKEN = 2;
        public static final int PorterDuffMode_DST = 3;
        public static final int PorterDuffMode_DST_ATOP = 4;
        public static final int PorterDuffMode_DST_IN = 5;
        public static final int PorterDuffMode_DST_OUT = 6;
        public static final int PorterDuffMode_DST_OVER = 7;
        public static final int PorterDuffMode_LIGHTEN = 8;
        public static final int PorterDuffMode_MULTIPLY = 9;
        public static final int PorterDuffMode_OVERLAY = 10;
        public static final int PorterDuffMode_SCREEN = 11;
        public static final int PorterDuffMode_SRC = 12;
        public static final int PorterDuffMode_SRC_ATOP = 13;
        public static final int PorterDuffMode_SRC_IN = 14;
        public static final int PorterDuffMode_SRC_OUT = 15;
        public static final int PorterDuffMode_SRC_OVER = 16;
        public static final int PorterDuffMode_XOR = 17;
        public static final int ShaderTileMode_CLAMP = 0;
        public static final int ShaderTileMode_MIRROR = 1;
        public static final int ShaderTileMode_REPEAT = 2;
        public static final int Style_FILL = 0;
        public static final int Style_FILL_AND_STROKE = 1;
        public static final int Style_STROKE = 2;
        public static final int flag_ANTI_ALIAS_FLAG = 1;
        public static final int flag_DEV_KERN_TEXT_FLAG = 256;
        public static final int flag_DITHER_FLAG = 4;
        public static final int flag_FAKE_BOLD_TEXT_FLAG = 32;
        public static final int flag_FILTER_BITMAP_FLAG = 2;
        public static final int flag_HINTING_OFF = 0;
        public static final int flag_HINTING_ON = 1;
        public static final int flag_LINEAR_TEXT_FLAG = 64;
        public static final int flag_STRIKE_THRU_TEXT_FLAG = 16;
        public static final int flag_SUBPIXEL_TEXT_FLAG = 128;
        public static final int flag_UNDERLINE_TEXT_FLAG = 8;
        private Paint mPaint = null;
        private PathEffect pathEffect1 = null;
        private PathEffect pathEffect2 = null;
        private Shader ShaderA = null;
        private Shader ShaderB = null;
        private LayerRasterizer mRasterizer = new LayerRasterizer();

        public void Initialize() {
            this.mPaint = new Paint();
        }

        public void Initialize2(int flags) {
            this.mPaint = new Paint(flags);
        }

        public void Initialize3(ABPaint paint) {
            Set2(paint.mPaint);
        }

        public float GetAscent() {
            return this.mPaint.ascent();
        }

        public int breakText(String text, boolean measureForwards, float maxWidth, float[] measuredWidth) {
            return this.mPaint.breakText(text, measureForwards, maxWidth, measuredWidth);
        }

        public void clearShadowLayer() {
            this.mPaint.clearShadowLayer();
        }

        public float GetDescent() {
            return this.mPaint.descent();
        }

        public int GetAlpha() {
            return this.mPaint.getAlpha();
        }

        public int GetColor() {
            return this.mPaint.getColor();
        }

        public boolean GetFillPath(ABPath src, ABPath dst) {
            return this.mPaint.getFillPath(src.mPath, dst.mPath);
        }

        public int GetFlags() {
            return this.mPaint.getFlags();
        }

        public float getFontMetricsAscent() {
            return this.mPaint.getFontMetrics().ascent;
        }

        public void setFontMetricsAscent(float value) {
            this.mPaint.getFontMetrics().ascent = value;
        }

        public float getFontMetricsBottom() {
            return this.mPaint.getFontMetrics().bottom;
        }

        public void setFontMetricsBottom(float value) {
            this.mPaint.getFontMetrics().bottom = value;
        }

        public float getFontMetricsDescent() {
            return this.mPaint.getFontMetrics().descent;
        }

        public void setFontMetricsDescent(float value) {
            this.mPaint.getFontMetrics().descent = value;
        }

        public float getFontMetricsLeading() {
            return this.mPaint.getFontMetrics().leading;
        }

        public void setFontMetricsLeading(float value) {
            this.mPaint.getFontMetrics().leading = value;
        }

        public float getFontMetricsTop() {
            return this.mPaint.getFontMetrics().top;
        }

        public void setFontMetricsTop(float value) {
            this.mPaint.getFontMetrics().top = value;
        }

        public float GetFontSpacing() {
            return this.mPaint.getFontSpacing();
        }

        public void SetBlurMaskFilter(float radius, int style) {
            BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
            switch (style) {
                case 0:
                    BlurMaskFilter.Blur style2 = BlurMaskFilter.Blur.INNER;
                case 1:
                    BlurMaskFilter.Blur style22 = BlurMaskFilter.Blur.NORMAL;
                case 2:
                    BlurMaskFilter.Blur style23 = BlurMaskFilter.Blur.OUTER;
                    break;
            }
            BlurMaskFilter.Blur style24 = BlurMaskFilter.Blur.SOLID;
            this.mPaint.setMaskFilter(new BlurMaskFilter(radius, style24));
        }

        public void SetEmbossMaskFilter(float[] direction, float ambient, float specular, float blurRadius) {
            this.mPaint.setMaskFilter(new EmbossMaskFilter(direction, ambient, specular, blurRadius));
        }

        public void DoPathEffectSingle(int EffectNum1Or2) {
            if (EffectNum1Or2 == 1) {
                this.mPaint.setPathEffect(this.pathEffect1);
            } else {
                this.mPaint.setPathEffect(this.pathEffect2);
            }
        }

        public void DoPathEffectSum() {
            SumPathEffect sumEffect = new SumPathEffect(this.pathEffect1, this.pathEffect2);
            this.mPaint.setPathEffect(sumEffect);
        }

        public void DoPathEffectCompose() {
            ComposePathEffect comEffect = new ComposePathEffect(this.pathEffect1, this.pathEffect2);
            this.mPaint.setPathEffect(comEffect);
        }

        public void SetCornerPathEffect(int EffectNum1Or2, float radius) {
            if (EffectNum1Or2 == 1) {
                this.pathEffect1 = new CornerPathEffect(radius);
            } else {
                this.pathEffect2 = new CornerPathEffect(radius);
            }
        }

        public void SetDashPathEffect(int EffectNum1Or2, float[] intervals, float phase) {
            if (EffectNum1Or2 == 1) {
                this.pathEffect1 = new DashPathEffect(intervals, phase);
            } else {
                this.pathEffect2 = new DashPathEffect(intervals, phase);
            }
        }

        public void SetDiscretePathEffect(int EffectNum1Or2, float segmentLength, float deviation) {
            if (EffectNum1Or2 == 1) {
                this.pathEffect1 = new DiscretePathEffect(segmentLength, deviation);
            } else {
                this.pathEffect2 = new DiscretePathEffect(segmentLength, deviation);
            }
        }

        public void SetPathDashPathEffect(int EffectNum1Or2, Path shape, float advance, float phase, int style) {
            PathDashPathEffect.Style style2;
            PathDashPathEffect.Style style3 = PathDashPathEffect.Style.MORPH;
            switch (style) {
                case 0:
                    style2 = PathDashPathEffect.Style.MORPH;
                    break;
                case 1:
                    style2 = PathDashPathEffect.Style.ROTATE;
                    break;
                default:
                    style2 = PathDashPathEffect.Style.TRANSLATE;
                    break;
            }
            if (EffectNum1Or2 == 1) {
                this.pathEffect1 = new PathDashPathEffect(shape, advance, phase, style2);
            } else {
                this.pathEffect2 = new PathDashPathEffect(shape, advance, phase, style2);
            }
        }

        public int GetStrokeCap() {
            return CapToInt(this.mPaint.getStrokeCap());
        }

        protected Paint.Cap IntToCap(int value) {
            switch (value) {
                case 0:
                    return Paint.Cap.BUTT;
                case 1:
                    return Paint.Cap.ROUND;
                default:
                    return Paint.Cap.SQUARE;
            }
        }

        protected int CapToInt(Paint.Cap value) {
            if (value == Paint.Cap.BUTT) {
                return 0;
            }
            if (value == Paint.Cap.ROUND) {
                return 1;
            }
            return 2;
        }

        public int GetStrokeJoin() {
            return JoinToInt(this.mPaint.getStrokeJoin());
        }

        protected Paint.Join IntToJoin(int value) {
            switch (value) {
                case 0:
                    return Paint.Join.BEVEL;
                case 1:
                    return Paint.Join.MITER;
                default:
                    return Paint.Join.ROUND;
            }
        }

        protected int JoinToInt(Paint.Join value) {
            if (value == Paint.Join.BEVEL) {
                return 0;
            }
            if (value == Paint.Join.MITER) {
                return 1;
            }
            return 2;
        }

        public float GetStrokeMiter() {
            return this.mPaint.getStrokeMiter();
        }

        public float GetStrokeWidth() {
            return this.mPaint.getStrokeWidth();
        }

        public int GetStyle() {
            return StyleToInt(this.mPaint.getStyle());
        }

        protected Paint.Style IntToStyle(int value) {
            switch (value) {
                case 0:
                    return Paint.Style.FILL;
                case 1:
                    return Paint.Style.FILL_AND_STROKE;
                default:
                    return Paint.Style.STROKE;
            }
        }

        protected int StyleToInt(Paint.Style value) {
            if (value == Paint.Style.FILL) {
                return 0;
            }
            if (value == Paint.Style.FILL_AND_STROKE) {
                return 1;
            }
            return 2;
        }

        public int GetTextAlign() {
            return AlignToInt(this.mPaint.getTextAlign());
        }

        protected int AlignToInt(Paint.Align value) {
            if (value == Paint.Align.CENTER) {
                return 0;
            }
            if (value == Paint.Align.LEFT) {
                return 1;
            }
            return 2;
        }

        protected Paint.Align IntToAlign(int value) {
            switch (value) {
                case 0:
                    return Paint.Align.CENTER;
                case 1:
                    return Paint.Align.LEFT;
                default:
                    return Paint.Align.RIGHT;
            }
        }

        public void GetTextBounds(String text, int start, int end, Rect bounds) {
            this.mPaint.getTextBounds(text, start, end, bounds);
        }

        public void GetTextPath(String text, int start, int end, float x, float y, ABPath path) {
            Path tmpPath = new Path();
            this.mPaint.getTextPath(text, start, end, x, y, tmpPath);
            path.mPath = tmpPath;
        }

        public float GetTextScaleX() {
            return this.mPaint.getTextScaleX();
        }

        public float GetTextSize() {
            return this.mPaint.getTextSize();
        }

        public float GetTextSkewX() {
            return this.mPaint.getTextSkewX();
        }

        public int GetTextWidths(String text, float[] widths) {
            return this.mPaint.getTextWidths(text, widths);
        }

        public Typeface GetTypeface() {
            return this.mPaint.getTypeface();
        }

        public final boolean isAntiAlias() {
            return this.mPaint.isAntiAlias();
        }

        public final boolean isDither() {
            return this.mPaint.isDither();
        }

        public final boolean isFakeBoldText() {
            return this.mPaint.isFakeBoldText();
        }

        public final boolean isFilterBitmap() {
            return this.mPaint.isFilterBitmap();
        }

        public final boolean isLinearText() {
            return this.mPaint.isLinearText();
        }

        public final boolean isStrikeThruText() {
            return this.mPaint.isStrikeThruText();
        }

        public final boolean isSubpixelText() {
            return this.mPaint.isSubpixelText();
        }

        public final boolean isUnderlineText() {
            return this.mPaint.isUnderlineText();
        }

        public float measureText(String text) {
            return this.mPaint.measureText(text);
        }

        public void reset() {
            this.mPaint.reset();
        }

        public void Set(ABPaint src) {
            Set2(src.mPaint);
        }

        protected void Set2(Paint src) {
            this.mPaint.set(src);
        }

        public void SetARGB(int a, int r, int g, int b) {
            this.mPaint.setARGB(a, r, g, b);
        }

        public void SetAlpha(int a) {
            this.mPaint.setAlpha(a);
        }

        public void SetAntiAlias(boolean aa) {
            this.mPaint.setAntiAlias(aa);
        }

        public void SetColor(int color) {
            this.mPaint.setColor(color);
        }

        public void SetColorMatrixColorFilter(float[] array) {
            this.mPaint.setColorFilter(new ColorMatrixColorFilter(array));
        }

        public void SetColorMatrixColorFilter2(ABColorMatrix mat) {
            this.mPaint.setColorFilter(new ColorMatrixColorFilter(mat.mColorMatrix));
        }

        public void SetLightingColorFilter(int mul, int add) {
            this.mPaint.setColorFilter(new LightingColorFilter(mul, add));
        }

        public void SetPorterDuffColorFilter(int srcColor, int mode) {
            PorterDuff.Mode mode2;
            switch (mode) {
                case 1:
                    mode2 = PorterDuff.Mode.CLEAR;
                    break;
                case 2:
                    mode2 = PorterDuff.Mode.DARKEN;
                    break;
                case 3:
                    mode2 = PorterDuff.Mode.DST;
                    break;
                case 4:
                    mode2 = PorterDuff.Mode.DST_ATOP;
                    break;
                case 5:
                    mode2 = PorterDuff.Mode.DST_IN;
                    break;
                case 6:
                    mode2 = PorterDuff.Mode.DST_OUT;
                    break;
                case 7:
                    mode2 = PorterDuff.Mode.DST_OVER;
                    break;
                case 8:
                    mode2 = PorterDuff.Mode.LIGHTEN;
                    break;
                case 9:
                    mode2 = PorterDuff.Mode.MULTIPLY;
                    break;
                case 10:
                default:
                    mode2 = PorterDuff.Mode.XOR;
                    break;
                case 11:
                    mode2 = PorterDuff.Mode.SCREEN;
                    break;
                case 12:
                    mode2 = PorterDuff.Mode.SRC;
                    break;
                case 13:
                    mode2 = PorterDuff.Mode.SRC_ATOP;
                    break;
                case 14:
                    mode2 = PorterDuff.Mode.SRC_IN;
                    break;
                case 15:
                    mode2 = PorterDuff.Mode.SRC_OUT;
                    break;
                case 16:
                    mode2 = PorterDuff.Mode.SRC_OVER;
                    break;
            }
            this.mPaint.setColorFilter(new PorterDuffColorFilter(srcColor, mode2));
        }

        public void SetDither(boolean dither) {
            this.mPaint.setDither(dither);
        }

        public void SetFakeBoldText(boolean fakeBoldText) {
            this.mPaint.setFakeBoldText(fakeBoldText);
        }

        public void SetFilterBitmap(boolean filter) {
            this.mPaint.setFilterBitmap(filter);
        }

        public void SetFlags(int flags) {
            this.mPaint.setFlags(flags);
        }

        public void SetLinearText(boolean linearText) {
            this.mPaint.setLinearText(linearText);
        }

        public void SetLocalMatrix(int Shader1Or2, ABMatrix localM) {
            if (Shader1Or2 == 1) {
                this.ShaderA.setLocalMatrix(localM.mMatrix);
            } else {
                this.ShaderA.setLocalMatrix(localM.mMatrix);
            }
        }

        public void SetBitmapShader(int Shader1Or2, Bitmap bitmap, int tileX, int tileY) {
            Shader.TileMode _tileX;
            Shader.TileMode _tileY;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            switch (tileX) {
                case 0:
                    _tileX = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tileX = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tileX = Shader.TileMode.REPEAT;
                    break;
            }
            switch (tileY) {
                case 0:
                    _tileY = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tileY = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tileY = Shader.TileMode.REPEAT;
                    break;
            }
            if (Shader1Or2 == 1) {
                this.ShaderA = new BitmapShader(bitmap, _tileX, _tileY);
            } else {
                this.ShaderB = new BitmapShader(bitmap, _tileX, _tileY);
            }
        }

        public void SetLinearGradient(int Shader1Or2, float x0, float y0, float x1, float y1, int[] colors, float[] positions, int tile) {
            Shader.TileMode _tile;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            switch (tile) {
                case 0:
                    _tile = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tile = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tile = Shader.TileMode.REPEAT;
                    break;
            }
            if (Shader1Or2 == 1) {
                this.ShaderA = new LinearGradient(x0, y0, x1, y1, colors, positions, _tile);
            } else {
                this.ShaderB = new LinearGradient(x0, y0, x1, y1, colors, positions, _tile);
            }
        }

        public void SetLinearGradient2(int Shader1Or2, float x0, float y0, float x1, float y1, int color0, int color1, int tile) {
            Shader.TileMode _tile;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            switch (tile) {
                case 0:
                    _tile = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tile = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tile = Shader.TileMode.REPEAT;
                    break;
            }
            if (Shader1Or2 == 1) {
                this.ShaderA = new LinearGradient(x0, y0, x1, y1, color0, color1, _tile);
            } else {
                this.ShaderB = new LinearGradient(x0, y0, x1, y1, color0, color1, _tile);
            }
        }

        public void SetRadialGradient(int Shader1Or2, float x, float y, float radius, int[] colors, float[] positions, int tile) {
            Shader.TileMode _tile;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            switch (tile) {
                case 0:
                    _tile = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tile = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tile = Shader.TileMode.REPEAT;
                    break;
            }
            if (Shader1Or2 == 1) {
                this.ShaderA = new RadialGradient(x, y, radius, colors, positions, _tile);
            } else {
                this.ShaderB = new RadialGradient(x, y, radius, colors, positions, _tile);
            }
        }

        public void SetRadialGradient2(int Shader1Or2, float x, float y, float radius, int color0, int color1, int tile) {
            Shader.TileMode _tile;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            switch (tile) {
                case 0:
                    _tile = Shader.TileMode.CLAMP;
                    break;
                case 1:
                    _tile = Shader.TileMode.MIRROR;
                    break;
                default:
                    _tile = Shader.TileMode.REPEAT;
                    break;
            }
            if (Shader1Or2 == 1) {
                this.ShaderA = new RadialGradient(x, y, radius, color0, color1, _tile);
            } else {
                this.ShaderB = new RadialGradient(x, y, radius, color0, color1, _tile);
            }
        }

        public void SetSweepGradient(int Shader1Or2, float cx, float cy, int[] colors, float[] positions) {
            if (Shader1Or2 == 1) {
                this.ShaderA = new SweepGradient(cx, cy, colors, positions);
            } else {
                this.ShaderB = new SweepGradient(cx, cy, colors, positions);
            }
        }

        public void SetSweepGradient2(int Shader1Or2, float cx, float cy, int color0, int color1) {
            if (Shader1Or2 == 1) {
                this.ShaderA = new SweepGradient(cx, cy, color0, color1);
            } else {
                this.ShaderB = new SweepGradient(cx, cy, color0, color1);
            }
        }

        public void DoShaderComposeXfermodeAvoid(int opColor, int tolerance, int mode) {
            AvoidXfermode.Mode mode2 = AvoidXfermode.Mode.AVOID;
            if (mode == 1) {
                mode2 = AvoidXfermode.Mode.TARGET;
            }
            ComposeShader compShader = new ComposeShader(this.ShaderA, this.ShaderB, (Xfermode) new AvoidXfermode(opColor, tolerance, mode2));
            this.mPaint.setShader(compShader);
        }

        public void DoShaderComposeXfermodePixelXor(int opColor) {
            ComposeShader compShader = new ComposeShader(this.ShaderA, this.ShaderB, (Xfermode) new PixelXorXfermode(opColor));
            this.mPaint.setShader(compShader);
        }

        public void DoShaderComposeXfermodePorterduffMode(int mode) {
            PorterDuff.Mode mode2;
            switch (mode) {
                case 1:
                    mode2 = PorterDuff.Mode.CLEAR;
                    break;
                case 2:
                    mode2 = PorterDuff.Mode.DARKEN;
                    break;
                case 3:
                    mode2 = PorterDuff.Mode.DST;
                    break;
                case 4:
                    mode2 = PorterDuff.Mode.DST_ATOP;
                    break;
                case 5:
                    mode2 = PorterDuff.Mode.DST_IN;
                    break;
                case 6:
                    mode2 = PorterDuff.Mode.DST_OUT;
                    break;
                case 7:
                    mode2 = PorterDuff.Mode.DST_OVER;
                    break;
                case 8:
                    mode2 = PorterDuff.Mode.LIGHTEN;
                    break;
                case 9:
                    mode2 = PorterDuff.Mode.MULTIPLY;
                    break;
                case 10:
                default:
                    mode2 = PorterDuff.Mode.XOR;
                    break;
                case 11:
                    mode2 = PorterDuff.Mode.SCREEN;
                    break;
                case 12:
                    mode2 = PorterDuff.Mode.SRC;
                    break;
                case 13:
                    mode2 = PorterDuff.Mode.SRC_ATOP;
                    break;
                case 14:
                    mode2 = PorterDuff.Mode.SRC_IN;
                    break;
                case 15:
                    mode2 = PorterDuff.Mode.SRC_OUT;
                    break;
                case 16:
                    mode2 = PorterDuff.Mode.SRC_OVER;
                    break;
            }
            Xfermode mode3 = new PorterDuffXfermode(mode2);
            ComposeShader compShader = new ComposeShader(this.ShaderA, this.ShaderB, mode3);
            this.mPaint.setShader(compShader);
        }

        public void DoShaderSingle(int Shader1Or2) {
            if (Shader1Or2 == 1) {
                this.mPaint.setShader(this.ShaderA);
            } else {
                this.mPaint.setShader(this.ShaderB);
            }
        }

        public void addRasterizerLayer(ABPaint paint) {
            this.mRasterizer.addLayer(paint.mPaint);
        }

        public void addRasterizerLayer2(ABPaint paint, float dx, float dy) {
            this.mRasterizer.addLayer(paint.mPaint, dx, dy);
        }

        public void ClearLayerRasterizer() {
            this.mRasterizer = new LayerRasterizer();
            this.mPaint.setRasterizer(null);
        }

        public void SetLayerRasterizer() {
            this.mPaint.setRasterizer(this.mRasterizer);
        }

        public void SetShadowLayer(float radius, float dx, float dy, int color) {
            this.mPaint.setShadowLayer(radius, dx, dy, color);
        }

        public void SetStrikeThruText(boolean strikeThruText) {
            this.mPaint.setStrikeThruText(strikeThruText);
        }

        public void SetStrokeCap(int cap) {
            this.mPaint.setStrokeCap(IntToCap(cap));
        }

        public void SetStrokeJoin(int join) {
            this.mPaint.setStrokeJoin(IntToJoin(join));
        }

        public void SetStrokeMiter(float miter) {
            this.mPaint.setStrokeMiter(miter);
        }

        public void SetStrokeWidth(float width) {
            this.mPaint.setStrokeWidth(width);
        }

        public void SetStyle(int style) {
            this.mPaint.setStyle(IntToStyle(style));
        }

        public void SetSubpixelText(boolean subpixelText) {
            this.mPaint.setSubpixelText(subpixelText);
        }

        public void SetTextAlign(int align) {
            this.mPaint.setTextAlign(IntToAlign(align));
        }

        public void SetTextScaleX(float scaleX) {
            this.mPaint.setTextScaleX(scaleX);
        }

        public void SetTextSize(float textSize) {
            this.mPaint.setTextSize(textSize);
        }

        public void SetTextSkewX(float skewX) {
            this.mPaint.setTextSkewX(skewX);
        }

        public Typeface setTypeface(Typeface typeface) {
            return this.mPaint.setTypeface(typeface);
        }

        public void SetUnderlineText(boolean underlineText) {
            this.mPaint.setUnderlineText(underlineText);
        }

        public void SetAvoidXfermode(int opColor, int tolerance, int mode) {
            AvoidXfermode.Mode mode2 = AvoidXfermode.Mode.AVOID;
            if (mode == 1) {
                mode2 = AvoidXfermode.Mode.TARGET;
            }
            this.mPaint.setXfermode(new AvoidXfermode(opColor, tolerance, mode2));
        }

        public void SetPixelXorXfermode(int opColor) {
            this.mPaint.setXfermode(new PixelXorXfermode(opColor));
        }

        public void SetPorterDuffXfermode(int mode) {
            PorterDuff.Mode mode2;
            switch (mode) {
                case 1:
                    mode2 = PorterDuff.Mode.CLEAR;
                    break;
                case 2:
                    mode2 = PorterDuff.Mode.DARKEN;
                    break;
                case 3:
                    mode2 = PorterDuff.Mode.DST;
                    break;
                case 4:
                    mode2 = PorterDuff.Mode.DST_ATOP;
                    break;
                case 5:
                    mode2 = PorterDuff.Mode.DST_IN;
                    break;
                case 6:
                    mode2 = PorterDuff.Mode.DST_OUT;
                    break;
                case 7:
                    mode2 = PorterDuff.Mode.DST_OVER;
                    break;
                case 8:
                    mode2 = PorterDuff.Mode.LIGHTEN;
                    break;
                case 9:
                    mode2 = PorterDuff.Mode.MULTIPLY;
                    break;
                case 10:
                default:
                    mode2 = PorterDuff.Mode.XOR;
                    break;
                case 11:
                    mode2 = PorterDuff.Mode.SCREEN;
                    break;
                case 12:
                    mode2 = PorterDuff.Mode.SRC;
                    break;
                case 13:
                    mode2 = PorterDuff.Mode.SRC_ATOP;
                    break;
                case 14:
                    mode2 = PorterDuff.Mode.SRC_IN;
                    break;
                case 15:
                    mode2 = PorterDuff.Mode.SRC_OUT;
                    break;
                case 16:
                    mode2 = PorterDuff.Mode.SRC_OVER;
                    break;
            }
            this.mPaint.setXfermode(new PorterDuffXfermode(mode2));
        }
    }

    @BA.ShortName("ABColorMatrix")
    public static class ABColorMatrix {
        protected ColorMatrix mColorMatrix = new ColorMatrix();

        public void Initialize() {
            this.mColorMatrix = new ColorMatrix();
        }

        public void Initialize2(float[] src) {
            this.mColorMatrix = new ColorMatrix(src);
        }

        public void Initialize3(ABColorMatrix src) {
            this.mColorMatrix = new ColorMatrix(src.mColorMatrix);
        }

        public float[] getArray() {
            return this.mColorMatrix.getArray();
        }

        public void postConcat(ABColorMatrix postmatrix) {
            this.mColorMatrix.postConcat(postmatrix.mColorMatrix);
        }

        public void preConcat(ABColorMatrix prematrix) {
            this.mColorMatrix.preConcat(prematrix.mColorMatrix);
        }

        public void reset() {
            this.mColorMatrix.reset();
        }

        public void Set(float[] src) {
            this.mColorMatrix.set(src);
        }

        public void Set2(ABColorMatrix src) {
            this.mColorMatrix.set(src.mColorMatrix);
        }

        public void setConcat(ABColorMatrix matA, ABColorMatrix matB) {
            this.mColorMatrix.setConcat(matA.mColorMatrix, matB.mColorMatrix);
        }

        public void SetRGB2YUV() {
            this.mColorMatrix.setRGB2YUV();
        }

        public void SetRotate(int axis, float degrees) {
            this.mColorMatrix.setRotate(axis, degrees);
        }

        public void SetSaturation(float sat) {
            this.mColorMatrix.setSaturation(sat);
        }

        public void SetScale(float rScale, float gScale, float bScale, float aScale) {
            this.mColorMatrix.setScale(rScale, gScale, bScale, aScale);
        }

        public void SetYUV2RGB() {
            this.mColorMatrix.setYUV2RGB();
        }
    }

    @BA.ShortName("ABPath")
    public static class ABPath {
        public static final int Direction_CCW = 0;
        public static final int Direction_CW = 1;
        public static final int FillType_EVEN_ODD = 0;
        public static final int FillType_INVERSE_EVEN_ODD = 1;
        public static final int FillType_INVERSE_WINDING = 2;
        public static final int FillType_WINDING = 3;
        protected Path mPath = new Path();
        protected Path.Direction direction = Path.Direction.CW;
        private int mDirection = 1;

        public void Initialize() {
        }

        public void Initialize2(ABPath path) {
            this.mPath = path.mPath;
        }

        public void SetDirection(int value) {
            this.mDirection = value;
            if (value == 0) {
                this.direction = Path.Direction.CCW;
            } else {
                this.direction = Path.Direction.CW;
            }
        }

        protected void Set(Path path) {
            this.mPath = path;
        }

        public int GetDirection() {
            return this.mDirection;
        }

        public void SetFillType(int value) {
            switch (value) {
                case 0:
                    this.mPath.setFillType(Path.FillType.EVEN_ODD);
                    break;
                case 1:
                    this.mPath.setFillType(Path.FillType.INVERSE_EVEN_ODD);
                    break;
                case 2:
                    this.mPath.setFillType(Path.FillType.INVERSE_WINDING);
                    break;
                case 3:
                    this.mPath.setFillType(Path.FillType.WINDING);
                    break;
            }
        }

        public int GetFillType() {
            Path.FillType tmpFill = this.mPath.getFillType();
            if (tmpFill == Path.FillType.EVEN_ODD) {
                return 0;
            }
            if (tmpFill == Path.FillType.INVERSE_EVEN_ODD) {
                return 1;
            }
            if (tmpFill == Path.FillType.INVERSE_WINDING) {
                return 2;
            }
            return 3;
        }

        public void addArc(ABRectF oval, float startAngle, float sweepAngle) {
            this.mPath.addArc(oval.mRectF, startAngle, sweepAngle);
        }

        public void addCircle(float x, float y, float radius, int dir) {
            if (dir == 0) {
                this.mPath.addCircle(x, y, radius, Path.Direction.CCW);
            } else {
                this.mPath.addCircle(x, y, radius, Path.Direction.CW);
            }
        }

        public void addOval(ABRectF oval, int dir) {
            if (dir == 0) {
                this.mPath.addOval(oval.mRectF, Path.Direction.CCW);
            } else {
                this.mPath.addOval(oval.mRectF, Path.Direction.CW);
            }
        }

        public void addPath(ABPath src) {
            this.mPath.addPath(src.mPath);
        }

        public void addPath2(ABPath src, ABMatrix matrix) {
            this.mPath.addPath(src.mPath, matrix.mMatrix);
        }

        public void addPath3(ABPath src, float dx, float dy) {
            this.mPath.addPath(src.mPath, dx, dy);
        }

        public void addRect(ABRectF rect, int dir) {
            if (dir == 0) {
                this.mPath.addRect(rect.mRectF, Path.Direction.CCW);
            } else {
                this.mPath.addRect(rect.mRectF, Path.Direction.CW);
            }
        }

        public void addRect2(float left, float top, float right, float bottom, int dir) {
            if (dir == 0) {
                this.mPath.addRect(left, top, right, bottom, Path.Direction.CCW);
            } else {
                this.mPath.addRect(left, top, right, bottom, Path.Direction.CW);
            }
        }

        public void addRoundRect(ABRectF rect, float rx, float ry, int dir) {
            if (dir == 0) {
                this.mPath.addRoundRect(rect.mRectF, rx, ry, Path.Direction.CCW);
            } else {
                this.mPath.addRoundRect(rect.mRectF, rx, ry, Path.Direction.CW);
            }
        }

        public void addRoundRect2(ABRectF rect, float[] radii, int dir) {
            if (dir == 0) {
                this.mPath.addRoundRect(rect.mRectF, radii, Path.Direction.CCW);
            } else {
                this.mPath.addRoundRect(rect.mRectF, radii, Path.Direction.CW);
            }
        }

        public void arcTo(ABRectF oval, float startAngle, float sweepAngle) {
            this.mPath.arcTo(oval.mRectF, startAngle, sweepAngle);
        }

        public void arcTo2(ABRectF oval, float startAngle, float sweepAngle, boolean forceMoveTo) {
            this.mPath.arcTo(oval.mRectF, startAngle, sweepAngle, forceMoveTo);
        }

        public void close() {
            this.mPath.close();
        }

        public void computeBounds(ABRectF bounds, boolean exact) {
            this.mPath.computeBounds(bounds.mRectF, exact);
        }

        public void cubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
            this.mPath.cubicTo(x1, y1, x2, y2, x3, y3);
        }

        public void incReverse(int extraPtCount) {
            this.mPath.incReserve(extraPtCount);
        }

        public boolean isEmpty() {
            return this.mPath.isEmpty();
        }

        public boolean isInverseFillType() {
            return this.mPath.isInverseFillType();
        }

        public boolean isRect(ABRectF rect) {
            return this.mPath.isRect(rect.mRectF);
        }

        public void lineTo(float x, float y) {
            this.mPath.lineTo(x, y);
        }

        public void moveTo(float x, float y) {
            this.mPath.moveTo(x, y);
        }

        public void offset(float dx, float dy) {
            this.mPath.offset(dx, dy);
        }

        public void offset2(float dx, float dy, ABPath dst) {
            this.mPath.offset(dx, dy, dst.mPath);
        }

        public void quadTo(float x1, float y1, float x2, float y2) {
            this.mPath.quadTo(x1, y1, x2, y2);
        }

        public void rCubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
            this.mPath.rCubicTo(x1, y1, x2, y2, x3, y3);
        }

        public void rLineTo(float dx, float dy) {
            this.mPath.rLineTo(dx, dy);
        }

        public void rMoveTo(float dx, float dy) {
            this.mPath.rMoveTo(dx, dy);
        }

        public void rQuadTo(float dx1, float dy1, float dx2, float dy2) {
            this.mPath.rQuadTo(dx1, dy1, dx2, dy2);
        }

        public void reset() {
            this.mPath.reset();
        }

        public void rewind() {
            this.mPath.rewind();
        }

        public void SetLastPoint(float dx, float dy) {
            this.mPath.setLastPoint(dx, dy);
        }

        public void toggleInverseFillType() {
            this.mPath.toggleInverseFillType();
        }

        public void transform(ABMatrix matrix) {
            this.mPath.transform(matrix.mMatrix);
        }

        public void transform2(ABMatrix matrix, ABPath path) {
            this.mPath.transform(matrix.mMatrix, path.mPath);
        }
    }

    @BA.ShortName("ABRectF")
    public static class ABRectF {
        private RectF mRectF = new RectF();
        private boolean misInitialized = false;

        public void Initialize(float left, float top, float right, float bottom) {
            this.mRectF.set(left, top, right, bottom);
            this.misInitialized = true;
        }

        public float getLeft() {
            return this.mRectF.left;
        }

        public void setLeft(float value) {
            this.mRectF.left = value;
        }

        public float getTop() {
            return this.mRectF.top;
        }

        public void setTop(float value) {
            this.mRectF.top = value;
        }

        public float getRight() {
            return this.mRectF.right;
        }

        public void setRight(float value) {
            this.mRectF.right = value;
        }

        public float getBottom() {
            return this.mRectF.bottom;
        }

        public void setBottom(float value) {
            this.mRectF.bottom = value;
        }

        public float getCenterX() {
            return this.mRectF.centerX();
        }

        public float getCenterY() {
            return this.mRectF.centerY();
        }

        public boolean isInitialized() {
            return this.misInitialized;
        }
    }

    @BA.ShortName("ABRgbFunctions")
    public static class ABRgbFunctions {
        public static int toRgb(byte R, byte G, byte B) {
            return (-16777216) | (toUnsignedInt(R) << 16) | (toUnsignedInt(G) << 8) | toUnsignedInt(B);
        }

        public static int getAbsDiff(int rgb1, int rgb2) {
            return Math.abs(getR(rgb1) - getR(rgb2)) + Math.abs(getG(rgb1) - getG(rgb2)) + Math.abs(getB(rgb1) - getB(rgb2));
        }

        public static int getMaxDiff(int ARGB1, int ARGB2) {
            int nR1 = getR(ARGB1);
            int nG1 = getG(ARGB1);
            int nB1 = getB(ARGB1);
            int nR2 = getR(ARGB2);
            int nG2 = getG(ARGB2);
            int nB2 = getB(ARGB2);
            return Math.max(Math.abs(nR1 - nR2), Math.max(Math.abs(nG1 - nG2), Math.abs(nB1 - nB2)));
        }

        public static int getProportionateDiff(int ARGB1, int ARGB2) {
            int nR1 = getR(ARGB1) + 128;
            int nG1 = getG(ARGB1) + 128;
            int nB1 = getB(ARGB1) + 128;
            int nR2 = getR(ARGB2) + 128;
            int nG2 = getG(ARGB2) + 128;
            int nB2 = getB(ARGB2) + 128;
            int nNum = (nR1 * nR2) + (nG1 * nG2) + (nB1 * nB2);
            int nDenom = (nR1 * nR1) + (nG1 * nG1) + (nB1 * nB1);
            if (nDenom == 0) {
                return 381;
            }
            return square(((((nR1 + nG1) + nB1) * nNum) - (((nR1 + nG2) + nB2) * nDenom)) * 8) / square(nDenom);
        }

        public static int getSqrDiff(int rgb1, int rgb2) {
            return square(getR(rgb1) - getR(rgb2)) + square(getG(rgb1) - getG(rgb2)) + square(getB(rgb1) - getB(rgb2));
        }

        public static byte getB(int ARGB) {
            return toSignedByte((byte) (ARGB & 255));
        }

        public static byte getG(int ARGB) {
            return toSignedByte((byte) ((ARGB >> 8) & 255));
        }

        public static byte getR(int ARGB) {
            return toSignedByte((byte) ((ARGB >> 16) & 255));
        }

        public static int getVecDiff(int ARGB, int ARGBTarg, int ARGBVec) {
            int nR1 = getR(ARGB);
            int nG1 = getG(ARGB);
            int nB1 = getB(ARGB);
            int nR2 = getR(ARGBTarg);
            int nG2 = getG(ARGBTarg);
            int nB2 = getB(ARGBTarg);
            int nR3 = getR(ARGBVec);
            int nG3 = getG(ARGBVec);
            int nB3 = getB(ARGBVec);
            return ((nR1 - nR2) * nR3) + ((nG1 - nG2) * nG3) + ((nB1 - nB2) * nB3);
        }

        public static byte toSignedByte(byte b) {
            return (byte) (b - 128);
        }

        public static int toUnsignedInt(byte b) {
            return b + 128;
        }

        public static String toString(int ARGB) {
            return "[" + new Integer(getR(ARGB)).toString() + "," + new Integer(getR(ARGB)).toString() + "," + new Integer(getB(ARGB)).toString() + "]";
        }

        protected static int square(int n) {
            return n * n;
        }
    }
}
