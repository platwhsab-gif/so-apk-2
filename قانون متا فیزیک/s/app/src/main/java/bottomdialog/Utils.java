package bottomdialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;

/* loaded from: classes.dex */
public class Utils {
    public static ColorStateList colorStateListIcon(Context context) {
        return new ColorStateList(new int[][]{new int[]{16842910}, new int[]{StateListDrawable.State_Disabled}, new int[]{StateListDrawable.State_Unchecked}, new int[]{16842919}}, new int[]{getTextColorSecondary(context), getPrimaryColor(context), getPrimaryColor(context), getPrimaryColor(context)});
    }

    public static ColorStateList colorStateListText(Context context) {
        return new ColorStateList(new int[][]{new int[]{16842910}, new int[]{StateListDrawable.State_Disabled}, new int[]{StateListDrawable.State_Unchecked}, new int[]{16842919}}, new int[]{getTextColorPrimary(context), getPrimaryColor(context), getPrimaryColor(context), getPrimaryColor(context)});
    }

    public static int getTextColorPrimary(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.textColorPrimary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int getTextColorSecondary(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.textColorSecondary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int getPrimaryColor(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.colorPrimary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int getAccentColor(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.colorAccent});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }
}
