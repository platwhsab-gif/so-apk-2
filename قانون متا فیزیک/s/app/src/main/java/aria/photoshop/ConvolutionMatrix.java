package aria.photoshop;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class ConvolutionMatrix {
    public static final int SIZE = 3;
    public double[][] Matrix;
    public double Factor = 1.0d;
    public double Offset = 1.0d;

    public ConvolutionMatrix(int i) {
        this.Matrix = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i, i);
    }

    public void setAll(double d) {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.Matrix[i][i2] = d;
            }
        }
    }

    public void applyConfig(double[][] dArr) {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.Matrix[i][i2] = dArr[i][i2];
            }
        }
    }

    public static Bitmap computeConvolution3x3(Bitmap bitmap, ConvolutionMatrix convolutionMatrix) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 3);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < height - 2) {
                int i3 = 0;
                while (true) {
                    int i4 = i3;
                    if (i4 < width - 2) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5;
                            if (i6 >= 3) {
                                break;
                            }
                            for (int i7 = 0; i7 < 3; i7++) {
                                iArr[i6][i7] = bitmap.getPixel(i4 + i6, i2 + i7);
                            }
                            i5 = i6 + 1;
                        }
                        int iAlpha = Color.alpha(iArr[1][1]);
                        int iRed = 0;
                        int iGreen = 0;
                        int iBlue = 0;
                        for (int i8 = 0; i8 < 3; i8++) {
                            for (int i9 = 0; i9 < 3; i9++) {
                                iRed = (int) (iRed + (Color.red(iArr[i8][i9]) * convolutionMatrix.Matrix[i8][i9]));
                                iGreen = (int) (iGreen + (Color.green(iArr[i8][i9]) * convolutionMatrix.Matrix[i8][i9]));
                                iBlue = (int) (iBlue + (Color.blue(iArr[i8][i9]) * convolutionMatrix.Matrix[i8][i9]));
                            }
                        }
                        int i10 = (int) ((iRed / convolutionMatrix.Factor) + convolutionMatrix.Offset);
                        if (i10 < 0) {
                            i10 = 0;
                        } else if (i10 > 255) {
                            i10 = 255;
                        }
                        int i11 = (int) ((iGreen / convolutionMatrix.Factor) + convolutionMatrix.Offset);
                        if (i11 < 0) {
                            i11 = 0;
                        } else if (i11 > 255) {
                            i11 = 255;
                        }
                        int i12 = (int) ((iBlue / convolutionMatrix.Factor) + convolutionMatrix.Offset);
                        if (i12 < 0) {
                            i12 = 0;
                        } else if (i12 > 255) {
                            i12 = 255;
                        }
                        bitmapCreateBitmap.setPixel(i4 + 1, i2 + 1, Color.argb(iAlpha, i10, i11, i12));
                        i3 = i4 + 1;
                    }
                }
                i = i2 + 1;
            } else {
                return bitmapCreateBitmap;
            }
        }
    }
}
