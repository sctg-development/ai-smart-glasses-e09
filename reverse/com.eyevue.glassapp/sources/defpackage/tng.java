package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tng {
    public static final <R> R getIndexTransformationType(@dza sng sngVar, int i, @dza an6<? super xn7, ? super e6g, ? super e6g, ? extends R> an6Var) {
        xn7 xn7Var;
        long jM4412mapFromTransformedjx7JFs = sngVar.m4412mapFromTransformedjx7JFs(i);
        long jM4415mapToTransformedGEjPoXI = sngVar.m4415mapToTransformedGEjPoXI(jM4412mapFromTransformedjx7JFs);
        if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) && e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = xn7.Untransformed;
        } else if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = (!e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) ? xn7.Deletion : xn7.Insertion;
        } else {
            xn7Var = xn7.Replacement;
        }
        return an6Var.invoke(xn7Var, e6g.m1541boximpl(jM4412mapFromTransformedjx7JFs), e6g.m1541boximpl(jM4415mapToTransformedGEjPoXI));
    }
}
