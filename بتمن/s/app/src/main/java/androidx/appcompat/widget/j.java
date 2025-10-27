package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R;
import androidx.appcompat.widget.m0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1391b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static j f1392c;

    /* renamed from: a, reason: collision with root package name */
    private m0 f1393a;

    class a implements m0.f {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f1394a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f1395b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f1396c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f1397d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f1398e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f1399f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        a() {
        }

        private boolean f(int[] iArr, int i8) {
            for (int i9 : iArr) {
                if (i9 == i8) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i8) {
            int iC = r0.c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{r0.f1505b, r0.f1508e, r0.f1506c, r0.f1512i}, new int[]{r0.b(context, R.attr.colorButtonNormal), o.a.c(iC, i8), o.a.c(iC, i8), i8});
        }

        private ColorStateList i(Context context) {
            return h(context, r0.c(context, R.attr.colorAccent));
        }

        private ColorStateList j(Context context) {
            return h(context, r0.c(context, R.attr.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i8 = R.attr.colorSwitchThumbNormal;
            ColorStateList colorStateListE = r0.e(context, i8);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = r0.f1505b;
                iArr2[0] = r0.b(context, i8);
                iArr[1] = r0.f1509f;
                iArr2[1] = r0.c(context, R.attr.colorControlActivated);
                iArr[2] = r0.f1512i;
                iArr2[2] = r0.c(context, i8);
            } else {
                iArr[0] = r0.f1505b;
                iArr2[0] = colorStateListE.getColorForState(iArr[0], 0);
                iArr[1] = r0.f1509f;
                iArr2[1] = r0.c(context, R.attr.colorControlActivated);
                iArr[2] = r0.f1512i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(m0 m0Var, Context context, int i8) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i8);
            Drawable drawableJ = m0Var.j(context, R.drawable.abc_star_black_48dp);
            Drawable drawableJ2 = m0Var.j(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableJ instanceof BitmapDrawable) && drawableJ.getIntrinsicWidth() == dimensionPixelSize && drawableJ.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableJ;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableJ.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableJ2 instanceof BitmapDrawable) && drawableJ2.getIntrinsicWidth() == dimensionPixelSize && drawableJ2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableJ2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableJ2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i8, PorterDuff.Mode mode) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f1391b;
            }
            drawable.setColorFilter(j.e(i8, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[RETURN] */
        @Override // androidx.appcompat.widget.m0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.j.a()
                int[] r1 = r6.f1394a
                boolean r1 = r6.f(r1, r8)
                r2 = 16842801(0x1010031, float:2.3693695E-38)
                r3 = -1
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L17
                int r2 = androidx.appcompat.R.attr.colorControlNormal
            L14:
                r8 = -1
            L15:
                r1 = 1
                goto L44
            L17:
                int[] r1 = r6.f1396c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L22
                int r2 = androidx.appcompat.R.attr.colorControlActivated
                goto L14
            L22:
                int[] r1 = r6.f1397d
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L2d
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L14
            L2d:
                int r1 = androidx.appcompat.R.drawable.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L3c
                r2 = 16842800(0x1010030, float:2.3693693E-38)
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                goto L15
            L3c:
                int r1 = androidx.appcompat.R.drawable.abc_dialog_material_background
                if (r8 != r1) goto L41
                goto L14
            L41:
                r8 = -1
                r1 = 0
                r2 = 0
            L44:
                if (r1 == 0) goto L61
                boolean r1 = androidx.appcompat.widget.e0.a(r9)
                if (r1 == 0) goto L50
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L50:
                int r7 = androidx.appcompat.widget.r0.c(r7, r2)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.j.e(r7, r0)
                r9.setColorFilter(r7)
                if (r8 == r3) goto L60
                r9.setAlpha(r8)
            L60:
                return r5
            L61:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.m0.f
        public PorterDuff.Mode b(int i8) {
            if (i8 == R.drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.m0.f
        public Drawable c(m0 m0Var, Context context, int i8) {
            int i9;
            if (i8 == R.drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{m0Var.j(context, R.drawable.abc_cab_background_internal_bg), m0Var.j(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i8 == R.drawable.abc_ratingbar_material) {
                i9 = R.dimen.abc_star_big;
            } else if (i8 == R.drawable.abc_ratingbar_indicator_material) {
                i9 = R.dimen.abc_star_medium;
            } else {
                if (i8 != R.drawable.abc_ratingbar_small_material) {
                    return null;
                }
                i9 = R.dimen.abc_star_small;
            }
            return l(m0Var, context, i9);
        }

        @Override // androidx.appcompat.widget.m0.f
        public ColorStateList d(Context context, int i8) {
            if (i8 == R.drawable.abc_edit_text_material) {
                return e.a.c(context, R.color.abc_tint_edittext);
            }
            if (i8 == R.drawable.abc_switch_track_mtrl_alpha) {
                return e.a.c(context, R.color.abc_tint_switch_track);
            }
            if (i8 == R.drawable.abc_switch_thumb_material) {
                return k(context);
            }
            if (i8 == R.drawable.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i8 == R.drawable.abc_btn_borderless_material) {
                return g(context);
            }
            if (i8 == R.drawable.abc_btn_colored_material) {
                return i(context);
            }
            if (i8 == R.drawable.abc_spinner_mtrl_am_alpha || i8 == R.drawable.abc_spinner_textfield_background_material) {
                return e.a.c(context, R.color.abc_tint_spinner);
            }
            if (f(this.f1395b, i8)) {
                return r0.e(context, R.attr.colorControlNormal);
            }
            if (f(this.f1398e, i8)) {
                return e.a.c(context, R.color.abc_tint_default);
            }
            if (f(this.f1399f, i8)) {
                return e.a.c(context, R.color.abc_tint_btn_checkable);
            }
            if (i8 == R.drawable.abc_seekbar_thumb_material) {
                return e.a.c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.m0.f
        public boolean e(Context context, int i8, Drawable drawable) {
            Drawable drawableFindDrawableByLayerId;
            int iC;
            if (i8 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int i9 = R.attr.colorControlNormal;
                m(drawableFindDrawableByLayerId2, r0.c(context, i9), j.f1391b);
                m(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), r0.c(context, i9), j.f1391b);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
                iC = r0.c(context, R.attr.colorControlActivated);
            } else {
                if (i8 != R.drawable.abc_ratingbar_material && i8 != R.drawable.abc_ratingbar_indicator_material && i8 != R.drawable.abc_ratingbar_small_material) {
                    return false;
                }
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(android.R.id.background), r0.b(context, R.attr.colorControlNormal), j.f1391b);
                Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress);
                int i10 = R.attr.colorControlActivated;
                m(drawableFindDrawableByLayerId3, r0.c(context, i10), j.f1391b);
                drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(android.R.id.progress);
                iC = r0.c(context, i10);
            }
            m(drawableFindDrawableByLayerId, iC, j.f1391b);
            return true;
        }
    }

    public static synchronized j b() {
        if (f1392c == null) {
            h();
        }
        return f1392c;
    }

    public static synchronized PorterDuffColorFilter e(int i8, PorterDuff.Mode mode) {
        return m0.l(i8, mode);
    }

    public static synchronized void h() {
        if (f1392c == null) {
            j jVar = new j();
            f1392c = jVar;
            jVar.f1393a = m0.h();
            f1392c.f1393a.u(new a());
        }
    }

    static void i(Drawable drawable, u0 u0Var, int[] iArr) {
        m0.w(drawable, u0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i8) {
        return this.f1393a.j(context, i8);
    }

    synchronized Drawable d(Context context, int i8, boolean z8) {
        return this.f1393a.k(context, i8, z8);
    }

    synchronized ColorStateList f(Context context, int i8) {
        return this.f1393a.m(context, i8);
    }

    public synchronized void g(Context context) {
        this.f1393a.s(context);
    }
}
