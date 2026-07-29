package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.inputmethod.ExtractedText;

/* JADX INFO: loaded from: classes.dex */
public final class xff {
    public static final boolean a = false;

    @dza
    public static final String b = "StatelessIC";

    @dza
    public static final String c = "StatelessInputConnection";

    @dza
    public static final String d = "EXTRA_INPUT_CONTENT_INFO";

    @mkh
    public static /* synthetic */ void getSIC_DEBUG$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText toExtractedText(f2g f2gVar) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = f2gVar;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = f2gVar.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = e6g.m1551getMinimpl(f2gVar.m1756getSelectiond9O1mEE());
        extractedText.selectionEnd = e6g.m1550getMaximpl(f2gVar.m1756getSelectiond9O1mEE());
        extractedText.flags = !zlf.contains$default((CharSequence) f2gVar, '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }

    @dza
    public static final bng toTransferableContent(@dza uq7 uq7Var, @k1b Bundle bundle) {
        j22 clipEntry = fq.toClipEntry(new ClipData(uq7Var.getDescription(), new ClipData.Item(uq7Var.getContentUri())));
        int iM921getKeyboardkB6V9T0 = bng.a.b.m921getKeyboardkB6V9T0();
        l22 clipMetadata = fq.toClipMetadata(uq7Var.getDescription());
        Uri linkUri = uq7Var.getLinkUri();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new bng(clipEntry, clipMetadata, iM921getKeyboardkB6V9T0, new zgc(linkUri, bundle), null);
    }
}
