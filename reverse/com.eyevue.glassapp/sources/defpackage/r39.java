package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class r39 implements ld5<q39> {
    public final c0d<Context> a;
    public final c0d<t39> b;

    public r39(c0d<Context> c0dVar, c0d<t39> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static r39 create(c0d<Context> c0dVar, c0d<t39> c0dVar2) {
        return new r39(c0dVar, c0dVar2);
    }

    public static q39 newInstance(Context context, t39 t39Var) {
        return new q39(context, t39Var);
    }

    @Override // defpackage.c0d
    public q39 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
