package com.pushpole.sdk.activities;

import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import b4.e;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.R;
import g4.j;
import g4.k;
import t3.n;
import w3.c;

/* loaded from: classes.dex */
public class PopupDialogActivity extends Activity {

    /* renamed from: n, reason: collision with root package name */
    private static boolean f10821n = false;

    /* renamed from: g, reason: collision with root package name */
    private j f10822g;

    /* renamed from: h, reason: collision with root package name */
    private AlertDialog f10823h = null;

    /* renamed from: i, reason: collision with root package name */
    private boolean f10824i;

    /* renamed from: j, reason: collision with root package name */
    private EditText f10825j;

    /* renamed from: k, reason: collision with root package name */
    private EditText f10826k;

    /* renamed from: l, reason: collision with root package name */
    private String f10827l;

    /* renamed from: m, reason: collision with root package name */
    private String f10828m;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10829b;

        /* renamed from: com.pushpole.sdk.activities.PopupDialogActivity$a$a, reason: collision with other inner class name */
        final class DialogInterfaceOnClickListenerC0089a implements DialogInterface.OnClickListener {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Context f10831g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ n.a f10832h;

            DialogInterfaceOnClickListenerC0089a(Context context, n.a aVar) {
                this.f10831g = context;
                this.f10832h = aVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                PopupDialogActivity.j(PopupDialogActivity.this);
                PopupDialogActivity.e(PopupDialogActivity.this, this.f10831g, this.f10832h.f16577a);
                if (PopupDialogActivity.this.f10823h.isShowing()) {
                    PopupDialogActivity.this.f10823h.dismiss();
                }
                PopupDialogActivity.f(false);
            }
        }

        final class b implements DialogInterface.OnClickListener {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Context f10834g;

            b(Context context) {
                this.f10834g = context;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                PopupDialogActivity.e(PopupDialogActivity.this, this.f10834g, null);
                PopupDialogActivity.f(false);
            }
        }

        final class c implements DialogInterface.OnCancelListener {
            c() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                PopupDialogActivity.f(false);
                PopupDialogActivity.this.finish();
            }
        }

        final class d implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ AlertDialog.Builder f10837g;

            d(AlertDialog.Builder builder) {
                this.f10837g = builder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PopupDialogActivity.this.f10823h = this.f10837g.create();
                PopupDialogActivity.this.f10823h.show();
            }
        }

        a(Context context) {
            this.f10829b = context;
        }

        @Override // b4.b
        public final void b(Context context) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f10829b);
            CharSequence charSequenceH = PopupDialogActivity.this.f10822g.h(Constants.a("wr\u0087|\u0087\u007fx"), null);
            CharSequence charSequenceH2 = PopupDialogActivity.this.f10822g.h(Constants.a("wrv\u0082\u0081\u0087x\u0081\u0087"), null);
            String strH = PopupDialogActivity.this.f10822g.h(Constants.a("wru|zr\u0087|\u0087\u007fx"), null);
            String strH2 = PopupDialogActivity.this.f10822g.h(Constants.a("wru|zrv\u0082\u0081\u0087x\u0081\u0087"), null);
            PopupDialogActivity.this.f10822g.h(Constants.a("wr|v\u0082\u0081"), null);
            PopupDialogActivity.this.f10822g.h(Constants.a("wru|zr|v\u0082\u0081"), null);
            g4.d dVarQ = PopupDialogActivity.this.f10822g.q(Constants.a("wru\u0088\u0087\u0087\u0082\u0081\u0086"));
            if (charSequenceH == null && charSequenceH2 == null) {
                charSequenceH = PopupDialogActivity.this.f10822g.h(Constants.a("\u0087|\u0087\u007fx"), null);
                charSequenceH2 = PopupDialogActivity.this.f10822g.h(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), null);
                strH = PopupDialogActivity.this.f10822g.h(Constants.a("u|zr\u0087|\u0087\u007fx"), null);
                strH2 = PopupDialogActivity.this.f10822g.h(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), null);
                PopupDialogActivity.this.f10822g.h(Constants.a("|v\u0082\u0081"), null);
                PopupDialogActivity.this.f10822g.h(Constants.a("u|zr|v\u0082\u0081"), null);
                dVarQ = PopupDialogActivity.this.f10822g.q(Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086"));
            }
            int i8 = 0;
            boolean z8 = (strH == null || strH.isEmpty()) ? false : true;
            boolean z9 = (strH2 == null || strH2.isEmpty()) ? false : true;
            if (z8) {
                charSequenceH = strH;
            }
            builder.setTitle(charSequenceH);
            if (z9) {
                charSequenceH2 = strH2;
            }
            builder.setMessage(charSequenceH2);
            if (dVarQ != null) {
                new n.b.C0200b();
                for (n.a aVar : n.b.C0200b.a(PopupDialogActivity.this.f10822g, dVarQ)) {
                    if (aVar.f16577a.a() != com.pushpole.sdk.a.c.DIALOG) {
                        DialogInterface.OnClickListener dialogInterfaceOnClickListenerC0089a = new DialogInterfaceOnClickListenerC0089a(context, aVar);
                        int i9 = i8 + 1;
                        if (i8 == 0) {
                            builder.setNegativeButton(aVar.f16578b, dialogInterfaceOnClickListenerC0089a);
                        } else if (i8 == 1) {
                            builder.setPositiveButton(aVar.f16578b, dialogInterfaceOnClickListenerC0089a);
                        } else if (i8 == 2) {
                            builder.setNeutralButton(aVar.f16578b, dialogInterfaceOnClickListenerC0089a);
                        }
                        i8 = i9;
                    }
                }
            }
            if (i8 == 0) {
                builder.setNegativeButton(R.string.pushpole_close_dialog, new b(context));
            }
            builder.setOnCancelListener(new c());
            PopupDialogActivity popupDialogActivity = PopupDialogActivity.this;
            popupDialogActivity.f10827l = popupDialogActivity.f10822g.h(Constants.a("w|t\u007f\u0082zr|\u0081D"), "");
            PopupDialogActivity popupDialogActivity2 = PopupDialogActivity.this;
            popupDialogActivity2.f10828m = popupDialogActivity2.f10822g.h(Constants.a("w|t\u007f\u0082zr|\u0081E"), "");
            if (!PopupDialogActivity.this.f10827l.isEmpty() || !PopupDialogActivity.this.f10828m.isEmpty()) {
                PopupDialogActivity.n(PopupDialogActivity.this);
                LinearLayout linearLayout = new LinearLayout(this.f10829b);
                if (Build.VERSION.SDK_INT >= 11) {
                    linearLayout.setLayoutParams(new ActionBar.LayoutParams(-2, -2));
                }
                linearLayout.setOrientation(1);
                if (!PopupDialogActivity.this.f10827l.isEmpty()) {
                    TextView textView = new TextView(this.f10829b);
                    textView.setText(PopupDialogActivity.this.f10827l);
                    textView.setGravity(17);
                    PopupDialogActivity.this.f10825j = new EditText(this.f10829b);
                    PopupDialogActivity.this.f10825j.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                    PopupDialogActivity.this.f10825j.setGravity(17);
                    linearLayout.addView(textView);
                    linearLayout.addView(PopupDialogActivity.this.f10825j);
                }
                if (!PopupDialogActivity.this.f10828m.isEmpty()) {
                    TextView textView2 = new TextView(this.f10829b);
                    textView2.setText(PopupDialogActivity.this.f10828m);
                    textView2.setGravity(17);
                    PopupDialogActivity.this.f10826k = new EditText(this.f10829b);
                    PopupDialogActivity.this.f10826k.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                    PopupDialogActivity.this.f10826k.setGravity(17);
                    linearLayout.addView(textView2);
                    linearLayout.addView(PopupDialogActivity.this.f10826k);
                }
                builder.setView(linearLayout);
            }
            PopupDialogActivity.this.runOnUiThread(new d(builder));
        }
    }

    final class b extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.pushpole.sdk.a.a f10839b;

        b(com.pushpole.sdk.a.a aVar) {
            this.f10839b = aVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            this.f10839b.b(context);
        }
    }

    static /* synthetic */ void e(PopupDialogActivity popupDialogActivity, Context context, com.pushpole.sdk.a.a aVar) {
        popupDialogActivity.finish();
        if (aVar != null) {
            e.e(context).g(popupDialogActivity.new b(aVar));
        }
    }

    public static void f(boolean z8) {
        f10821n = z8;
    }

    public static boolean g() {
        return f10821n;
    }

    static /* synthetic */ void j(PopupDialogActivity popupDialogActivity) {
        if (popupDialogActivity.f10824i) {
            String string = popupDialogActivity.f10825j.getText().toString();
            String string2 = popupDialogActivity.f10826k.getText().toString();
            j jVar = new j();
            jVar.put(popupDialogActivity.f10827l, string);
            jVar.put(popupDialogActivity.f10828m, string2);
            jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
            jVar.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), popupDialogActivity.f10822g.h(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), null));
            c.a(popupDialogActivity.getApplicationContext()).d(Constants.a("\u0087EE"), jVar);
        }
    }

    static /* synthetic */ boolean n(PopupDialogActivity popupDialogActivity) {
        popupDialogActivity.f10824i = true;
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10822g = k.b(getIntent().getExtras());
        if (Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAbcXarW\\T_bZ").equals(getIntent().getAction())) {
            this.f10824i = false;
            e.e(this).g(new a(this));
        }
    }
}
