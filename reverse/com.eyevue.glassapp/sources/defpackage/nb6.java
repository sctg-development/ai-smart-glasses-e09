package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.l;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Use FocusRequesterModifierNode instead")
public interface nb6 extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza nb6 nb6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return nb6.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza nb6 nb6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return nb6.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza nb6 nb6Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) nb6.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza nb6 nb6Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) nb6.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza nb6 nb6Var, @dza e eVar) {
            return nb6.super.then(eVar);
        }
    }

    @dza
    l getFocusRequester();
}
