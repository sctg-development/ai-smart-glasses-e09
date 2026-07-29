package com.eyevue.common.widget;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public class TypingTextView extends TextView {
    public Handler a;
    public boolean b;
    public Runnable c;
    public String d;
    public int e;
    public long f;
    public b m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(TypingTextView.this.d)) {
                return;
            }
            if (TypingTextView.this.e >= TypingTextView.this.d.length()) {
                TypingTextView.this.b = false;
                TypingTextView.this.a.removeCallbacks(this);
                return;
            }
            String strSubstring = TypingTextView.this.d.substring(0, TypingTextView.this.e + 1);
            int length = TypingTextView.this.getText().length();
            TypingTextView.this.setText(strSubstring);
            int length2 = TypingTextView.this.getText().length();
            if (TypingTextView.this.m != null) {
                TypingTextView.this.m.onTextChanged(length, length2);
            }
            TypingTextView.c(TypingTextView.this);
            TypingTextView.this.a.postDelayed(this, TypingTextView.this.f);
            TypingTextView.this.b = true;
        }
    }

    public interface b {
        void onTextChanged(int oldLength, int newLength);
    }

    public TypingTextView(Context context) {
        super(context);
        this.a = new Handler();
        this.e = 0;
        this.f = 50L;
        init();
    }

    public static /* synthetic */ int c(TypingTextView typingTextView) {
        int i = typingTextView.e;
        typingTextView.e = i + 1;
        return i;
    }

    private void init() {
        this.c = new a();
    }

    public boolean isAnim() {
        return this.b;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b2) {
        super.onLayout(changed, l, t, r, b2);
        setLineSpacing(9.0f, 1.2f);
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
        super.setLineSpacing(add, mult);
    }

    public void setTextChangeListener(b listener) {
        this.m = listener;
    }

    public void startAnimation(String text, b textChangeListener) {
        this.d = text;
        setText("");
        this.e = 0;
        setTextChangeListener(textChangeListener);
        this.a.post(this.c);
    }

    public TypingTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.a = new Handler();
        this.e = 0;
        this.f = 50L;
        init();
    }

    public TypingTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = new Handler();
        this.e = 0;
        this.f = 50L;
        init();
    }
}
