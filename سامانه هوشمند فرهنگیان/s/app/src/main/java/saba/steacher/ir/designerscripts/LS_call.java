package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_call {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("button1").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("button1").vw.getWidth() / 2)));
        linkedHashMap.get("button1").vw.setTop((int) ((0.85d * i2) - (linkedHashMap.get("button1").vw.getHeight() / 2)));
        linkedHashMap.get("label1").vw.setLeft(0);
        linkedHashMap.get("label1").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("label1").vw.setTop((int) (i2 * 0.1d));
        linkedHashMap.get("label1").vw.setHeight((int) ((0.8d * i2) - (i2 * 0.1d)));
        linkedHashMap.get("openlist").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("openlist").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("openlist").vw.getHeight() / 2)));
    }
}
