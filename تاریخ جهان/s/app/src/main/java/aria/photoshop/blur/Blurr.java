package aria.photoshop.blur;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class Blurr {
    private static final String TAG = "Blur";

    @SuppressLint({"NewApi"})
    public static Bitmap fastblur(Context context, Bitmap bitmap, int i) {
        if (Build.VERSION.SDK_INT > 16) {
            Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
            RenderScript renderScriptCreate = RenderScript.create(context);
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
            Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            scriptIntrinsicBlurCreate.setRadius(i);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            allocationCreateTyped.copyTo(bitmapCopy);
            return bitmapCopy;
        }
        Bitmap bitmapCopy2 = bitmap.copy(bitmap.getConfig(), true);
        if (i < 1) {
            return null;
        }
        int width = bitmapCopy2.getWidth();
        int height = bitmapCopy2.getHeight();
        int[] iArr = new int[width * height];
        Log.e("pix", width + " " + height + " " + iArr.length);
        bitmapCopy2.getPixels(iArr, 0, width, 0, 0, width, height);
        int i2 = width - 1;
        int i3 = height - 1;
        int i4 = width * height;
        int i5 = i + i + 1;
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[Math.max(width, height)];
        int i6 = (i5 + 1) >> 1;
        int i7 = i6 * i6;
        int[] iArr6 = new int[i7 * 256];
        for (int i8 = 0; i8 < i7 * 256; i8++) {
            iArr6[i8] = i8 / i7;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i5, 3);
        int i9 = i + 1;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < height) {
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = -i; i22 <= i; i22++) {
                int i23 = iArr[Math.min(i2, Math.max(i22, 0)) + i12];
                int[] iArr8 = iArr7[i22 + i];
                iArr8[0] = (16711680 & i23) >> 16;
                iArr8[1] = (65280 & i23) >> 8;
                iArr8[2] = i23 & 255;
                int iAbs = i9 - Math.abs(i22);
                i18 += iArr8[0] * iAbs;
                i19 += iArr8[1] * iAbs;
                i20 += iAbs * iArr8[2];
                if (i22 > 0) {
                    i21 += iArr8[0];
                    i13 += iArr8[1];
                    i14 += iArr8[2];
                } else {
                    i15 += iArr8[0];
                    i16 += iArr8[1];
                    i17 += iArr8[2];
                }
            }
            int i24 = i12;
            int i25 = i20;
            int i26 = i19;
            int i27 = i18;
            int i28 = i17;
            int i29 = i15;
            int i30 = i13;
            int i31 = i;
            int i32 = i16;
            int i33 = i14;
            int i34 = i21;
            int i35 = i32;
            for (int i36 = 0; i36 < width; i36++) {
                iArr2[i24] = iArr6[i27];
                iArr3[i24] = iArr6[i26];
                iArr4[i24] = iArr6[i25];
                int i37 = i27 - i29;
                int i38 = i26 - i35;
                int i39 = i25 - i28;
                int[] iArr9 = iArr7[((i31 - i) + i5) % i5];
                int i40 = i29 - iArr9[0];
                int i41 = i35 - iArr9[1];
                int i42 = i28 - iArr9[2];
                if (i10 == 0) {
                    iArr5[i36] = Math.min(i36 + i + 1, i2);
                }
                int i43 = iArr[iArr5[i36] + i11];
                iArr9[0] = (16711680 & i43) >> 16;
                iArr9[1] = (65280 & i43) >> 8;
                iArr9[2] = i43 & 255;
                int i44 = i34 + iArr9[0];
                int i45 = i30 + iArr9[1];
                int i46 = i33 + iArr9[2];
                i27 = i37 + i44;
                i26 = i38 + i45;
                i25 = i39 + i46;
                i31 = (i31 + 1) % i5;
                int[] iArr10 = iArr7[i31 % i5];
                i29 = i40 + iArr10[0];
                i35 = i41 + iArr10[1];
                i28 = i42 + iArr10[2];
                i34 = i44 - iArr10[0];
                i30 = i45 - iArr10[1];
                i33 = i46 - iArr10[2];
                i24++;
            }
            i10++;
            i11 += width;
            i12 = i24;
        }
        for (int i47 = 0; i47 < width; i47++) {
            int i48 = 0;
            int i49 = -i;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            int i57 = (-i) * width;
            int i58 = 0;
            while (i49 <= i) {
                int iMax = Math.max(0, i57) + i47;
                int[] iArr11 = iArr7[i49 + i];
                iArr11[0] = iArr2[iMax];
                iArr11[1] = iArr3[iMax];
                iArr11[2] = iArr4[iMax];
                int iAbs2 = i9 - Math.abs(i49);
                int i59 = (iArr2[iMax] * iAbs2) + i54;
                i55 += iArr3[iMax] * iAbs2;
                i56 += iArr4[iMax] * iAbs2;
                if (i49 > 0) {
                    i58 += iArr11[0];
                    i48 += iArr11[1];
                    i50 += iArr11[2];
                } else {
                    i51 += iArr11[0];
                    i52 += iArr11[1];
                    i53 += iArr11[2];
                }
                if (i49 < i3) {
                    i57 += width;
                }
                i49++;
                i54 = i59;
            }
            int i60 = i56;
            int i61 = i47;
            int i62 = i55;
            int i63 = i54;
            int i64 = i53;
            int i65 = i52;
            int i66 = i51;
            int i67 = i50;
            int i68 = i48;
            int i69 = i58;
            int i70 = i;
            for (int i71 = 0; i71 < height; i71++) {
                iArr[i61] = ((-16777216) & iArr[i61]) | (iArr6[i63] << 16) | (iArr6[i62] << 8) | iArr6[i60];
                int i72 = i63 - i66;
                int i73 = i62 - i65;
                int i74 = i60 - i64;
                int[] iArr12 = iArr7[((i70 - i) + i5) % i5];
                int i75 = i66 - iArr12[0];
                int i76 = i65 - iArr12[1];
                int i77 = i64 - iArr12[2];
                if (i47 == 0) {
                    iArr5[i71] = Math.min(i71 + i9, i3) * width;
                }
                int i78 = iArr5[i71] + i47;
                iArr12[0] = iArr2[i78];
                iArr12[1] = iArr3[i78];
                iArr12[2] = iArr4[i78];
                int i79 = i69 + iArr12[0];
                int i80 = i68 + iArr12[1];
                int i81 = i67 + iArr12[2];
                i63 = i72 + i79;
                i62 = i73 + i80;
                i60 = i74 + i81;
                i70 = (i70 + 1) % i5;
                int[] iArr13 = iArr7[i70];
                i66 = i75 + iArr13[0];
                i65 = i76 + iArr13[1];
                i64 = i77 + iArr13[2];
                i69 = i79 - iArr13[0];
                i68 = i80 - iArr13[1];
                i67 = i81 - iArr13[2];
                i61 += width;
            }
        }
        Log.e("pix", width + " " + height + " " + iArr.length);
        bitmapCopy2.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCopy2;
    }
}
