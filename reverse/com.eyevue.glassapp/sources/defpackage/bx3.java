package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bx3 implements wfc {
    public static final int d = 8;

    @dza
    public final fc6.b a;

    @dza
    public final Context b;

    @dza
    public final Object c = new Object();

    public bx3(@dza fc6.b bVar, @dza Context context) {
        this.a = bVar;
        this.b = context;
    }

    @Override // defpackage.wfc
    @k1b
    public Object awaitLoad(@dza fc6 fc6Var, @dza uy2<Object> uy2Var) {
        if (!(fc6Var instanceof ms)) {
            return this.a.load(fc6Var);
        }
        ms msVar = (ms) fc6Var;
        return msVar.getTypefaceLoader().awaitLoad(this.b, msVar, uy2Var);
    }

    @Override // defpackage.wfc
    @dza
    public Object getCacheKey() {
        return this.c;
    }

    @dza
    public final fc6.b getLoader$ui_text_release() {
        return this.a;
    }

    @Override // defpackage.wfc
    @k1b
    public Object loadBlocking(@dza fc6 fc6Var) {
        if (!(fc6Var instanceof ms)) {
            return this.a.load(fc6Var);
        }
        ms msVar = (ms) fc6Var;
        return msVar.getTypefaceLoader().loadBlocking(this.b, msVar);
    }
}
