package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public interface kdg {
    @l1b
    ColorStateList getSupportImageTintList();

    @l1b
    PorterDuff.Mode getSupportImageTintMode();

    void setSupportImageTintList(@l1b ColorStateList colorStateList);

    void setSupportImageTintMode(@l1b PorterDuff.Mode mode);
}
