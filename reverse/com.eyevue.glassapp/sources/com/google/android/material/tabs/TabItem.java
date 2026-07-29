package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R;
import defpackage.fdg;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {
    public final CharSequence a;
    public final Drawable b;
    public final int c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.TabItem);
        this.a = fdgVarObtainStyledAttributes.getText(R.styleable.TabItem_android_text);
        this.b = fdgVarObtainStyledAttributes.getDrawable(R.styleable.TabItem_android_icon);
        this.c = fdgVarObtainStyledAttributes.getResourceId(R.styleable.TabItem_android_layout, 0);
        fdgVarObtainStyledAttributes.recycle();
    }
}
