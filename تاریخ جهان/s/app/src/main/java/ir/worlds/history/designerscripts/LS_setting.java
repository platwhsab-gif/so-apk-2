package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_setting {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("label1").vw.setLeft(0);
        linkedHashMap.get("label1").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("label1").vw.setTop(0);
        linkedHashMap.get("label1").vw.setHeight((int) ((0.1d * i2) - 0.0d));
        linkedHashMap.get("button1").vw.setLeft((int) ((0.07d * i) - (linkedHashMap.get("button1").vw.getWidth() / 2)));
        linkedHashMap.get("button1").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("button1").vw.getHeight() / 2)));
        linkedHashMap.get("label2").vw.setLeft((int) (0.4d * i));
        linkedHashMap.get("label2").vw.setWidth((int) ((0.8d * i) - (0.4d * i)));
        linkedHashMap.get("label2").vw.setTop((int) (0.02d * i2));
        linkedHashMap.get("label2").vw.setHeight((int) ((0.08d * i2) - (0.02d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) ((0.9d * i) - (linkedHashMap.get("button2").vw.getWidth() / 2)));
        linkedHashMap.get("button2").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("button2").vw.getHeight() / 2)));
        linkedHashMap.get("label4").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("label4").vw.getWidth() / 2)));
        linkedHashMap.get("label4").vw.setTop((int) (0.11d * i2));
        linkedHashMap.get("label4").vw.setHeight((int) ((0.98d * i2) - (0.11d * i2)));
        linkedHashMap.get("label4").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("label4").vw.setWidth((int) ((0.98d * i) - (0.02d * i)));
        linkedHashMap.get("seekbar1").vw.setLeft((int) (0.07d * i));
        linkedHashMap.get("seekbar1").vw.setWidth((int) ((0.6d * i) - (0.07d * i)));
        linkedHashMap.get("seekbar1").vw.setTop((int) ((0.2d * i2) - (linkedHashMap.get("seekbar1").vw.getHeight() / 2)));
        linkedHashMap.get("spinner1").vw.setLeft((int) (0.07d * i));
        linkedHashMap.get("spinner1").vw.setWidth((int) ((0.6d * i) - (0.07d * i)));
        linkedHashMap.get("spinner1").vw.setTop((int) (0.31d * i2));
        linkedHashMap.get("spinner1").vw.setHeight((int) ((0.37d * i2) - (0.31d * i2)));
        linkedHashMap.get("label9").vw.setLeft((int) (0.07d * i));
        linkedHashMap.get("label9").vw.setWidth((int) ((0.93d * i) - (0.07d * i)));
        linkedHashMap.get("label9").vw.setTop((int) (0.6d * i2));
        linkedHashMap.get("label9").vw.setHeight((int) ((0.85d * i2) - (0.6d * i2)));
        linkedHashMap.get("button3").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("button3").vw.getWidth() / 2)));
        linkedHashMap.get("button3").vw.setTop((int) ((0.9d * i2) - (linkedHashMap.get("button3").vw.getHeight() / 2)));
        linkedHashMap.get("label3").vw.setLeft((int) (0.65d * i));
        linkedHashMap.get("label3").vw.setWidth((int) ((0.92d * i) - (0.65d * i)));
        linkedHashMap.get("label3").vw.setTop((int) (0.12d * i2));
        linkedHashMap.get("label3").vw.setHeight((int) ((0.18d * i2) - (0.12d * i2)));
        linkedHashMap.get("label5").vw.setLeft((int) (0.65d * i));
        linkedHashMap.get("label5").vw.setWidth((int) ((0.92d * i) - (0.65d * i)));
        linkedHashMap.get("label5").vw.setTop((int) (0.24d * i2));
        linkedHashMap.get("label5").vw.setHeight((int) ((0.3d * i2) - (0.24d * i2)));
        linkedHashMap.get("label7").vw.setLeft((int) (0.65d * i));
        linkedHashMap.get("label7").vw.setWidth((int) ((0.92d * i) - (0.65d * i)));
        linkedHashMap.get("label7").vw.setTop((int) (0.38d * i2));
        linkedHashMap.get("label7").vw.setHeight((int) ((0.44d * i2) - (0.38d * i2)));
        linkedHashMap.get("checkbox1").vw.setLeft((int) (0.07d * i));
        linkedHashMap.get("checkbox1").vw.setWidth((int) ((0.6d * i) - (0.07d * i)));
        linkedHashMap.get("checkbox1").vw.setTop((int) (0.45d * i2));
        linkedHashMap.get("checkbox1").vw.setHeight((int) ((0.51d * i2) - (0.45d * i2)));
        linkedHashMap.get("button4").vw.setLeft((int) (0.07d * i));
        linkedHashMap.get("button4").vw.setWidth((int) ((0.93d * i) - (0.07d * i)));
        linkedHashMap.get("button4").vw.setTop((int) (0.52d * i2));
        linkedHashMap.get("button4").vw.setHeight((int) ((0.58d * i2) - (0.52d * i2)));
    }
}
