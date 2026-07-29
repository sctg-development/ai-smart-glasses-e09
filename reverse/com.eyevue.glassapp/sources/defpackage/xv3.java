package defpackage;

import androidx.lifecycle.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class xv3 implements f0.c {

    @dza
    public static final xv3 b = new xv3();

    private xv3() {
    }

    @Override // androidx.lifecycle.f0.c
    @dza
    public <T extends jhh> T create(@dza wb8<T> wb8Var, @dza e63 e63Var) {
        t08.checkNotNullParameter(wb8Var, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        return (T) pb8.a.createViewModel(pa8.getJavaClass((wb8) wb8Var));
    }
}
