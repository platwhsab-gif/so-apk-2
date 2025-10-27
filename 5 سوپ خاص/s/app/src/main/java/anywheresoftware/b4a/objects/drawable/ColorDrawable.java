package anywheresoftware.b4a.objects.drawable;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.objects.ViewWrapper;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("ColorDrawable")
/* loaded from: classes.dex */
public class ColorDrawable extends AbsObjectWrapper<Drawable> {
    public void Initialize(int Color, int CornerRadius) {
        if (CornerRadius == 0) {
            setObject(new android.graphics.drawable.ColorDrawable(Color));
            return;
        }
        GradientDrawableWithCorners gd = new GradientDrawableWithCorners(GradientDrawable.Orientation.BL_TR, new int[]{Color, Color});
        gd.setCornerRadius(CornerRadius);
        setObject(gd);
    }

    @BA.Hide
    public static class GradientDrawableWithCorners extends android.graphics.drawable.GradientDrawable {
        public float cornerRadius;

        public GradientDrawableWithCorners(GradientDrawable.Orientation o, int[] colors) {
            super(o, colors);
        }

        @Override // android.graphics.drawable.GradientDrawable
        public void setCornerRadius(float radius) {
            super.setCornerRadius(radius);
            this.cornerRadius = radius;
        }
    }

    @BA.Hide
    public static Drawable build(Object prev, HashMap<String, Object> d, boolean designer, Object tag) {
        int alpha = ((Integer) d.get("alpha")).intValue();
        int solidColor = ((Integer) d.get("color")).intValue();
        if (solidColor == -984833) {
            if (!designer) {
                return null;
            }
            Drawable dr = (Drawable) ViewWrapper.getDefault((View) prev, "background", null);
            if (dr == null) {
                Drawable dr2 = new android.graphics.drawable.ColorDrawable(0);
                return dr2;
            }
        }
        int color = (alpha << 24) | ((solidColor << 8) >>> 8);
        Integer corners = (Integer) d.get("cornerRadius");
        if (corners == null) {
            corners = 0;
        }
        ColorDrawable cd = new ColorDrawable();
        cd.Initialize(color, (int) (BALayout.getDeviceScale() * corners.intValue()));
        return cd.getObject();
    }
}
