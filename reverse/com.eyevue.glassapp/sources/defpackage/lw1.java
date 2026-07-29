package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d
@ee3
public final class lw1 implements ld5<kw1> {
    public final c0d<Context> a;

    public lw1(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static lw1 create(c0d<Context> c0dVar) {
        return new lw1(c0dVar);
    }

    public static kw1 newInstance(Context context) {
        return new kw1(context);
    }

    @Override // defpackage.c0d
    public kw1 get() {
        return newInstance(this.a.get());
    }
}
