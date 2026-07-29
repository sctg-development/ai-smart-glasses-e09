package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.1")
public final class xtb implements jy1 {

    @dza
    public final Class<?> a;

    @dza
    public final String b;

    public xtb(@dza Class<?> cls, @dza String str) {
        t08.checkNotNullParameter(cls, "jClass");
        t08.checkNotNullParameter(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof xtb) && t08.areEqual(getJClass(), ((xtb) obj).getJClass());
    }

    @Override // defpackage.jy1
    @dza
    public Class<?> getJClass() {
        return this.a;
    }

    @Override // defpackage.ac8
    @dza
    public Collection<vb8<?>> getMembers() {
        throw new eg8();
    }

    public int hashCode() {
        return getJClass().hashCode();
    }

    @dza
    public String toString() {
        return getJClass() + sdd.b;
    }
}
