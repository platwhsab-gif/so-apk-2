package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* loaded from: classes.dex */
final class x {

    /* renamed from: a, reason: collision with root package name */
    private TextView f1538a;

    /* renamed from: b, reason: collision with root package name */
    private TextClassifier f1539b;

    x(TextView textView) {
        this.f1538a = (TextView) w.h.d(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1539b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1538a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f1539b = textClassifier;
    }
}
