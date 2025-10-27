package ir.tapsell.sdk.advertiser;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import ir.tapsell.sdk.utils.h;

/* loaded from: classes.dex */
class e extends Dialog {

    /* renamed from: g, reason: collision with root package name */
    private final String f13078g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13079h;

    /* renamed from: i, reason: collision with root package name */
    private final String f13080i;

    /* renamed from: j, reason: collision with root package name */
    private final Integer f13081j;

    /* renamed from: k, reason: collision with root package name */
    private final Integer f13082k;

    /* renamed from: l, reason: collision with root package name */
    private final Integer f13083l;

    /* renamed from: m, reason: collision with root package name */
    private final Integer f13084m;

    /* renamed from: n, reason: collision with root package name */
    private final Integer f13085n;

    /* renamed from: o, reason: collision with root package name */
    private final Integer f13086o;

    /* renamed from: p, reason: collision with root package name */
    private final DialogInterface.OnClickListener f13087p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.f13087p.onClick(e.this, -1);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.f13087p.onClick(e.this, -2);
        }
    }

    e(Context context, String str, Integer num, String str2, Integer num2, Integer num3, String str3, Integer num4, Integer num5, DialogInterface.OnClickListener onClickListener, Integer num6) {
        super(context);
        this.f13078g = str;
        this.f13079h = str2;
        this.f13080i = str3;
        this.f13081j = num6;
        this.f13082k = num;
        this.f13087p = onClickListener;
        this.f13085n = num3;
        this.f13086o = num5;
        this.f13083l = num2;
        this.f13084m = num4;
    }

    private Button b(Resources resources, Integer num, Integer num2) {
        Button button = new Button(getContext());
        button.setPadding((int) h.a(resources, 4.0f), 0, (int) h.a(resources, 4.0f), 0);
        button.setGravity(17);
        button.setMinWidth((int) h.a(resources, 64.0f));
        button.setMinHeight((int) h.a(resources, 32.0f));
        button.setMaxLines(2);
        button.setTextSize(0, h.a(resources, 14.0f));
        button.setTextColor(num2 != null ? num2.intValue() : -1);
        if (num != null) {
            TypedValue typedValue = new TypedValue();
            try {
                resources.getValue(num.intValue(), typedValue, true);
                int i8 = typedValue.type;
                if (i8 < 28 || i8 > 31) {
                    button.setBackgroundResource(num.intValue());
                    b6.b.p("Unsupported positive button background res type: " + typedValue.type + ", name:" + resources.getResourceTypeName(num.intValue()));
                } else {
                    button.setBackgroundColor(typedValue.data);
                }
            } catch (Throwable unused) {
            }
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((int) h.a(resources, 4.0f));
            gradientDrawable.setColor(-12303292);
            if (Build.VERSION.SDK_INT >= 16) {
                button.setBackground(gradientDrawable);
            } else {
                button.setBackgroundDrawable(gradientDrawable);
            }
        }
        return button;
    }

    private LinearLayout.LayoutParams c() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 0.5f;
        layoutParams.width = 0;
        return layoutParams;
    }

    private LinearLayout.LayoutParams d(int i8) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        layoutParams.gravity = i8;
        return layoutParams;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        if (getWindow() != null) {
            getWindow().addFlags(2);
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = 0.5f;
        getWindow().setAttributes(attributes);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Resources resources = getContext().getResources();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins((int) h.a(resources, 16.0f), (int) h.a(resources, 16.0f), (int) h.a(resources, 16.0f), (int) h.a(resources, 16.0f));
        layoutParams.gravity = 17;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setForegroundGravity(17);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding((int) h.a(resources, 4.0f), (int) h.a(resources, 8.0f), (int) h.a(resources, 4.0f), (int) h.a(resources, 8.0f));
        linearLayout.setOrientation(1);
        Integer num = this.f13081j;
        if (num != null) {
            linearLayout.setBackgroundResource(num.intValue());
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((int) h.a(resources, 4.0f));
            gradientDrawable.setColor(-7829368);
            if (Build.VERSION.SDK_INT >= 16) {
                linearLayout.setBackground(gradientDrawable);
            } else {
                linearLayout.setBackgroundDrawable(gradientDrawable);
            }
        }
        linearLayout.setGravity(17);
        TextView textView = new TextView(getContext());
        textView.setTextSize(0, h.a(resources, 16.0f));
        String str = this.f13078g;
        if (str == null) {
            str = "در صورتی که ویدئو را تا انتها مشاهده نکنید جایزه درون برنامه به شما داده نمی شود.";
        }
        textView.setText(str);
        textView.setPadding((int) h.a(resources, 4.0f), (int) h.a(resources, 8.0f), (int) h.a(resources, 4.0f), (int) h.a(resources, 8.0f));
        Integer num2 = this.f13082k;
        if (num2 != null) {
            textView.setTextColor(num2.intValue());
        } else {
            textView.setTextColor(-1);
        }
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding((int) h.a(resources, 8.0f), 0, (int) h.a(resources, 8.0f), 0);
        linearLayout2.setMeasureWithLargestChildEnabled(true);
        Button buttonB = b(resources, this.f13085n, this.f13083l);
        CharSequence charSequence = this.f13079h;
        if (charSequence == null) {
            charSequence = "ادامه تماشای ویدئو";
        }
        buttonB.setText(charSequence);
        Button buttonB2 = b(resources, this.f13086o, this.f13084m);
        CharSequence charSequence2 = this.f13080i;
        if (charSequence2 == null) {
            charSequence2 = "خروج";
        }
        buttonB2.setText(charSequence2);
        linearLayout2.addView(buttonB2, d(5));
        linearLayout2.addView(new FrameLayout(getContext()), c());
        linearLayout2.addView(buttonB, d(3));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        frameLayout.addView(linearLayout, layoutParams2);
        buttonB.setOnClickListener(new a());
        buttonB2.setOnClickListener(new b());
        setContentView(frameLayout);
    }
}
