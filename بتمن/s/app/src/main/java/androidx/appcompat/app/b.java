package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class b extends d.b {

    /* renamed from: i, reason: collision with root package name */
    final AlertController f741i;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final AlertController.f f742a;

        /* renamed from: b, reason: collision with root package name */
        private final int f743b;

        public a(Context context) {
            this(context, b.i(context, 0));
        }

        public a(Context context, int i8) {
            this.f742a = new AlertController.f(new ContextThemeWrapper(context, b.i(context, i8)));
            this.f743b = i8;
        }

        public b a() {
            b bVar = new b(this.f742a.f701a, this.f743b);
            this.f742a.a(bVar.f741i);
            bVar.setCancelable(this.f742a.f718r);
            if (this.f742a.f718r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f742a.f719s);
            bVar.setOnDismissListener(this.f742a.f720t);
            DialogInterface.OnKeyListener onKeyListener = this.f742a.f721u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f742a.f701a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f742a;
            fVar.f723w = listAdapter;
            fVar.f724x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f742a.f707g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f742a.f704d = drawable;
            return this;
        }

        public a f(DialogInterface.OnKeyListener onKeyListener) {
            this.f742a.f721u = onKeyListener;
            return this;
        }

        public a g(ListAdapter listAdapter, int i8, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f742a;
            fVar.f723w = listAdapter;
            fVar.f724x = onClickListener;
            fVar.I = i8;
            fVar.H = true;
            return this;
        }

        public a h(CharSequence charSequence) {
            this.f742a.f706f = charSequence;
            return this;
        }
    }

    protected b(Context context, int i8) {
        super(context, i(context, i8));
        this.f741i = new AlertController(getContext(), this, getWindow());
    }

    static int i(Context context, int i8) {
        if (((i8 >>> 24) & 255) >= 1) {
            return i8;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView h() {
        return this.f741i.d();
    }

    @Override // d.b, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f741i.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (this.f741i.g(i8, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        if (this.f741i.h(i8, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i8, keyEvent);
    }

    @Override // d.b, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f741i.q(charSequence);
    }
}
