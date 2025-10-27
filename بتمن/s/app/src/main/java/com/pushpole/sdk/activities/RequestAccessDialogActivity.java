package com.pushpole.sdk.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import b4.e;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.R;
import g4.j;
import q3.c;
import y3.b;

/* loaded from: classes.dex */
public class RequestAccessDialogActivity extends Activity {

    /* renamed from: g, reason: collision with root package name */
    private boolean f10841g = false;

    /* renamed from: h, reason: collision with root package name */
    private AlertDialog f10842h = null;

    /* renamed from: i, reason: collision with root package name */
    private String f10843i;

    /* renamed from: j, reason: collision with root package name */
    private String f10844j;

    /* renamed from: k, reason: collision with root package name */
    private String f10845k;

    /* renamed from: l, reason: collision with root package name */
    private String f10846l;

    /* renamed from: m, reason: collision with root package name */
    private String f10847m;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10848b;

        /* renamed from: com.pushpole.sdk.activities.RequestAccessDialogActivity$a$a, reason: collision with other inner class name */
        final class DialogInterfaceOnCancelListenerC0090a implements DialogInterface.OnCancelListener {
            DialogInterfaceOnCancelListenerC0090a() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                RequestAccessDialogActivity.c(RequestAccessDialogActivity.this, -1);
            }
        }

        final class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestAccessDialogActivity.c(RequestAccessDialogActivity.this, 1);
            }
        }

        final class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestAccessDialogActivity.c(RequestAccessDialogActivity.this, 0);
            }
        }

        final class d implements View.OnClickListener {
            d() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestAccessDialogActivity.c(RequestAccessDialogActivity.this, -1);
            }
        }

        final class e implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ AlertDialog.Builder f10854g;

            e(AlertDialog.Builder builder) {
                this.f10854g = builder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                RequestAccessDialogActivity.this.f10842h = this.f10854g.create();
                RequestAccessDialogActivity.this.f10842h.show();
                RequestAccessDialogActivity.i(RequestAccessDialogActivity.this);
            }
        }

        a(Context context) {
            this.f10848b = context;
        }

        @Override // b4.b
        public final void b(Context context) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f10848b);
            builder.setOnCancelListener(new DialogInterfaceOnCancelListenerC0090a());
            View viewInflate = RequestAccessDialogActivity.this.getLayoutInflater().inflate(R.layout.pushpole_custom_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.pushpoleDialogContentTv);
            textView.setMovementMethod(new ScrollingMovementMethod());
            if (RequestAccessDialogActivity.this.f10843i != null) {
                if (RequestAccessDialogActivity.this.f10843i == null || !RequestAccessDialogActivity.this.f10843i.isEmpty()) {
                    textView.setText(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(RequestAccessDialogActivity.this.f10843i, 63) : Html.fromHtml(RequestAccessDialogActivity.this.f10843i));
                    ((TextView) viewInflate.findViewById(R.id.pushpoleDialogTitleTv)).setText(RequestAccessDialogActivity.this.f10844j);
                    Button button = (Button) viewInflate.findViewById(R.id.pushpoleDialogOkBtn);
                    button.setOnClickListener(new b());
                    if (RequestAccessDialogActivity.this.f10846l != null && !RequestAccessDialogActivity.this.f10846l.isEmpty()) {
                        button.setText(RequestAccessDialogActivity.this.f10846l);
                    }
                    Button button2 = (Button) viewInflate.findViewById(R.id.pushpoleDialogCancelBtn);
                    button2.setOnClickListener(new c());
                    if (RequestAccessDialogActivity.this.f10847m != null && !RequestAccessDialogActivity.this.f10847m.isEmpty()) {
                        button2.setText(RequestAccessDialogActivity.this.f10847m);
                    }
                    if (RequestAccessDialogActivity.this.f10845k != null && !RequestAccessDialogActivity.this.f10845k.isEmpty()) {
                        new w3.b();
                        Bitmap bitmapA = w3.b.a(RequestAccessDialogActivity.this.f10845k);
                        if (bitmapA != null) {
                            ((ImageView) viewInflate.findViewById(R.id.pushpoleDialogIV)).setImageBitmap(bitmapA);
                        }
                    }
                    ((ImageView) viewInflate.findViewById(R.id.pushpoleCloseIV)).setOnClickListener(new d());
                    builder.setView(viewInflate);
                    builder.setCancelable(true);
                    RequestAccessDialogActivity.this.runOnUiThread(new e(builder));
                }
            }
        }
    }

    static /* synthetic */ void c(RequestAccessDialogActivity requestAccessDialogActivity, int i8) {
        String strA;
        if ((b.e(requestAccessDialogActivity).a(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), -1) >= 0 && i8 >= 0) || b.e(requestAccessDialogActivity).a(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), -1) < 0) {
            b.e(requestAccessDialogActivity).i(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), i8);
        }
        requestAccessDialogActivity.f10841g = false;
        j jVar = new j();
        if (i8 == 1) {
            strA = Constants.a("tvvx\u0083\u0087");
            c cVar = new c(requestAccessDialogActivity);
            String strC = cVar.c();
            if (strC != null && !strC.isEmpty()) {
                jVar.put(Constants.a("|\u0080x|"), strC);
            }
            String strG = cVar.g();
            if (strG != null && !strG.isEmpty() && !strG.equals(strC)) {
                jVar.put(Constants.a("|\u0080x|rE"), strG);
            }
        } else {
            strA = Constants.a(i8 == 0 ? "\u0085x}xv\u0087" : "\u0081t");
        }
        jVar.put(Constants.a("|\u0080x|r\u0086\u0087t\u0087x"), strA);
        w3.c.a(requestAccessDialogActivity.getApplicationContext()).d(Constants.a("\u0087EJ"), jVar);
        requestAccessDialogActivity.f10842h.dismiss();
        requestAccessDialogActivity.finish();
    }

    static /* synthetic */ boolean i(RequestAccessDialogActivity requestAccessDialogActivity) {
        requestAccessDialogActivity.f10841g = true;
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.f10844j = getIntent().getStringExtra(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0087|\u0087\u007fx"));
            this.f10843i = getIntent().getStringExtra(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0080\u0086z"));
            this.f10845k = getIntent().getStringExtra(Constants.a("|v\u0082\u0081"));
            this.f10846l = getIntent().getStringExtra(Constants.a("\u0082~ru\u0087\u0081"));
            this.f10847m = getIntent().getStringExtra(Constants.a("vt\u0081vx\u007fru\u0087\u0081"));
        } catch (Exception unused) {
        }
        if (this.f10841g) {
            return;
        }
        e.e(this).g(new a(this));
    }
}
