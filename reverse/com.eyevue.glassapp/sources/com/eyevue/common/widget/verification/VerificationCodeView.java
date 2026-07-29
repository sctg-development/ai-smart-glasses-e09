package com.eyevue.common.widget.verification;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.eyevue.common.R;
import defpackage.nrf;
import defpackage.pxf;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class VerificationCodeView extends LinearLayout implements TextWatcher, View.OnKeyListener, View.OnFocusChangeListener {
    public int C;
    public int F;
    public int H;
    public boolean L;
    public boolean M;
    public int N;
    public int Q;
    public Context a;
    public c b;
    public int c;
    public d d;
    public int e;
    public int f;
    public int g1;
    public ClipboardManager h1;
    public float m;

    public class a extends AppCompatEditText {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
        public boolean onTextContextMenuItem(int id) {
            if (id != 16908322) {
                return super.onTextContextMenuItem(id);
            }
            VerificationCodeView.this.handlePasteEvent();
            return true;
        }
    }

    public static class b extends PasswordTransformationMethod {

        public static class a implements CharSequence {
            public final CharSequence a;

            public a(CharSequence source) {
                this.a = source;
            }

            @Override // java.lang.CharSequence
            public char charAt(int index) {
                return '*';
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.a.length();
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int start, int end) {
                return this.a.subSequence(start, end);
            }
        }

        @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence source, View view) {
            return new a(source);
        }
    }

    public interface c {
        void onComplete(View view, String content);

        void onTextChange(View view, String content);
    }

    public enum d {
        NUMBER,
        NUMBERPASSWORD,
        TEXT,
        TEXTPASSWORD
    }

    public VerificationCodeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.a = context;
        this.h1 = (ClipboardManager) context.getSystemService("clipboard");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.VerificationCodeView);
        this.c = typedArrayObtainStyledAttributes.getInteger(R.styleable.VerificationCodeView_vcv_et_number, 6);
        this.d = d.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.VerificationCodeView_vcv_et_inputType, d.NUMBER.ordinal())];
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.VerificationCodeView_vcv_et_width, dpToPx(this.a, 52.0f));
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.VerificationCodeView_vcv_et_text_color, -16777216);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.VerificationCodeView_vcv_et_text_size, 16);
        this.C = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VerificationCodeView_vcv_et_bg, R.drawable.bg_edit_auth);
        this.N = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VerificationCodeView_vcv_et_cursor, R.drawable.et_cursor);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VerificationCodeView_vcv_et_cursor_visible, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.VerificationCodeView_vcv_et_spacing);
        this.L = zHasValue;
        if (zHasValue) {
            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.VerificationCodeView_vcv_et_spacing, 0);
        }
        initView();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void backFocus() {
        for (int i = this.c - 1; i >= 0; i--) {
            EditText editText = (EditText) getChildAt(i);
            if (editText.getText().length() >= 1) {
                editText.setText("");
                if (this.M) {
                    editText.setCursorVisible(true);
                } else {
                    editText.setCursorVisible(false);
                }
                editText.requestFocus();
                return;
            }
        }
    }

    private static int dpToPx(Context context, float dp) {
        return (int) (dp * context.getResources().getDisplayMetrics().density);
    }

    private void focus() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            EditText editText = (EditText) getChildAt(i);
            if (editText.getText().length() < 1) {
                if (this.M) {
                    editText.setCursorVisible(true);
                } else {
                    editText.setCursorVisible(false);
                }
                editText.requestFocus();
                return;
            }
            editText.setCursorVisible(false);
            if (i == childCount - 1) {
                editText.requestFocus();
            }
        }
    }

    private String getResult() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.c; i++) {
            sb.append((CharSequence) ((EditText) getChildAt(i)).getText());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePasteEvent() {
        CharSequence text;
        ClipboardManager clipboardManager = this.h1;
        if (clipboardManager == null || !clipboardManager.hasPrimaryClip()) {
            return;
        }
        ClipData primaryClip = this.h1.getPrimaryClip();
        if (primaryClip.getItemCount() == 0 || (text = primaryClip.getItemAt(0).getText()) == null || text.length() != this.c) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        if (inputMethodManager != null && getFocusedChild() != null) {
            inputMethodManager.hideSoftInputFromWindow(getFocusedChild().getWindowToken(), 0);
        }
        for (int i = 0; i < this.c; i++) {
            EditText editText = (EditText) getChildAt(i);
            editText.removeTextChangedListener(this);
            editText.setText(String.valueOf(text.charAt(i)));
            editText.addTextChangedListener(this);
            editText.setCursorVisible(false);
        }
        if (this.b != null) {
            String string = text.toString();
            this.b.onTextChange(this, string);
            this.b.onComplete(this, string);
        }
        int i2 = this.c;
        if (i2 > 0) {
            ((EditText) getChildAt(i2 - 1)).requestFocus();
        }
    }

    @pxf(17)
    private void initEditText(EditText editText, int i) {
        editText.setLayoutParams(getETLayoutParams(i));
        editText.setTextAlignment(4);
        editText.setGravity(17);
        editText.setId(i);
        editText.setCursorVisible(false);
        editText.setMaxEms(1);
        editText.setTextColor(this.f);
        editText.setTextSize(this.m);
        editText.setCursorVisible(this.M);
        editText.setMaxLines(1);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        int iOrdinal = this.d.ordinal();
        if (iOrdinal == 0) {
            editText.setInputType(2);
        } else if (iOrdinal == 1) {
            editText.setInputType(18);
            editText.setTransformationMethod(new b());
        } else if (iOrdinal == 2) {
            editText.setInputType(1);
        } else if (iOrdinal != 3) {
            editText.setInputType(2);
        } else {
            editText.setInputType(2);
        }
        editText.setPadding(0, 0, 0, 0);
        editText.setOnKeyListener(this);
        editText.setBackgroundResource(this.C);
        setEditTextCursorDrawable(editText);
        editText.addTextChangedListener(this);
        editText.setOnKeyListener(this);
        editText.setOnFocusChangeListener(this);
    }

    @nrf({"ResourceAsColor"})
    private void initView() {
        for (int i = 0; i < this.c; i++) {
            a aVar = new a(this.a);
            initEditText(aVar, i);
            addView(aVar);
            if (i == 0) {
                aVar.setFocusable(true);
            }
        }
    }

    private void updateETMargin() {
        for (int i = 0; i < this.c; i++) {
            ((EditText) getChildAt(i)).setLayoutParams(getETLayoutParams(i));
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        if (s.length() != 0) {
            focus();
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.onTextChange(this, getResult());
            if (((EditText) getChildAt(this.c - 1)).getText().length() > 0) {
                this.b.onComplete(this, getResult());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    public LinearLayout.LayoutParams getETLayoutParams(int i) {
        int i2 = this.e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        if (this.L) {
            int i3 = this.F;
            layoutParams.leftMargin = i3 / 2;
            layoutParams.rightMargin = i3 / 2;
        } else {
            int i4 = this.Q;
            int i5 = this.c;
            int i6 = (i4 - (this.e * i5)) / (i5 + 1);
            this.H = i6;
            if (i == 0) {
                layoutParams.leftMargin = i6;
                layoutParams.rightMargin = i6 / 2;
            } else if (i == i5 - 1) {
                layoutParams.leftMargin = i6 / 2;
                layoutParams.rightMargin = i6;
            } else {
                layoutParams.leftMargin = i6 / 2;
                layoutParams.rightMargin = i6 / 2;
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public c getOnCodeFinishListener() {
        return this.b;
    }

    public int getmCursorDrawable() {
        return this.N;
    }

    public d getmEtInputType() {
        return this.d;
    }

    public int getmEtNumber() {
        return this.c;
    }

    public int getmEtTextBg() {
        return this.C;
    }

    public int getmEtTextColor() {
        return this.f;
    }

    public float getmEtTextSize() {
        return this.m;
    }

    public int getmEtWidth() {
        return this.e;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean b2) {
        if (b2) {
            focus();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View v, int keyCode, KeyEvent event) {
        if (keyCode != 67 || event.getAction() != 0) {
            return false;
        }
        backFocus();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.Q = getMeasuredWidth();
        updateETMargin();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    public void setEditTextCursorDrawable(EditText editText) {
        if (this.M) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                declaredField.setAccessible(true);
                declaredField.set(editText, Integer.valueOf(this.N));
            } catch (Exception unused) {
            }
        }
    }

    public void setEmpty() {
        for (int i = this.c - 1; i >= 0; i--) {
            EditText editText = (EditText) getChildAt(i);
            editText.setText("");
            if (i == 0) {
                if (this.M) {
                    editText.setCursorVisible(true);
                } else {
                    editText.setCursorVisible(false);
                }
                editText.requestFocus();
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setEnabled(enabled);
        }
    }

    public void setOnCodeFinishListener(c onCodeFinishListener) {
        this.b = onCodeFinishListener;
    }

    public void setmCursorDrawable(int mCursorDrawable) {
        this.N = mCursorDrawable;
    }

    public void setmEtInputType(d mEtInputType) {
        this.d = mEtInputType;
    }

    public void setmEtNumber(int mEtNumber) {
        this.c = mEtNumber;
    }

    public void setmEtTextBg(int mEtTextBg) {
        this.C = mEtTextBg;
    }

    public void setmEtTextColor(int mEtTextColor) {
        this.f = mEtTextColor;
    }

    public void setmEtTextSize(float mEtTextSize) {
        this.m = mEtTextSize;
    }

    public void setmEtWidth(int mEtWidth) {
        this.e = mEtWidth;
    }
}
