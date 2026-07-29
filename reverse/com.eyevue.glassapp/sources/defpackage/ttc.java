package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ttc implements hhe {

    @dza
    public final String a;

    @dza
    public final ptc b;

    public ttc(@dza String str, @dza ptc ptcVar) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(ptcVar, "kind");
        this.a = str;
        this.b = ptcVar;
    }

    private final Void error() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ttc)) {
            return false;
        }
        ttc ttcVar = (ttc) obj;
        return t08.areEqual(getSerialName(), ttcVar.getSerialName()) && t08.areEqual(getKind(), ttcVar.getKind());
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getAnnotations() {
        return hhe.a.getAnnotations(this);
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getElementAnnotations(int i) {
        error();
        throw new bg8();
    }

    @Override // defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        error();
        throw new bg8();
    }

    @Override // defpackage.hhe
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        error();
        throw new bg8();
    }

    @Override // defpackage.hhe
    @dza
    public String getElementName(int i) {
        error();
        throw new bg8();
    }

    @Override // defpackage.hhe
    public int getElementsCount() {
        return 0;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.a;
    }

    public int hashCode() {
        return getSerialName().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // defpackage.hhe
    public boolean isElementOptional(int i) {
        error();
        throw new bg8();
    }

    @Override // defpackage.hhe
    public boolean isInline() {
        return hhe.a.isInline(this);
    }

    @Override // defpackage.hhe
    public boolean isNullable() {
        return hhe.a.isNullable(this);
    }

    @dza
    public String toString() {
        return "PrimitiveDescriptor(" + getSerialName() + ')';
    }

    @Override // defpackage.hhe
    @dza
    public ptc getKind() {
        return this.b;
    }
}
