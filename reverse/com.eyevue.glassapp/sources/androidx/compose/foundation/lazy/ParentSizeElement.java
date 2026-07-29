package androidx.compose.foundation.lazy;

import defpackage.bff;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.m0c;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class ParentSizeElement extends gha<m0c> {
    public final float c;

    @k1b
    public final bff<Integer> d;

    @k1b
    public final bff<Integer> e;

    @dza
    public final String f;

    public /* synthetic */ ParentSizeElement(float f, bff bffVar, bff bffVar2, String str, int i, oo3 oo3Var) {
        this(f, (i & 2) != 0 ? null : bffVar, (i & 4) != 0 ? null : bffVar2, str);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentSizeElement)) {
            return false;
        }
        ParentSizeElement parentSizeElement = (ParentSizeElement) obj;
        return this.c == parentSizeElement.c && t08.areEqual(this.d, parentSizeElement.d) && t08.areEqual(this.e, parentSizeElement.e);
    }

    public final float getFraction() {
        return this.c;
    }

    @k1b
    public final bff<Integer> getHeightState() {
        return this.e;
    }

    @dza
    public final String getInspectorName() {
        return this.f;
    }

    @k1b
    public final bff<Integer> getWidthState() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        bff<Integer> bffVar = this.d;
        int iHashCode = (bffVar != null ? bffVar.hashCode() : 0) * 31;
        bff<Integer> bffVar2 = this.e;
        return ((iHashCode + (bffVar2 != null ? bffVar2.hashCode() : 0)) * 31) + Float.hashCode(this.c);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName(this.f);
        ms7Var.setValue(Float.valueOf(this.c));
    }

    public ParentSizeElement(float f, @k1b bff<Integer> bffVar, @k1b bff<Integer> bffVar2, @dza String str) {
        this.c = f;
        this.d = bffVar;
        this.e = bffVar2;
        this.f = str;
    }

    @Override // defpackage.gha
    @dza
    public m0c create() {
        return new m0c(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza m0c m0cVar) {
        m0cVar.setFraction(this.c);
        m0cVar.setWidthState(this.d);
        m0cVar.setHeightState(this.e);
    }
}
