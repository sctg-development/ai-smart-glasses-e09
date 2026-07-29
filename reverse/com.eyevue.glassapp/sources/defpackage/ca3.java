package defpackage;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(34)
public final class ca3 {

    @dza
    public static final ca3 a = new ca3();
    public static final int b = 0;

    private ca3() {
    }

    @lb8
    @la4
    @dza
    public static final CursorAnchorInfo.Builder addVisibleLineBounds(@dza CursorAnchorInfo.Builder builder, @dza d5g d5gVar, @dza ocd ocdVar) {
        int lineForVerticalPosition;
        int lineForVerticalPosition2;
        if (!ocdVar.isEmpty() && (lineForVerticalPosition = d5gVar.getLineForVerticalPosition(ocdVar.getTop())) <= (lineForVerticalPosition2 = d5gVar.getLineForVerticalPosition(ocdVar.getBottom()))) {
            while (true) {
                builder.addVisibleLineBounds(d5gVar.getLineLeft(lineForVerticalPosition), d5gVar.getLineTop(lineForVerticalPosition), d5gVar.getLineRight(lineForVerticalPosition), d5gVar.getLineBottom(lineForVerticalPosition));
                if (lineForVerticalPosition == lineForVerticalPosition2) {
                    break;
                }
                lineForVerticalPosition++;
            }
        }
        return builder;
    }
}
