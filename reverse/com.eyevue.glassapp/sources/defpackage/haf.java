package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class haf {
    public static int width(@kya Canvas canvas, @kya CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Layout layoutLayoutOf = g5g.layoutOf(spanned);
            if (layoutLayoutOf != null) {
                return layoutLayoutOf.getWidth();
            }
            TextView textViewTextViewOf = m7g.textViewOf(spanned);
            if (textViewTextViewOf != null) {
                return (textViewTextViewOf.getWidth() - textViewTextViewOf.getPaddingLeft()) - textViewTextViewOf.getPaddingRight();
            }
        }
        return canvas.getWidth();
    }
}
