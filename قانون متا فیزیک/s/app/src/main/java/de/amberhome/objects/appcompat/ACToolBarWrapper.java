package de.amberhome.objects.appcompat;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.R;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import de.amberhome.objects.internal.InternalToolbar;

@BA.Hide
@BA.ActivityObject
/* loaded from: classes.dex */
public class ACToolBarWrapper extends ViewWrapper<InternalToolbar> implements Common.DesignerCustomView {
    public static final int THEME_DARK = 1;
    public static final int THEME_LIGHT = 2;

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper base, LabelWrapper label, Map props) {
        String EventName = ((InternalToolbar) getObject()).getEventName();
        if (props.Get("Theme").equals("LIGHT")) {
            ContextThemeWrapper wrapper = new ContextThemeWrapper(this.ba.context, R.style.ThemeOverlay_AppCompat_ActionBar);
            setObject(new InternalToolbar(wrapper));
            setPopupTheme(2);
            ((InternalToolbar) getObject()).setEventName(EventName);
        } else if (props.Get("Theme").equals("DARK")) {
            ContextThemeWrapper wrapper2 = new ContextThemeWrapper(this.ba.context, R.style.ThemeOverlay_AppCompat_Dark_ActionBar);
            setObject(new InternalToolbar(wrapper2));
            setPopupTheme(1);
            ((InternalToolbar) getObject()).setEventName(EventName);
        }
        setTitle(label.getText());
        setTag(base.getTag());
        setVisible(base.getVisible());
        setEnabled(base.getEnabled());
        if (props.Get("Title") != null) {
            setTitle((CharSequence) props.Get("Title"));
        }
        if (props.Get("SubTitle") != null) {
            setSubTitle((CharSequence) props.Get("SubTitle"));
        }
        if (props.Get("TitleTextColor") != null && ((Integer) props.Get("TitleTextColor")).intValue() != -984833) {
            setTitleTextColor(((Integer) props.Get("TitleTextColor")).intValue());
        }
        if (props.Get("SubTitleTextColor") != null && ((Integer) props.Get("SubTitleTextColor")).intValue() != -984833) {
            setSubTitleTextColor(((Integer) props.Get("SubTitleTextColor")).intValue());
        }
        if (props.Get("PopupTheme") != null) {
            if (props.Get("PopupTheme").equals("LIGHT")) {
                setPopupTheme(2);
            } else if (props.Get("PopupTheme").equals("DARK")) {
                setPopupTheme(1);
            }
        }
        if (props.Get("SetAsActionbar") != null) {
            if (((Boolean) props.Get("SetAsActionbar")).booleanValue()) {
                ((AppCompatActivity) this.ba.activity).setSupportActionBar((Toolbar) getObject());
                TypedValue resId = new TypedValue();
                if (this.ba.context.getTheme().resolveAttribute(BA.applicationContext.getResources().getIdentifier("colorPrimary", "attr", BA.packageName), resId, true)) {
                    setColor(resId.data);
                }
                if (base.getBackground() != null) {
                    setBackground(base.getBackground());
                }
            } else {
                setBackground(base.getBackground());
            }
        }
        if (props.Get("Elevation") != null) {
            try {
                setElevation(Common.DipToCurrent(((Integer) props.Get("Elevation")).intValue()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        CustomViewWrapper.replaceBaseWithView2(base, (View) getObject());
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object activityClass, String EventName) {
        Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RtlHardcoded"})
    public void AddView(View View, int Width, int Height, int Gravity) {
        ((InternalToolbar) getObject()).addView(View, new Toolbar.LayoutParams(Width, Height, Gravity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcreteViewWrapper GetView(int Index) {
        ConcreteViewWrapper c = new ConcreteViewWrapper();
        c.setObject(((ViewGroup) getObject()).getChildAt(Index));
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RemoveAllViews() {
        ((ViewGroup) getObject()).removeAllViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RemoveViewAt(int Index) {
        ((ViewGroup) getObject()).removeViewAt(Index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getNumberOfViews() {
        return ((ViewGroup) getObject()).getChildCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMinHeight(int MinHeight) {
        ((InternalToolbar) getObject()).setMinimumHeight(MinHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getMinHeight() {
        return ViewCompat.getMinimumHeight((View) getObject());
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate2(Rect Rect) {
        super.Invalidate2(Rect);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate3(int Left, int Top, int Right, int Bottom) {
        super.Invalidate3(Left, Top, Right, Bottom);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetColorAnimated(int Duration, int FromColor, int ToColor) {
        super.SetColorAnimated(Duration, FromColor, ToColor);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetVisibleAnimated(int Duration, boolean Visible) {
        super.SetVisibleAnimated(Duration, Visible);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayoutAnimated(int Duration, int Left, int Top, int Width, int Height) {
        super.SetLayoutAnimated(Duration, Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayout(int Left, int Top, int Width, int Height) {
        super.SetLayout(Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setLeft(int Left) {
        super.setLeft(Left);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getLeft() {
        return super.getLeft();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setTop(int Top) {
        super.setTop(Top);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getTop() {
        return super.getTop();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setWidth(int Width) {
        super.setWidth(Width);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getWidth() {
        return super.getWidth();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setHeight(int Height) {
        super.setHeight(Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getHeight() {
        return super.getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BA.IterableList GetAllViewsRecursive() {
        return new ActivityWrapper.AllViewsIterator((ViewGroup) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetAsActionBar(BA ba) {
        ((AppCompatActivity) ba.activity).setSupportActionBar((Toolbar) getObject());
        TypedValue resId = new TypedValue();
        if (ba.context.getTheme().resolveAttribute(BA.applicationContext.getResources().getIdentifier("colorPrimary", "attr", BA.packageName), resId, true)) {
            setColor(resId.data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(CharSequence Title) {
        ((Toolbar) getObject()).setTitle(Title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getTitle() {
        return String.valueOf(((Toolbar) getObject()).getTitle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubTitle(CharSequence Title) {
        ((Toolbar) getObject()).setSubtitle(Title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getSubTitle() {
        return String.valueOf(((Toolbar) getObject()).getSubtitle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACMenuWrapper getMenu() {
        return new ACMenuWrapper(((InternalToolbar) getObject()).getMenu());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPopupTheme(int Theme) {
        ((InternalToolbar) getObject()).setPopupTheme(Theme == 1 ? R.style.ThemeOverlay_AppCompat_Dark : R.style.ThemeOverlay_AppCompat_Light);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleTextColor(int Color) {
        ((InternalToolbar) getObject()).setTitleTextColor(Color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubTitleTextColor(int Color) {
        ((InternalToolbar) getObject()).setSubtitleTextColor(Color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoDrawable(Drawable Icon) {
        ((InternalToolbar) getObject()).setLogo(Icon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getLogoDrawable() {
        return ((InternalToolbar) getObject()).getLogo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLogoBitmap(Bitmap Icon) {
        ((InternalToolbar) getObject()).setLogo(new BitmapDrawable(Icon));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setNavigationIconDrawable(Drawable Icon) {
        ((InternalToolbar) getObject()).setNavigationIcon(Icon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getNavigationIconDrawable() {
        return ((InternalToolbar) getObject()).getNavigationIcon();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setNavigationIconBitmap(Bitmap Icon) {
        ((InternalToolbar) getObject()).setNavigationIcon(new BitmapDrawable(Icon));
    }

    public float getElevation() throws Exception {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((Float) View.class.getDeclaredMethod("getElevation", new Class[0]).invoke(getObject(), new Object[0])).floatValue();
        }
        return 0.0f;
    }

    public void setElevation(@BA.Pixel float e) throws Exception {
        if (Build.VERSION.SDK_INT >= 21) {
            View.class.getDeclaredMethod("setElevation", Float.TYPE).invoke(getObject(), Float.valueOf(e));
        }
    }

    public void SetElevationAnimated(int Duration, @BA.Pixel float Elevation) throws Exception {
        if (Build.VERSION.SDK_INT >= 21) {
            float current = getElevation();
            setElevation(Elevation);
            ObjectAnimator.ofFloat(getObject(), "translationZ", current - Elevation, 0.0f).setDuration(Duration).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void InitMenuListener() {
        if (this.ba.subExists(((InternalToolbar) getObject()).getEventName() + "_navigationitemclick")) {
            ((Toolbar) getObject()).setNavigationOnClickListener(new View.OnClickListener() { // from class: de.amberhome.objects.appcompat.ACToolBarWrapper.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ACToolBarWrapper.this.ba.raiseEventFromUI(ACToolBarWrapper.this.getObject(), ((InternalToolbar) ACToolBarWrapper.this.getObject()).getEventName() + "_navigationitemclick", new Object[0]);
                }
            });
        }
        if (this.ba.subExists(((InternalToolbar) getObject()).getEventName() + "_menuitemclick")) {
            ((Toolbar) getObject()).setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: de.amberhome.objects.appcompat.ACToolBarWrapper.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.support.v7.widget.Toolbar.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    ACToolBarWrapper.this.ba.raiseEventFromUI(ACToolBarWrapper.this.getObject(), ((InternalToolbar) ACToolBarWrapper.this.getObject()).getEventName() + "_menuitemclick", new ACMenuItemWrapper(menuItem));
                    return true;
                }
            });
        }
    }
}
