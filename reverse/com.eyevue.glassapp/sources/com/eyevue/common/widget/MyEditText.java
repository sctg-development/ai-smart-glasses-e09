package com.eyevue.common.widget;

import android.content.Context;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: loaded from: classes4.dex */
public class MyEditText extends AppCompatEditText {
    public int m;

    public class a implements InputFilter {
        public a() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = start; i < end; i++) {
                char cCharAt = source.charAt(i);
                if (!MyEditText.this.isEmoryCharacter(cCharAt)) {
                    stringBuffer.append(cCharAt);
                }
            }
            if (!(source instanceof Spanned)) {
                return stringBuffer;
            }
            SpannableString spannableString = new SpannableString(stringBuffer);
            TextUtils.copySpansFrom((Spanned) source, start, end, null, spannableString, 0);
            return spannableString;
        }
    }

    public MyEditText(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.m = -1;
        addListener(attrs);
    }

    private void addListener(AttributeSet attrs) {
        if (attrs != null) {
            this.m = attrs.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", -1);
        }
        a aVar = new a();
        if (this.m > 0) {
            setFilters(new InputFilter[]{aVar, new InputFilter.LengthFilter(this.m)});
        } else {
            setFilters(new InputFilter[]{aVar});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEmoryCharacter(char codePoint) {
        return (codePoint == 0 || codePoint == '\t' || codePoint == '\n' || codePoint == '\r' || (codePoint >= ' ' && codePoint <= 55295) || ((codePoint >= 57344 && codePoint <= 65533) || codePoint >= 0)) ? false : true;
    }

    public MyEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.m = -1;
        addListener(attrs);
    }

    public MyEditText(Context context) {
        super(context);
        this.m = -1;
        addListener(null);
    }
}
