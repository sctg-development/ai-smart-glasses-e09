package defpackage;

import android.content.ClipboardManager;

/* JADX INFO: loaded from: classes.dex */
public interface p22 {
    @k1b
    default j22 getClip() {
        return null;
    }

    @dza
    default ClipboardManager getNativeClipboard() {
        throw new UnsupportedOperationException("This platform does not offer a native Clipboard");
    }

    @k1b
    iz getText();

    default boolean hasText() {
        iz text = getText();
        return text != null && text.length() > 0;
    }

    default void setClip(@k1b j22 j22Var) {
    }

    void setText(@dza iz izVar);
}
