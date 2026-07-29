package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSelectUnbiased.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1863#2,2:66\n*S KotlinDebug\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n*L\n60#1:66,2\n*E\n"})
@o1d
public class b0h<R> extends nce<R> {

    @dza
    public final List<nce<R>.a> m;

    public b0h(@dza y03 y03Var) {
        super(y03Var);
        this.m = new ArrayList();
    }

    @o1d
    public static /* synthetic */ <R> Object b(b0h<R> b0hVar, uy2<? super R> uy2Var) {
        b0hVar.shuffleAndRegisterClauses();
        return super.doSelect(uy2Var);
    }

    private final void shuffleAndRegisterClauses() {
        try {
            Collections.shuffle(this.m);
            Iterator<T> it = this.m.iterator();
            while (it.hasNext()) {
                nce.register$default(this, (nce.a) it.next(), false, 1, null);
            }
            this.m.clear();
        } catch (Throwable th) {
            this.m.clear();
            throw th;
        }
    }

    @Override // defpackage.nce
    @k1b
    @o1d
    public Object doSelect(@dza uy2<? super R> uy2Var) {
        return b(this, uy2Var);
    }

    @Override // defpackage.nce, defpackage.ece
    public void invoke(@dza gce gceVar, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var) {
        this.m.add(new nce.a(gceVar.getClauseObject(), gceVar.getRegFunc(), gceVar.getProcessResFunc(), qce.getPARAM_CLAUSE_0(), gm6Var, gceVar.getOnCancellationConstructor()));
    }

    @Override // defpackage.nce, defpackage.ece
    public <Q> void invoke(@dza ice<? extends Q> iceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
        this.m.add(new nce.a(iceVar.getClauseObject(), iceVar.getRegFunc(), iceVar.getProcessResFunc(), null, wm6Var, iceVar.getOnCancellationConstructor()));
    }

    @Override // defpackage.nce, defpackage.ece
    public <P, Q> void invoke(@dza kce<? super P, ? extends Q> kceVar, P p, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
        this.m.add(new nce.a(kceVar.getClauseObject(), kceVar.getRegFunc(), kceVar.getProcessResFunc(), p, wm6Var, kceVar.getOnCancellationConstructor()));
    }
}
