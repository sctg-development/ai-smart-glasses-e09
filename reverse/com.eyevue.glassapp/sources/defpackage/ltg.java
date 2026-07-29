package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.blankj.utilcode.util.f;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ltg {
    public static final String a = "TtmlRenderUtil";

    private ltg() {
    }

    public static String a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", f.z).replaceAll("[ \t\\x0B\f\r]+", f.z);
    }

    @nrf({"WrongConstant"})
    public static void applyStylesToSpan(Spannable spannable, int i, int i2, mtg mtgVar, @l1b itg itgVar, Map<String, mtg> map, int i3) {
        itg itgVarFindRubyTextNode;
        mtg mtgVarResolveStyle;
        int i4;
        if (mtgVar.getStyle() != -1) {
            spannable.setSpan(new StyleSpan(mtgVar.getStyle()), i, i2, 33);
        }
        if (mtgVar.isLinethrough()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (mtgVar.isUnderline()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (mtgVar.hasFontColor()) {
            gaf.addOrReplaceSpan(spannable, new ForegroundColorSpan(mtgVar.getFontColor()), i, i2, 33);
        }
        if (mtgVar.hasBackgroundColor()) {
            gaf.addOrReplaceSpan(spannable, new BackgroundColorSpan(mtgVar.getBackgroundColor()), i, i2, 33);
        }
        if (mtgVar.getFontFamily() != null) {
            gaf.addOrReplaceSpan(spannable, new TypefaceSpan(mtgVar.getFontFamily()), i, i2, 33);
        }
        if (mtgVar.getTextEmphasis() != null) {
            b2g b2gVar = (b2g) r80.checkNotNull(mtgVar.getTextEmphasis());
            int i5 = b2gVar.a;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = b2gVar.b;
            }
            int i6 = b2gVar.c;
            if (i6 == -2) {
                i6 = 1;
            }
            gaf.addOrReplaceSpan(spannable, new c2g(i5, i4, i6), i, i2, 33);
        }
        int rubyType = mtgVar.getRubyType();
        if (rubyType == 2) {
            itg itgVarFindRubyContainerNode = findRubyContainerNode(itgVar, map);
            if (itgVarFindRubyContainerNode != null && (itgVarFindRubyTextNode = findRubyTextNode(itgVarFindRubyContainerNode, map)) != null) {
                if (itgVarFindRubyTextNode.getChildCount() != 1 || itgVarFindRubyTextNode.getChild(0).b == null) {
                    q49.i(a, "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) x8h.castNonNull(itgVarFindRubyTextNode.getChild(0).b);
                    mtg mtgVarResolveStyle2 = resolveStyle(itgVarFindRubyTextNode.f, itgVarFindRubyTextNode.getStyleIds(), map);
                    int rubyPosition = mtgVarResolveStyle2 != null ? mtgVarResolveStyle2.getRubyPosition() : -1;
                    if (rubyPosition == -1 && (mtgVarResolveStyle = resolveStyle(itgVarFindRubyContainerNode.f, itgVarFindRubyContainerNode.getStyleIds(), map)) != null) {
                        rubyPosition = mtgVarResolveStyle.getRubyPosition();
                    }
                    spannable.setSpan(new cud(str, rubyPosition), i, i2, 33);
                }
            }
        } else if (rubyType == 3 || rubyType == 4) {
            spannable.setSpan(new jy3(), i, i2, 33);
        }
        if (mtgVar.getTextCombine()) {
            gaf.addOrReplaceSpan(spannable, new z87(), i, i2, 33);
        }
        int fontSizeUnit = mtgVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            gaf.addOrReplaceSpan(spannable, new AbsoluteSizeSpan((int) mtgVar.getFontSize(), true), i, i2, 33);
        } else if (fontSizeUnit == 2) {
            gaf.addOrReplaceSpan(spannable, new RelativeSizeSpan(mtgVar.getFontSize()), i, i2, 33);
        } else {
            if (fontSizeUnit != 3) {
                return;
            }
            gaf.addInheritedRelativeSizeSpan(spannable, mtgVar.getFontSize() / 100.0f, i, i2, 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    @l1b
    private static itg findRubyContainerNode(@l1b itg itgVar, Map<String, mtg> map) {
        while (itgVar != null) {
            mtg mtgVarResolveStyle = resolveStyle(itgVar.f, itgVar.getStyleIds(), map);
            if (mtgVarResolveStyle != null && mtgVarResolveStyle.getRubyType() == 1) {
                return itgVar;
            }
            itgVar = itgVar.j;
        }
        return null;
    }

    @l1b
    private static itg findRubyTextNode(itg itgVar, Map<String, mtg> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(itgVar);
        while (!arrayDeque.isEmpty()) {
            itg itgVar2 = (itg) arrayDeque.pop();
            mtg mtgVarResolveStyle = resolveStyle(itgVar2.f, itgVar2.getStyleIds(), map);
            if (mtgVarResolveStyle != null && mtgVarResolveStyle.getRubyType() == 3) {
                return itgVar2;
            }
            for (int childCount = itgVar2.getChildCount() - 1; childCount >= 0; childCount--) {
                arrayDeque.push(itgVar2.getChild(childCount));
            }
        }
        return null;
    }

    @l1b
    public static mtg resolveStyle(@l1b mtg mtgVar, @l1b String[] strArr, Map<String, mtg> map) {
        int i = 0;
        if (mtgVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                mtg mtgVar2 = new mtg();
                int length = strArr.length;
                while (i < length) {
                    mtgVar2.chain(map.get(strArr[i]));
                    i++;
                }
                return mtgVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return mtgVar.chain(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    mtgVar.chain(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return mtgVar;
    }
}
