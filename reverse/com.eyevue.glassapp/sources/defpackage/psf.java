package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public class psf {
    public Context a;
    public Drawable b;
    public Drawable c;
    public String d;
    public ColorStateList e;
    public int f;
    public Typeface g;
    public int h;
    public int i = -2;
    public int j = -2;
    public int k = 0;

    public psf(Context context) {
        this.a = context;
    }

    public Drawable getBackground() {
        return this.b;
    }

    public int getHeight() {
        return this.j;
    }

    public Drawable getImage() {
        return this.c;
    }

    public String getText() {
        return this.d;
    }

    public int getTextAppearance() {
        return this.h;
    }

    public int getTextSize() {
        return this.f;
    }

    public Typeface getTextTypeface() {
        return this.g;
    }

    public ColorStateList getTitleColor() {
        return this.e;
    }

    public int getWeight() {
        return this.k;
    }

    public int getWidth() {
        return this.i;
    }

    public psf setBackground(@ui4 int i) {
        return setBackground(gx2.getDrawable(this.a, i));
    }

    public psf setBackgroundColor(@m92 int i) {
        this.b = new ColorDrawable(i);
        return this;
    }

    public psf setBackgroundColorResource(@ba2 int i) {
        return setBackgroundColor(gx2.getColor(this.a, i));
    }

    public psf setHeight(int i) {
        this.j = i;
        return this;
    }

    public psf setImage(@ui4 int i) {
        return setImage(gx2.getDrawable(this.a, i));
    }

    public psf setText(@tkf int i) {
        return setText(this.a.getString(i));
    }

    public psf setTextAppearance(@qnf int i) {
        this.h = i;
        return this;
    }

    public psf setTextColor(@m92 int i) {
        this.e = ColorStateList.valueOf(i);
        return this;
    }

    public psf setTextColorResource(@ba2 int i) {
        return setTextColor(gx2.getColor(this.a, i));
    }

    public psf setTextSize(int i) {
        this.f = i;
        return this;
    }

    public psf setTextTypeface(Typeface typeface) {
        this.g = typeface;
        return this;
    }

    public psf setWeight(int i) {
        this.k = i;
        return this;
    }

    public psf setWidth(int i) {
        this.i = i;
        return this;
    }

    public psf setBackground(Drawable drawable) {
        this.b = drawable;
        return this;
    }

    public psf setImage(Drawable drawable) {
        this.c = drawable;
        return this;
    }

    public psf setText(String str) {
        this.d = str;
        return this;
    }
}
