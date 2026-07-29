package defpackage;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSpannableStringBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,163:1\n74#1,4:164\n74#1,4:168\n74#1,4:172\n74#1,4:176\n74#1,4:180\n74#1,4:184\n74#1,4:188\n74#1,4:192\n74#1,4:196\n*S KotlinDebug\n*F\n+ 1 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n87#1:164,4\n96#1:168,4\n105#1:172,4\n115#1:176,4\n125#1:180,4\n134#1:184,4\n144#1:188,4\n153#1:192,4\n162#1:196,4\n*E\n"})
public final class laf {
    @dza
    public static final SpannableStringBuilder backgroundColor(@dza SpannableStringBuilder spannableStringBuilder, @m92 int i, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(i);
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(backgroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder bold(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannedString buildSpannedString(@dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gm6Var.invoke(spannableStringBuilder);
        return new SpannedString(spannableStringBuilder);
    }

    @dza
    public static final SpannableStringBuilder color(@dza SpannableStringBuilder spannableStringBuilder, @m92 int i, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder inSpans(@dza SpannableStringBuilder spannableStringBuilder, @dza Object[] objArr, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        for (Object obj : objArr) {
            spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        }
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder italic(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        StyleSpan styleSpan = new StyleSpan(2);
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder scale(@dza SpannableStringBuilder spannableStringBuilder, float f, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(f);
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(relativeSizeSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder strikeThrough(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(strikethroughSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder subscript(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        SubscriptSpan subscriptSpan = new SubscriptSpan();
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(subscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder superscript(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        SuperscriptSpan superscriptSpan = new SuperscriptSpan();
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(superscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder underline(@dza SpannableStringBuilder spannableStringBuilder, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @dza
    public static final SpannableStringBuilder inSpans(@dza SpannableStringBuilder spannableStringBuilder, @dza Object obj, @dza gm6<? super SpannableStringBuilder, u1h> gm6Var) {
        int length = spannableStringBuilder.length();
        gm6Var.invoke(spannableStringBuilder);
        spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }
}
