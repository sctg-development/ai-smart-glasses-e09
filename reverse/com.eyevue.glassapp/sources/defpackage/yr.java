package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class yr {
    @dza
    public static final cz3 Density(@dza Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        id6 id6VarForScale = jd6.a.forScale(f);
        if (id6VarForScale == null) {
            id6VarForScale = new st8(f);
        }
        return new gz3(f2, f, id6VarForScale);
    }
}
