package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface pnb extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza pnb pnbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return pnb.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza pnb pnbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return pnb.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza pnb pnbVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) pnb.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza pnb pnbVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) pnb.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza pnb pnbVar, @dza e eVar) {
            return pnb.super.then(eVar);
        }
    }

    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    void m3869onRemeasuredozmzZPI(long j);
}
