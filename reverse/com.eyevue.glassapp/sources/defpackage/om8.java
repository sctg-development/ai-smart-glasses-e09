package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface om8 {
    float calculateDistanceTo(int i);

    int getFirstVisibleItemIndex();

    int getFirstVisibleItemScrollOffset();

    int getItemCount();

    int getLastVisibleItemIndex();

    @k1b
    Object scroll(@dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);

    void snapToItem(@dza c9e c9eVar, int i, int i2);
}
