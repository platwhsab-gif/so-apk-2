package net.frederico.showtipsview;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public class ShowTipsView extends RelativeLayout {
    private int background_color;
    private String button_text;
    private ShowTipsViewInterface callback;
    private int circleColor;
    private boolean custom;
    private int delay;
    private String description;
    private int description_color;
    private boolean displayOneTime;
    private int displayOneTimeID;
    boolean isMeasured;
    private int radius;
    private int screenX;
    private int screenY;
    private StoreUtils showTipsStore;
    private Point showhintPoints;
    private View targetView;
    private String title;
    private int title_color;

    public ShowTipsView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.radius = 0;
        this.displayOneTimeID = 0;
        this.delay = 0;
        init();
    }

    public ShowTipsView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.radius = 0;
        this.displayOneTimeID = 0;
        this.delay = 0;
        init();
    }

    public ShowTipsView(Context context) {
        super(context);
        this.radius = 0;
        this.displayOneTimeID = 0;
        this.delay = 0;
        init();
    }

    private void init() {
        setVisibility(8);
        setBackgroundColor(0);
        setOnClickListener(new View.OnClickListener() { // from class: net.frederico.showtipsview.ShowTipsView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        this.showTipsStore = new StoreUtils(getContext());
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.screenX = w;
        this.screenY = h;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas temp = new Canvas(bitmap);
        Paint paint = new Paint();
        if (this.background_color != 0) {
            paint.setColor(this.background_color);
        } else {
            paint.setColor(Color.parseColor("#000000"));
        }
        paint.setAlpha(220);
        temp.drawRect(0.0f, 0.0f, temp.getWidth(), temp.getHeight(), paint);
        Paint transparentPaint = new Paint();
        transparentPaint.setColor(getResources().getColor(android.R.color.transparent));
        transparentPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        int x = this.showhintPoints.x;
        int y = this.showhintPoints.y;
        temp.drawCircle(x, y, this.radius, transparentPaint);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
        Paint circleline = new Paint();
        circleline.setStyle(Paint.Style.STROKE);
        if (this.circleColor != 0) {
            circleline.setColor(this.circleColor);
        } else {
            circleline.setColor(-65536);
        }
        circleline.setAntiAlias(true);
        circleline.setStrokeWidth(3.0f);
        canvas.drawCircle(x, y, this.radius, circleline);
    }

    public void show(final Activity activity) {
        if (isDisplayOneTime() && this.showTipsStore.hasShown(getDisplayOneTimeID())) {
            setVisibility(8);
            ((ViewGroup) ((Activity) getContext()).getWindow().getDecorView()).removeView(this);
        } else {
            if (isDisplayOneTime()) {
                this.showTipsStore.storeShownId(getDisplayOneTimeID());
            }
            new Handler().postDelayed(new Runnable() { // from class: net.frederico.showtipsview.ShowTipsView.2
                @Override // java.lang.Runnable
                public void run() throws Resources.NotFoundException {
                    ((ViewGroup) activity.getWindow().getDecorView()).addView(ShowTipsView.this);
                    ShowTipsView.this.setVisibility(0);
                    Animation fadeInAnimation = AnimationUtils.loadAnimation(ShowTipsView.this.getContext(), R.anim.fade_in);
                    ShowTipsView.this.startAnimation(fadeInAnimation);
                    ViewTreeObserver observer = ShowTipsView.this.targetView.getViewTreeObserver();
                    observer.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.frederico.showtipsview.ShowTipsView.2.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            if (!ShowTipsView.this.isMeasured) {
                                if (ShowTipsView.this.targetView.getHeight() > 0 && ShowTipsView.this.targetView.getWidth() > 0) {
                                    ShowTipsView.this.isMeasured = true;
                                }
                                if (!ShowTipsView.this.custom) {
                                    int[] location = new int[2];
                                    ShowTipsView.this.targetView.getLocationInWindow(location);
                                    int x = location[0] + (ShowTipsView.this.targetView.getWidth() / 2);
                                    int y = location[1] + (ShowTipsView.this.targetView.getHeight() / 2);
                                    Point p = new Point(x, y);
                                    ShowTipsView.this.showhintPoints = p;
                                    ShowTipsView.this.radius = ShowTipsView.this.targetView.getWidth() / 2;
                                } else {
                                    int[] location2 = new int[2];
                                    ShowTipsView.this.targetView.getLocationInWindow(location2);
                                    int x2 = location2[0] + ShowTipsView.this.showhintPoints.x;
                                    int y2 = location2[1] + ShowTipsView.this.showhintPoints.y;
                                    Point p2 = new Point(x2, y2);
                                    ShowTipsView.this.showhintPoints = p2;
                                }
                                ShowTipsView.this.invalidate();
                                ShowTipsView.this.createViews();
                            }
                        }
                    });
                }
            }, getDelay());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createViews() {
        removeAllViews();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        new RelativeLayout.LayoutParams(-1, -2);
        TextView textTitle = new TextView(getContext());
        textTitle.setText(getTitle());
        if (getTitle_color() != 0) {
            textTitle.setTextColor(getTitle_color());
        } else {
            textTitle.setTextColor(getResources().getColor(android.R.color.holo_blue_bright));
        }
        textTitle.setId(123);
        textTitle.setTextSize(26.0f);
        relativeLayout.addView(textTitle);
        TextView text = new TextView(getContext());
        text.setText(getDescription());
        if (getDescription_color() != 0) {
            text.setTextColor(getDescription_color());
        } else {
            text.setTextColor(-1);
        }
        text.setTextSize(17.0f);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(3, 123);
        text.setLayoutParams(params);
        relativeLayout.addView(text);
        new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams paramsTexts = new RelativeLayout.LayoutParams(-1, -2);
        if (this.screenY / 2 > this.showhintPoints.y) {
            paramsTexts.height = (this.showhintPoints.y + this.radius) - this.screenY;
            paramsTexts.topMargin = this.showhintPoints.y + this.radius;
            relativeLayout.setGravity(8388659);
            relativeLayout.setPadding(50, 50, 50, 50);
        } else {
            paramsTexts.height = this.showhintPoints.y - this.radius;
            relativeLayout.setGravity(8388691);
            relativeLayout.setPadding(50, 100, 50, 50);
        }
        relativeLayout.setLayoutParams(paramsTexts);
        addView(relativeLayout);
        Button btn_close = new Button(getContext());
        btn_close.setId(4375);
        btn_close.setText(getButtonText());
        btn_close.setTextColor(-1);
        btn_close.setTextSize(17.0f);
        btn_close.setGravity(17);
        RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
        params2.addRule(12);
        params2.addRule(11);
        params2.rightMargin = 50;
        params2.bottomMargin = 50;
        btn_close.setLayoutParams(params2);
        btn_close.setOnClickListener(new View.OnClickListener() { // from class: net.frederico.showtipsview.ShowTipsView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ShowTipsView.this.getCallback() != null) {
                    ShowTipsView.this.getCallback().gotItClicked();
                }
                ShowTipsView.this.setVisibility(8);
                ((ViewGroup) ((Activity) ShowTipsView.this.getContext()).getWindow().getDecorView()).removeView(ShowTipsView.this);
            }
        });
        addView(btn_close);
    }

    public void setButtonText(String text) {
        this.button_text = text;
    }

    public String getButtonText() {
        return this.button_text;
    }

    public void setTarget(View v) {
        this.targetView = v;
    }

    public void setTarget2(View v, int x, int y, int radius) {
        this.custom = true;
        this.targetView = v;
        Point p = new Point(x, y);
        this.showhintPoints = p;
        this.radius = radius;
    }

    static Point getShowcasePointFromView(View view) {
        Point result = new Point();
        result.x = view.getLeft() + (view.getWidth() / 2);
        result.y = view.getTop() + (view.getHeight() / 2);
        return result;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDisplayOneTime() {
        return this.displayOneTime;
    }

    public void setDisplayOneTime(boolean displayOneTime) {
        this.displayOneTime = displayOneTime;
    }

    public ShowTipsViewInterface getCallback() {
        return this.callback;
    }

    public void setCallback(ShowTipsViewInterface callback) {
        this.callback = callback;
    }

    public int getDelay() {
        return this.delay;
    }

    public void setDelay(int delay) {
        this.delay = delay;
    }

    public int getDisplayOneTimeID() {
        return this.displayOneTimeID;
    }

    public void setDisplayOneTimeID(int displayOneTimeID) {
        this.displayOneTimeID = displayOneTimeID;
    }

    public int getTitle_color() {
        return this.title_color;
    }

    public void setTitle_color(int title_color) {
        this.title_color = title_color;
    }

    public int getDescription_color() {
        return this.description_color;
    }

    public void setDescription_color(int description_color) {
        this.description_color = description_color;
    }

    public int getBackground_color() {
        return this.background_color;
    }

    public void setBackground_color(int background_color) {
        this.background_color = background_color;
    }

    public int getCircleColor() {
        return this.circleColor;
    }

    public void setCircleColor(int circleColor) {
        this.circleColor = circleColor;
    }
}
