package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class dge {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SequenceBuilder.kt\nkotlin/sequences/SequencesKt__SequenceBuilderKt\n*L\n1#1,22:1\n26#2:23\n*E\n"})
    public static final class a<T> implements yfe<T> {
        public final /* synthetic */ wm6 a;

        public a(wm6 wm6Var) {
            this.a = wm6Var;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return dge.iterator(this.a);
        }
    }

    @dza
    @nxe(version = "1.3")
    public static <T> Iterator<T> iterator(@lf1 @dza wm6<? super age<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        zfe zfeVar = new zfe();
        zfeVar.setNextStep(v08.createCoroutineUnintercepted(wm6Var, zfeVar, zfeVar));
        return zfeVar;
    }

    @dza
    @nxe(version = "1.3")
    public static <T> yfe<T> sequence(@lf1 @dza wm6<? super age<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        return new a(wm6Var);
    }
}
