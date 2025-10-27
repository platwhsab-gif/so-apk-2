package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zaz;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private int f5497g;

    /* renamed from: h, reason: collision with root package name */
    private int f5498h;

    /* renamed from: i, reason: collision with root package name */
    private View f5499i;

    /* renamed from: j, reason: collision with root package name */
    private View.OnClickListener f5500j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    private final void b(Context context) {
        View view = this.f5499i;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f5499i = zaz.c(context, this.f5497g, this.f5498h);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i8 = this.f5497g;
            int i9 = this.f5498h;
            zaaa zaaaVar = new zaaa(context, null);
            zaaaVar.a(context.getResources(), i8, i9);
            this.f5499i = zaaaVar;
        }
        addView(this.f5499i);
        this.f5499i.setEnabled(isEnabled());
        this.f5499i.setOnClickListener(this);
    }

    public void a(int i8, int i9) {
        this.f5497g = i8;
        this.f5498h = i9;
        b(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f5500j;
        if (onClickListener == null || view != this.f5499i) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i8) {
        a(this.f5497g, i8);
    }

    @Override // android.view.View
    public void setEnabled(boolean z8) {
        super.setEnabled(z8);
        this.f5499i.setEnabled(z8);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f5500j = onClickListener;
        View view = this.f5499i;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.f5497g, this.f5498h);
    }

    public void setSize(int i8) {
        a(i8, this.f5498h);
    }
}
