package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionDescriptors.kt\nkotlinx/serialization/internal/ListLikeDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
@j65
public abstract class kw8 implements hhe {

    @dza
    public final hhe a;
    public final int b;

    public /* synthetic */ kw8(hhe hheVar, oo3 oo3Var) {
        this(hheVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw8)) {
            return false;
        }
        kw8 kw8Var = (kw8) obj;
        return t08.areEqual(this.a, kw8Var.a) && t08.areEqual(getSerialName(), kw8Var.getSerialName());
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getAnnotations() {
        return hhe.a.getAnnotations(this);
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getElementAnnotations(int i) {
        if (i >= 0) {
            return t82.emptyList();
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @dza
    public final hhe getElementDescriptor() {
        return this.a;
    }

    @Override // defpackage.hhe
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        Integer intOrNull = tlf.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid list index");
    }

    @Override // defpackage.hhe
    @dza
    public String getElementName(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.hhe
    public int getElementsCount() {
        return this.b;
    }

    @Override // defpackage.hhe
    @dza
    public whe getKind() {
        return knf.b.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + getSerialName().hashCode();
    }

    @Override // defpackage.hhe
    public boolean isElementOptional(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + getSerialName() + " expects only non-negative indices").toString());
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
        return getSerialName() + '(' + this.a + ')';
    }

    private kw8(hhe hheVar) {
        this.a = hheVar;
        this.b = 1;
    }

    @Override // defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        if (i >= 0) {
            return this.a;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + getSerialName() + " expects only non-negative indices").toString());
    }
}
