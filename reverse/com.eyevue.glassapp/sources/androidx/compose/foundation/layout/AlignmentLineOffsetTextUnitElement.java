package androidx.compose.foundation.layout;

import defpackage.d7g;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.pm;
import defpackage.sm;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class AlignmentLineOffsetTextUnitElement extends gha<sm> {

    @dza
    public final pm c;
    public final long d;
    public final long e;

    @dza
    public final gm6<ms7, u1h> f;

    public /* synthetic */ AlignmentLineOffsetTextUnitElement(pm pmVar, long j, long j2, gm6 gm6Var, oo3 oo3Var) {
        this(pmVar, j, j2, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        AlignmentLineOffsetTextUnitElement alignmentLineOffsetTextUnitElement = obj instanceof AlignmentLineOffsetTextUnitElement ? (AlignmentLineOffsetTextUnitElement) obj : null;
        if (alignmentLineOffsetTextUnitElement == null) {
            return false;
        }
        return t08.areEqual(this.c, alignmentLineOffsetTextUnitElement.c) && d7g.m1253equalsimpl0(this.d, alignmentLineOffsetTextUnitElement.d) && d7g.m1253equalsimpl0(this.e, alignmentLineOffsetTextUnitElement.e);
    }

    /* JADX INFO: renamed from: getAfter-XSAIIZE, reason: not valid java name */
    public final long m322getAfterXSAIIZE() {
        return this.e;
    }

    @dza
    public final pm getAlignmentLine() {
        return this.c;
    }

    /* JADX INFO: renamed from: getBefore-XSAIIZE, reason: not valid java name */
    public final long m323getBeforeXSAIIZE() {
        return this.d;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.f;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + d7g.m1257hashCodeimpl(this.d)) * 31) + d7g.m1257hashCodeimpl(this.e);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.f.invoke(ms7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AlignmentLineOffsetTextUnitElement(pm pmVar, long j, long j2, gm6<? super ms7, u1h> gm6Var) {
        this.c = pmVar;
        this.d = j;
        this.e = j2;
        this.f = gm6Var;
    }

    @Override // defpackage.gha
    @dza
    public sm create() {
        return new sm(this.c, this.d, this.e, null);
    }

    @Override // defpackage.gha
    public void update(@dza sm smVar) {
        smVar.setAlignmentLine(this.c);
        smVar.m4396setBeforeR2X_6o(this.d);
        smVar.m4395setAfterR2X_6o(this.e);
    }
}
