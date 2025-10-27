package com.parse;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class ParseImageView extends ImageView {
    private ParseFile file;
    private boolean isLoaded;
    private Drawable placeholder;

    public ParseImageView(Context context) {
        super(context);
        this.isLoaded = false;
    }

    public ParseImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isLoaded = false;
    }

    public ParseImageView(Context context, AttributeSet attributeSet, int defStyle) {
        super(context, attributeSet, defStyle);
        this.isLoaded = false;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (this.file != null) {
            this.file.cancel();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.isLoaded = true;
    }

    public void setPlaceholder(Drawable placeholder) {
        this.placeholder = placeholder;
        if (!this.isLoaded) {
            setImageDrawable(this.placeholder);
        }
    }

    public void setParseFile(ParseFile file) {
        if (this.file != null) {
            this.file.cancel();
        }
        this.isLoaded = false;
        this.file = file;
        setImageDrawable(this.placeholder);
    }

    public void loadInBackground() {
        loadInBackground(null);
    }

    public void loadInBackground(final GetDataCallback completionCallback) {
        if (this.file == null) {
            if (completionCallback != null) {
                completionCallback.done(null, null);
            }
        } else {
            final ParseFile loadingFile = this.file;
            this.file.getDataInBackground(new GetDataCallback() { // from class: com.parse.ParseImageView.1
                @Override // com.parse.GetDataCallback
                public void done(byte[] data, ParseException e) {
                    Bitmap bitmap;
                    if (ParseImageView.this.file == loadingFile) {
                        if (data != null && (bitmap = BitmapFactory.decodeByteArray(data, 0, data.length)) != null) {
                            ParseImageView.this.setImageBitmap(bitmap);
                        }
                        if (completionCallback != null) {
                            completionCallback.done(data, e);
                        }
                    }
                }
            });
        }
    }
}
