package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes3.dex */
public interface gdg {
    @l1b
    ColorStateList getSupportBackgroundTintList();

    @l1b
    PorterDuff.Mode getSupportBackgroundTintMode();

    void setSupportBackgroundTintList(@l1b ColorStateList colorStateList);

    void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode);
}
