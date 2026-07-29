package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class yc8 implements uc8 {

    @dza
    public final uc8 a;

    public yc8(@dza uc8 uc8Var) {
        t08.checkNotNullParameter(uc8Var, "origin");
        this.a = uc8Var;
    }

    public boolean equals(@k1b Object obj) {
        if (obj == null) {
            return false;
        }
        uc8 uc8Var = this.a;
        yc8 yc8Var = obj instanceof yc8 ? (yc8) obj : null;
        if (!t08.areEqual(uc8Var, yc8Var != null ? yc8Var.a : null)) {
            return false;
        }
        zb8 classifier = getClassifier();
        if (classifier instanceof wb8) {
            uc8 uc8Var2 = obj instanceof uc8 ? (uc8) obj : null;
            zb8 classifier2 = uc8Var2 != null ? uc8Var2.getClassifier() : null;
            if (classifier2 != null && (classifier2 instanceof wb8)) {
                return t08.areEqual(pa8.getJavaClass((wb8) classifier), pa8.getJavaClass((wb8) classifier2));
            }
        }
        return false;
    }

    @Override // defpackage.ub8
    @dza
    public List<Annotation> getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.uc8
    @dza
    public List<xc8> getArguments() {
        return this.a.getArguments();
    }

    @Override // defpackage.uc8
    @k1b
    public zb8 getClassifier() {
        return this.a.getClassifier();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uc8
    public boolean isMarkedNullable() {
        return this.a.isMarkedNullable();
    }

    @dza
    public String toString() {
        return "KTypeWrapper: " + this.a;
    }
}
