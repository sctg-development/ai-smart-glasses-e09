package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface bde {
    void appendSelectableInfoToBuilder(@dza vde vdeVar);

    @dza
    ocd getBoundingBox(int i);

    float getCenterYForOffset(int i);

    /* JADX INFO: renamed from: getHandlePosition-dBAh8RU, reason: not valid java name */
    long mo880getHandlePositiondBAh8RU(@dza fde fdeVar, boolean z);

    int getLastVisibleOffset();

    @k1b
    ri8 getLayoutCoordinates();

    float getLineLeft(int i);

    float getLineRight(int i);

    /* JADX INFO: renamed from: getRangeOfLineContaining--jx7JFs, reason: not valid java name */
    long mo881getRangeOfLineContainingjx7JFs(int i);

    @k1b
    fde getSelectAllSelection();

    long getSelectableId();

    @dza
    iz getText();
}
