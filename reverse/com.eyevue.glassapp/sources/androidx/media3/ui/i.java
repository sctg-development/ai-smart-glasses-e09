package androidx.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.d93;
import defpackage.eqf;
import defpackage.fq1;
import defpackage.itg;
import defpackage.l1b;
import defpackage.qqh;
import defpackage.r80;
import defpackage.x8h;
import defpackage.y97;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends FrameLayout implements SubtitleView.a {
    public static final float C = 1.2f;
    public static final String F = "default_bg";
    public final androidx.media3.ui.a a;
    public final WebView b;
    public List<d93> c;
    public fq1 d;
    public float e;
    public int f;
    public float m;

    public class a extends WebView {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i(Context context) {
        this(context, null);
    }

    private static int anchorTypeToTranslatePercent(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String convertAlignmentToCss(@l1b Layout.Alignment alignment) {
        if (alignment == null) {
            return itg.n0;
        }
        int i = b.a[alignment.ordinal()];
        if (i != 1) {
            return i != 2 ? itg.n0 : "end";
        }
        return "start";
    }

    private static String convertCaptionStyleToCssTextShadow(fq1 fq1Var) {
        int i = fq1Var.d;
        if (i == 1) {
            return x8h.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", y97.toCssRgba(fq1Var.e));
        }
        if (i == 2) {
            return x8h.formatInvariant("0.1em 0.12em 0.15em %s", y97.toCssRgba(fq1Var.e));
        }
        if (i != 3) {
            return i != 4 ? "unset" : x8h.formatInvariant("-0.05em -0.05em 0.15em %s", y97.toCssRgba(fq1Var.e));
        }
        return x8h.formatInvariant("0.06em 0.08em 0.15em %s", y97.toCssRgba(fq1Var.e));
    }

    private String convertTextSizeToCss(int i, float f) {
        float fResolveTextSize = eqf.resolveTextSize(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fResolveTextSize == -3.4028235E38f ? "unset" : x8h.formatInvariant("%.2fpx", Float.valueOf(fResolveTextSize / getContext().getResources().getDisplayMetrics().density));
    }

    private static String convertVerticalTypeToCss(int i) {
        if (i != 1) {
            return i != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    private static String getBlockShearTransformFunction(d93 d93Var) {
        float f = d93Var.q;
        if (f == 0.0f) {
            return "";
        }
        int i = d93Var.p;
        return x8h.formatInvariant("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:28:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0134  */
    /* JADX WARN: Code duplicated, block: B:39:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x013e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    private void updateWebView() {
        String invariant;
        int iAnchorTypeToTranslatePercent;
        String invariant2;
        boolean z;
        float f;
        String invariant3;
        int i;
        int i2;
        String str;
        String str2;
        Object obj;
        Object obj2;
        f.b bVarConvert;
        Layout.Alignment alignment;
        String str3;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        float f2 = 1.2f;
        sb.append(x8h.formatInvariant("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", y97.toCssRgba(this.d.a), convertTextSizeToCss(this.f, this.e), Float.valueOf(1.2f), convertCaptionStyleToCssTextShadow(this.d)));
        HashMap map = new HashMap();
        map.put(y97.cssAllClassDescendantsSelector(F), x8h.formatInvariant("background-color:%s;", y97.toCssRgba(this.d.b)));
        int i3 = 0;
        while (i3 < this.c.size()) {
            d93 d93Var = this.c.get(i3);
            float f3 = d93Var.h;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int iAnchorTypeToTranslatePercent2 = anchorTypeToTranslatePercent(d93Var.i);
            float f5 = d93Var.e;
            if (f5 != -3.4028235E38f) {
                if (d93Var.f != 1) {
                    invariant = x8h.formatInvariant("%.2f%%", Float.valueOf(f5 * 100.0f));
                    iAnchorTypeToTranslatePercent = d93Var.p == 1 ? -anchorTypeToTranslatePercent(d93Var.g) : anchorTypeToTranslatePercent(d93Var.g);
                } else {
                    if (f5 >= 0.0f) {
                        invariant2 = x8h.formatInvariant("%.2fem", Float.valueOf(f5 * f2));
                        z = false;
                    } else {
                        invariant2 = x8h.formatInvariant("%.2fem", Float.valueOf(((-f5) - 1.0f) * f2));
                        z = true;
                    }
                    iAnchorTypeToTranslatePercent = 0;
                }
                f = d93Var.j;
                if (f != -3.4028235E38f) {
                    invariant3 = x8h.formatInvariant("%.2f%%", Float.valueOf(f * 100.0f));
                } else {
                    invariant3 = "fit-content";
                }
                String str4 = invariant3;
                String strConvertAlignmentToCss = convertAlignmentToCss(d93Var.b);
                String strConvertVerticalTypeToCss = convertVerticalTypeToCss(d93Var.p);
                String strConvertTextSizeToCss = convertTextSizeToCss(d93Var.n, d93Var.o);
                if (d93Var.l) {
                    i = d93Var.m;
                } else {
                    i = this.d.c;
                }
                String cssRgba = y97.toCssRgba(i);
                i2 = d93Var.p;
                str = itg.o0;
                if (i2 != 1) {
                    if (z) {
                        str = itg.m0;
                    }
                    str2 = str;
                    obj = "top";
                } else if (i2 != 2) {
                    str2 = z ? "bottom" : "top";
                    obj = itg.m0;
                } else {
                    if (!z) {
                        str = itg.m0;
                    }
                    str2 = str;
                    obj = "top";
                }
                if (i2 != 2 || i2 == 1) {
                    obj2 = StreamInformation.KEY_HEIGHT;
                    int i4 = iAnchorTypeToTranslatePercent;
                    iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
                    iAnchorTypeToTranslatePercent2 = i4;
                } else {
                    obj2 = StreamInformation.KEY_WIDTH;
                }
                bVarConvert = f.convert(d93Var.a, getContext().getResources().getDisplayMetrics().density);
                for (String str5 : map.keySet()) {
                    str3 = (String) map.put(str5, (String) map.get(str5));
                    if (str3 != null || str3.equals(map.get(str5))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r80.checkState(z2);
                }
                sb.append(x8h.formatInvariant("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f4), str2, invariant2, obj2, str4, strConvertAlignmentToCss, strConvertVerticalTypeToCss, strConvertTextSizeToCss, cssRgba, Integer.valueOf(iAnchorTypeToTranslatePercent2), Integer.valueOf(iAnchorTypeToTranslatePercent), getBlockShearTransformFunction(d93Var)));
                sb.append(x8h.formatInvariant("<span class='%s'>", F));
                alignment = d93Var.c;
                if (alignment != null) {
                    sb.append(x8h.formatInvariant("<span style='display:inline-block; text-align:%s;'>", convertAlignmentToCss(alignment)));
                    sb.append(bVarConvert.a);
                    sb.append("</span>");
                } else {
                    sb.append(bVarConvert.a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i3++;
                f2 = 1.2f;
            } else {
                invariant = x8h.formatInvariant("%.2f%%", Float.valueOf((1.0f - this.m) * 100.0f));
                iAnchorTypeToTranslatePercent = -100;
            }
            invariant2 = invariant;
            z = false;
            f = d93Var.j;
            if (f != -3.4028235E38f) {
                invariant3 = x8h.formatInvariant("%.2f%%", Float.valueOf(f * 100.0f));
            } else {
                invariant3 = "fit-content";
            }
            String str6 = invariant3;
            String strConvertAlignmentToCss2 = convertAlignmentToCss(d93Var.b);
            String strConvertVerticalTypeToCss2 = convertVerticalTypeToCss(d93Var.p);
            String strConvertTextSizeToCss2 = convertTextSizeToCss(d93Var.n, d93Var.o);
            if (d93Var.l) {
                i = d93Var.m;
            } else {
                i = this.d.c;
            }
            String cssRgba2 = y97.toCssRgba(i);
            i2 = d93Var.p;
            str = itg.o0;
            if (i2 != 1) {
                if (z) {
                    str = itg.m0;
                }
                str2 = str;
                obj = "top";
            } else if (i2 != 2) {
                str2 = z ? "bottom" : "top";
                obj = itg.m0;
            } else {
                if (!z) {
                    str = itg.m0;
                }
                str2 = str;
                obj = "top";
            }
            if (i2 != 2) {
                obj2 = StreamInformation.KEY_HEIGHT;
                int i5 = iAnchorTypeToTranslatePercent;
                iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
                iAnchorTypeToTranslatePercent2 = i5;
            } else {
                obj2 = StreamInformation.KEY_HEIGHT;
                int i6 = iAnchorTypeToTranslatePercent;
                iAnchorTypeToTranslatePercent = iAnchorTypeToTranslatePercent2;
                iAnchorTypeToTranslatePercent2 = i6;
            }
            bVarConvert = f.convert(d93Var.a, getContext().getResources().getDisplayMetrics().density);
            while (r5.hasNext()) {
                str3 = (String) map.put(str5, (String) map.get(str5));
                if (str3 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                r80.checkState(z2);
            }
            sb.append(x8h.formatInvariant("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f4), str2, invariant2, obj2, str6, strConvertAlignmentToCss2, strConvertVerticalTypeToCss2, strConvertTextSizeToCss2, cssRgba2, Integer.valueOf(iAnchorTypeToTranslatePercent2), Integer.valueOf(iAnchorTypeToTranslatePercent), getBlockShearTransformFunction(d93Var)));
            sb.append(x8h.formatInvariant("<span class='%s'>", F));
            alignment = d93Var.c;
            if (alignment != null) {
                sb.append(x8h.formatInvariant("<span style='display:inline-block; text-align:%s;'>", convertAlignmentToCss(alignment)));
                sb.append(bVarConvert.a);
                sb.append("</span>");
            } else {
                sb.append(bVarConvert.a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i3++;
            f2 = 1.2f;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str7 : map.keySet()) {
            sb2.append(str7);
            sb2.append("{");
            sb2.append((String) map.get(str7));
            sb2.append(qqh.e);
        }
        sb2.append("</style></head>");
        sb.insert(0, (CharSequence) sb2);
        this.b.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    public void destroy() {
        this.b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.c.isEmpty()) {
            return;
        }
        updateWebView();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void update(List<d93> list, fq1 fq1Var, float f, int i, float f2) {
        this.d = fq1Var;
        this.e = f;
        this.f = i;
        this.m = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            d93 d93Var = list.get(i2);
            if (d93Var.d != null) {
                arrayList.add(d93Var);
            } else {
                arrayList2.add(d93Var);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            updateWebView();
        }
        this.a.update(arrayList, fq1Var, f, i, f2);
        invalidate();
    }

    public i(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Collections.emptyList();
        this.d = fq1.m;
        this.e = 0.0533f;
        this.f = 0;
        this.m = 0.08f;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context, attributeSet);
        this.a = aVar;
        a aVar2 = new a(context, attributeSet);
        this.b = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
