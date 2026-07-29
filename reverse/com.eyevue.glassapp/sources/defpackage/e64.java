package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class e64 {
    public final float a;

    public e64(float f) {
        this.a = f;
    }

    @kya
    public static e64 create(@kya Context context) {
        return new e64(context.getResources().getDisplayMetrics().density);
    }

    public int toPx(int i) {
        return (int) ((i * this.a) + 0.5f);
    }

    @kya
    public static e64 create(float f) {
        return new e64(f);
    }
}
