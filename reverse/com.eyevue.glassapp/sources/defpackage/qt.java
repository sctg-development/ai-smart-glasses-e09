package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidMultiParagraphDraw.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,95:1\n33#2,6:96\n33#2,6:102\n33#2,6:108\n*S KotlinDebug\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n*L\n53#1:96,6\n60#1:102,6\n90#1:108,6\n*E\n"})
public final class qt {
    /* JADX INFO: renamed from: drawMultiParagraph-7AXcY_I, reason: not valid java name */
    public static final void m4008drawMultiParagraph7AXcY_I(@dza ema emaVar, @dza cp1 cp1Var, @dza qc1 qc1Var, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i) {
        cp1Var.save();
        if (emaVar.getParagraphInfoList$ui_text_release().size() <= 1 || (qc1Var instanceof p8f)) {
            m4010drawParagraphs7AXcY_I(emaVar, cp1Var, qc1Var, f, dpeVar, o1gVar, fi4Var, i);
        } else if (qc1Var instanceof zoe) {
            List<kwb> paragraphInfoList$ui_text_release = emaVar.getParagraphInfoList$ui_text_release();
            int size = paragraphInfoList$ui_text_release.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                kwb kwbVar = paragraphInfoList$ui_text_release.get(i2);
                height += kwbVar.getParagraph().getHeight();
                fMax = Math.max(fMax, kwbVar.getParagraph().getWidth());
            }
            Shader shaderMo1090createShaderuvyYCjk = ((zoe) qc1Var).mo1090createShaderuvyYCjk(c4f.Size(fMax, height));
            Matrix matrix = new Matrix();
            shaderMo1090createShaderuvyYCjk.getLocalMatrix(matrix);
            List<kwb> paragraphInfoList$ui_text_release2 = emaVar.getParagraphInfoList$ui_text_release();
            int size2 = paragraphInfoList$ui_text_release2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                kwb kwbVar2 = paragraphInfoList$ui_text_release2.get(i3);
                kwbVar2.getParagraph().mo2330painthn5TExg(cp1Var, rc1.ShaderBrush(shaderMo1090createShaderuvyYCjk), f, dpeVar, o1gVar, fi4Var, i);
                cp1Var.translate(0.0f, kwbVar2.getParagraph().getHeight());
                matrix.setTranslate(0.0f, -kwbVar2.getParagraph().getHeight());
                shaderMo1090createShaderuvyYCjk.setLocalMatrix(matrix);
            }
        }
        cp1Var.restore();
    }

    /* JADX INFO: renamed from: drawParagraphs-7AXcY_I, reason: not valid java name */
    private static final void m4010drawParagraphs7AXcY_I(ema emaVar, cp1 cp1Var, qc1 qc1Var, float f, dpe dpeVar, o1g o1gVar, fi4 fi4Var, int i) {
        List<kwb> paragraphInfoList$ui_text_release = emaVar.getParagraphInfoList$ui_text_release();
        int size = paragraphInfoList$ui_text_release.size();
        for (int i2 = 0; i2 < size; i2++) {
            kwb kwbVar = paragraphInfoList$ui_text_release.get(i2);
            kwbVar.getParagraph().mo2330painthn5TExg(cp1Var, qc1Var, f, dpeVar, o1gVar, fi4Var, i);
            cp1Var.translate(0.0f, kwbVar.getParagraph().getHeight());
        }
    }
}
