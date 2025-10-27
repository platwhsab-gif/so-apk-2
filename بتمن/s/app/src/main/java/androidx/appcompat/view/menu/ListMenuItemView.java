package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.w0;
import androidx.core.view.v;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: g, reason: collision with root package name */
    private g f917g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f918h;

    /* renamed from: i, reason: collision with root package name */
    private RadioButton f919i;

    /* renamed from: j, reason: collision with root package name */
    private TextView f920j;

    /* renamed from: k, reason: collision with root package name */
    private CheckBox f921k;

    /* renamed from: l, reason: collision with root package name */
    private TextView f922l;

    /* renamed from: m, reason: collision with root package name */
    private ImageView f923m;

    /* renamed from: n, reason: collision with root package name */
    private ImageView f924n;

    /* renamed from: o, reason: collision with root package name */
    private LinearLayout f925o;

    /* renamed from: p, reason: collision with root package name */
    private Drawable f926p;

    /* renamed from: q, reason: collision with root package name */
    private int f927q;

    /* renamed from: r, reason: collision with root package name */
    private Context f928r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f929s;

    /* renamed from: t, reason: collision with root package name */
    private Drawable f930t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f931u;

    /* renamed from: v, reason: collision with root package name */
    private LayoutInflater f932v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f933w;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet);
        w0 w0VarU = w0.u(getContext(), attributeSet, R.styleable.MenuView, i8, 0);
        this.f926p = w0VarU.f(R.styleable.MenuView_android_itemBackground);
        this.f927q = w0VarU.m(R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f929s = w0VarU.a(R.styleable.MenuView_preserveIconSpacing, false);
        this.f928r = context;
        this.f930t = w0VarU.f(R.styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f931u = typedArrayObtainStyledAttributes.hasValue(0);
        w0VarU.v();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i8) {
        LinearLayout linearLayout = this.f925o;
        if (linearLayout != null) {
            linearLayout.addView(view, i8);
        } else {
            addView(view, i8);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f921k = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f918h = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f919i = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f932v == null) {
            this.f932v = LayoutInflater.from(getContext());
        }
        return this.f932v;
    }

    private void setSubMenuArrowVisible(boolean z8) {
        ImageView imageView = this.f923m;
        if (imageView != null) {
            imageView.setVisibility(z8 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f924n;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f924n.getLayoutParams();
        rect.top += this.f924n.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i8) {
        this.f917g = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f917g;
    }

    public void h(boolean z8, char c8) {
        int i8 = (z8 && this.f917g.A()) ? 0 : 8;
        if (i8 == 0) {
            this.f922l.setText(this.f917g.h());
        }
        if (this.f922l.getVisibility() != i8) {
            this.f922l.setVisibility(i8);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        v.U(this, this.f926p);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f920j = textView;
        int i8 = this.f927q;
        if (i8 != -1) {
            textView.setTextAppearance(this.f928r, i8);
        }
        this.f922l = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f923m = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f930t);
        }
        this.f924n = (ImageView) findViewById(R.id.group_divider);
        this.f925o = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f918h != null && this.f929s) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f918h.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i8, i9);
    }

    public void setCheckable(boolean z8) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z8 && this.f919i == null && this.f921k == null) {
            return;
        }
        if (this.f917g.m()) {
            if (this.f919i == null) {
                g();
            }
            compoundButton = this.f919i;
            compoundButton2 = this.f921k;
        } else {
            if (this.f921k == null) {
                e();
            }
            compoundButton = this.f921k;
            compoundButton2 = this.f919i;
        }
        if (z8) {
            compoundButton.setChecked(this.f917g.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f921k;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f919i;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z8) {
        CompoundButton compoundButton;
        if (this.f917g.m()) {
            if (this.f919i == null) {
                g();
            }
            compoundButton = this.f919i;
        } else {
            if (this.f921k == null) {
                e();
            }
            compoundButton = this.f921k;
        }
        compoundButton.setChecked(z8);
    }

    public void setForceShowIcon(boolean z8) {
        this.f933w = z8;
        this.f929s = z8;
    }

    public void setGroupDividerEnabled(boolean z8) {
        ImageView imageView = this.f924n;
        if (imageView != null) {
            imageView.setVisibility((this.f931u || !z8) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z8 = this.f917g.z() || this.f933w;
        if (z8 || this.f929s) {
            ImageView imageView = this.f918h;
            if (imageView == null && drawable == null && !this.f929s) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f929s) {
                this.f918h.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f918h;
            if (!z8) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f918h.getVisibility() != 0) {
                this.f918h.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i8;
        TextView textView;
        if (charSequence != null) {
            this.f920j.setText(charSequence);
            if (this.f920j.getVisibility() == 0) {
                return;
            }
            textView = this.f920j;
            i8 = 0;
        } else {
            i8 = 8;
            if (this.f920j.getVisibility() == 8) {
                return;
            } else {
                textView = this.f920j;
            }
        }
        textView.setVisibility(i8);
    }
}
