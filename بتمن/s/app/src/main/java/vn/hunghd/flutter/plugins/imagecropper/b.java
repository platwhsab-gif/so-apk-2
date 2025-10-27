package vn.hunghd.flutter.plugins.imagecropper;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import com.yalantis.ucrop.a;
import com.yalantis.ucrop.model.AspectRatio;
import i5.j;
import i5.k;
import i5.m;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public class b implements m {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f17996a;

    /* renamed from: b, reason: collision with root package name */
    private k.d f17997b;

    /* renamed from: c, reason: collision with root package name */
    private a f17998c = new a();

    public b(Activity activity) {
        this.f17996a = activity;
    }

    private void a() {
        this.f17997b = null;
    }

    private int b(int i8) {
        float[] fArr = new float[3];
        Color.colorToHSV(i8, fArr);
        fArr[2] = fArr[2] * 0.8f;
        return Color.HSVToColor(fArr);
    }

    private void c(String str, String str2, Throwable th) {
        k.d dVar = this.f17997b;
        if (dVar != null) {
            dVar.b(str, str2, th);
            a();
        }
    }

    private void d(String str) {
        k.d dVar = this.f17997b;
        if (dVar != null) {
            dVar.a(str);
            a();
        }
    }

    private AspectRatio e(String str) {
        return "square".equals(str) ? new AspectRatio(null, 1.0f, 1.0f) : "original".equals(str) ? new AspectRatio(this.f17996a.getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 1.0f) : "3x2".equals(str) ? new AspectRatio(null, 3.0f, 2.0f) : "4x3".equals(str) ? new AspectRatio(null, 4.0f, 3.0f) : "5x3".equals(str) ? new AspectRatio(null, 5.0f, 3.0f) : "5x4".equals(str) ? new AspectRatio(null, 5.0f, 4.0f) : "7x5".equals(str) ? new AspectRatio(null, 7.0f, 5.0f) : "16x9".equals(str) ? new AspectRatio(null, 16.0f, 9.0f) : new AspectRatio(this.f17996a.getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.yalantis.ucrop.a.C0095a f(com.yalantis.ucrop.a.C0095a r19, i5.j r20) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.hunghd.flutter.plugins.imagecropper.b.f(com.yalantis.ucrop.a$a, i5.j):com.yalantis.ucrop.a$a");
    }

    public void g(j jVar, k.d dVar) {
        Integer num;
        Double d8;
        Double d9;
        File file;
        String str = (String) jVar.a("source_path");
        Integer num2 = (Integer) jVar.a("max_width");
        Integer num3 = (Integer) jVar.a("max_height");
        Double d10 = (Double) jVar.a("ratio_x");
        Double d11 = (Double) jVar.a("ratio_y");
        String str2 = (String) jVar.a("crop_style");
        String str3 = (String) jVar.a("compress_format");
        Integer num4 = (Integer) jVar.a("compress_quality");
        ArrayList arrayList = (ArrayList) jVar.a("aspect_ratio_presets");
        String str4 = (String) jVar.a("android.init_aspect_ratio");
        this.f17997b = dVar;
        File cacheDir = this.f17996a.getCacheDir();
        if ("png".equals(str3)) {
            d9 = d11;
            StringBuilder sb = new StringBuilder();
            sb.append("image_cropper_");
            num = num3;
            d8 = d10;
            sb.append(new Date().getTime());
            sb.append(".png");
            file = new File(cacheDir, sb.toString());
        } else {
            num = num3;
            d8 = d10;
            d9 = d11;
            file = new File(cacheDir, "image_cropper_" + new Date().getTime() + ".jpg");
        }
        Uri uriFromFile = Uri.fromFile(new File(str));
        Uri uriFromFile2 = Uri.fromFile(file);
        a.C0095a c0095a = new a.C0095a();
        c0095a.e("png".equals(str3) ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG);
        c0095a.f(num4 != null ? num4.intValue() : 90);
        if ("circle".equals(str2)) {
            c0095a.d(true);
        }
        f(c0095a, jVar);
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                String str5 = (String) arrayList.get(i9);
                if (str5 != null) {
                    arrayList2.add(e(str5));
                    if (str5.equals(str4)) {
                        i8 = i9;
                    }
                }
            }
            c0095a.c(i8, (AspectRatio[]) arrayList2.toArray(new AspectRatio[0]));
        }
        com.yalantis.ucrop.a aVarG = com.yalantis.ucrop.a.d(uriFromFile, uriFromFile2).g(c0095a);
        if (num2 != null && num != null) {
            aVarG.f(num2.intValue(), num.intValue());
        }
        if (d8 != null && d9 != null) {
            aVarG.e(d8.floatValue(), d9.floatValue());
        }
        Activity activity = this.f17996a;
        activity.startActivityForResult(aVarG.b(activity), 69);
    }

    @Override // i5.m
    public boolean w(int i8, int i9, Intent intent) {
        if (i8 != 69) {
            return false;
        }
        if (i9 == -1) {
            d(this.f17998c.e(this.f17996a, com.yalantis.ucrop.a.c(intent)));
            return true;
        }
        if (i9 == 96) {
            Throwable thA = com.yalantis.ucrop.a.a(intent);
            c("crop_error", thA.getLocalizedMessage(), thA);
            return true;
        }
        k.d dVar = this.f17997b;
        if (dVar == null) {
            return false;
        }
        dVar.a(null);
        a();
        return true;
    }
}
