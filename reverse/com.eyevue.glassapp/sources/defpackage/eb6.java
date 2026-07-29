package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Use Modifier.focusProperties() instead")
public interface eb6 extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza eb6 eb6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return eb6.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza eb6 eb6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return eb6.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza eb6 eb6Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) eb6.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza eb6 eb6Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) eb6.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza eb6 eb6Var, @dza e eVar) {
            return eb6.super.then(eVar);
        }
    }

    void populateFocusOrder(@dza db6 db6Var);
}
