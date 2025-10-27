package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzom extends RelativeLayout {

    /* renamed from: h, reason: collision with root package name */
    private static final float[] f9653h = {5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};

    /* renamed from: g, reason: collision with root package name */
    private AnimationDrawable f9654g;

    public zzom(Context context, zzoj zzojVar, RelativeLayout.LayoutParams layoutParams) {
        super(context);
        Preconditions.k(zzojVar);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(f9653h, null, null));
        shapeDrawable.getPaint().setColor(zzojVar.m7());
        setLayoutParams(layoutParams);
        zzbv.h().c(this, shapeDrawable);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (!TextUtils.isEmpty(zzojVar.H1())) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            TextView textView = new TextView(context);
            textView.setLayoutParams(layoutParams3);
            textView.setId(1195835393);
            textView.setTypeface(Typeface.DEFAULT);
            textView.setText(zzojVar.H1());
            textView.setTextColor(zzojVar.n7());
            textView.setTextSize(zzojVar.o7());
            zzkb.b();
            int iA = zzamu.a(context, 4);
            zzkb.b();
            textView.setPadding(iA, 0, zzamu.a(context, 4), 0);
            addView(textView);
            layoutParams2.addRule(1, textView.getId());
        }
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(layoutParams2);
        imageView.setId(1195835394);
        List<zzon> listP7 = zzojVar.p7();
        if (listP7 != null && listP7.size() > 1) {
            this.f9654g = new AnimationDrawable();
            Iterator<zzon> it = listP7.iterator();
            while (it.hasNext()) {
                try {
                    this.f9654g.addFrame((Drawable) ObjectWrapper.T(it.next().S2()), zzojVar.q7());
                } catch (Exception e8) {
                    zzane.d("Error while getting drawable.", e8);
                }
            }
            zzbv.h().c(imageView, this.f9654g);
        } else if (listP7.size() == 1) {
            try {
                imageView.setImageDrawable((Drawable) ObjectWrapper.T(listP7.get(0).S2()));
            } catch (Exception e9) {
                zzane.d("Error while getting drawable.", e9);
            }
        }
        addView(imageView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnimationDrawable animationDrawable = this.f9654g;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        super.onAttachedToWindow();
    }
}
