package de.amberhome.objects.appcompat;

import android.R;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v4.view.ViewCompat;
import android.util.TypedValue;
import android.view.View;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;

@BA.ActivityObject
@BA.Version(3.52f)
@BA.Author("Markus Stipp")
@BA.ShortName("AppCompat")
/* loaded from: classes.dex */
public class AppCompatBase {
    public int GetThemeAttribute(BA ba, String AttributeName) {
        TypedValue resId = new TypedValue();
        if (ba.context.getTheme().resolveAttribute(BA.applicationContext.getResources().getIdentifier(AttributeName, "attr", BA.packageName), resId, true)) {
            return resId.data;
        }
        return -1;
    }

    public void SetElevation(View View, float Elevation) {
        ViewCompat.setElevation(View, Elevation);
    }

    public float GetElevation(View View) {
        return ViewCompat.getElevation(View);
    }

    public int GetMaterialActionBarHeight(BA ba) {
        if (Common.GetDeviceLayoutValues(ba).getApproximateScreenSize() > 6.5d) {
            return Common.DipToCurrent(64);
        }
        if (Common.GetDeviceLayoutValues(ba).Width > Common.GetDeviceLayoutValues(ba).Height) {
            return Common.DipToCurrent(48);
        }
        return Common.DipToCurrent(56);
    }

    public Drawable UnWrapDrawable(Drawable drawable) {
        return DrawableCompat.unwrap(drawable);
    }

    public void SetDrawableTint(Drawable drawable, int Color) {
        DrawableCompat.setTint(DrawableCompat.wrap(drawable), Color);
    }

    @SuppressLint({"InlinedApi"})
    public int GetStdActionBarHeight(BA ba) {
        TypedArray styledAttributes = ba.context.getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize});
        int actionBarSize = (int) styledAttributes.getDimension(0, 0.0f);
        styledAttributes.recycle();
        return actionBarSize;
    }

    @SuppressLint({"InlinedApi"})
    public int GetStatusBarHeight(BA ba) throws Resources.NotFoundException {
        int resourceId = ba.context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId <= 0) {
            return 0;
        }
        int result = ba.context.getResources().getDimensionPixelSize(resourceId);
        return result;
    }

    public int GetNavigationBarHeight(BA ba) throws Resources.NotFoundException {
        int resourceId = ba.context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (resourceId <= 0) {
            return 0;
        }
        int result = ba.context.getResources().getDimensionPixelSize(resourceId);
        return result;
    }

    public void SetClickEffect(BA ba, View View, boolean Borderless) {
        int[] attrs;
        if (Borderless) {
            attrs = new int[]{anywheresoftware.b4a.objects.R.attr.selectableItemBackgroundBorderless};
        } else {
            attrs = new int[]{anywheresoftware.b4a.objects.R.attr.selectableItemBackground};
        }
        TypedArray typedArray = ba.activity.obtainStyledAttributes(attrs);
        int backgroundResource = typedArray.getResourceId(0, 0);
        View.setBackgroundResource(backgroundResource);
    }
}
