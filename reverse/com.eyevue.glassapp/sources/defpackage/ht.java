package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(34)
public final class ht {

    @dza
    public static final ht a = new ht();
    public static final int b = 0;

    private ht() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getRangeForRect$lambda$0(wm6 wm6Var, RectF rectF, RectF rectF2) {
        return ((Boolean) wm6Var.invoke(rectF, rectF2)).booleanValue();
    }

    @la4
    @k1b
    public final int[] getRangeForRect$ui_text_release(@dza y4g y4gVar, @dza RectF rectF, int i, @dza final wm6<? super RectF, ? super RectF, Boolean> wm6Var) {
        SegmentFinder segmentFinderA;
        if (i == 1) {
            segmentFinderA = y00.a.toAndroidSegmentFinder$ui_text_release(new owh(y4gVar.getText(), y4gVar.getWordIterator()));
        } else {
            ft.a();
            segmentFinderA = ct.a(et.a(y4gVar.getText(), y4gVar.getTextPaint()));
        }
        return y4gVar.getLayout().getRangeForRect(rectF, segmentFinderA, new Layout.TextInclusionStrategy() { // from class: gt
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ht.getRangeForRect$lambda$0(wm6Var, rectF2, rectF3);
            }
        });
    }
}
