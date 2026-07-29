package defpackage;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class l20 {

    @kya
    public final TextView a;

    @kya
    public final ar4 b;

    public l20(@kya TextView textView) {
        this.a = textView;
        this.b = new ar4(textView, false);
    }

    @kya
    public InputFilter[] a(@kya InputFilter[] inputFilterArr) {
        return this.b.getFilters(inputFilterArr);
    }

    public void b(@l1b AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R.styleable.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(R.styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void c(boolean z) {
        this.b.setAllCaps(z);
    }

    public void d(boolean z) {
        this.b.setEnabled(z);
    }

    public boolean isEnabled() {
        return this.b.isEnabled();
    }

    @l1b
    public TransformationMethod wrapTransformationMethod(@l1b TransformationMethod transformationMethod) {
        return this.b.wrapTransformationMethod(transformationMethod);
    }
}
