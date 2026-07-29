package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ihe implements hhe, il1 {

    @dza
    public final hhe a;

    @dza
    public final String b;

    @dza
    public final Set<String> c;

    public ihe(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "original");
        this.a = hheVar;
        this.b = hheVar.getSerialName() + '?';
        this.c = fhc.cachedSerialNames(hheVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ihe) && t08.areEqual(this.a, ((ihe) obj).a);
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

    @dza
    public final hhe getOriginal$kotlinx_serialization_core() {
        return this.a;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.b;
    }

    @Override // defpackage.il1
    @dza
    public Set<String> getSerialNames() {
        return this.c;
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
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
        return true;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
