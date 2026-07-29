package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public interface zdd extends wnb {
    boolean autoOpen(int i, float f, boolean z);

    @kya
    obf getSpinnerStyle();

    @kya
    View getView();

    boolean isSupportHorizontalDrag();

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    int onFinish(@kya fed fedVar, boolean z);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void onHorizontalDrag(float f, int i, int i2);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void onInitialized(@kya eed eedVar, int i, int i2);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void onMoving(boolean z, float f, int i, int i2, int i3);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void onReleased(@kya fed fedVar, int i, int i2);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void onStartAnimator(@kya fed fedVar, int i, int i2);

    @fpd({fpd.a.LIBRARY, fpd.a.LIBRARY_GROUP, fpd.a.SUBCLASSES})
    void setPrimaryColors(@m92 int... iArr);
}
