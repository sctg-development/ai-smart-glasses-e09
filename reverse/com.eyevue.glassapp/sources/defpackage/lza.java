package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class lza implements hhe {

    @dza
    public static final lza a = new lza();

    @dza
    public static final whe b = knf.d.a;

    @dza
    public static final String c = "kotlin.Nothing";

    private lza() {
    }

    private final Void error() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public boolean equals(@k1b Object obj) {
        return this == obj;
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
    public whe getKind() {
        return b;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return c;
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
        return "NothingSerialDescriptor";
    }
}
