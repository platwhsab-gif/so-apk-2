package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_contentdb {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("panel1").vw.setLeft(0);
        linkedHashMap.get("panel1").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("panel1").vw.setTop(0);
        linkedHashMap.get("panel1").vw.setHeight((int) ((0.1d * i2) - 0.0d));
        linkedHashMap.get("label3").vw.setLeft((int) (0.0d * i));
        linkedHashMap.get("label3").vw.setWidth((int) ((0.98d * i) - (0.0d * i)));
        linkedHashMap.get("label3").vw.setTop((int) (0.02d * i2));
        linkedHashMap.get("label3").vw.setHeight((int) ((0.08d * i2) - (0.02d * i2)));
        linkedHashMap.get("label5").vw.setLeft((int) (0.01d * i));
        linkedHashMap.get("label5").vw.setWidth((int) ((0.99d * i) - (0.01d * i)));
        linkedHashMap.get("label5").vw.setTop((int) (0.002d * i2));
        linkedHashMap.get("label5").vw.setHeight((int) ((0.1d * i2) - (0.002d * i2)));
    }
}
