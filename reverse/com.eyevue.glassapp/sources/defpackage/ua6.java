package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Use FocusEventModifierNode instead")
public interface ua6 extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza ua6 ua6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return ua6.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza ua6 ua6Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return ua6.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza ua6 ua6Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) ua6.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza ua6 ua6Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) ua6.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza ua6 ua6Var, @dza e eVar) {
            return ua6.super.then(eVar);
        }
    }

    void onFocusEvent(@dza qb6 qb6Var);
}
