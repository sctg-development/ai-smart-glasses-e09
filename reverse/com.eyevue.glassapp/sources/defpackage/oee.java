package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface oee extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza oee oeeVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return oee.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza oee oeeVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return oee.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza oee oeeVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) oee.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza oee oeeVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) oee.super.foldOut(r, wm6Var);
        }

        @Deprecated
        public static int getId(@dza oee oeeVar) {
            return oee.super.getId();
        }

        @qz3(message = "SemanticsModifier.id is now unused and has been set to a fixed value. Retrieve the id from LayoutInfo instead.", replaceWith = @bkd(expression = "", imports = {}))
        public static /* synthetic */ void getId$annotations() {
        }

        @dza
        @Deprecated
        public static e then(@dza oee oeeVar, @dza e eVar) {
            return oee.super.then(eVar);
        }
    }

    default int getId() {
        return -1;
    }

    @dza
    mee getSemanticsConfiguration();
}
