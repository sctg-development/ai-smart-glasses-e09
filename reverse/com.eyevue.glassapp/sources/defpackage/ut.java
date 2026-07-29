package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidParagraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,656:1\n1#2:657\n11335#3:658\n11670#3,3:659\n*S KotlinDebug\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n*L\n254#1:658\n254#1:659,3\n*E\n"})
public final class ut implements iwb {
    public static final int h = 8;

    @dza
    public final wt a;
    public final int b;
    public final boolean c;
    public final long d;

    @dza
    public final y4g e;

    @dza
    public final CharSequence f;

    @dza
    public final List<ocd> g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hnd.values().length];
            try {
                iArr[hnd.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hnd.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements wm6<RectF, RectF, Boolean> {
        public final /* synthetic */ i4g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(i4g i4gVar) {
            super(2);
            this.a = i4gVar;
        }

        @Override // defpackage.wm6
        @dza
        public final Boolean invoke(@dza RectF rectF, @dza RectF rectF2) {
            return Boolean.valueOf(this.a.isIncluded(scd.toComposeRect(rectF), scd.toComposeRect(rectF2)));
        }
    }

    public /* synthetic */ ut(wt wtVar, int i, boolean z, long j, oo3 oo3Var) {
        this(wtVar, i, z, j);
    }

    private final y4g constructTextLayout(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        return new y4g(this.f, getWidth(), getTextPaint$ui_text_release(), i, truncateAt, this.a.getTextDirectionHeuristic$ui_text_release(), 1.0f, 0.0f, vt.isIncludeFontPaddingEnabled(this.a.getStyle()), true, i3, i5, i6, i7, i4, i2, null, null, this.a.getLayoutIntrinsics$ui_text_release(), 196736, null);
    }

    @mkh
    public static /* synthetic */ void getCharSequence$ui_text_release$annotations() {
    }

    private final ape[] getShaderBrushSpans(y4g y4gVar) {
        if (!(y4gVar.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = y4gVar.getText();
        t08.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        if (!hasSpan((Spanned) text, ape.class)) {
            return null;
        }
        CharSequence text2 = y4gVar.getText();
        t08.checkNotNull(text2, "null cannot be cast to non-null type android.text.Spanned");
        return (ape[]) ((Spanned) text2).getSpans(0, y4gVar.getText().length(), ape.class);
    }

    @mkh
    public static /* synthetic */ void getTextLocale$ui_text_release$annotations() {
    }

    @mkh
    public static /* synthetic */ void getTextPaint$ui_text_release$annotations() {
    }

    private final boolean hasSpan(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void paint(cp1 cp1Var) {
        Canvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        if (getDidExceedMaxLines()) {
            nativeCanvas.save();
            nativeCanvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.e.paint(nativeCanvas);
        if (getDidExceedMaxLines()) {
            nativeCanvas.restore();
        }
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q */
    public void mo2324fillBoundingBoxes8ffj60Q(long j, @dza float[] fArr, @nu7(from = 0) int i) {
        this.e.fillBoundingBoxes(e6g.m1551getMinimpl(j), e6g.m1550getMaximpl(j), fArr, i);
    }

    @Override // defpackage.iwb
    @dza
    public hnd getBidiRunDirection(int i) {
        return this.e.isRtlCharAt(i) ? hnd.Rtl : hnd.Ltr;
    }

    @Override // defpackage.iwb
    @dza
    public ocd getBoundingBox(int i) {
        if (i >= 0 && i < this.f.length()) {
            RectF boundingBox = this.e.getBoundingBox(i);
            return new ocd(boundingBox.left, boundingBox.top, boundingBox.right, boundingBox.bottom);
        }
        throw new IllegalArgumentException(("offset(" + i + ") is out of bounds [0," + this.f.length() + ')').toString());
    }

    @dza
    public final CharSequence getCharSequence$ui_text_release() {
        return this.f;
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long m4707getConstraintsmsEJaDk() {
        return this.d;
    }

    @Override // defpackage.iwb
    @dza
    public ocd getCursorRect(int i) {
        if (i >= 0 && i <= this.f.length()) {
            float primaryHorizontal$default = y4g.getPrimaryHorizontal$default(this.e, i, false, 2, null);
            int lineForOffset = this.e.getLineForOffset(i);
            return new ocd(primaryHorizontal$default, this.e.getLineTop(lineForOffset), primaryHorizontal$default, this.e.getLineBottom(lineForOffset));
        }
        throw new IllegalArgumentException(("offset(" + i + ") is out of bounds [0," + this.f.length() + g2.l).toString());
    }

    @Override // defpackage.iwb
    public boolean getDidExceedMaxLines() {
        return this.e.getDidExceedMaxLines();
    }

    public final boolean getEllipsis() {
        return this.c;
    }

    @Override // defpackage.iwb
    public float getFirstBaseline() {
        return getLineBaseline(0);
    }

    @Override // defpackage.iwb
    public float getHeight() {
        return this.e.getHeight();
    }

    @Override // defpackage.iwb
    public float getHorizontalPosition(int i, boolean z) {
        return z ? y4g.getPrimaryHorizontal$default(this.e, i, false, 2, null) : y4g.getSecondaryHorizontal$default(this.e, i, false, 2, null);
    }

    @Override // defpackage.iwb
    public float getLastBaseline() {
        return getLineBaseline(getLineCount() - 1);
    }

    public final float getLineAscent$ui_text_release(int i) {
        return this.e.getLineAscent(i);
    }

    @Override // defpackage.iwb
    public float getLineBaseline(int i) {
        return this.e.getLineBaseline(i);
    }

    @Override // defpackage.iwb
    public float getLineBottom(int i) {
        return this.e.getLineBottom(i);
    }

    @Override // defpackage.iwb
    public int getLineCount() {
        return this.e.getLineCount();
    }

    public final float getLineDescent$ui_text_release(int i) {
        return this.e.getLineDescent(i);
    }

    @Override // defpackage.iwb
    public int getLineEnd(int i, boolean z) {
        return z ? this.e.getLineVisibleEnd(i) : this.e.getLineEnd(i);
    }

    @Override // defpackage.iwb
    public int getLineForOffset(int i) {
        return this.e.getLineForOffset(i);
    }

    @Override // defpackage.iwb
    public int getLineForVerticalPosition(float f) {
        return this.e.getLineForVertical((int) f);
    }

    @Override // defpackage.iwb
    public float getLineHeight(int i) {
        return this.e.getLineHeight(i);
    }

    @Override // defpackage.iwb
    public float getLineLeft(int i) {
        return this.e.getLineLeft(i);
    }

    @Override // defpackage.iwb
    public float getLineRight(int i) {
        return this.e.getLineRight(i);
    }

    @Override // defpackage.iwb
    public int getLineStart(int i) {
        return this.e.getLineStart(i);
    }

    @Override // defpackage.iwb
    public float getLineTop(int i) {
        return this.e.getLineTop(i);
    }

    @Override // defpackage.iwb
    public float getLineWidth(int i) {
        return this.e.getLineWidth(i);
    }

    @Override // defpackage.iwb
    public float getMaxIntrinsicWidth() {
        return this.a.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.b;
    }

    @Override // defpackage.iwb
    public float getMinIntrinsicWidth() {
        return this.a.getMinIntrinsicWidth();
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M */
    public int mo2325getOffsetForPositionk4lQ0M(long j) {
        return this.e.getOffsetForHorizontal(this.e.getLineForVertical((int) kib.m2900getYimpl(j)), kib.m2899getXimpl(j));
    }

    @Override // defpackage.iwb
    @dza
    public hnd getParagraphDirection(int i) {
        return this.e.getParagraphDirection(this.e.getLineForOffset(i)) == 1 ? hnd.Ltr : hnd.Rtl;
    }

    @dza
    public final wt getParagraphIntrinsics() {
        return this.a;
    }

    @Override // defpackage.iwb
    @dza
    public w1c getPathForRange(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= this.f.length()) {
            Path path = new Path();
            this.e.getSelectionPath(i, i2, path);
            return hu.asComposePath(path);
        }
        throw new IllegalArgumentException(("start(" + i + ") or end(" + i2 + ") is out of range [0.." + this.f.length() + "], or start > end!").toString());
    }

    @Override // defpackage.iwb
    @dza
    public List<ocd> getPlaceholderRects() {
        return this.g;
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI */
    public long mo2326getRangeForRect86BmAI(@dza ocd ocdVar, int i, @dza i4g i4gVar) {
        int[] rangeForRect = this.e.getRangeForRect(scd.toAndroidRectF(ocdVar), zt.m5681toLayoutTextGranularityduNsdkg(i), new b(i4gVar));
        return rangeForRect == null ? e6g.b.m1558getZerod9O1mEE() : f6g.TextRange(rangeForRect[0], rangeForRect[1]);
    }

    @dza
    public final Locale getTextLocale$ui_text_release() {
        return this.a.getTextPaint$ui_text_release().getTextLocale();
    }

    @dza
    public final kv getTextPaint$ui_text_release() {
        return this.a.getTextPaint$ui_text_release();
    }

    @Override // defpackage.iwb
    public float getWidth() {
        return ku2.m2962getMaxWidthimpl(this.d);
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: getWordBoundary--jx7JFs */
    public long mo2327getWordBoundaryjx7JFs(int i) {
        nwh wordIterator = this.e.getWordIterator();
        return f6g.TextRange(mwh.getWordStart(wordIterator, i), mwh.getWordEnd(wordIterator, i));
    }

    @Override // defpackage.iwb
    public boolean isLineEllipsized(int i) {
        return this.e.isLineEllipsized(i);
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: paint-LG529CI */
    public void mo2328paintLG529CI(@dza cp1 cp1Var, long j, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i) {
        int iM2979getBlendMode0nO6VwU = getTextPaint$ui_text_release().m2979getBlendMode0nO6VwU();
        kv textPaint$ui_text_release = getTextPaint$ui_text_release();
        textPaint$ui_text_release.m2984setColor8_81llA(j);
        textPaint$ui_text_release.setShadow(dpeVar);
        textPaint$ui_text_release.setTextDecoration(o1gVar);
        textPaint$ui_text_release.setDrawStyle(fi4Var);
        textPaint$ui_text_release.m2981setBlendModes9anfk8(i);
        paint(cp1Var);
        getTextPaint$ui_text_release().m2981setBlendModes9anfk8(iM2979getBlendMode0nO6VwU);
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: paint-RPmYEkk */
    public void mo2329paintRPmYEkk(@dza cp1 cp1Var, long j, @k1b dpe dpeVar, @k1b o1g o1gVar) {
        kv textPaint$ui_text_release = getTextPaint$ui_text_release();
        textPaint$ui_text_release.m2984setColor8_81llA(j);
        textPaint$ui_text_release.setShadow(dpeVar);
        textPaint$ui_text_release.setTextDecoration(o1gVar);
        paint(cp1Var);
    }

    @Override // defpackage.iwb
    /* JADX INFO: renamed from: paint-hn5TExg */
    public void mo2330painthn5TExg(@dza cp1 cp1Var, @dza qc1 qc1Var, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i) {
        int iM2979getBlendMode0nO6VwU = getTextPaint$ui_text_release().m2979getBlendMode0nO6VwU();
        kv textPaint$ui_text_release = getTextPaint$ui_text_release();
        textPaint$ui_text_release.m2982setBrush12SF9DM(qc1Var, c4f.Size(getWidth(), getHeight()), f);
        textPaint$ui_text_release.setShadow(dpeVar);
        textPaint$ui_text_release.setTextDecoration(o1gVar);
        textPaint$ui_text_release.setDrawStyle(fi4Var);
        textPaint$ui_text_release.m2981setBlendModes9anfk8(i);
        paint(cp1Var);
        getTextPaint$ui_text_release().m2981setBlendModes9anfk8(iM2979getBlendMode0nO6VwU);
    }

    public /* synthetic */ ut(String str, s6g s6gVar, List list, List list2, int i, boolean z, long j, lc6.b bVar, cz3 cz3Var, oo3 oo3Var) {
        this(str, s6gVar, list, list2, i, z, j, bVar, cz3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ut(wt wtVar, int i, boolean z, long j) {
        CharSequence charSequence$ui_text_release;
        List<ocd> listEmptyList;
        ocd ocdVar;
        float horizontalPosition;
        float lineBaseline;
        int heightPx;
        float lineTop;
        float heightPx2;
        float lineBaseline2;
        this.a = wtVar;
        this.b = i;
        this.c = z;
        this.d = j;
        if (ku2.m2963getMinHeightimpl(j) != 0 || ku2.m2964getMinWidthimpl(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i >= 1) {
            s6g style = wtVar.getStyle();
            if (zt.shouldAttachIndentationFixSpan(style, z)) {
                charSequence$ui_text_release = zt.attachIndentationFixSpan(wtVar.getCharSequence$ui_text_release());
            } else {
                charSequence$ui_text_release = wtVar.getCharSequence$ui_text_release();
            }
            this.f = charSequence$ui_text_release;
            int iM5676toLayoutAlignaXe7zB0 = zt.m5676toLayoutAlignaXe7zB0(style.m4302getTextAligne0LSkKk());
            boolean zM3equalsimpl0 = a1g.m3equalsimpl0(style.m4302getTextAligne0LSkKk(), a1g.b.m9getJustifye0LSkKk());
            int iM5678toLayoutHyphenationFrequency3fSNIE = zt.m5678toLayoutHyphenationFrequency3fSNIE(style.getParagraphStyle$ui_text_release().m4227getHyphensvmbZdU8());
            int iM5677toLayoutBreakStrategyxImikfE = zt.m5677toLayoutBreakStrategyxImikfE(gt8.m2018getStrategyfcGXIks(style.m4299getLineBreakrAG3T2k()));
            int iM5679toLayoutLineBreakStylehpcqdu8 = zt.m5679toLayoutLineBreakStylehpcqdu8(gt8.m2019getStrictnessusljTpc(style.m4299getLineBreakrAG3T2k()));
            int iM5680toLayoutLineBreakWordStylewPN0Rpw = zt.m5680toLayoutLineBreakWordStylewPN0Rpw(gt8.m2020getWordBreakjp8hJ3c(style.m4299getLineBreakrAG3T2k()));
            TextUtils.TruncateAt truncateAt = z ? TextUtils.TruncateAt.END : null;
            y4g y4gVarConstructTextLayout = constructTextLayout(iM5676toLayoutAlignaXe7zB0, zM3equalsimpl0 ? 1 : 0, truncateAt, i, iM5678toLayoutHyphenationFrequency3fSNIE, iM5677toLayoutBreakStrategyxImikfE, iM5679toLayoutLineBreakStylehpcqdu8, iM5680toLayoutLineBreakWordStylewPN0Rpw);
            if (z && y4gVarConstructTextLayout.getHeight() > ku2.m2961getMaxHeightimpl(j) && i > 1) {
                int iNumberOfLinesThatFitMaxHeight = zt.numberOfLinesThatFitMaxHeight(y4gVarConstructTextLayout, ku2.m2961getMaxHeightimpl(j));
                if (iNumberOfLinesThatFitMaxHeight >= 0 && iNumberOfLinesThatFitMaxHeight != i) {
                    y4gVarConstructTextLayout = constructTextLayout(iM5676toLayoutAlignaXe7zB0, zM3equalsimpl0 ? 1 : 0, truncateAt, y6d.coerceAtLeast(iNumberOfLinesThatFitMaxHeight, 1), iM5678toLayoutHyphenationFrequency3fSNIE, iM5677toLayoutBreakStrategyxImikfE, iM5679toLayoutLineBreakStylehpcqdu8, iM5680toLayoutLineBreakWordStylewPN0Rpw);
                }
                this.e = y4gVarConstructTextLayout;
            } else {
                this.e = y4gVarConstructTextLayout;
            }
            getTextPaint$ui_text_release().m2982setBrush12SF9DM(style.getBrush(), c4f.Size(getWidth(), getHeight()), style.getAlpha());
            ape[] shaderBrushSpans = getShaderBrushSpans(this.e);
            if (shaderBrushSpans != null) {
                Iterator it = h60.iterator(shaderBrushSpans);
                while (it.hasNext()) {
                    ((ape) it.next()).m750setSizeuvyYCjk(c4f.Size(getWidth(), getHeight()));
                }
            }
            CharSequence charSequence = this.f;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                Object[] spans = spanned.getSpans(0, charSequence.length(), jfc.class);
                ArrayList arrayList = new ArrayList(spans.length);
                for (Object obj : spans) {
                    jfc jfcVar = (jfc) obj;
                    int spanStart = spanned.getSpanStart(jfcVar);
                    int spanEnd = spanned.getSpanEnd(jfcVar);
                    int lineForOffset = this.e.getLineForOffset(spanStart);
                    Object[] objArr = lineForOffset >= this.b;
                    Object[] objArr2 = this.e.getLineEllipsisCount(lineForOffset) > 0 && spanEnd > this.e.getLineEllipsisOffset(lineForOffset);
                    Object[] objArr3 = spanEnd > this.e.getLineEnd(lineForOffset);
                    if (objArr2 == true || objArr3 == true || objArr == true) {
                        ocdVar = null;
                    } else {
                        int i2 = a.a[getBidiRunDirection(spanStart).ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new ixa();
                            }
                            horizontalPosition = getHorizontalPosition(spanStart, true) - jfcVar.getWidthPx();
                        } else {
                            horizontalPosition = getHorizontalPosition(spanStart, true);
                        }
                        float widthPx = jfcVar.getWidthPx() + horizontalPosition;
                        y4g y4gVar = this.e;
                        switch (jfcVar.getVerticalAlign()) {
                            case 0:
                                lineBaseline = y4gVar.getLineBaseline(lineForOffset);
                                heightPx = jfcVar.getHeightPx();
                                lineTop = lineBaseline - heightPx;
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 1:
                                lineTop = y4gVar.getLineTop(lineForOffset);
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 2:
                                lineBaseline = y4gVar.getLineBottom(lineForOffset);
                                heightPx = jfcVar.getHeightPx();
                                lineTop = lineBaseline - heightPx;
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 3:
                                lineTop = ((y4gVar.getLineTop(lineForOffset) + y4gVar.getLineBottom(lineForOffset)) - jfcVar.getHeightPx()) / 2;
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 4:
                                heightPx2 = jfcVar.getFontMetrics().ascent;
                                lineBaseline2 = y4gVar.getLineBaseline(lineForOffset);
                                lineTop = heightPx2 + lineBaseline2;
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 5:
                                lineTop = (jfcVar.getFontMetrics().descent + y4gVar.getLineBaseline(lineForOffset)) - jfcVar.getHeightPx();
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            case 6:
                                Paint.FontMetricsInt fontMetrics = jfcVar.getFontMetrics();
                                heightPx2 = ((fontMetrics.ascent + fontMetrics.descent) - jfcVar.getHeightPx()) / 2;
                                lineBaseline2 = y4gVar.getLineBaseline(lineForOffset);
                                lineTop = heightPx2 + lineBaseline2;
                                ocdVar = new ocd(horizontalPosition, lineTop, widthPx, jfcVar.getHeightPx() + lineTop);
                                break;
                            default:
                                throw new IllegalStateException("unexpected verticalAlignment");
                        }
                    }
                    arrayList.add(ocdVar);
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = t82.emptyList();
            }
            this.g = listEmptyList;
            return;
        }
        throw new IllegalArgumentException("maxLines should be greater than 0");
    }

    private ut(String str, s6g s6gVar, List<iz.c<eaf>> list, List<iz.c<efc>> list2, int i, boolean z, long j, lc6.b bVar, cz3 cz3Var) {
        this(new wt(str, s6gVar, list, list2, bVar, cz3Var), i, z, j, null);
    }
}
