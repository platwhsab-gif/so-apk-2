package uk.co.martinpearman.b4a.androidresources;

import android.R;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import java.lang.reflect.Field;

@BA.Version(1.4f)
@BA.Author("Martin Pearman")
@BA.ShortName("AndroidResources")
/* loaded from: classes.dex */
public class AndroidResources {
    public static Drawable GetAndroidDrawable(String ResourceName) {
        int resourceId = Resources.getSystem().getIdentifier(ResourceName, "drawable", "android");
        if (resourceId == 0) {
            return null;
        }
        return Resources.getSystem().getDrawable(resourceId);
    }

    public static Map GetAndroidDrawables(Map ResourceNames) {
        Resources resources = Resources.getSystem();
        int j = ResourceNames.getSize();
        for (int i = 0; i < j; i++) {
            String resourceName = (String) ResourceNames.GetKeyAt(i);
            int resourceId = resources.getIdentifier(resourceName, "drawable", "android");
            if (resourceId != 0) {
                ResourceNames.Put(resourceName, resources.getDrawable(resourceId));
            }
        }
        return ResourceNames;
    }

    public static List GetAndroidDrawableNames() throws SecurityException {
        List list = new List();
        list.Initialize();
        Field[] drawables = R.drawable.class.getFields();
        for (Field f : drawables) {
            try {
                list.Add(f.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static String GetAndroidString(String ResourceName) {
        int resourceId = Resources.getSystem().getIdentifier(ResourceName, "string", "android");
        if (resourceId == 0) {
            return null;
        }
        return Resources.getSystem().getString(resourceId);
    }

    public static Map GetAndroidStrings(Map ResourceNames) {
        Resources resources = Resources.getSystem();
        int j = ResourceNames.getSize();
        for (int i = 0; i < j; i++) {
            String resourceName = (String) ResourceNames.GetKeyAt(i);
            int resourceId = resources.getIdentifier(resourceName, "string", "android");
            if (resourceId != 0) {
                ResourceNames.Put(resourceName, resources.getDrawable(resourceId));
            }
        }
        return ResourceNames;
    }

    public static List GetAndroidStringNames() throws SecurityException {
        List list = new List();
        list.Initialize();
        Field[] strings = R.string.class.getFields();
        for (Field f : strings) {
            try {
                list.Add(f.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static Drawable GetApplicationDrawable(String ResourceName) {
        int resourceId = BA.applicationContext.getResources().getIdentifier(ResourceName, "drawable", BA.packageName);
        if (resourceId == 0) {
            return null;
        }
        return BA.applicationContext.getResources().getDrawable(resourceId);
    }

    public static Map GetApplicationDrawables(Map ResourceNames) {
        Resources resources = BA.applicationContext.getResources();
        String packageName = BA.packageName;
        int j = ResourceNames.getSize();
        for (int i = 0; i < j; i++) {
            String resourceName = (String) ResourceNames.GetKeyAt(i);
            int resourceId = resources.getIdentifier(resourceName, "drawable", packageName);
            if (resourceId != 0) {
                ResourceNames.Put(resourceName, resources.getDrawable(resourceId));
            }
        }
        return ResourceNames;
    }

    public static String GetApplicationString(String ResourceName) {
        int resourceId = BA.applicationContext.getResources().getIdentifier(ResourceName, "string", BA.packageName);
        if (resourceId == 0) {
            return null;
        }
        return BA.applicationContext.getResources().getString(resourceId);
    }

    public static Map GetApplicationStrings(Map ResourceNames) {
        Resources resources = BA.applicationContext.getResources();
        String packageName = BA.packageName;
        int j = ResourceNames.getSize();
        for (int i = 0; i < j; i++) {
            String resourceName = (String) ResourceNames.GetKeyAt(i);
            int resourceId = resources.getIdentifier(resourceName, "string", packageName);
            if (resourceId != 0) {
                ResourceNames.Put(resourceName, resources.getString(resourceId));
            }
        }
        return ResourceNames;
    }
}
