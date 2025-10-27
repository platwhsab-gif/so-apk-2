package de.amberhome.objects.appcompat;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.ShortName("ACActionBar")
/* loaded from: classes.dex */
public class ACActionBar {
    private ActionBar mActionBar;

    public void Initialize(BA ba) throws Exception {
        this.mActionBar = ((AppCompatActivity) ba.context).getSupportActionBar();
    }

    public void Show() {
        this.mActionBar.show();
    }

    public void Hide() {
        this.mActionBar.hide();
    }

    public boolean IsShowing() {
        return this.mActionBar.isShowing();
    }

    public void setHomeVisible(boolean Value) {
        this.mActionBar.setDisplayShowHomeEnabled(Value);
    }

    public void setTitleVisible(boolean Value) {
        this.mActionBar.setDisplayShowTitleEnabled(Value);
    }

    @BA.Hide
    public void setHomeButtonEnabled(boolean Value) {
        this.mActionBar.setHomeButtonEnabled(Value);
    }

    public void setIcon(Drawable Icon) {
        this.mActionBar.setIcon(Icon);
    }

    @BA.Hide
    public void InvalidateOptionsMenu(BA ba) {
        ActivityCompat.invalidateOptionsMenu(ba.activity);
    }

    public void setUpIndicatorDrawable(Drawable Icon) {
        this.mActionBar.setHomeAsUpIndicator(Icon);
    }

    public void setUpIndicatorBitmap(Bitmap Bitmap) {
        this.mActionBar.setHomeAsUpIndicator(new BitmapDrawable(Bitmap));
    }

    public void setShowUpIndicator(boolean b) {
        this.mActionBar.setDisplayHomeAsUpEnabled(b);
    }

    public String getSubtitle() {
        return String.valueOf(this.mActionBar.getSubtitle() == null ? "" : this.mActionBar.getSubtitle());
    }

    public void setSubtitle(CharSequence cs) {
        this.mActionBar.setSubtitle(cs);
    }

    public String getTitle() {
        return String.valueOf(this.mActionBar.getTitle() == null ? "" : this.mActionBar.getTitle());
    }

    public void setTitle(CharSequence Title) {
        this.mActionBar.setTitle(Title);
    }

    public void setElevation(int Elevation) {
        this.mActionBar.setElevation(Elevation);
    }

    public float getElevation() {
        return this.mActionBar.getElevation();
    }

    public void setLogo(Drawable Logo) {
        this.mActionBar.setLogo(Logo);
        this.mActionBar.setDisplayUseLogoEnabled(true);
    }
}
