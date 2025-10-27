package v;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import w.c;

/* loaded from: classes.dex */
public class a implements Spannable {

    /* renamed from: j, reason: collision with root package name */
    private static final Object f17095j = new Object();

    /* renamed from: g, reason: collision with root package name */
    private final Spannable f17096g;

    /* renamed from: h, reason: collision with root package name */
    private final C0212a f17097h;

    /* renamed from: i, reason: collision with root package name */
    private final PrecomputedText f17098i;

    /* renamed from: v.a$a, reason: collision with other inner class name */
    public static final class C0212a {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f17099a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f17100b;

        /* renamed from: c, reason: collision with root package name */
        private final int f17101c;

        /* renamed from: d, reason: collision with root package name */
        private final int f17102d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f17103e;

        /* renamed from: v.a$a$a, reason: collision with other inner class name */
        public static class C0213a {

            /* renamed from: a, reason: collision with root package name */
            private final TextPaint f17104a;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f17105b;

            /* renamed from: c, reason: collision with root package name */
            private int f17106c;

            /* renamed from: d, reason: collision with root package name */
            private int f17107d;

            public C0213a(TextPaint textPaint) {
                this.f17104a = textPaint;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 23) {
                    this.f17106c = 1;
                    this.f17107d = 1;
                } else {
                    this.f17107d = 0;
                    this.f17106c = 0;
                }
                this.f17105b = i8 >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
            }

            public C0212a a() {
                return new C0212a(this.f17104a, this.f17105b, this.f17106c, this.f17107d);
            }

            public C0213a b(int i8) {
                this.f17106c = i8;
                return this;
            }

            public C0213a c(int i8) {
                this.f17107d = i8;
                return this;
            }

            public C0213a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f17105b = textDirectionHeuristic;
                return this;
            }
        }

        public C0212a(PrecomputedText.Params params) {
            this.f17099a = params.getTextPaint();
            this.f17100b = params.getTextDirection();
            this.f17101c = params.getBreakStrategy();
            this.f17102d = params.getHyphenationFrequency();
            this.f17103e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        C0212a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i8, int i9) {
            this.f17103e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i8).setHyphenationFrequency(i9).setTextDirection(textDirectionHeuristic).build() : null;
            this.f17099a = textPaint;
            this.f17100b = textDirectionHeuristic;
            this.f17101c = i8;
            this.f17102d = i9;
        }

        public boolean a(C0212a c0212a) {
            int i8 = Build.VERSION.SDK_INT;
            if ((i8 >= 23 && (this.f17101c != c0212a.b() || this.f17102d != c0212a.c())) || this.f17099a.getTextSize() != c0212a.e().getTextSize() || this.f17099a.getTextScaleX() != c0212a.e().getTextScaleX() || this.f17099a.getTextSkewX() != c0212a.e().getTextSkewX()) {
                return false;
            }
            if ((i8 >= 21 && (this.f17099a.getLetterSpacing() != c0212a.e().getLetterSpacing() || !TextUtils.equals(this.f17099a.getFontFeatureSettings(), c0212a.e().getFontFeatureSettings()))) || this.f17099a.getFlags() != c0212a.e().getFlags()) {
                return false;
            }
            if (i8 >= 24) {
                if (!this.f17099a.getTextLocales().equals(c0212a.e().getTextLocales())) {
                    return false;
                }
            } else if (i8 >= 17 && !this.f17099a.getTextLocale().equals(c0212a.e().getTextLocale())) {
                return false;
            }
            return this.f17099a.getTypeface() == null ? c0212a.e().getTypeface() == null : this.f17099a.getTypeface().equals(c0212a.e().getTypeface());
        }

        public int b() {
            return this.f17101c;
        }

        public int c() {
            return this.f17102d;
        }

        public TextDirectionHeuristic d() {
            return this.f17100b;
        }

        public TextPaint e() {
            return this.f17099a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0212a)) {
                return false;
            }
            C0212a c0212a = (C0212a) obj;
            if (a(c0212a)) {
                return Build.VERSION.SDK_INT < 18 || this.f17100b == c0212a.d();
            }
            return false;
        }

        public int hashCode() {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 24) {
                return c.b(Float.valueOf(this.f17099a.getTextSize()), Float.valueOf(this.f17099a.getTextScaleX()), Float.valueOf(this.f17099a.getTextSkewX()), Float.valueOf(this.f17099a.getLetterSpacing()), Integer.valueOf(this.f17099a.getFlags()), this.f17099a.getTextLocales(), this.f17099a.getTypeface(), Boolean.valueOf(this.f17099a.isElegantTextHeight()), this.f17100b, Integer.valueOf(this.f17101c), Integer.valueOf(this.f17102d));
            }
            if (i8 >= 21) {
                return c.b(Float.valueOf(this.f17099a.getTextSize()), Float.valueOf(this.f17099a.getTextScaleX()), Float.valueOf(this.f17099a.getTextSkewX()), Float.valueOf(this.f17099a.getLetterSpacing()), Integer.valueOf(this.f17099a.getFlags()), this.f17099a.getTextLocale(), this.f17099a.getTypeface(), Boolean.valueOf(this.f17099a.isElegantTextHeight()), this.f17100b, Integer.valueOf(this.f17101c), Integer.valueOf(this.f17102d));
            }
            if (i8 < 18 && i8 < 17) {
                return c.b(Float.valueOf(this.f17099a.getTextSize()), Float.valueOf(this.f17099a.getTextScaleX()), Float.valueOf(this.f17099a.getTextSkewX()), Integer.valueOf(this.f17099a.getFlags()), this.f17099a.getTypeface(), this.f17100b, Integer.valueOf(this.f17101c), Integer.valueOf(this.f17102d));
            }
            return c.b(Float.valueOf(this.f17099a.getTextSize()), Float.valueOf(this.f17099a.getTextScaleX()), Float.valueOf(this.f17099a.getTextSkewX()), Integer.valueOf(this.f17099a.getFlags()), this.f17099a.getTextLocale(), this.f17099a.getTypeface(), this.f17100b, Integer.valueOf(this.f17101c), Integer.valueOf(this.f17102d));
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                Method dump skipped, instructions count: 325
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: v.a.C0212a.toString():java.lang.String");
        }
    }

    public C0212a a() {
        return this.f17097h;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f17096g;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i8) {
        return this.f17096g.charAt(i8);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f17096g.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f17096g.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f17096g.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i8, int i9, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f17098i.getSpans(i8, i9, cls) : (T[]) this.f17096g.getSpans(i8, i9, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f17096g.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i8, int i9, Class cls) {
        return this.f17096g.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f17098i.removeSpan(obj);
        } else {
            this.f17096g.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i8, int i9, int i10) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f17098i.setSpan(obj, i8, i9, i10);
        } else {
            this.f17096g.setSpan(obj, i8, i9, i10);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i8, int i9) {
        return this.f17096g.subSequence(i8, i9);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f17096g.toString();
    }
}
