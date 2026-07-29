package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidClipboardManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,609:1\n33#2,6:610\n*S KotlinDebug\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager_androidKt\n*L\n168#1:610,6\n*E\n"})
public final class fq {
    public static final int A = 8;
    public static final int B = 5;
    public static final int C = 4;
    public static final int D = 1;
    public static final int E = 1;
    public static final int F = 4;
    public static final int G = 8;
    public static final int H = 4;
    public static final int I = 20;

    @dza
    public static final String a = "plain text";
    public static final byte b = 0;
    public static final byte c = 1;
    public static final byte d = 2;
    public static final byte e = 0;
    public static final byte f = 1;
    public static final byte g = 0;
    public static final byte h = 1;
    public static final byte i = 2;
    public static final byte j = 3;
    public static final byte k = 1;
    public static final byte l = 2;
    public static final byte m = 3;
    public static final byte n = 4;
    public static final byte o = 5;
    public static final byte p = 6;
    public static final byte q = 7;
    public static final byte r = 8;
    public static final byte s = 9;
    public static final byte t = 10;
    public static final byte u = 11;
    public static final byte v = 12;
    public static final int w = 1;
    public static final int x = 4;
    public static final int y = 4;
    public static final int z = 8;

    @k1b
    public static final iz convertToAnnotatedString(@k1b CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new iz(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i2 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int lastIndex = a80.getLastIndex(annotationArr);
        if (lastIndex >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i2];
                if (t08.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new iz.c(new qj3(annotation.getValue()).decodeSpanStyle(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return new iz(charSequence.toString(), arrayList, null, 4, null);
    }

    @dza
    public static final CharSequence convertToCharSequence(@dza iz izVar) {
        if (izVar.getSpanStyles().isEmpty()) {
            return izVar.getText();
        }
        SpannableString spannableString = new SpannableString(izVar.getText());
        ws4 ws4Var = new ws4();
        List<iz.c<eaf>> spanStyles = izVar.getSpanStyles();
        int size = spanStyles.size();
        for (int i2 = 0; i2 < size; i2++) {
            iz.c<eaf> cVar = spanStyles.get(i2);
            eaf eafVarComponent1 = cVar.component1();
            int iComponent2 = cVar.component2();
            int iComponent3 = cVar.component3();
            ws4Var.reset();
            ws4Var.encode(eafVarComponent1);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", ws4Var.encodedString()), iComponent2, iComponent3, 33);
        }
        return spannableString;
    }

    @dza
    public static final j22 toClipEntry(@dza ClipData clipData) {
        return new j22(clipData);
    }

    @dza
    public static final l22 toClipMetadata(@dza ClipDescription clipDescription) {
        return new l22(clipDescription);
    }
}
