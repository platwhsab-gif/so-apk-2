package d;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.app.d;
import androidx.core.view.f;
import g.b;

/* loaded from: classes.dex */
public class b extends Dialog implements d.a {

    /* renamed from: g, reason: collision with root package name */
    private d f11104g;

    /* renamed from: h, reason: collision with root package name */
    private final f.a f11105h;

    class a implements f.a {
        a() {
        }

        @Override // androidx.core.view.f.a
        public boolean h(KeyEvent keyEvent) {
            return b.this.d(keyEvent);
        }
    }

    public b(Context context, int i8) {
        super(context, c(context, i8));
        this.f11105h = new a();
        d dVarA = a();
        dVarA.F(c(context, i8));
        dVarA.q(null);
    }

    private static int c(Context context, int i8) {
        if (i8 != 0) {
            return i8;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public d a() {
        if (this.f11104g == null) {
            this.f11104g = d.h(this, this);
        }
        return this.f11104g;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().d(view, layoutParams);
    }

    @Override // d.a
    public void b(g.b bVar) {
    }

    boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().r();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return f.e(this.f11105h, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // d.a
    public g.b e(b.a aVar) {
        return null;
    }

    public boolean f(int i8) {
        return a().z(i8);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i8) {
        return (T) a().i(i8);
    }

    @Override // d.a
    public void g(g.b bVar) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().o();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        a().n();
        super.onCreate(bundle);
        a().q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        a().w();
    }

    @Override // android.app.Dialog
    public void setContentView(int i8) {
        a().B(i8);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().C(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().D(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i8) {
        super.setTitle(i8);
        a().G(getContext().getString(i8));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().G(charSequence);
    }
}
