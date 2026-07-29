package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes3.dex */
public class sz2 {
    @n01
    public static ColorStateList convertColorToColorStateList(int i) {
        return ColorStateList.valueOf(i);
    }

    @n01
    public static ColorDrawable convertColorToDrawable(int i) {
        return new ColorDrawable(i);
    }
}
