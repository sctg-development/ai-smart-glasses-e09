package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface cha<T> extends e.c {

    public static final class a {
        @Deprecated
        public static <T> boolean all(@dza cha<T> chaVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return cha.super.all(gm6Var);
        }

        @Deprecated
        public static <T> boolean any(@dza cha<T> chaVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return cha.super.any(gm6Var);
        }

        @Deprecated
        public static <T, R> R foldIn(@dza cha<T> chaVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) cha.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <T, R> R foldOut(@dza cha<T> chaVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) cha.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static <T> e then(@dza cha<T> chaVar, @dza e eVar) {
            return cha.super.then(eVar);
        }
    }

    @dza
    vzc<T> getKey();

    T getValue();
}
