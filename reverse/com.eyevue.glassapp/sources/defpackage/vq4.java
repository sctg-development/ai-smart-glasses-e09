package defpackage;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY})
public final class vq4 extends InputConnectionWrapper {
    public final TextView a;
    public final a b;

    public static class a {
        public boolean handleDeleteSurroundingText(@kya InputConnection inputConnection, @kya Editable editable, @nu7(from = 0) int i, @nu7(from = 0) int i2, boolean z) {
            return c.handleDeleteSurroundingText(inputConnection, editable, i, i2, z);
        }

        public void updateEditorInfoAttrs(@kya EditorInfo editorInfo) {
            if (c.isConfigured()) {
                c.get().updateEditorInfo(editorInfo);
            }
        }
    }

    public vq4(@kya TextView textView, @kya InputConnection inputConnection, @kya EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    private Editable getEditable() {
        return this.a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        return this.b.handleDeleteSurroundingText(this, getEditable(), i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        return this.b.handleDeleteSurroundingText(this, getEditable(), i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }

    public vq4(@kya TextView textView, @kya InputConnection inputConnection, @kya EditorInfo editorInfo, @kya a aVar) {
        super(inputConnection, false);
        this.a = textView;
        this.b = aVar;
        aVar.updateEditorInfoAttrs(editorInfo);
    }
}
