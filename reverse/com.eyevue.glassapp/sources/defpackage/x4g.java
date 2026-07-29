package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class x4g extends rp0 {
    public final StringBuilder H;
    public final RectF I;
    public final Matrix J;
    public final Paint K;
    public final Paint L;
    public final Map<jc6, List<mv2>> M;
    public final q89<String> N;
    public final w4g O;
    public final xa9 P;
    public final s99 Q;

    @l1b
    public pp0<Integer, Integer> R;

    @l1b
    public pp0<Integer, Integer> S;

    @l1b
    public pp0<Integer, Integer> T;

    @l1b
    public pp0<Integer, Integer> U;

    @l1b
    public pp0<Float, Float> V;

    @l1b
    public pp0<Float, Float> W;

    @l1b
    public pp0<Float, Float> X;

    @l1b
    public pp0<Float, Float> Y;

    @l1b
    public pp0<Float, Float> Z;

    @l1b
    public pp0<Typeface, Typeface> a0;

    public class a extends Paint {
        public a(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ya4.a.values().length];
            a = iArr;
            try {
                iArr[ya4.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ya4.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ya4.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public x4g(xa9 xa9Var, yh8 yh8Var) {
        uw uwVar;
        uw uwVar2;
        tw twVar;
        tw twVar2;
        super(xa9Var, yh8Var);
        this.H = new StringBuilder(2);
        this.I = new RectF();
        this.J = new Matrix();
        this.K = new a(1);
        this.L = new b(1);
        this.M = new HashMap();
        this.N = new q89<>();
        this.P = xa9Var;
        this.Q = yh8Var.a();
        w4g w4gVarCreateAnimation = yh8Var.o().createAnimation();
        this.O = w4gVarCreateAnimation;
        w4gVarCreateAnimation.addUpdateListener(this);
        addAnimation(w4gVarCreateAnimation);
        fx fxVarP = yh8Var.p();
        if (fxVarP != null && (twVar2 = fxVarP.a) != null) {
            pp0<Integer, Integer> pp0VarCreateAnimation = twVar2.createAnimation();
            this.R = pp0VarCreateAnimation;
            pp0VarCreateAnimation.addUpdateListener(this);
            addAnimation(this.R);
        }
        if (fxVarP != null && (twVar = fxVarP.b) != null) {
            pp0<Integer, Integer> pp0VarCreateAnimation2 = twVar.createAnimation();
            this.T = pp0VarCreateAnimation2;
            pp0VarCreateAnimation2.addUpdateListener(this);
            addAnimation(this.T);
        }
        if (fxVarP != null && (uwVar2 = fxVarP.c) != null) {
            pp0<Float, Float> pp0VarCreateAnimation3 = uwVar2.createAnimation();
            this.V = pp0VarCreateAnimation3;
            pp0VarCreateAnimation3.addUpdateListener(this);
            addAnimation(this.V);
        }
        if (fxVarP == null || (uwVar = fxVarP.d) == null) {
            return;
        }
        pp0<Float, Float> pp0VarCreateAnimation4 = uwVar.createAnimation();
        this.X = pp0VarCreateAnimation4;
        pp0VarCreateAnimation4.addUpdateListener(this);
        addAnimation(this.X);
    }

    private void applyJustification(ya4.a aVar, Canvas canvas, float f) {
        int i = c.a[aVar.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else {
            if (i != 3) {
                return;
            }
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    private String codePointToString(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!isModifier(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.N.containsKey(j)) {
            return this.N.get(j);
        }
        this.H.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.H.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.H.toString();
        this.N.put(j, string);
        return string;
    }

    private void drawCharacter(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void drawCharacterAsGlyph(jc6 jc6Var, Matrix matrix, float f, ya4 ya4Var, Canvas canvas) {
        List<mv2> contentsForCharacter = getContentsForCharacter(jc6Var);
        for (int i = 0; i < contentsForCharacter.size(); i++) {
            Path path = contentsForCharacter.get(i).getPath();
            path.computeBounds(this.I, false);
            this.J.set(matrix);
            this.J.preTranslate(0.0f, (-ya4Var.g) * h9h.dpScale());
            this.J.preScale(f, f);
            path.transform(this.J);
            if (ya4Var.k) {
                drawGlyph(path, this.K, canvas);
                drawGlyph(path, this.L, canvas);
            } else {
                drawGlyph(path, this.L, canvas);
                drawGlyph(path, this.K, canvas);
            }
        }
    }

    private void drawCharacterFromFont(String str, ya4 ya4Var, Canvas canvas) {
        if (ya4Var.k) {
            drawCharacter(str, this.K, canvas);
            drawCharacter(str, this.L, canvas);
        } else {
            drawCharacter(str, this.L, canvas);
            drawCharacter(str, this.K, canvas);
        }
    }

    private void drawFontTextLine(String str, ya4 ya4Var, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strCodePointToString = codePointToString(str, length);
            length += strCodePointToString.length();
            drawCharacterFromFont(strCodePointToString, ya4Var, canvas);
            canvas.translate(this.K.measureText(strCodePointToString) + f, 0.0f);
        }
    }

    private void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void drawGlyphTextLine(String str, ya4 ya4Var, Matrix matrix, gc6 gc6Var, Canvas canvas, float f, float f2) {
        float fFloatValue;
        for (int i = 0; i < str.length(); i++) {
            jc6 jc6Var = this.Q.getCharacters().get(jc6.hashFor(str.charAt(i), gc6Var.getFamily(), gc6Var.getStyle()));
            if (jc6Var != null) {
                drawCharacterAsGlyph(jc6Var, matrix, f2, ya4Var, canvas);
                float width = ((float) jc6Var.getWidth()) * f2 * h9h.dpScale() * f;
                float f3 = ya4Var.e / 10.0f;
                pp0<Float, Float> pp0Var = this.Y;
                if (pp0Var != null) {
                    fFloatValue = pp0Var.getValue().floatValue();
                } else {
                    pp0<Float, Float> pp0Var2 = this.X;
                    if (pp0Var2 != null) {
                        fFloatValue = pp0Var2.getValue().floatValue();
                    }
                    canvas.translate(width + (f3 * f), 0.0f);
                }
                f3 += fFloatValue;
                canvas.translate(width + (f3 * f), 0.0f);
            }
        }
    }

    private void drawTextGlyphs(ya4 ya4Var, Matrix matrix, gc6 gc6Var, Canvas canvas) {
        pp0<Float, Float> pp0Var = this.Z;
        float fFloatValue = (pp0Var != null ? pp0Var.getValue().floatValue() : ya4Var.c) / 100.0f;
        float scale = h9h.getScale(matrix);
        String str = ya4Var.a;
        float fDpScale = ya4Var.f * h9h.dpScale();
        List<String> textLines = getTextLines(str);
        int size = textLines.size();
        for (int i = 0; i < size; i++) {
            String str2 = textLines.get(i);
            float textLineWidthForGlyphs = getTextLineWidthForGlyphs(str2, gc6Var, fFloatValue, scale);
            canvas.save();
            applyJustification(ya4Var.d, canvas, textLineWidthForGlyphs);
            canvas.translate(0.0f, (i * fDpScale) - (((size - 1) * fDpScale) / 2.0f));
            drawGlyphTextLine(str2, ya4Var, matrix, gc6Var, canvas, scale, fFloatValue);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f A[LOOP:0: B:20:0x008d->B:21:0x008f, LOOP_END] */
    private void drawTextWithFont(ya4 ya4Var, gc6 gc6Var, Canvas canvas) {
        float fFloatValue;
        float fDpScale;
        List<String> textLines;
        int size;
        int i;
        Typeface typeface = getTypeface(gc6Var);
        if (typeface == null) {
            return;
        }
        String textInternal = ya4Var.a;
        r1g textDelegate = this.P.getTextDelegate();
        if (textDelegate != null) {
            textInternal = textDelegate.getTextInternal(getName(), textInternal);
        }
        this.K.setTypeface(typeface);
        pp0<Float, Float> pp0Var = this.Z;
        float fFloatValue2 = pp0Var != null ? pp0Var.getValue().floatValue() : ya4Var.c;
        this.K.setTextSize(h9h.dpScale() * fFloatValue2);
        this.L.setTypeface(this.K.getTypeface());
        this.L.setTextSize(this.K.getTextSize());
        float fDpScale2 = ya4Var.f * h9h.dpScale();
        float f = ya4Var.e / 10.0f;
        pp0<Float, Float> pp0Var2 = this.Y;
        if (pp0Var2 == null) {
            pp0<Float, Float> pp0Var3 = this.X;
            if (pp0Var3 != null) {
                fFloatValue = pp0Var3.getValue().floatValue();
            }
            fDpScale = ((f * h9h.dpScale()) * fFloatValue2) / 100.0f;
            textLines = getTextLines(textInternal);
            size = textLines.size();
            for (i = 0; i < size; i++) {
                String str = textLines.get(i);
                float fMeasureText = this.L.measureText(str) + ((str.length() - 1) * fDpScale);
                canvas.save();
                applyJustification(ya4Var.d, canvas, fMeasureText);
                canvas.translate(0.0f, (i * fDpScale2) - (((size - 1) * fDpScale2) / 2.0f));
                drawFontTextLine(str, ya4Var, canvas, fDpScale);
                canvas.restore();
            }
        }
        fFloatValue = pp0Var2.getValue().floatValue();
        f += fFloatValue;
        fDpScale = ((f * h9h.dpScale()) * fFloatValue2) / 100.0f;
        textLines = getTextLines(textInternal);
        size = textLines.size();
        while (i < size) {
            String str2 = textLines.get(i);
            float fMeasureText2 = this.L.measureText(str2) + ((str2.length() - 1) * fDpScale);
            canvas.save();
            applyJustification(ya4Var.d, canvas, fMeasureText2);
            canvas.translate(0.0f, (i * fDpScale2) - (((size - 1) * fDpScale2) / 2.0f));
            drawFontTextLine(str2, ya4Var, canvas, fDpScale);
            canvas.restore();
        }
    }

    private List<mv2> getContentsForCharacter(jc6 jc6Var) {
        if (this.M.containsKey(jc6Var)) {
            return this.M.get(jc6Var);
        }
        List<upe> shapes = jc6Var.getShapes();
        int size = shapes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new mv2(this.P, this, shapes.get(i)));
        }
        this.M.put(jc6Var, arrayList);
        return arrayList;
    }

    private float getTextLineWidthForGlyphs(String str, gc6 gc6Var, float f, float f2) {
        float width = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            jc6 jc6Var = this.Q.getCharacters().get(jc6.hashFor(str.charAt(i), gc6Var.getFamily(), gc6Var.getStyle()));
            if (jc6Var != null) {
                width = (float) (((double) width) + (jc6Var.getWidth() * ((double) f) * ((double) h9h.dpScale()) * ((double) f2)));
            }
        }
        return width;
    }

    private List<String> getTextLines(String str) {
        return Arrays.asList(str.replaceAll("\r\n", wg9.d).replaceAll("\n", wg9.d).split(wg9.d));
    }

    @l1b
    private Typeface getTypeface(gc6 gc6Var) {
        Typeface value;
        pp0<Typeface, Typeface> pp0Var = this.a0;
        if (pp0Var != null && (value = pp0Var.getValue()) != null) {
            return value;
        }
        Typeface typeface = this.P.getTypeface(gc6Var.getFamily(), gc6Var.getStyle());
        return typeface != null ? typeface : gc6Var.getTypeface();
    }

    private boolean isModifier(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // defpackage.rp0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.a) {
            pp0<Integer, Integer> pp0Var = this.S;
            if (pp0Var != null) {
                removeAnimation(pp0Var);
            }
            if (sb9Var == null) {
                this.S = null;
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.S = hahVar;
            hahVar.addUpdateListener(this);
            addAnimation(this.S);
            return;
        }
        if (t == kb9.b) {
            pp0<Integer, Integer> pp0Var2 = this.U;
            if (pp0Var2 != null) {
                removeAnimation(pp0Var2);
            }
            if (sb9Var == null) {
                this.U = null;
                return;
            }
            hah hahVar2 = new hah(sb9Var);
            this.U = hahVar2;
            hahVar2.addUpdateListener(this);
            addAnimation(this.U);
            return;
        }
        if (t == kb9.s) {
            pp0<Float, Float> pp0Var3 = this.W;
            if (pp0Var3 != null) {
                removeAnimation(pp0Var3);
            }
            if (sb9Var == null) {
                this.W = null;
                return;
            }
            hah hahVar3 = new hah(sb9Var);
            this.W = hahVar3;
            hahVar3.addUpdateListener(this);
            addAnimation(this.W);
            return;
        }
        if (t == kb9.t) {
            pp0<Float, Float> pp0Var4 = this.Y;
            if (pp0Var4 != null) {
                removeAnimation(pp0Var4);
            }
            if (sb9Var == null) {
                this.Y = null;
                return;
            }
            hah hahVar4 = new hah(sb9Var);
            this.Y = hahVar4;
            hahVar4.addUpdateListener(this);
            addAnimation(this.Y);
            return;
        }
        if (t == kb9.F) {
            pp0<Float, Float> pp0Var5 = this.Z;
            if (pp0Var5 != null) {
                removeAnimation(pp0Var5);
            }
            if (sb9Var == null) {
                this.Z = null;
                return;
            }
            hah hahVar5 = new hah(sb9Var);
            this.Z = hahVar5;
            hahVar5.addUpdateListener(this);
            addAnimation(this.Z);
            return;
        }
        if (t != kb9.M) {
            if (t == kb9.O) {
                this.O.setStringValueCallback(sb9Var);
                return;
            }
            return;
        }
        pp0<Typeface, Typeface> pp0Var6 = this.a0;
        if (pp0Var6 != null) {
            removeAnimation(pp0Var6);
        }
        if (sb9Var == null) {
            this.a0 = null;
            return;
        }
        hah hahVar6 = new hah(sb9Var);
        this.a0 = hahVar6;
        hahVar6.addUpdateListener(this);
        addAnimation(this.a0);
    }

    @Override // defpackage.rp0
    public void drawLayer(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.P.useTextGlyphs()) {
            canvas.concat(matrix);
        }
        ya4 value = this.O.getValue();
        gc6 gc6Var = this.Q.getFonts().get(value.b);
        if (gc6Var == null) {
            canvas.restore();
            return;
        }
        pp0<Integer, Integer> pp0Var = this.S;
        if (pp0Var != null) {
            this.K.setColor(pp0Var.getValue().intValue());
        } else {
            pp0<Integer, Integer> pp0Var2 = this.R;
            if (pp0Var2 != null) {
                this.K.setColor(pp0Var2.getValue().intValue());
            } else {
                this.K.setColor(value.h);
            }
        }
        pp0<Integer, Integer> pp0Var3 = this.U;
        if (pp0Var3 != null) {
            this.L.setColor(pp0Var3.getValue().intValue());
        } else {
            pp0<Integer, Integer> pp0Var4 = this.T;
            if (pp0Var4 != null) {
                this.L.setColor(pp0Var4.getValue().intValue());
            } else {
                this.L.setColor(value.i);
            }
        }
        int iIntValue = ((this.x.getOpacity() == null ? 100 : this.x.getOpacity().getValue().intValue()) * 255) / 100;
        this.K.setAlpha(iIntValue);
        this.L.setAlpha(iIntValue);
        pp0<Float, Float> pp0Var5 = this.W;
        if (pp0Var5 != null) {
            this.L.setStrokeWidth(pp0Var5.getValue().floatValue());
        } else {
            pp0<Float, Float> pp0Var6 = this.V;
            if (pp0Var6 != null) {
                this.L.setStrokeWidth(pp0Var6.getValue().floatValue());
            } else {
                this.L.setStrokeWidth(value.j * h9h.dpScale() * h9h.getScale(matrix));
            }
        }
        if (this.P.useTextGlyphs()) {
            drawTextGlyphs(value, matrix, gc6Var, canvas);
        } else {
            drawTextWithFont(value, gc6Var, canvas);
        }
        canvas.restore();
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.Q.getBounds().width(), this.Q.getBounds().height());
    }
}
