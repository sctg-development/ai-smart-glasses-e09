package com.chad.library.adapter.base.viewholder;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ba2;
import defpackage.bkd;
import defpackage.dza;
import defpackage.fgh;
import defpackage.k1b;
import defpackage.m92;
import defpackage.me7;
import defpackage.qz3;
import defpackage.t08;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.ve3;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class BaseViewHolder extends RecyclerView.ViewHolder {
    private final SparseArray<View> views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(@dza View view) {
        super(view);
        t08.checkParameterIsNotNull(view, "view");
        this.views = new SparseArray<>();
    }

    @k1b
    public <T extends View> T findView(int i) {
        return (T) this.itemView.findViewById(i);
    }

    @qz3(message = "Please use BaseDataBindingHolder class", replaceWith = @bkd(expression = "DataBindingUtil.getBinding(itemView)", imports = {"androidx.databinding.DataBindingUtil"}))
    @k1b
    public <B extends fgh> B getBinding() {
        return (B) ve3.getBinding(this.itemView);
    }

    @dza
    public <T extends View> T getView(@me7 int i) {
        T t = (T) getViewOrNull(i);
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(("No view found with id " + i).toString());
    }

    @k1b
    public <T extends View> T getViewOrNull(@me7 int i) {
        T t;
        T t2 = (T) this.views.get(i);
        if (t2 == null && (t = (T) this.itemView.findViewById(i)) != null) {
            this.views.put(i, t);
            return t;
        }
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    @dza
    public BaseViewHolder setBackgroundColor(@me7 int i, @m92 int i2) {
        getView(i).setBackgroundColor(i2);
        return this;
    }

    @dza
    public BaseViewHolder setBackgroundResource(@me7 int i, @ui4 int i2) {
        getView(i).setBackgroundResource(i2);
        return this;
    }

    @dza
    public BaseViewHolder setEnabled(@me7 int i, boolean z) {
        getView(i).setEnabled(z);
        return this;
    }

    @dza
    public BaseViewHolder setGone(@me7 int i, boolean z) {
        getView(i).setVisibility(z ? 8 : 0);
        return this;
    }

    @dza
    public BaseViewHolder setImageBitmap(@me7 int i, @k1b Bitmap bitmap) {
        ((ImageView) getView(i)).setImageBitmap(bitmap);
        return this;
    }

    @dza
    public BaseViewHolder setImageDrawable(@me7 int i, @k1b Drawable drawable) {
        ((ImageView) getView(i)).setImageDrawable(drawable);
        return this;
    }

    @dza
    public BaseViewHolder setImageResource(@me7 int i, @ui4 int i2) {
        ((ImageView) getView(i)).setImageResource(i2);
        return this;
    }

    @dza
    public BaseViewHolder setText(@me7 int i, @k1b CharSequence charSequence) {
        ((TextView) getView(i)).setText(charSequence);
        return this;
    }

    @dza
    public BaseViewHolder setTextColor(@me7 int i, @m92 int i2) {
        ((TextView) getView(i)).setTextColor(i2);
        return this;
    }

    @dza
    public BaseViewHolder setTextColorRes(@me7 int i, @ba2 int i2) {
        TextView textView = (TextView) getView(i);
        View view = this.itemView;
        t08.checkExpressionValueIsNotNull(view, "itemView");
        textView.setTextColor(view.getResources().getColor(i2));
        return this;
    }

    @dza
    public BaseViewHolder setVisible(@me7 int i, boolean z) {
        getView(i).setVisibility(z ? 0 : 4);
        return this;
    }

    @k1b
    public BaseViewHolder setText(@me7 int i, @tkf int i2) {
        ((TextView) getView(i)).setText(i2);
        return this;
    }
}
