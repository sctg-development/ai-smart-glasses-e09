package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class vvd implements ld5<uvd> {
    public final c0d<Context> a;

    public vvd(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static vvd create(c0d<Context> c0dVar) {
        return new vvd(c0dVar);
    }

    public static uvd newInstance(Context context) {
        return new uvd(context);
    }

    @Override // defpackage.c0d
    public uvd get() {
        return newInstance(this.a.get());
    }
}
