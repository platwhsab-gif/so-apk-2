package ir.tapsell.sdk.advertiser.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.utils.h;
import java.util.Locale;

/* loaded from: classes.dex */
public class DonutProgress extends View implements NoProguard {
    private static final String INSTANCE_BACKGROUND_COLOR = "inner_background_color";
    private static final String INSTANCE_CUSTOM_TYPEFACE = "custom-typeface";
    private static final String INSTANCE_FINISHED_STROKE_COLOR = "finished_stroke_color";
    private static final String INSTANCE_FINISHED_STROKE_WIDTH = "finished_stroke_width";
    private static final String INSTANCE_INNER_BOTTOM_TEXT = "inner_bottom_text";
    private static final String INSTANCE_INNER_BOTTOM_TEXT_COLOR = "inner_bottom_text_color";
    private static final String INSTANCE_INNER_BOTTOM_TEXT_SIZE = "inner_bottom_text_size";
    private static final String INSTANCE_MAX = "max";
    private static final String INSTANCE_PREFIX = "prefix";
    private static final String INSTANCE_PROGRESS = "progress";
    private static final String INSTANCE_STATE = "saved_instance";
    private static final String INSTANCE_SUFFIX = "suffix";
    private static final String INSTANCE_TEXT = "text";
    private static final String INSTANCE_TEXT_COLOR = "text_color";
    private static final String INSTANCE_TEXT_SIZE = "text_size";
    private static final String INSTANCE_UNFINISHED_STROKE_COLOR = "unfinished_stroke_color";
    private static final String INSTANCE_UNFINISHED_STROKE_WIDTH = "unfinished_stroke_width";
    private final int default_finished_color;
    private final int default_inner_background_color;
    private final int default_inner_bottom_text_color;
    private final float default_inner_bottom_text_size;
    private final int default_max;
    private final float default_stroke_width;
    private final int default_text_color;
    private final float default_text_size;
    private final int default_unfinished_color;
    private RectF finishedOuterRect;
    private Paint finishedPaint;
    private int finishedStrokeColor;
    private float finishedStrokeWidth;
    private int innerBackgroundColor;
    private String innerBottomText;
    private int innerBottomTextColor;
    private float innerBottomTextHeight;
    protected Paint innerBottomTextPaint;
    private float innerBottomTextSize;
    private Paint innerCirclePaint;
    private Locale locale;
    private int max;
    private final int min_size;
    private String prefixText;
    private int progress;
    private String suffixText;
    private String text;
    private int textColor;
    protected Paint textPaint;
    private float textSize;
    private RectF unfinishedOuterRect;
    private Paint unfinishedPaint;
    private int unfinishedStrokeColor;
    private float unfinishedStrokeWidth;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public Integer f13120a;

        /* renamed from: b, reason: collision with root package name */
        public Integer f13121b;

        /* renamed from: c, reason: collision with root package name */
        public Integer f13122c;

        /* renamed from: d, reason: collision with root package name */
        public Integer f13123d;

        /* renamed from: e, reason: collision with root package name */
        public Float f13124e;

        /* renamed from: f, reason: collision with root package name */
        public Float f13125f;

        /* renamed from: g, reason: collision with root package name */
        public Float f13126g;

        /* renamed from: h, reason: collision with root package name */
        public Integer f13127h;

        /* renamed from: i, reason: collision with root package name */
        public String f13128i;

        /* renamed from: j, reason: collision with root package name */
        public String f13129j;

        /* renamed from: k, reason: collision with root package name */
        public Integer f13130k;

        public a() {
        }

        public a(Integer num, Integer num2, Integer num3, Integer num4, Float f8, Float f9, Float f10, Integer num5, String str, String str2, Integer num6) {
            this.f13120a = num;
            this.f13121b = num2;
            this.f13122c = num3;
            this.f13123d = num4;
            this.f13124e = f8;
            this.f13125f = f9;
            this.f13126g = f10;
            this.f13127h = num5;
            this.f13128i = str;
            this.f13129j = str2;
            this.f13130k = num6;
        }
    }

    public DonutProgress(Context context) {
        this(context, null);
    }

    public DonutProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, new a());
    }

    public DonutProgress(Context context, AttributeSet attributeSet, int i8, a aVar) {
        super(context, attributeSet, i8);
        this.default_finished_color = Color.rgb(66, 145, 241);
        this.default_unfinished_color = Color.rgb(204, 204, 204);
        this.default_text_color = Color.rgb(66, 145, 241);
        this.default_inner_bottom_text_color = Color.rgb(66, 145, 241);
        this.default_inner_background_color = 0;
        this.default_max = 100;
        this.finishedOuterRect = new RectF();
        this.unfinishedOuterRect = new RectF();
        this.progress = 0;
        this.prefixText = "";
        this.suffixText = "٪";
        this.text = null;
        this.locale = new Locale("fa");
        this.default_text_size = h.c(getResources(), 18.0f);
        this.min_size = (int) h.a(getResources(), 100.0f);
        this.default_stroke_width = h.a(getResources(), 10.0f);
        this.default_inner_bottom_text_size = h.c(getResources(), 18.0f);
        initByAttributes(aVar);
        initPainters();
    }

    private float getProgressAngle() {
        return (getProgress() / this.max) * 360.0f;
    }

    private int measure(int i8) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        if (mode == 1073741824) {
            return size;
        }
        int i9 = this.min_size;
        return mode == Integer.MIN_VALUE ? Math.min(i9, size) : i9;
    }

    public int getFinishedStrokeColor() {
        return this.finishedStrokeColor;
    }

    public float getFinishedStrokeWidth() {
        return this.finishedStrokeWidth;
    }

    public int getInnerBackgroundColor() {
        return this.innerBackgroundColor;
    }

    public String getInnerBottomText() {
        return this.innerBottomText;
    }

    public int getInnerBottomTextColor() {
        return this.innerBottomTextColor;
    }

    public float getInnerBottomTextSize() {
        return this.innerBottomTextSize;
    }

    public int getMax() {
        return this.max;
    }

    public String getPrefixText() {
        return this.prefixText;
    }

    public int getProgress() {
        return this.progress;
    }

    public String getSuffixText() {
        return this.suffixText;
    }

    public String getText() {
        return this.text;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public int getUnfinishedStrokeColor() {
        return this.unfinishedStrokeColor;
    }

    public float getUnfinishedStrokeWidth() {
        return this.unfinishedStrokeWidth;
    }

    protected void initByAttributes(a aVar) {
        Integer num = aVar.f13123d;
        this.finishedStrokeColor = num == null ? this.default_finished_color : num.intValue();
        Integer num2 = aVar.f13122c;
        this.unfinishedStrokeColor = num2 == null ? this.default_unfinished_color : num2.intValue();
        Integer num3 = aVar.f13127h;
        this.textColor = num3 == null ? this.default_text_color : num3.intValue();
        Float f8 = aVar.f13126g;
        this.textSize = f8 == null ? this.default_text_size : f8.floatValue();
        Integer num4 = aVar.f13121b;
        setMax(num4 == null ? 100 : num4.intValue());
        Integer num5 = aVar.f13120a;
        setProgress(num5 == null ? 0 : num5.intValue());
        Float f9 = aVar.f13124e;
        this.finishedStrokeWidth = f9 == null ? this.default_stroke_width : f9.floatValue();
        Float f10 = aVar.f13125f;
        this.unfinishedStrokeWidth = f10 == null ? this.default_stroke_width : f10.floatValue();
        String str = aVar.f13128i;
        if (str != null) {
            this.prefixText = str;
        }
        String str2 = aVar.f13129j;
        if (str2 != null) {
            this.suffixText = str2;
        }
        Integer num6 = aVar.f13130k;
        this.innerBackgroundColor = num6 != null ? num6.intValue() : 0;
    }

    protected void initPainters() {
        TextPaint textPaint = new TextPaint();
        this.textPaint = textPaint;
        textPaint.setColor(this.textColor);
        this.textPaint.setTextSize(this.textSize);
        this.textPaint.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.innerBottomTextPaint = textPaint2;
        textPaint2.setColor(this.innerBottomTextColor);
        this.innerBottomTextPaint.setTextSize(this.innerBottomTextSize);
        this.innerBottomTextPaint.setAntiAlias(true);
        Paint paint = new Paint();
        this.finishedPaint = paint;
        paint.setColor(this.finishedStrokeColor);
        this.finishedPaint.setStyle(Paint.Style.STROKE);
        this.finishedPaint.setAntiAlias(true);
        this.finishedPaint.setStrokeWidth(this.finishedStrokeWidth);
        this.finishedPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.unfinishedPaint = paint2;
        paint2.setColor(this.unfinishedStrokeColor);
        this.unfinishedPaint.setStyle(Paint.Style.STROKE);
        this.unfinishedPaint.setAntiAlias(true);
        this.unfinishedPaint.setStrokeWidth(this.unfinishedStrokeWidth);
        this.unfinishedPaint.setStrokeCap(Paint.Cap.BUTT);
        Paint paint3 = new Paint();
        this.innerCirclePaint = paint3;
        paint3.setColor(this.innerBackgroundColor);
        this.innerCirclePaint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void invalidate() {
        initPainters();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fMax = Math.max(this.finishedStrokeWidth, this.unfinishedStrokeWidth) + 2.0f;
        this.finishedOuterRect.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        this.unfinishedOuterRect.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.finishedStrokeWidth, this.unfinishedStrokeWidth)) + Math.abs(this.finishedStrokeWidth - this.unfinishedStrokeWidth)) / 2.0f, this.innerCirclePaint);
        canvas.drawArc(this.unfinishedOuterRect, getProgressAngle(), 360.0f - getProgressAngle(), false, this.unfinishedPaint);
        if (getProgressAngle() > 0.0f) {
            canvas.drawArc(this.finishedOuterRect, 0.0f, getProgressAngle(), false, this.finishedPaint);
        }
        String str = this.text;
        if (str == null) {
            str = this.prefixText + String.format(this.locale, "%,d", Integer.valueOf(this.progress)) + this.suffixText;
        }
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.textPaint.measureText(str)) / 2.0f, (getWidth() - (this.textPaint.descent() + this.textPaint.ascent())) / 2.0f, this.textPaint);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.innerBottomTextPaint.setTextSize(this.innerBottomTextSize);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.innerBottomTextPaint.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.innerBottomTextHeight) - ((this.textPaint.descent() + this.textPaint.ascent()) / 2.0f), this.innerBottomTextPaint);
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        setMeasuredDimension(measure(i8), measure(i9));
        this.innerBottomTextHeight = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.textColor = bundle.getInt(INSTANCE_TEXT_COLOR);
        this.textSize = bundle.getFloat(INSTANCE_TEXT_SIZE);
        this.innerBottomTextSize = bundle.getFloat(INSTANCE_INNER_BOTTOM_TEXT_SIZE);
        this.innerBottomText = bundle.getString(INSTANCE_INNER_BOTTOM_TEXT);
        this.innerBottomTextColor = bundle.getInt(INSTANCE_INNER_BOTTOM_TEXT_COLOR);
        this.finishedStrokeColor = bundle.getInt(INSTANCE_FINISHED_STROKE_COLOR);
        this.unfinishedStrokeColor = bundle.getInt(INSTANCE_UNFINISHED_STROKE_COLOR);
        this.finishedStrokeWidth = bundle.getFloat(INSTANCE_FINISHED_STROKE_WIDTH);
        this.unfinishedStrokeWidth = bundle.getFloat(INSTANCE_UNFINISHED_STROKE_WIDTH);
        this.innerBackgroundColor = bundle.getInt(INSTANCE_BACKGROUND_COLOR);
        initPainters();
        setMax(bundle.getInt(INSTANCE_MAX));
        setProgress(bundle.getInt(INSTANCE_PROGRESS));
        this.prefixText = bundle.getString(INSTANCE_PREFIX);
        this.suffixText = bundle.getString(INSTANCE_SUFFIX);
        this.text = bundle.getString(INSTANCE_TEXT);
        bundle.containsKey(INSTANCE_CUSTOM_TYPEFACE);
        super.onRestoreInstanceState(bundle.getParcelable(INSTANCE_STATE));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(INSTANCE_STATE, super.onSaveInstanceState());
        bundle.putInt(INSTANCE_TEXT_COLOR, getTextColor());
        bundle.putFloat(INSTANCE_TEXT_SIZE, getTextSize());
        bundle.putFloat(INSTANCE_INNER_BOTTOM_TEXT_SIZE, getInnerBottomTextSize());
        bundle.putFloat(INSTANCE_INNER_BOTTOM_TEXT_COLOR, getInnerBottomTextColor());
        bundle.putString(INSTANCE_INNER_BOTTOM_TEXT, getInnerBottomText());
        bundle.putInt(INSTANCE_INNER_BOTTOM_TEXT_COLOR, getInnerBottomTextColor());
        bundle.putInt(INSTANCE_FINISHED_STROKE_COLOR, getFinishedStrokeColor());
        bundle.putInt(INSTANCE_UNFINISHED_STROKE_COLOR, getUnfinishedStrokeColor());
        bundle.putInt(INSTANCE_MAX, getMax());
        bundle.putInt(INSTANCE_PROGRESS, getProgress());
        bundle.putString(INSTANCE_SUFFIX, getSuffixText());
        bundle.putString(INSTANCE_PREFIX, getPrefixText());
        bundle.putString(INSTANCE_TEXT, getText());
        bundle.putFloat(INSTANCE_FINISHED_STROKE_WIDTH, getFinishedStrokeWidth());
        bundle.putFloat(INSTANCE_UNFINISHED_STROKE_WIDTH, getUnfinishedStrokeWidth());
        bundle.putInt(INSTANCE_BACKGROUND_COLOR, getInnerBackgroundColor());
        return bundle;
    }

    public void setFinishedStrokeColor(int i8) {
        this.finishedStrokeColor = i8;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f8) {
        this.finishedStrokeWidth = f8;
        invalidate();
    }

    public void setInnerBackgroundColor(int i8) {
        this.innerBackgroundColor = i8;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.innerBottomText = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i8) {
        this.innerBottomTextColor = i8;
        invalidate();
    }

    public void setInnerBottomTextSize(float f8) {
        this.innerBottomTextSize = f8;
        invalidate();
    }

    public void setMax(int i8) {
        if (i8 > 0) {
            this.max = i8;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.prefixText = str;
        invalidate();
    }

    public void setProgress(int i8) {
        this.progress = i8;
        if (i8 > getMax()) {
            this.progress %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.suffixText = str;
        invalidate();
    }

    public void setText(String str) {
        this.text = str;
        invalidate();
    }

    public void setTextColor(int i8) {
        this.textColor = i8;
        invalidate();
    }

    public void setTextSize(float f8) {
        this.textSize = f8;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i8) {
        this.unfinishedStrokeColor = i8;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f8) {
        this.unfinishedStrokeWidth = f8;
        invalidate();
    }
}
