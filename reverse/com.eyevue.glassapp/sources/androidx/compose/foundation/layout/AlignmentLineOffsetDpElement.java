package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.pm;
import defpackage.rm;
import defpackage.t08;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
final class AlignmentLineOffsetDpElement extends gha<rm> {

    @dza
    public final pm c;
    public final float d;
    public final float e;

    @dza
    public final gm6<ms7, u1h> f;

    public /* synthetic */ AlignmentLineOffsetDpElement(pm pmVar, float f, float f2, gm6 gm6Var, oo3 oo3Var) {
        this(pmVar, f, f2, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        AlignmentLineOffsetDpElement alignmentLineOffsetDpElement = obj instanceof AlignmentLineOffsetDpElement ? (AlignmentLineOffsetDpElement) obj : null;
        if (alignmentLineOffsetDpElement == null) {
            return false;
        }
        return t08.areEqual(this.c, alignmentLineOffsetDpElement.c) && yf4.m5431equalsimpl0(this.d, alignmentLineOffsetDpElement.d) && yf4.m5431equalsimpl0(this.e, alignmentLineOffsetDpElement.e);
    }

    /* JADX INFO: renamed from: getAfter-D9Ej5fM, reason: not valid java name */
    public final float m320getAfterD9Ej5fM() {
        return this.e;
    }

    @dza
    public final pm getAlignmentLine() {
        return this.c;
    }

    /* JADX INFO: renamed from: getBefore-D9Ej5fM, reason: not valid java name */
    public final float m321getBeforeD9Ej5fM() {
        return this.d;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.f;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + yf4.m5432hashCodeimpl(this.e);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.f.invoke(ms7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AlignmentLineOffsetDpElement(pm pmVar, float f, float f2, gm6<? super ms7, u1h> gm6Var) {
        this.c = pmVar;
        this.d = f;
        this.e = f2;
        this.f = gm6Var;
        if ((f < 0.0f && !yf4.m5431equalsimpl0(f, yf4.b.m5446getUnspecifiedD9Ej5fM())) || (f2 < 0.0f && !yf4.m5431equalsimpl0(f2, yf4.b.m5446getUnspecifiedD9Ej5fM()))) {
            throw new IllegalArgumentException("Padding from alignment line must be a non-negative number");
        }
    }

    @Override // defpackage.gha
    @dza
    public rm create() {
        return new rm(this.c, this.d, this.e, null);
    }

    @Override // defpackage.gha
    public void update(@dza rm rmVar) {
        rmVar.setAlignmentLine(this.c);
        rmVar.m4176setBefore0680j_4(this.d);
        rmVar.m4175setAfter0680j_4(this.e);
    }
}
