package com.porya.bottomdialog;

import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.BA;
import bottomdialog.BottomDialog;
import bottomdialog.Item;

@BA.ActivityObject
@BA.Author("Porya Najary")
@BA.ShortName("BottomDialog")
/* loaded from: classes.dex */
public class Porya_BottomDialog {
    private String EventName;
    private BA ba;
    private Item item1;
    private BottomDialog por;

    public void Initialize(BA ba, String str) {
        this.ba = ba;
        this.EventName = str;
        this.por = new BottomDialog(ba.context);
    }

    public void title(String str, int i) {
        this.por.title(str, i);
    }

    public void cancelable(boolean z) {
        this.por.cancelable(z);
    }

    public void canceledOnTouchOutside(boolean z) {
        this.por.canceledOnTouchOutside(z);
    }

    public void Show() {
        this.por.setOnItemSelectedListener(new BottomDialog.OnItemSelectedListener() { // from class: com.porya.bottomdialog.Porya_BottomDialog.1
            @Override // bottomdialog.BottomDialog.OnItemSelectedListener
            public boolean onItemSelected(int i) {
                if (Porya_BottomDialog.this.ba.subExists(Porya_BottomDialog.this.EventName.toLowerCase() + "_onitemsclick")) {
                    Porya_BottomDialog.this.ba.raiseEventFromDifferentThread(Porya_BottomDialog.this.ba.context, null, 0, Porya_BottomDialog.this.EventName.toLowerCase() + "_onitemsclick", true, new Object[]{Integer.valueOf(i)});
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

    public void addItem(Item item, int i, Boolean bool) {
        this.por.addItem(item, i, bool);
    }

    public int getId() {
        return this.item1.getId();
    }
}
