package io.flutter.plugins.imagepicker;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import i5.j;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f12688a;

    d(Context context) {
        this.f12688a = context.getSharedPreferences("flutter_image_picker_shared_preference", 0);
    }

    private void h(Double d8, Double d9, int i8) {
        SharedPreferences.Editor editorEdit = this.f12688a.edit();
        if (d8 != null) {
            editorEdit.putLong("flutter_image_picker_max_width", Double.doubleToRawLongBits(d8.doubleValue()));
        }
        if (d9 != null) {
            editorEdit.putLong("flutter_image_picker_max_height", Double.doubleToRawLongBits(d9.doubleValue()));
        }
        if (i8 <= -1 || i8 >= 101) {
            editorEdit.putInt("flutter_image_picker_image_quality", 100);
        } else {
            editorEdit.putInt("flutter_image_picker_image_quality", i8);
        }
        editorEdit.apply();
    }

    private void i(String str) {
        this.f12688a.edit().putString("flutter_image_picker_type", str).apply();
    }

    void a() {
        this.f12688a.edit().clear().apply();
    }

    Map<String, Object> b() {
        boolean z8;
        HashMap map = new HashMap();
        boolean z9 = true;
        if (this.f12688a.contains("flutter_image_picker_image_path")) {
            map.put("path", this.f12688a.getString("flutter_image_picker_image_path", ""));
            z8 = true;
        } else {
            z8 = false;
        }
        if (this.f12688a.contains("flutter_image_picker_error_code")) {
            map.put("errorCode", this.f12688a.getString("flutter_image_picker_error_code", ""));
            if (this.f12688a.contains("flutter_image_picker_error_message")) {
                map.put("errorMessage", this.f12688a.getString("flutter_image_picker_error_message", ""));
            }
        } else {
            z9 = z8;
        }
        if (z9) {
            if (this.f12688a.contains("flutter_image_picker_type")) {
                map.put("type", this.f12688a.getString("flutter_image_picker_type", ""));
            }
            if (this.f12688a.contains("flutter_image_picker_max_width")) {
                map.put("maxWidth", Double.valueOf(Double.longBitsToDouble(this.f12688a.getLong("flutter_image_picker_max_width", 0L))));
            }
            if (this.f12688a.contains("flutter_image_picker_max_height")) {
                map.put("maxHeight", Double.valueOf(Double.longBitsToDouble(this.f12688a.getLong("flutter_image_picker_max_height", 0L))));
            }
            map.put("imageQuality", this.f12688a.contains("flutter_image_picker_image_quality") ? Integer.valueOf(this.f12688a.getInt("flutter_image_picker_image_quality", 100)) : 100);
        }
        return map;
    }

    String c() {
        return this.f12688a.getString("flutter_image_picker_pending_image_uri", "");
    }

    void d(j jVar) {
        h((Double) jVar.a("maxWidth"), (Double) jVar.a("maxHeight"), jVar.a("imageQuality") == null ? 100 : ((Integer) jVar.a("imageQuality")).intValue());
    }

    void e(Uri uri) {
        this.f12688a.edit().putString("flutter_image_picker_pending_image_uri", uri.getPath()).apply();
    }

    void f(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f12688a.edit();
        if (str != null) {
            editorEdit.putString("flutter_image_picker_image_path", str);
        }
        if (str2 != null) {
            editorEdit.putString("flutter_image_picker_error_code", str2);
        }
        if (str3 != null) {
            editorEdit.putString("flutter_image_picker_error_message", str3);
        }
        editorEdit.apply();
    }

    void g(String str) {
        String str2;
        if (str.equals("pickImage")) {
            str2 = "image";
        } else if (!str.equals("pickVideo")) {
            return;
        } else {
            str2 = "video";
        }
        i(str2);
    }
}
