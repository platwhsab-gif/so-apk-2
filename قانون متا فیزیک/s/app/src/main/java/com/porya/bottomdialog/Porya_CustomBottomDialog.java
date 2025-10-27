package com.porya.bottomdialog;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.BA;
import bottomdialog.CustomBottomDialog1;
import bottomdialog.Item;

@BA.ActivityObject
@BA.Version(1.8f)
@BA.Author("Porya Najary")
@BA.ShortName("CustomBottomDialog")
/* loaded from: classes.dex */
public class Porya_CustomBottomDialog {
    private String EventName;
    private BA ba;
    private Item item1;
    private CustomBottomDialog1 por;

    public void Initialize(BA ba, String str) {
        this.ba = ba;
        this.EventName = str;
        this.por = new CustomBottomDialog1(ba.context);
    }

    public void title(String str, int i, int i2, float f) {
        this.por.title(str, i, i2, f);
    }

    public void cancelable(boolean z) {
        this.por.cancelable(z);
    }

    public void canceledOnTouchOutside(boolean z) {
        this.por.canceledOnTouchOutside(z);
    }

    public void Show() {
        this.por.setOnItemSelectedListener(new CustomBottomDialog1.OnItemSelectedListener() { // from class: com.porya.bottomdialog.Porya_CustomBottomDialog.1
            @Override // bottomdialog.CustomBottomDialog1.OnItemSelectedListener
            public boolean onItemSelected(int i) {
                if (Porya_CustomBottomDialog.this.ba.subExists(Porya_CustomBottomDialog.this.EventName.toLowerCase() + "_onitemsclick")) {
                    Porya_CustomBottomDialog.this.ba.raiseEventFromDifferentThread(Porya_CustomBottomDialog.this.ba.context, null, 0, Porya_CustomBottomDialog.this.EventName.toLowerCase() + "_onitemsclick", true, new Object[]{Integer.valueOf(i)});
                }
                return false;
            }
        });
        this.por.show();
    }

    public void dismiss() {
        this.por.dismiss();
    }

    public Item item(String str, Drawable drawable, int i) {
        this.item1 = new Item();
        this.item1.setTitle(str);
        this.item1.setIcon(drawable);
        this.item1.setId(i);
        return this.item1;
    }

    public void addItem(Item item, int i, Boolean bool, Typeface typeface, int i2, int i3, Float f) {
        this.por.addItem(item, i, bool, typeface, i2, i3, f);
    }

    public int getId() {
        return this.item1.getId();
    }

    public void setBackgroundColor(int i) {
        this.por.BackgroundColor(i);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.por.BackgroundDrawable(drawable);
    }
}
