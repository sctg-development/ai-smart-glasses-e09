package defpackage;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class u20 {

    @kya
    public TextView a;

    @l1b
    public TextClassifier b;

    @smd(26)
    public static final class a {
        private a() {
        }

        @kya
        @la4
        public static TextClassifier a(@kya TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public u20(@kya TextView textView) {
        this.a = (TextView) fqc.checkNotNull(textView);
    }

    @kya
    @smd(api = 26)
    public TextClassifier getTextClassifier() {
        TextClassifier textClassifier = this.b;
        return textClassifier == null ? a.a(this.a) : textClassifier;
    }

    @smd(api = 26)
    public void setTextClassifier(@l1b TextClassifier textClassifier) {
        this.b = textClassifier;
    }
}
