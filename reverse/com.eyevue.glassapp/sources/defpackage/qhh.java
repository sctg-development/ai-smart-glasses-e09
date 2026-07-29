package defpackage;

import androidx.lifecycle.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class qhh {
    @dza
    public static final <VM extends jhh> VM createViewModel(@dza f0.c cVar, @dza wb8<VM> wb8Var, @dza e63 e63Var) {
        t08.checkNotNullParameter(cVar, "factory");
        t08.checkNotNullParameter(wb8Var, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        try {
            try {
                return (VM) cVar.create(wb8Var, e63Var);
            } catch (AbstractMethodError unused) {
                return (VM) cVar.create(pa8.getJavaClass((wb8) wb8Var));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) cVar.create(pa8.getJavaClass((wb8) wb8Var), e63Var);
        }
    }
}
