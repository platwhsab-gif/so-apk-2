package saba.hawzah.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lbank {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("button1").vw.setLeft((int) (0.0d * i));
        linkedHashMap.get("button1").vw.setWidth((int) ((0.18d * i) - (0.0d * i)));
        linkedHashMap.get("button1").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button1").vw.setHeight((int) ((0.12d * i2) - (0.0d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.82d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((1.0d * i) - (0.82d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.12d * i2) - (0.0d * i2)));
        linkedHashMap.get("btn1").vw.setLeft((int) (0.5d * i));
        linkedHashMap.get("btn1").vw.setWidth((int) ((0.85d * i) - (0.5d * i)));
        linkedHashMap.get("btn1").vw.setTop((int) (0.2d * i2));
        linkedHashMap.get("btn1").vw.setHeight((int) ((0.4d * i2) - (0.2d * i2)));
        linkedHashMap.get("btn2").vw.setLeft((int) (0.15d * i));
        linkedHashMap.get("btn2").vw.setWidth((int) ((0.49d * i) - (0.15d * i)));
        linkedHashMap.get("btn2").vw.setTop((int) (0.2d * i2));
        linkedHashMap.get("btn2").vw.setHeight((int) ((0.4d * i2) - (0.2d * i2)));
        linkedHashMap.get("btn3").vw.setLeft((int) (0.5d * i));
        linkedHashMap.get("btn3").vw.setWidth((int) ((0.85d * i) - (0.5d * i)));
        linkedHashMap.get("btn3").vw.setTop((int) (0.58d * i2));
        linkedHashMap.get("btn3").vw.setHeight((int) ((0.78d * i2) - (0.58d * i2)));
        linkedHashMap.get("btn4").vw.setLeft((int) (0.15d * i));
        linkedHashMap.get("btn4").vw.setWidth((int) ((0.49d * i) - (0.15d * i)));
        linkedHashMap.get("btn4").vw.setTop((int) (0.58d * i2));
        linkedHashMap.get("btn4").vw.setHeight((int) ((0.78d * i2) - (0.58d * i2)));
        linkedHashMap.get("btn5").vw.setLeft((int) (0.34d * i));
        linkedHashMap.get("btn5").vw.setWidth((int) ((0.66d * i) - (0.34d * i)));
        linkedHashMap.get("btn5").vw.setTop((int) (0.4d * i2));
        linkedHashMap.get("btn5").vw.setHeight((int) ((0.58d * i2) - (0.4d * i2)));
    }
}
