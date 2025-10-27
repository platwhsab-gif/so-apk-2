package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lmain {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("imageview1").vw.setTop((int) (i * 0.0d));
        linkedHashMap.get("imageview1").vw.setHeight((int) ((i2 * 1.0d) - (i * 0.0d)));
        linkedHashMap.get("imageview1").vw.setLeft((int) (i * 0.0d));
        linkedHashMap.get("imageview1").vw.setWidth((int) ((i * 1.0d) - (i * 0.0d)));
    }
}
