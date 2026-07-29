package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.emoji2.text.c;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
@fpd({fpd.a.LIBRARY_GROUP})
public final class gwg extends yq4 {

    @l1b
    public static Paint m;

    @l1b
    public TextPaint f;

    public gwg(@kya fwg fwgVar) {
        super(fwgVar);
    }

    @l1b
    private TextPaint applyCharacterSpanStyles(@l1b CharSequence charSequence, int i, int i2, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    @kya
    private static Paint getDebugPaint() {
        if (m == null) {
            TextPaint textPaint = new TextPaint();
            m = textPaint;
            textPaint.setColor(c.get().getEmojiSpanIndicatorColor());
            m.setStyle(Paint.Style.FILL);
        }
        return m;
    }

    public void c(Canvas canvas, TextPaint textPaint, float f, float f2, float f3, float f4) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f, f3, f2, f4, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@kya Canvas canvas, @nrf({"UnknownNullness"}) CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, float f, int i3, int i4, int i5, @kya Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaintApplyCharacterSpanStyles = applyCharacterSpanStyles(charSequence, i, i2, paint2);
        if (textPaintApplyCharacterSpanStyles != null && textPaintApplyCharacterSpanStyles.bgColor != 0) {
            c(canvas, textPaintApplyCharacterSpanStyles, f, f + b(), i3, i5);
        }
        if (c.get().isEmojiSpanIndicatorEnabled()) {
            canvas.drawRect(f, i3, f + b(), i5, getDebugPaint());
        }
        fwg typefaceRasterizer = getTypefaceRasterizer();
        float f2 = i4;
        if (textPaintApplyCharacterSpanStyles != null) {
            paint2 = textPaintApplyCharacterSpanStyles;
        }
        typefaceRasterizer.draw(canvas, f, f2, paint2);
    }
}
