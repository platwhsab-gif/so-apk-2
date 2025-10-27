package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_page {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("label1").vw.setLeft(0);
        linkedHashMap.get("label1").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("label1").vw.setTop(0);
        linkedHashMap.get("label1").vw.setHeight((int) ((0.1d * i2) - 0.0d));
        linkedHashMap.get("button1").vw.setLeft((int) ((0.07d * i) - (linkedHashMap.get("button1").vw.getWidth() / 2)));
        linkedHashMap.get("button1").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("button1").vw.getHeight() / 2)));
        linkedHashMap.get("label2").vw.setLeft((int) (0.15d * i));
        linkedHashMap.get("label2").vw.setWidth((int) ((0.8d * i) - (0.15d * i)));
        linkedHashMap.get("label2").vw.setTop((int) (0.02d * i2));
        linkedHashMap.get("label2").vw.setHeight((int) ((0.08d * i2) - (0.02d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) ((0.9d * i) - (linkedHashMap.get("button2").vw.getWidth() / 2)));
        linkedHashMap.get("button2").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("button2").vw.getHeight() / 2)));
        linkedHashMap.get("imageview1").vw.setLeft((int) (0.01d * i));
        linkedHashMap.get("imageview1").vw.setWidth((int) ((0.99d * i) - (0.01d * i)));
        linkedHashMap.get("imageview1").vw.setTop((int) (0.1d * i2));
        linkedHashMap.get("imageview1").vw.setHeight((int) ((0.5d * i2) - (0.1d * i2)));
        linkedHashMap.get("scrollview1").vw.setLeft((int) (0.01d * i));
        linkedHashMap.get("scrollview1").vw.setWidth((int) ((0.99d * i) - (0.01d * i)));
        linkedHashMap.get("scrollview1").vw.setTop((int) (0.51d * i2));
        linkedHashMap.get("scrollview1").vw.setHeight((int) ((0.99d * i2) - (0.51d * i2)));
        linkedHashMap.get("label3").vw.setTop(0);
        linkedHashMap.get("label3").vw.setHeight((int) ((0.1d * i2) - 0.0d));
        linkedHashMap.get("label3").vw.setLeft((int) (0.75d * i));
        linkedHashMap.get("label3").vw.setWidth((int) ((1.0d * i) - (0.75d * i)));
        linkedHashMap.get("label4").vw.setTop(0);
        linkedHashMap.get("label4").vw.setHeight((int) ((0.1d * i2) - 0.0d));
        linkedHashMap.get("label4").vw.setLeft(0);
        linkedHashMap.get("label4").vw.setWidth((int) ((0.25d * i) - 0.0d));
        linkedHashMap.get("img").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("img").vw.getWidth() / 2)));
        linkedHashMap.get("img").vw.setTop((int) ((0.5d * i2) - (linkedHashMap.get("img").vw.getHeight() / 2)));
        linkedHashMap.get("label5").vw.setLeft(0);
        linkedHashMap.get("label5").vw.setWidth((int) ((1.0d * i) - 0.0d));
        linkedHashMap.get("label5").vw.setTop(0);
        linkedHashMap.get("label5").vw.setHeight((int) ((1.0d * i2) - 0.0d));
    }
}
