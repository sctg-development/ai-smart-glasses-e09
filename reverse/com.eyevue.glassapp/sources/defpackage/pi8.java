package defpackage;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class pi8 {
    public static final int getLineForOffset(@dza Layout layout, @nu7(from = 0) int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i && lineEnd != i) {
            return lineForOffset;
        }
        if (lineStart == i) {
            return z ? lineForOffset - 1 : lineForOffset;
        }
        return z ? lineForOffset : lineForOffset + 1;
    }
}
