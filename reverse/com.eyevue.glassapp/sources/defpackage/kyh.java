package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class kyh implements hhe {
    public final /* synthetic */ hhe a;

    @dza
    public final String b;

    public kyh(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(hheVar, "original");
        this.a = hheVar;
        this.b = str;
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
        return this.b;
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
}
