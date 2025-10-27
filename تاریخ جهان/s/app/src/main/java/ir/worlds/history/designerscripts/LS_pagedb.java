package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_pagedb {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("label99").vw.setLeft(0);
        linkedHashMap.get("label99").vw.setWidth((int) ((i * 1.0d) - 0.0d));
        linkedHashMap.get("label99").vw.setTop(0);
        linkedHashMap.get("label99").vw.setHeight((int) ((i2 * 1.0d) - 0.0d));
        linkedHashMap.get("label98").vw.setLeft((int) (i * 0.01d));
        linkedHashMap.get("label98").vw.setWidth((int) ((0.96d * i) - (i * 0.01d)));
        linkedHashMap.get("label98").vw.setTop(0);
        linkedHashMap.get("label98").vw.setHeight((int) ((i2 * 1.0d) - 0.0d));
    }
}
