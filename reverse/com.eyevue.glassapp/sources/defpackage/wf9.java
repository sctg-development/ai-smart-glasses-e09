package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionDescriptors.kt\nkotlinx/serialization/internal/MapLikeDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public abstract class wf9 implements hhe {

    @dza
    public final String a;

    @dza
    public final hhe b;

    @dza
    public final hhe c;
    public final int d;

    public /* synthetic */ wf9(String str, hhe hheVar, hhe hheVar2, oo3 oo3Var) {
        this(str, hheVar, hheVar2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf9)) {
            return false;
        }
        wf9 wf9Var = (wf9) obj;
        return t08.areEqual(getSerialName(), wf9Var.getSerialName()) && t08.areEqual(this.b, wf9Var.b) && t08.areEqual(this.c, wf9Var.c);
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

    @Override // defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 == 0) {
                return this.b;
            }
            if (i2 == 1) {
                return this.c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @Override // defpackage.hhe
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        Integer intOrNull = tlf.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // defpackage.hhe
    @dza
    public String getElementName(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.hhe
    public int getElementsCount() {
        return this.d;
    }

    @dza
    public final hhe getKeyDescriptor() {
        return this.b;
    }

    @Override // defpackage.hhe
    @dza
    public whe getKind() {
        return knf.c.a;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.a;
    }

    @dza
    public final hhe getValueDescriptor() {
        return this.c;
    }

    public int hashCode() {
        return (((getSerialName().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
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
        return getSerialName() + '(' + this.b + ", " + this.c + ')';
    }

    private wf9(String str, hhe hheVar, hhe hheVar2) {
        this.a = str;
        this.b = hheVar;
        this.c = hheVar2;
        this.d = 2;
    }
}
