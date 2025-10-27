package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_contactus {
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
        linkedHashMap.get("label3").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("label3").vw.getWidth() / 2)));
        linkedHashMap.get("label3").vw.setTop((int) (0.11d * i2));
        linkedHashMap.get("label3").vw.setHeight((int) ((0.75d * i2) - (0.11d * i2)));
        linkedHashMap.get("label4").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("label4").vw.getWidth() / 2)));
        linkedHashMap.get("label4").vw.setTop((int) ((0.35d * i2) - (linkedHashMap.get("label4").vw.getHeight() / 2)));
        linkedHashMap.get("imageview1").vw.setLeft((int) ((0.4d * i) - (linkedHashMap.get("imageview1").vw.getWidth() / 2)));
        linkedHashMap.get("imageview1").vw.setTop((int) ((0.65d * i2) - (linkedHashMap.get("imageview1").vw.getHeight() / 2)));
        linkedHashMap.get("imageview2").vw.setLeft((int) ((0.6d * i) - (linkedHashMap.get("imageview2").vw.getWidth() / 2)));
        linkedHashMap.get("imageview2").vw.setTop((int) ((0.65d * i2) - (linkedHashMap.get("imageview2").vw.getHeight() / 2)));
    }
}
