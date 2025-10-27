package v5;

import android.os.Bundle;

/* loaded from: classes.dex */
public class d extends a {

    /* renamed from: g, reason: collision with root package name */
    private String f17920g;

    /* renamed from: h, reason: collision with root package name */
    private Integer f17921h;

    /* renamed from: i, reason: collision with root package name */
    private Integer f17922i;

    /* renamed from: j, reason: collision with root package name */
    private String f17923j;

    /* renamed from: k, reason: collision with root package name */
    private String f17924k;

    /* renamed from: l, reason: collision with root package name */
    private Integer f17925l;

    /* renamed from: m, reason: collision with root package name */
    private Integer f17926m;

    /* renamed from: n, reason: collision with root package name */
    private Integer f17927n;

    /* renamed from: o, reason: collision with root package name */
    private Integer f17928o;

    /* renamed from: p, reason: collision with root package name */
    private String f17929p;

    public Integer a() {
        return this.f17922i;
    }

    public void b(Bundle bundle) {
        String string = bundle.getString("BACK_DIAlOG_MESSAGE");
        this.f17920g = string;
        if (string == null) {
            this.f17920g = "در صورتی که ویدئو را تا انتها مشاهده نکنید جایزه درون برنامه به شما داده نمی شود.";
        }
        String string2 = bundle.getString("BACK_DIAlOG_BTN_POSITIVE_TEXT");
        this.f17923j = string2;
        if (string2 == null) {
            this.f17923j = "ادامه تماشای ویدئو";
        }
        String string3 = bundle.getString("BACK_DIAlOG_BTN_NEGATIVE_TEXT");
        this.f17924k = string3;
        if (string3 == null) {
            this.f17924k = "خروج";
        }
        Integer numValueOf = Integer.valueOf(bundle.getInt("BACK_DIAlOG_BTN_POSITIVE_BACKGROUND_RES_ID"));
        this.f17925l = numValueOf;
        if (numValueOf.intValue() == 0) {
            this.f17925l = null;
        }
        Integer numValueOf2 = Integer.valueOf(bundle.getInt("BACK_DIAlOG_BTN_NEGATIVE_BACKGROUND_RES_ID"));
        this.f17926m = numValueOf2;
        if (numValueOf2.intValue() == 0) {
            this.f17926m = null;
        }
        Integer numValueOf3 = Integer.valueOf(bundle.getInt("BACK_DIAlOG_BTN_POSITIVE_TEXT_COLOR"));
        this.f17927n = numValueOf3;
        if (numValueOf3.intValue() == 0) {
            this.f17927n = null;
        }
        Integer numValueOf4 = Integer.valueOf(bundle.getInt("BACK_DIAlOG_BTN_NEGATIVE_TEXT_COLOR"));
        this.f17928o = numValueOf4;
        if (numValueOf4.intValue() == 0) {
            this.f17928o = null;
        }
        this.f17929p = bundle.getString("BACK_DISABLED_TOAST_MESSAGE");
        Integer numValueOf5 = Integer.valueOf(bundle.getInt("BACK_DIAlOG_BACKGROUND_RES_ID"));
        this.f17922i = numValueOf5;
        if (numValueOf5.intValue() == 0) {
            this.f17922i = null;
        }
        Integer numValueOf6 = Integer.valueOf(bundle.getInt("BACK_DIAlOG_MESSAGE_TEXT_COLOR"));
        this.f17921h = numValueOf6;
        if (numValueOf6.intValue() == 0) {
            this.f17921h = null;
        }
    }

    public Bundle c(Bundle bundle) {
        String str = this.f17920g;
        if (str != null) {
            bundle.putString("BACK_DIAlOG_MESSAGE", str);
        }
        String str2 = this.f17923j;
        if (str2 != null) {
            bundle.putString("BACK_DIAlOG_BTN_POSITIVE_TEXT", str2);
        }
        String str3 = this.f17924k;
        if (str3 != null) {
            bundle.putString("BACK_DIAlOG_BTN_NEGATIVE_TEXT", str3);
        }
        Integer num = this.f17925l;
        if (num != null) {
            bundle.putInt("BACK_DIAlOG_BTN_POSITIVE_BACKGROUND_RES_ID", num.intValue());
        }
        Integer num2 = this.f17926m;
        if (num2 != null) {
            bundle.putInt("BACK_DIAlOG_BTN_NEGATIVE_BACKGROUND_RES_ID", num2.intValue());
        }
        Integer num3 = this.f17927n;
        if (num3 != null) {
            bundle.putInt("BACK_DIAlOG_BTN_POSITIVE_TEXT_COLOR", num3.intValue());
        }
        Integer num4 = this.f17928o;
        if (num4 != null) {
            bundle.putInt("BACK_DIAlOG_BTN_NEGATIVE_TEXT_COLOR", num4.intValue());
        }
        String str4 = this.f17929p;
        if (str4 != null) {
            bundle.putString("BACK_DISABLED_TOAST_MESSAGE", str4);
        }
        Integer num5 = this.f17922i;
        if (num5 != null) {
            bundle.putInt("BACK_DIAlOG_BACKGROUND_RES_ID", num5.intValue());
        }
        Integer num6 = this.f17921h;
        if (num6 != null) {
            bundle.putInt("BACK_DIAlOG_MESSAGE_TEXT_COLOR", num6.intValue());
        }
        return bundle;
    }

    public String d() {
        return this.f17920g;
    }

    public Integer e() {
        return this.f17921h;
    }

    public Integer f() {
        return this.f17926m;
    }

    public String g() {
        return this.f17924k;
    }

    public Integer h() {
        return this.f17925l;
    }

    public String i() {
        return this.f17923j;
    }

    public String j() {
        return this.f17929p;
    }
}
