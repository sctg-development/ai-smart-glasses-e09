package defpackage;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class o0a extends rz9 {
    public final int d;
    public final boolean e;

    public o0a(Throwable th, @l1b sz9 sz9Var, @l1b Surface surface) {
        super(th, sz9Var);
        this.d = System.identityHashCode(surface);
        this.e = surface == null || surface.isValid();
    }
}
