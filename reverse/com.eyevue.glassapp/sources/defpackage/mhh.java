package defpackage;

import defpackage.jhh;

/* JADX INFO: loaded from: classes3.dex */
public final class mhh<T extends jhh> {

    @dza
    public final wb8<T> a;

    @dza
    public final gm6<e63, T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public mhh(@dza wb8<T> wb8Var, @dza gm6<? super e63, ? extends T> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.checkNotNullParameter(gm6Var, "initializer");
        this.a = wb8Var;
        this.b = gm6Var;
    }

    @dza
    public final wb8<T> getClazz$lifecycle_viewmodel_release() {
        return this.a;
    }

    @dza
    public final gm6<e63, T> getInitializer$lifecycle_viewmodel_release() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mhh(@dza Class<T> cls, @dza gm6<? super e63, ? extends T> gm6Var) {
        this(pa8.getKotlinClass(cls), gm6Var);
        t08.checkNotNullParameter(cls, "clazz");
        t08.checkNotNullParameter(gm6Var, "initializer");
    }
}
