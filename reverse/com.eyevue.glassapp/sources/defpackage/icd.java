package defpackage;

import android.view.inputmethod.ExtractedText;

/* JADX INFO: loaded from: classes.dex */
public final class icd {
    public static final boolean a = false;

    @dza
    public static final String b = "RecordingIC";

    @dza
    public static final String c = "RecordingInputConnection";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText toExtractedText(v3g v3gVar) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = v3gVar.getText();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = v3gVar.getText().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE());
        extractedText.selectionEnd = e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE());
        extractedText.flags = !zlf.contains$default((CharSequence) v3gVar.getText(), '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }
}
