package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface cj8 {
    @dza
    ri8 getCoordinates();

    @dza
    cz3 getDensity();

    int getHeight();

    @dza
    ti8 getLayoutDirection();

    @dza
    List<rga> getModifierInfo();

    @k1b
    cj8 getParentInfo();

    int getSemanticsId();

    @dza
    bgh getViewConfiguration();

    int getWidth();

    boolean isAttached();

    default boolean isDeactivated() {
        return false;
    }

    boolean isPlaced();
}
