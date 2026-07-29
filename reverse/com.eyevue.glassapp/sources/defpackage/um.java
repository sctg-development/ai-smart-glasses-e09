package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface um extends fy9 {
    @dza
    Map<pm, Integer> calculateAlignmentLines();

    void forEachChildAlignmentLinesOwner(@dza gm6<? super um, u1h> gm6Var);

    @dza
    tm getAlignmentLines();

    @dza
    nxa getInnerCoordinator();

    @k1b
    um getParentAlignmentLinesOwner();

    boolean isPlaced();

    void layoutChildren();

    void requestLayout();

    void requestMeasure();
}
