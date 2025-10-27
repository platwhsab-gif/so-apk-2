package anywheresoftware.b4a.keywords.constants;

import android.graphics.Typeface;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;

@BA.ShortName("Typeface")
/* loaded from: classes.dex */
public class TypefaceWrapper extends AbsObjectWrapper<Typeface> {
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final Typeface DEFAULT = Typeface.DEFAULT;
    public static final Typeface DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
    public static final Typeface SANS_SERIF = Typeface.SANS_SERIF;
    public static final Typeface SERIF = Typeface.SERIF;
    public static final Typeface MONOSPACE = Typeface.MONOSPACE;

    public static Typeface CreateNew(Typeface Typeface1, int Style) {
        return Typeface.create(Typeface1, Style);
    }

    public static Typeface LoadFromAssets(String FileName) throws IOException {
        return File.virtualAssetsFolder != null ? Typeface.createFromFile(new java.io.File(File.virtualAssetsFolder, File.getUnpackedVirtualAssetFile(FileName))) : Typeface.createFromAsset(BA.applicationContext.getAssets(), FileName.toLowerCase(BA.cul));
    }

    public static Typeface getFONTAWESOME() {
        return TextViewWrapper.getTypeface(TextViewWrapper.fontAwesomeFile);
    }

    public static Typeface getMATERIALICONS() {
        return TextViewWrapper.getTypeface(TextViewWrapper.materialIconsFile);
    }
}
