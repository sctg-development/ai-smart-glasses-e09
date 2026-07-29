package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface co {
    static /* synthetic */ void dragTo$default(co coVar, float f, float f2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        coVar.dragTo(f, f2);
    }

    void dragTo(float f, float f2);
}
