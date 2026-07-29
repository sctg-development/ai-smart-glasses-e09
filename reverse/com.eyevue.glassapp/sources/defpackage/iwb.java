package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface iwb {

    public static final class a {
    }

    static /* synthetic */ int getLineEnd$default(iwb iwbVar, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEnd");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return iwbVar.getLineEnd(i, z);
    }

    /* JADX INFO: renamed from: paint-LG529CI$default, reason: not valid java name */
    static /* synthetic */ void m2321paintLG529CI$default(iwb iwbVar, cp1 cp1Var, long j, dpe dpeVar, o1g o1gVar, fi4 fi4Var, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        iwbVar.mo2328paintLG529CI(cp1Var, (i2 & 2) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i2 & 4) != 0 ? null : dpeVar, (i2 & 8) != 0 ? null : o1gVar, (i2 & 16) == 0 ? fi4Var : null, (i2 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : i);
    }

    /* JADX INFO: renamed from: paint-RPmYEkk$default, reason: not valid java name */
    static /* synthetic */ void m2322paintRPmYEkk$default(iwb iwbVar, cp1 cp1Var, long j, dpe dpeVar, o1g o1gVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-RPmYEkk");
        }
        if ((i & 2) != 0) {
            j = e92.b.m1620getUnspecified0d7_KjU();
        }
        iwbVar.mo2329paintRPmYEkk(cp1Var, j, (i & 4) != 0 ? null : dpeVar, (i & 8) != 0 ? null : o1gVar);
    }

    /* JADX INFO: renamed from: paint-hn5TExg$default, reason: not valid java name */
    static /* synthetic */ void m2323painthn5TExg$default(iwb iwbVar, cp1 cp1Var, qc1 qc1Var, float f, dpe dpeVar, o1g o1gVar, fi4 fi4Var, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        iwbVar.mo2330painthn5TExg(cp1Var, qc1Var, (i2 & 4) != 0 ? Float.NaN : f, (i2 & 8) != 0 ? null : dpeVar, (i2 & 16) != 0 ? null : o1gVar, (i2 & 32) != 0 ? null : fi4Var, (i2 & 64) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : i);
    }

    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q, reason: not valid java name */
    void mo2324fillBoundingBoxes8ffj60Q(long j, @dza float[] fArr, @nu7(from = 0) int i);

    @dza
    hnd getBidiRunDirection(int i);

    @dza
    ocd getBoundingBox(int i);

    @dza
    ocd getCursorRect(int i);

    boolean getDidExceedMaxLines();

    float getFirstBaseline();

    float getHeight();

    float getHorizontalPosition(int i, boolean z);

    float getLastBaseline();

    float getLineBaseline(int i);

    float getLineBottom(int i);

    int getLineCount();

    int getLineEnd(int i, boolean z);

    int getLineForOffset(int i);

    int getLineForVerticalPosition(float f);

    float getLineHeight(int i);

    float getLineLeft(int i);

    float getLineRight(int i);

    int getLineStart(int i);

    float getLineTop(int i);

    float getLineWidth(int i);

    float getMaxIntrinsicWidth();

    float getMinIntrinsicWidth();

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    int mo2325getOffsetForPositionk4lQ0M(long j);

    @dza
    hnd getParagraphDirection(int i);

    @dza
    w1c getPathForRange(int i, int i2);

    @dza
    List<ocd> getPlaceholderRects();

    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    long mo2326getRangeForRect86BmAI(@dza ocd ocdVar, int i, @dza i4g i4gVar);

    float getWidth();

    /* JADX INFO: renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    long mo2327getWordBoundaryjx7JFs(int i);

    boolean isLineEllipsized(int i);

    /* JADX INFO: renamed from: paint-LG529CI, reason: not valid java name */
    void mo2328paintLG529CI(@dza cp1 cp1Var, long j, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i);

    /* JADX INFO: renamed from: paint-RPmYEkk, reason: not valid java name */
    void mo2329paintRPmYEkk(@dza cp1 cp1Var, long j, @k1b dpe dpeVar, @k1b o1g o1gVar);

    /* JADX INFO: renamed from: paint-hn5TExg, reason: not valid java name */
    void mo2330painthn5TExg(@dza cp1 cp1Var, @dza qc1 qc1Var, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i);
}
