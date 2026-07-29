package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface h0c extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza h0c h0cVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return h0c.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza h0c h0cVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return h0c.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza h0c h0cVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) h0c.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza h0c h0cVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) h0c.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza h0c h0cVar, @dza e eVar) {
            return h0c.super.then(eVar);
        }
    }

    @k1b
    Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj);
}
