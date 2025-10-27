package uk.co.martinpearman.b4a.squareup.picasso;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import com.squareup.picasso.Target;
import com.squareup.picasso.Transformation;
import java.io.IOException;

@BA.ShortName("RequestBuilder")
/* loaded from: classes.dex */
public class RequestBuilder extends AbsObjectWrapper<com.squareup.picasso.RequestBuilder> {
    public RequestBuilder() {
    }

    public RequestBuilder(com.squareup.picasso.RequestBuilder pRequestBuilder) {
        setObject(pRequestBuilder);
    }

    public RequestBuilder CenterCrop() {
        getObject().centerCrop();
        return this;
    }

    public RequestBuilder CenterInside() {
        getObject().centerInside();
        return this;
    }

    public RequestBuilder ErrorDrawable(Drawable ErrorDrawable) {
        getObject().error(ErrorDrawable);
        return this;
    }

    public RequestBuilder ErrorResource(String ResourceName) {
        getObject().error(BA.applicationContext.getResources().getIdentifier(ResourceName, "drawable", BA.packageName));
        return this;
    }

    public void Fetch(Target Target1) {
        getObject().fetch(Target1);
    }

    public RequestBuilder Fit() {
        getObject().fit();
        return this;
    }

    public CanvasWrapper.BitmapWrapper Get() throws IOException {
        CanvasWrapper.BitmapWrapper wrapper = new CanvasWrapper.BitmapWrapper();
        wrapper.setObject(getObject().get());
        return wrapper;
    }

    public void IntoImageView(ImageView ImageView1) {
        getObject().into(ImageView1);
    }

    public void IntoTarget(Target Target1) {
        getObject().into(Target1);
    }

    public RequestBuilder NoFade() {
        getObject().noFade();
        return this;
    }

    public RequestBuilder PlaceholderDrawable(Drawable PlaceholderDrawable) {
        getObject().placeholder(PlaceholderDrawable);
        return this;
    }

    public RequestBuilder PlaceholderResource(String ResourceName) {
        getObject().placeholder(BA.applicationContext.getResources().getIdentifier(ResourceName, "drawable", BA.packageName));
        return this;
    }

    public RequestBuilder Resize(int TargetWidth, int TargetHeight) {
        getObject().resize(TargetWidth, TargetHeight);
        return this;
    }

    public RequestBuilder ResizeDimen(String TargetWidthResourceName, String TargetHeightResourceName) {
        Resources resources = BA.applicationContext.getResources();
        getObject().resizeDimen(resources.getIdentifier(TargetWidthResourceName, "dimen", BA.packageName), resources.getIdentifier(TargetHeightResourceName, "dimen", BA.packageName));
        return this;
    }

    public RequestBuilder Rotate(float Degrees) {
        getObject().rotate(Degrees);
        return this;
    }

    public RequestBuilder Rotate2(float Degrees, float PivotX, float PivotY) {
        getObject().rotate(Degrees, PivotX, PivotY);
        return this;
    }

    public RequestBuilder Scale(float Factor) {
        getObject().scale(Factor);
        return this;
    }

    public RequestBuilder Scale2(float FactorX, float FactorY) {
        getObject().scale(FactorX, FactorY);
        return this;
    }

    public RequestBuilder SkipCache() {
        getObject().skipCache();
        return this;
    }

    public RequestBuilder Transform(Transformation Transformation1) {
        getObject().transform(Transformation1);
        return this;
    }
}
