package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ph4 {
    @dza
    default cp1 getCanvas() {
        return new nr4();
    }

    @dza
    default cz3 getDensity() {
        return qh4.getDefaultDensity();
    }

    @k1b
    default gx6 getGraphicsLayer() {
        return null;
    }

    @dza
    default ti8 getLayoutDirection() {
        return ti8.Ltr;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    long mo3854getSizeNHjbRc();

    @dza
    hi4 getTransform();

    default void setCanvas(@dza cp1 cp1Var) {
    }

    default void setDensity(@dza cz3 cz3Var) {
    }

    default void setGraphicsLayer(@k1b gx6 gx6Var) {
    }

    default void setLayoutDirection(@dza ti8 ti8Var) {
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    void mo3855setSizeuvyYCjk(long j);
}
