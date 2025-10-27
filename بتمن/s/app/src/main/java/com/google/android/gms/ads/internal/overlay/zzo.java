package com.google.android.gms.ads.internal.overlay;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzkb;

@zzadh
/* loaded from: classes.dex */
public final class zzo extends FrameLayout implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final ImageButton f5139g;

    /* renamed from: h, reason: collision with root package name */
    private final zzw f5140h;

    public zzo(Context context, g gVar, zzw zzwVar) {
        super(context);
        this.f5140h = zzwVar;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.f5139g = imageButton;
        imageButton.setImageResource(R.drawable.btn_dialog);
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(this);
        zzkb.b();
        int iA = zzamu.a(context, gVar.f5102a);
        zzkb.b();
        int iA2 = zzamu.a(context, 0);
        zzkb.b();
        int iA3 = zzamu.a(context, gVar.f5103b);
        zzkb.b();
        imageButton.setPadding(iA, iA2, iA3, zzamu.a(context, gVar.f5105d));
        imageButton.setContentDescription("Interstitial close button");
        zzkb.b();
        zzamu.a(context, gVar.f5106e);
        zzkb.b();
        int iA4 = zzamu.a(context, gVar.f5106e + gVar.f5102a + gVar.f5103b);
        zzkb.b();
        addView(imageButton, new FrameLayout.LayoutParams(iA4, zzamu.a(context, gVar.f5106e + gVar.f5105d), 17));
    }

    public final void a(boolean z8) {
        ImageButton imageButton;
        int i8;
        if (z8) {
            imageButton = this.f5139g;
            i8 = 8;
        } else {
            imageButton = this.f5139g;
            i8 = 0;
        }
        imageButton.setVisibility(i8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zzw zzwVar = this.f5140h;
        if (zzwVar != null) {
            zzwVar.o5();
        }
    }
}
