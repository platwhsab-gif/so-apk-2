package anywheresoftware.b4a.objects.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("BitmapDrawable")
/* loaded from: classes.dex */
public class BitmapDrawable extends AbsObjectWrapper<android.graphics.drawable.BitmapDrawable> {
    public void Initialize(Bitmap Bitmap) {
        android.graphics.drawable.BitmapDrawable bd = new android.graphics.drawable.BitmapDrawable(BA.applicationContext.getResources(), Bitmap);
        setObject(bd);
    }

    public Bitmap getBitmap() {
        return getObject().getBitmap();
    }

    public int getGravity() {
        return getObject().getGravity();
    }

    public void setGravity(int value) {
        getObject().setGravity(value);
    }

    @BA.Hide
    public static Drawable build(Object prev, HashMap<String, Object> d, boolean designer, Object tag) throws IOException {
        String Dir;
        String file = ((String) d.get("file")).toLowerCase(BA.cul);
        if (file.length() == 0) {
            return null;
        }
        if (designer) {
            Dir = File.getDirInternal();
        } else {
            Dir = File.getDirAssets();
        }
        BitmapDrawable bd = new BitmapDrawable();
        CanvasWrapper.BitmapWrapper bw = new CanvasWrapper.BitmapWrapper();
        bw.Initialize(Dir, file);
        bd.Initialize(bw.getObject());
        Integer gravity = (Integer) d.get("gravity");
        if (gravity != null) {
            bd.getObject().setGravity(gravity.intValue());
        }
        return bd.getObject();
    }
}
