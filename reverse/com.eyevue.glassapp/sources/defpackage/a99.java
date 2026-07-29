package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLayoutNodeAlignmentLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/LookaheadAlignmentLines\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,247:1\n175#2:248\n*S KotlinDebug\n*F\n+ 1 LayoutNodeAlignmentLines.kt\nandroidx/compose/ui/node/LookaheadAlignmentLines\n*L\n245#1:248\n*E\n"})
public final class a99 extends tm {
    public static final int k = 0;

    public a99(@dza um umVar) {
        super(umVar, null);
    }

    @Override // defpackage.tm
    public long a(@dza nxa nxaVar, long j) {
        c99 lookaheadDelegate = nxaVar.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        long jMo876getPositionnOccac = lookaheadDelegate.mo876getPositionnOccac();
        return kib.m2904plusMKHz9U(oib.Offset(gu7.m2079getXimpl(jMo876getPositionnOccac), gu7.m2080getYimpl(jMo876getPositionnOccac)), j);
    }

    @Override // defpackage.tm
    @dza
    public Map<pm, Integer> b(@dza nxa nxaVar) {
        c99 lookaheadDelegate = nxaVar.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.getMeasureResult$ui_release().getAlignmentLines();
    }

    @Override // defpackage.tm
    public int c(@dza nxa nxaVar, @dza pm pmVar) {
        c99 lookaheadDelegate = nxaVar.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.get(pmVar);
    }
}
