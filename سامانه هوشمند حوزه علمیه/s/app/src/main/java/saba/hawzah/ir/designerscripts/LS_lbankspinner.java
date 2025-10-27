package saba.hawzah.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lbankspinner {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("panel1").vw.setLeft((int) (0.16d * i));
        linkedHashMap.get("panel1").vw.setWidth((int) ((0.84d * i) - (0.16d * i)));
        linkedHashMap.get("panel1").vw.setTop((int) (0.1d * i2));
        linkedHashMap.get("panel1").vw.setHeight((int) ((1.0d * i2) - (0.1d * i2)));
        linkedHashMap.get("spinner1").vw.setLeft((int) (0.2d * i));
        linkedHashMap.get("spinner1").vw.setWidth((int) ((0.8d * i) - (0.2d * i)));
        linkedHashMap.get("spinner1").vw.setTop((int) (0.01d * i2));
        linkedHashMap.get("spinner1").vw.setHeight((int) ((0.1d * i2) - (0.01d * i2)));
        linkedHashMap.get("button1").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("button1").vw.setWidth((int) ((0.14d * i) - (0.02d * i)));
        linkedHashMap.get("button1").vw.setTop((int) (0.2d * i2));
        linkedHashMap.get("button1").vw.setHeight((int) ((0.4d * i2) - (0.2d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((0.14d * i) - (0.02d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.45d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.65d * i2) - (0.45d * i2)));
        linkedHashMap.get("button3").vw.setLeft((int) (0.86d * i));
        linkedHashMap.get("button3").vw.setWidth((int) ((0.98d * i) - (0.86d * i)));
        linkedHashMap.get("button3").vw.setTop((int) (0.2d * i2));
        linkedHashMap.get("button3").vw.setHeight((int) ((0.4d * i2) - (0.2d * i2)));
        linkedHashMap.get("button4").vw.setLeft((int) (0.86d * i));
        linkedHashMap.get("button4").vw.setWidth((int) ((0.98d * i) - (0.86d * i)));
        linkedHashMap.get("button4").vw.setTop((int) (0.45d * i2));
        linkedHashMap.get("button4").vw.setHeight((int) ((0.65d * i2) - (0.45d * i2)));
    }
}
