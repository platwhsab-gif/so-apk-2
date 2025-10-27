package wir.hitex.recycler;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.HorizontalAlphaStyle;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.HorizontalMovingStyle;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.HorizontalScaleStyle;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.VerticalAlphaStyle;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.VerticalMovingStyle;
import com.gjiazhe.scrollparallaximageview.parallaxstyle.VerticalScaleStyle;

@BA.ActivityObject
@BA.ShortName("Hitex_ParallaxImageView")
/* loaded from: classes.dex */
public class Hitex_ParallaxImageView extends ViewWrapper<ScrollParallaxImageView> implements Common.DesignerCustomView {
    private String EventName;

    @BA.Hide
    public BA ba;
    public int Style_VerticalMoving = 0;
    public int Style_VerticalAlpha = 1;
    public int Style_VerticalScale = 2;
    public int Style_HorizontalMoving = 3;
    public int Style_HorizontalAlpha = 4;
    public int Style_HorizontalScale = 5;
    public int ScaleType_CENTER_INSIDE = 0;
    public int ScaleType_CENTER = 1;
    public int ScaleType_CENTER_CROP = 2;
    public int ScaleType_FIT_CENTER = 3;
    public int ScaleType_FIT_END = 4;
    public int ScaleType_FIT_START = 5;
    public int ScaleType_FIT_XY = 6;
    public int MATRIX = 7;

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String str) {
        _initialize(ba, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper panelWrapper, LabelWrapper labelWrapper, Map map) {
        CustomViewWrapper.replaceBaseWithView2(panelWrapper, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object obj, String str) {
        this.ba = ba;
        this.EventName = str.toLowerCase(BA.cul);
        setObject(new ScrollParallaxImageView(ba.context));
        ((ScrollParallaxImageView) getObject()).setParallaxStyles(new VerticalMovingStyle());
        Listener();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Listener() {
        if (this.ba.subExists(this.EventName + "_click")) {
            ((ScrollParallaxImageView) getObject()).setOnClickListener(new View.OnClickListener() { // from class: wir.hitex.recycler.Hitex_ParallaxImageView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Hitex_ParallaxImageView.this.ba.raiseEvent(Hitex_ParallaxImageView.this.getObject(), Hitex_ParallaxImageView.this.EventName + "_click", new Object[0]);
                }
            });
        }
        if (this.ba.subExists(this.EventName + "_longclick")) {
            ((ScrollParallaxImageView) getObject()).setOnLongClickListener(new View.OnLongClickListener() { // from class: wir.hitex.recycler.Hitex_ParallaxImageView.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return ((Boolean) Hitex_ParallaxImageView.this.ba.raiseEvent(Hitex_ParallaxImageView.this.getObject(), Hitex_ParallaxImageView.this.EventName + "_longclick", new Object[0])).booleanValue();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ScaleType(int i) {
        switch (i) {
            case 0:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                break;
            case 1:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.CENTER);
                break;
            case 2:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.CENTER_CROP);
                break;
            case 3:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.FIT_CENTER);
                break;
            case 4:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.FIT_END);
                break;
            case 5:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.FIT_START);
                break;
            case 6:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.FIT_XY);
                break;
            case 7:
                ((ScrollParallaxImageView) getObject()).setScaleType(ImageView.ScaleType.MATRIX);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetParallaxStyles(int i) {
        switch (i) {
            case 0:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new VerticalMovingStyle());
                break;
            case 1:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new VerticalAlphaStyle());
                break;
            case 2:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new VerticalScaleStyle());
                break;
            case 3:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new HorizontalMovingStyle());
                break;
            case 4:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new HorizontalAlphaStyle());
                break;
            case 5:
                ((ScrollParallaxImageView) getObject()).setParallaxStyles(new HorizontalScaleStyle());
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnableScrollParallax(boolean z) {
        ((ScrollParallaxImageView) getObject()).setEnableScrollParallax(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageBitmap(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        ((ScrollParallaxImageView) getObject()).setImageBitmap(bitmapWrapper.getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Bitmap getImageBitmap() {
        Drawable background = ((ScrollParallaxImageView) getObject()).getBackground();
        if (background == null || !(background instanceof BitmapDrawable)) {
            return null;
        }
        return ((BitmapDrawable) background).getBitmap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.Hide
    public void setImageBitmap2(Bitmap bitmap) {
        ((ScrollParallaxImageView) getObject()).setImageBitmap(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageDrawable(anywheresoftware.b4a.objects.drawable.BitmapDrawable bitmapDrawable) {
        ((ScrollParallaxImageView) getObject()).setImageDrawable(bitmapDrawable.getObject());
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void Invalidate() {
    }

    @BA.Hide
    public void Invalidate2() {
    }

    @BA.Hide
    public void Invalidate3() {
    }

    @BA.Hide
    public void SetLayout() {
    }

    @BA.Hide
    public void SetLayoutAnimated() {
    }

    @BA.Hide
    public void SetColorAnimated() {
    }

    @BA.Hide
    public void setColor() {
    }

    @BA.Hide
    public int getColor() {
        return 0;
    }

    @BA.Hide
    public void SetVisibleAnimated() {
    }

    @BA.Hide
    public void SetBackgroundImage() {
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public boolean RequestFocus() {
        return false;
    }
}
