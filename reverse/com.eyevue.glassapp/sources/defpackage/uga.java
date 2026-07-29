package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface uga extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza uga ugaVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return uga.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza uga ugaVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return uga.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza uga ugaVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) uga.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza uga ugaVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) uga.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza uga ugaVar, @dza e eVar) {
            return uga.super.then(eVar);
        }
    }

    void onModifierLocalsUpdated(@dza eha ehaVar);
}
