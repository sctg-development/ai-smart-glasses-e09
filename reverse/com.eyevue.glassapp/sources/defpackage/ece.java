package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface ece<R> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static <R, P, Q> void invoke(@dza ece<? super R> eceVar, @dza kce<? super P, ? extends Q> kceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
            eceVar.invoke(kceVar, null, wm6Var);
        }

        @q55
        @qz3(level = uz3.ERROR, message = "Replaced with the same extension function", replaceWith = @bkd(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
        @zb9
        public static <R> void onTimeout(@dza ece<? super R> eceVar, long j, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var) {
            znb.onTimeout(eceVar, j, gm6Var);
        }
    }

    void invoke(@dza gce gceVar, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var);

    <Q> void invoke(@dza ice<? extends Q> iceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var);

    <P, Q> void invoke(@dza kce<? super P, ? extends Q> kceVar, P p, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var);

    <P, Q> void invoke(@dza kce<? super P, ? extends Q> kceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var);

    @q55
    @qz3(level = uz3.ERROR, message = "Replaced with the same extension function", replaceWith = @bkd(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    @zb9
    void onTimeout(long j, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var);
}
