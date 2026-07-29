package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n+ 2 InlineClassUtils.android.kt\nandroidx/compose/ui/text/android/InlineClassUtils_androidKt\n*L\n1#1,1155:1\n25#2:1156\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n*L\n986#1:1156\n*E\n"})
public final class j5g {

    @dza
    public static final c1g a = new c1g();
    public static final long b = VerticalPaddings(0, 0);

    public static final long VerticalPaddings(int i, int i2) {
        return jdh.m2437constructorimpl((((long) i2) & 4294967295L) | (((long) i) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt getLastLineMetrics(y4g y4gVar, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, lt8[] lt8VarArr) {
        int lineCount = y4gVar.getLineCount() - 1;
        if (y4gVar.getLayout().getLineStart(lineCount) != y4gVar.getLayout().getLineEnd(lineCount) || lt8VarArr == null || lt8VarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        lt8 lt8Var = (lt8) a80.first(lt8VarArr);
        spannableString.setSpan(lt8Var.copy$ui_text_release(0, spannableString.length(), (lineCount == 0 || !lt8Var.getTrimLastLineBottom()) ? lt8Var.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutCreate = mgf.a.create(spannableString, textPaint, Integer.MAX_VALUE, (2072512 & 8) != 0 ? 0 : 0, (2072512 & 16) != 0 ? spannableString.length() : spannableString.length(), (2072512 & 32) != 0 ? oi8.a.getDEFAULT_TEXT_DIRECTION_HEURISTIC$ui_text_release() : textDirectionHeuristic, (2072512 & 64) != 0 ? oi8.a.getDEFAULT_LAYOUT_ALIGNMENT$ui_text_release() : null, (2072512 & 128) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 256) != 0 ? null : null, (2072512 & 512) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 1024) != 0 ? 1.0f : 0.0f, (2072512 & 2048) != 0 ? 0.0f : 0.0f, (2072512 & 4096) != 0 ? 0 : 0, (2072512 & 8192) != 0 ? false : y4gVar.getIncludePadding(), (2072512 & 16384) != 0 ? true : y4gVar.getFallbackLineSpacing(), (32768 & 2072512) != 0 ? 0 : 0, (65536 & 2072512) != 0 ? 0 : 0, (131072 & 2072512) != 0 ? 0 : 0, (262144 & 2072512) != 0 ? 0 : 0, (524288 & 2072512) != 0 ? null : null, (2072512 & 1048576) != 0 ? null : null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutCreate.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutCreate.getLineDescent(0);
        fontMetricsInt.top = staticLayoutCreate.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutCreate.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getLineHeightPaddings(lt8[] lt8VarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (lt8 lt8Var : lt8VarArr) {
            if (lt8Var.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(lt8Var.getFirstAscentDiff()));
            }
            if (lt8Var.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(lt8Var.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? b : VerticalPaddings(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lt8[] getLineHeightSpans(y4g y4gVar) {
        if (!(y4gVar.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = y4gVar.getText();
        t08.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        if (!paf.hasSpan((Spanned) text, lt8.class) && y4gVar.getText().length() > 0) {
            return null;
        }
        CharSequence text2 = y4gVar.getText();
        t08.checkNotNull(text2, "null cannot be cast to non-null type android.text.Spanned");
        return (lt8[]) ((Spanned) text2).getSpans(0, y4gVar.getText().length(), lt8.class);
    }

    @dza
    public static final TextDirectionHeuristic getTextDirectionHeuristic(int i) {
        if (i == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i != 4) {
            return i != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getVerticalPaddings(y4g y4gVar) {
        if (y4gVar.getIncludePadding() || y4gVar.isFallbackLinespacingApplied$ui_text_release()) {
            return b;
        }
        TextPaint paint = y4gVar.getLayout().getPaint();
        CharSequence text = y4gVar.getLayout().getText();
        Rect charSequenceBounds = svb.getCharSequenceBounds(paint, text, y4gVar.getLayout().getLineStart(0), y4gVar.getLayout().getLineEnd(0));
        int lineAscent = y4gVar.getLayout().getLineAscent(0);
        int i = charSequenceBounds.top;
        int topPadding = i < lineAscent ? lineAscent - i : y4gVar.getLayout().getTopPadding();
        if (y4gVar.getLineCount() != 1) {
            int lineCount = y4gVar.getLineCount() - 1;
            charSequenceBounds = svb.getCharSequenceBounds(paint, text, y4gVar.getLayout().getLineStart(lineCount), y4gVar.getLayout().getLineEnd(lineCount));
        }
        int lineDescent = y4gVar.getLayout().getLineDescent(y4gVar.getLineCount() - 1);
        int i2 = charSequenceBounds.bottom;
        int bottomPadding = i2 > lineDescent ? i2 - lineDescent : y4gVar.getLayout().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? b : VerticalPaddings(topPadding, bottomPadding);
    }

    public static final boolean isLineEllipsized(@dza Layout layout, int i) {
        return layout.getEllipsisCount(i) > 0;
    }
}
