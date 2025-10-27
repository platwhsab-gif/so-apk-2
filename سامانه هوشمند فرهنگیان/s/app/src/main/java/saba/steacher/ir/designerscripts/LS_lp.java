package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lp {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("button1").vw.setLeft((int) (0.0d * i));
        linkedHashMap.get("button1").vw.setWidth((int) ((0.18d * i) - (0.0d * i)));
        linkedHashMap.get("button1").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button1").vw.setHeight((int) ((0.1d * i2) - (0.0d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.82d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((1.0d * i) - (0.82d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.1d * i2) - (0.0d * i2)));
        linkedHashMap.get("scrollview1").vw.setLeft(0);
        linkedHashMap.get("scrollview1").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("scrollview1").vw.setTop((int) (0.2d * i));
        linkedHashMap.get("scrollview1").vw.setHeight((int) ((0.82d * i2) - (0.2d * i)));
        linkedHashMap.get("d1").vw.setLeft((int) (0.15d * i));
        linkedHashMap.get("d1").vw.setWidth((int) ((0.85d * i) - (0.15d * i)));
        linkedHashMap.get("d1").vw.setTop((int) (0.04d * i2));
        linkedHashMap.get("d1").vw.setHeight((int) ((0.11d * i2) - (0.04d * i2)));
    }
}
