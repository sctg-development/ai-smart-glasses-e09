package androidx.compose.ui.platform;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.n0g;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class TestTagElement extends gha<n0g> {

    @dza
    public final String c;

    public TestTagElement(@dza String str) {
        this.c = str;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TestTagElement) {
            return t08.areEqual(this.c, ((TestTagElement) obj).c);
        }
        return false;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("testTag");
        ms7Var.getProperties().set("tag", this.c);
    }

    @Override // defpackage.gha
    @dza
    public n0g create() {
        return new n0g(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza n0g n0gVar) {
        n0gVar.setTag(this.c);
    }
}
