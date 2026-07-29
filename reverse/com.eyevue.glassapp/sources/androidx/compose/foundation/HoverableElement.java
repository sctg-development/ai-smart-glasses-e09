package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gha;
import defpackage.i97;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
final class HoverableElement extends gha<i97> {

    @dza
    public final voa c;

    public HoverableElement(@dza voa voaVar) {
        this.c = voaVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && t08.areEqual(((HoverableElement) obj).c, this.c);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode() * 31;
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("hoverable");
        ms7Var.getProperties().set("interactionSource", this.c);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.TRUE);
    }

    @Override // defpackage.gha
    @dza
    public i97 create() {
        return new i97(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza i97 i97Var) {
        i97Var.updateInteractionSource(this.c);
    }
}
