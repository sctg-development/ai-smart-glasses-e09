package defpackage;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import okio.Utf8;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nHtml.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,292:1\n1#2:293\n13579#3,2:294\n*S KotlinDebug\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n*L\n89#1:294,2\n*E\n"})
public final class aa7 {

    @dza
    public static final a a = new a();

    @dza
    public static final String b = "ContentHandlerReplacementTag";

    @dza
    public static final String c = "annotation";

    public static final class a implements Html.TagHandler {
        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z, @k1b String str, @k1b Editable editable, @k1b XMLReader xMLReader) {
            if (xMLReader == null || editable == null || !z || !t08.areEqual(str, aa7.b)) {
                return;
            }
            xMLReader.setContentHandler(new lz(xMLReader.getContentHandler(), editable));
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private static final void addSpan(iz.a aVar, Object obj, int i, int i2, n5g n5gVar, hu8 hu8Var) {
        String url;
        if (obj instanceof AbsoluteSizeSpan) {
            return;
        }
        if (obj instanceof AlignmentSpan) {
            aVar.addStyle(toParagraphStyle((AlignmentSpan) obj), i, i2);
            return;
        }
        if (obj instanceof nz) {
            nz nzVar = (nz) obj;
            aVar.addStringAnnotation(nzVar.getKey(), nzVar.getValue(), i, i2);
            return;
        }
        if (obj instanceof BackgroundColorSpan) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, p92.Color(((BackgroundColorSpan) obj).getBackgroundColor()), (o1g) null, (dpe) null, (ogc) null, (fi4) null, 63487, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof ForegroundColorSpan) {
            aVar.addStyle(new eaf(p92.Color(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65534, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof RelativeSizeSpan) {
            aVar.addStyle(new eaf(0L, e7g.getEm(((RelativeSizeSpan) obj).getSizeChange()), (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, Utf8.REPLACEMENT_CODE_POINT, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof StrikethroughSpan) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, o1g.b.getLineThrough(), (dpe) null, (ogc) null, (fi4) null, 61439, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof StyleSpan) {
            eaf spanStyle = toSpanStyle((StyleSpan) obj);
            if (spanStyle != null) {
                aVar.addStyle(spanStyle, i, i2);
                return;
            }
            return;
        }
        if (obj instanceof SubscriptSpan) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, et0.m1727boximpl(et0.b.m1738getSubscripty9eOQZs()), (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, a1f.f, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof SuperscriptSpan) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, et0.m1727boximpl(et0.b.m1739getSuperscripty9eOQZs()), (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, a1f.f, (oo3) null), i, i2);
            return;
        }
        if (obj instanceof TypefaceSpan) {
            aVar.addStyle(toSpanStyle((TypefaceSpan) obj), i, i2);
            return;
        }
        if (obj instanceof UnderlineSpan) {
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, o1g.b.getUnderline(), (dpe) null, (ogc) null, (fi4) null, 61439, (oo3) null), i, i2);
        } else {
            if (!(obj instanceof URLSpan) || (url = ((URLSpan) obj).getURL()) == null) {
                return;
            }
            aVar.addLink(new eu8.b(url, n5gVar, hu8Var), i, i2);
        }
    }

    private static final void addSpans(iz.a aVar, Spanned spanned, n5g n5gVar, hu8 hu8Var) {
        for (Object obj : spanned.getSpans(0, aVar.getLength(), Object.class)) {
            long jTextRange = f6g.TextRange(spanned.getSpanStart(obj), spanned.getSpanEnd(obj));
            addSpan(aVar, obj, e6g.m1553getStartimpl(jTextRange), e6g.m1548getEndimpl(jTextRange), n5gVar, hu8Var);
        }
    }

    @dza
    public static final iz fromHtml(@dza iz.b bVar, @dza String str, @k1b n5g n5gVar, @k1b hu8 hu8Var) {
        return toAnnotatedString(n97.fromHtml("<ContentHandlerReplacementTag />" + str, 63, null, a), n5gVar, hu8Var);
    }

    public static /* synthetic */ iz fromHtml$default(iz.b bVar, String str, n5g n5gVar, hu8 hu8Var, int i, Object obj) {
        if ((i & 2) != 0) {
            n5gVar = null;
        }
        if ((i & 4) != 0) {
            hu8Var = null;
        }
        return fromHtml(bVar, str, n5gVar, hu8Var);
    }

    private static final lc6 optionalFontFamilyFromName(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typeface = Typeface.DEFAULT;
        if (t08.areEqual(typefaceCreate, typeface) || t08.areEqual(typefaceCreate, Typeface.create(typeface, 0))) {
            typefaceCreate = null;
        }
        if (typefaceCreate != null) {
            return uv.FontFamily(typefaceCreate);
        }
        return null;
    }

    @dza
    @mkh
    public static final iz toAnnotatedString(@dza Spanned spanned, @k1b n5g n5gVar, @k1b hu8 hu8Var) {
        iz.a aVarAppend = new iz.a(spanned.length()).append((CharSequence) spanned);
        addSpans(aVarAppend, spanned, n5gVar, hu8Var);
        return aVarAppend.toAnnotatedString();
    }

    public static /* synthetic */ iz toAnnotatedString$default(Spanned spanned, n5g n5gVar, hu8 hu8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            n5gVar = null;
        }
        if ((i & 2) != 0) {
            hu8Var = null;
        }
        return toAnnotatedString(spanned, n5gVar, hu8Var);
    }

    private static final rwb toParagraphStyle(AlignmentSpan alignmentSpan) {
        int iM12getStarte0LSkKk;
        Layout.Alignment alignment = alignmentSpan.getAlignment();
        int i = alignment == null ? -1 : b.a[alignment.ordinal()];
        if (i == 1) {
            iM12getStarte0LSkKk = a1g.b.m12getStarte0LSkKk();
        } else if (i != 2) {
            iM12getStarte0LSkKk = i != 3 ? a1g.b.m13getUnspecifiede0LSkKk() : a1g.b.m8getEnde0LSkKk();
        } else {
            iM12getStarte0LSkKk = a1g.b.m7getCentere0LSkKk();
        }
        return new rwb(iM12getStarte0LSkKk, 0, 0L, (j4g) null, (kgc) null, (kt8) null, 0, 0, (t5g) null, svg.g.r, (oo3) null);
    }

    private static final eaf toSpanStyle(StyleSpan styleSpan) {
        int style = styleSpan.getStyle();
        if (style == 1) {
            return new eaf(0L, 0L, rd6.b.getBold(), (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65531, (oo3) null);
        }
        if (style == 2) {
            return new eaf(0L, 0L, (rd6) null, nd6.m3387boximpl(nd6.b.m3396getItalic_LCdwA()), (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65527, (oo3) null);
        }
        if (style != 3) {
            return null;
        }
        return new eaf(0L, 0L, rd6.b.getBold(), nd6.m3387boximpl(nd6.b.m3396getItalic_LCdwA()), (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65523, (oo3) null);
    }

    private static final eaf toSpanStyle(TypefaceSpan typefaceSpan) {
        lc6 serif;
        String family = typefaceSpan.getFamily();
        lc6.a aVar = lc6.b;
        if (t08.areEqual(family, aVar.getCursive().getName())) {
            serif = aVar.getCursive();
        } else if (t08.areEqual(family, aVar.getMonospace().getName())) {
            serif = aVar.getMonospace();
        } else if (t08.areEqual(family, aVar.getSansSerif().getName())) {
            serif = aVar.getSansSerif();
        } else {
            serif = t08.areEqual(family, aVar.getSerif().getName()) ? aVar.getSerif() : optionalFontFamilyFromName(typefaceSpan.getFamily());
        }
        return new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, serif, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, (o1g) null, (dpe) null, (ogc) null, (fi4) null, 65503, (oo3) null);
    }
}
