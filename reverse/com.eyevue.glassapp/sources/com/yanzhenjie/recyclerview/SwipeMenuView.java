package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.j7g;
import defpackage.lmb;
import defpackage.msf;
import defpackage.nsf;
import defpackage.oz2;
import defpackage.psf;
import defpackage.vfh;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeMenuView extends LinearLayout implements View.OnClickListener {
    public RecyclerView.ViewHolder a;
    public lmb b;

    public SwipeMenuView(Context context) {
        this(context, null);
    }

    private ImageView createIcon(psf psfVar) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(psfVar.getImage());
        return imageView;
    }

    private TextView createTitle(psf psfVar) {
        TextView textView = new TextView(getContext());
        textView.setText(psfVar.getText());
        textView.setGravity(17);
        int textSize = psfVar.getTextSize();
        if (textSize > 0) {
            textView.setTextSize(2, textSize);
        }
        ColorStateList titleColor = psfVar.getTitleColor();
        if (titleColor != null) {
            textView.setTextColor(titleColor);
        }
        int textAppearance = psfVar.getTextAppearance();
        if (textAppearance != 0) {
            j7g.setTextAppearance(textView, textAppearance);
        }
        Typeface textTypeface = psfVar.getTextTypeface();
        if (textTypeface != null) {
            textView.setTypeface(textTypeface);
        }
        return textView;
    }

    public void createMenu(RecyclerView.ViewHolder viewHolder, msf msfVar, oz2 oz2Var, int i, lmb lmbVar) {
        removeAllViews();
        this.a = viewHolder;
        this.b = lmbVar;
        List<psf> menuItems = msfVar.getMenuItems();
        for (int i2 = 0; i2 < menuItems.size(); i2++) {
            psf psfVar = menuItems.get(i2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(psfVar.getWidth(), psfVar.getHeight());
            layoutParams.weight = psfVar.getWeight();
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setId(i2);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(layoutParams);
            vfh.setBackground(linearLayout, psfVar.getBackground());
            linearLayout.setOnClickListener(this);
            addView(linearLayout);
            linearLayout.setTag(new nsf(oz2Var, i, i2));
            if (psfVar.getImage() != null) {
                linearLayout.addView(createIcon(psfVar));
            }
            if (!TextUtils.isEmpty(psfVar.getText())) {
                linearLayout.addView(createTitle(psfVar));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        lmb lmbVar = this.b;
        if (lmbVar != null) {
            lmbVar.onItemClick((nsf) view.getTag(), this.a.getAdapterPosition());
        }
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setGravity(16);
    }
}
