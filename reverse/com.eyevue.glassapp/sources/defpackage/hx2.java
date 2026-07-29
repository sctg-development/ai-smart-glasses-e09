package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class hx2 implements hhe {

    @dza
    public final hhe a;

    @dza
    @cb8
    public final wb8<?> b;

    @dza
    public final String c;

    public hx2(@dza hhe hheVar, @dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(hheVar, "original");
        t08.checkNotNullParameter(wb8Var, "kClass");
        this.a = hheVar;
        this.b = wb8Var;
        this.c = hheVar.getSerialName() + '<' + wb8Var.getSimpleName() + '>';
    }

    public boolean equals(@k1b Object obj) {
        hx2 hx2Var = obj instanceof hx2 ? (hx2) obj : null;
        return hx2Var != null && t08.areEqual(this.a, hx2Var.a) && t08.areEqual(hx2Var.b, this.b);
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.hhe
    @j65
    @dza
    public List<Annotation> getElementAnnotations(int i) {
        return this.a.getElementAnnotations(i);
    }

    @Override // defpackage.hhe
    @j65
    @dza
    public hhe getElementDescriptor(int i) {
        return this.a.getElementDescriptor(i);
    }

    @Override // defpackage.hhe
    @j65
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return this.a.getElementIndex(str);
    }

    @Override // defpackage.hhe
    @j65
    @dza
    public String getElementName(int i) {
        return this.a.getElementName(i);
    }

    @Override // defpackage.hhe
    public int getElementsCount() {
        return this.a.getElementsCount();
    }

    @Override // defpackage.hhe
    @dza
    public whe getKind() {
        return this.a.getKind();
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.c;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + getSerialName().hashCode();
    }

    @Override // defpackage.hhe
    @j65
    public boolean isElementOptional(int i) {
        return this.a.isElementOptional(i);
    }

    @Override // defpackage.hhe
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override // defpackage.hhe
    public boolean isNullable() {
        return this.a.isNullable();
    }

    @dza
    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
