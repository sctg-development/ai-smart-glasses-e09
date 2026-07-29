package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DayViewDecorator implements Parcelable {
    @l1b
    public ColorStateList getBackgroundColor(@kya Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @l1b
    public Drawable getCompoundDrawableBottom(@kya Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @l1b
    public Drawable getCompoundDrawableLeft(@kya Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @l1b
    public Drawable getCompoundDrawableRight(@kya Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @l1b
    public Drawable getCompoundDrawableTop(@kya Context context, int i, int i2, int i3, boolean z, boolean z2) {
        return null;
    }

    @l1b
    public CharSequence getContentDescription(@kya Context context, int i, int i2, int i3, boolean z, boolean z2, @l1b CharSequence charSequence) {
        return charSequence;
    }

    public void initialize(@kya Context context) {
    }
}
