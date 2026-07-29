package defpackage;

import android.text.Layout;
import com.blankj.utilcode.util.f;
import java.text.Bidi;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nSegmentBreaker.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentBreaker.android.kt\nandroidx/compose/ui/text/android/animation/SegmentBreaker\n+ 2 ListUtils.android.kt\nandroidx/compose/ui/text/android/ListUtils_androidKt\n*L\n1#1,308:1\n33#2,6:309\n74#2,11:315\n74#2,11:326\n*S KotlinDebug\n*F\n+ 1 SegmentBreaker.android.kt\nandroidx/compose/ui/text/android/animation/SegmentBreaker\n*L\n61#1:309,6\n221#1:315,11\n270#1:326,11\n*E\n"})
public final class vbe {

    @dza
    public static final vbe a = new vbe();
    public static final int b = 0;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bce.values().length];
            try {
                iArr[bce.Document.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bce.Paragraph.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bce.Line.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bce.Word.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[bce.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    private vbe() {
    }

    private final List<Integer> breakInWords(vi8 vi8Var) {
        List<Integer> listBreakWithBreakIterator = breakWithBreakIterator(vi8Var.getLayout().getText(), BreakIterator.getLineInstance(Locale.getDefault()));
        TreeSet treeSet = new TreeSet();
        int size = listBreakWithBreakIterator.size();
        for (int i = 0; i < size; i++) {
            treeSet.add(Integer.valueOf(listBreakWithBreakIterator.get(i).intValue()));
        }
        int paragraphCount = vi8Var.getParagraphCount();
        for (int i2 = 0; i2 < paragraphCount; i2++) {
            Bidi bidiAnalyzeBidi = vi8Var.analyzeBidi(i2);
            if (bidiAnalyzeBidi != null) {
                int paragraphStart = vi8Var.getParagraphStart(i2);
                int runCount = bidiAnalyzeBidi.getRunCount();
                for (int i3 = 0; i3 < runCount; i3++) {
                    treeSet.add(Integer.valueOf(bidiAnalyzeBidi.getRunStart(i3) + paragraphStart));
                }
            }
        }
        return d92.toList(treeSet);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    private final List<tbe> breakSegmentWithChar(vi8 vi8Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        List<Integer> listBreakOffsets = breakOffsets(vi8Var, bce.Character);
        if (listBreakOffsets.size() != 0) {
            boolean z2 = true;
            if (listBreakOffsets.size() == 1) {
                t82.emptyList();
            } else {
                ArrayList arrayList2 = new ArrayList();
                boolean z3 = false;
                Integer num = listBreakOffsets.get(0);
                int lastIndex = t82.getLastIndex(listBreakOffsets);
                int i = 0;
                while (i < lastIndex) {
                    i++;
                    Integer num2 = listBreakOffsets.get(i);
                    int iIntValue = num2.intValue();
                    int iIntValue2 = num.intValue();
                    Layout layout = vi8Var.getLayout();
                    if (!z || iIntValue != iIntValue2 + 1 || !vi8Var.isLineEndSpace(layout.getText().charAt(iIntValue2))) {
                        int lineForOffset = pi8.getLineForOffset(layout, iIntValue2, z3);
                        boolean z4 = layout.getParagraphDirection(lineForOffset) == -1 ? z2 : z3;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(iIntValue2);
                        if (zIsRtlCharAt != z4) {
                            z2 = z3;
                        }
                        int iCeil = (int) Math.ceil(vi8Var.getHorizontalPosition(iIntValue2, z2, z3));
                        int iCeil2 = (int) Math.ceil(vi8Var.getHorizontalPosition(iIntValue, zIsRtlCharAt == z4, true));
                        arrayList.add(new tbe(iIntValue2, iIntValue, Math.min(iCeil, iCeil2), layout.getLineTop(lineForOffset), Math.max(iCeil, iCeil2), layout.getLineBottom(lineForOffset)));
                    }
                    arrayList2.add(u1h.a);
                    num = num2;
                    z2 = true;
                    z3 = false;
                }
            }
        } else {
            t82.emptyList();
        }
        return arrayList;
    }

    private final List<tbe> breakSegmentWithDocument(vi8 vi8Var) {
        return s82.listOf(new tbe(0, vi8Var.getLayout().getText().length(), 0, 0, vi8Var.getLayout().getWidth(), vi8Var.getLayout().getHeight()));
    }

    private final List<tbe> breakSegmentWithLine(vi8 vi8Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        Layout layout = vi8Var.getLayout();
        int lineCount = vi8Var.getLayout().getLineCount();
        for (int i = 0; i < lineCount; i++) {
            arrayList.add(new tbe(layout.getLineStart(i), layout.getLineEnd(i), z ? (int) Math.ceil(layout.getLineLeft(i)) : 0, layout.getLineTop(i), z ? (int) Math.ceil(layout.getLineRight(i)) : layout.getWidth(), layout.getLineBottom(i)));
        }
        return arrayList;
    }

    private final List<tbe> breakSegmentWithParagraph(vi8 vi8Var) {
        ArrayList arrayList = new ArrayList();
        Layout layout = vi8Var.getLayout();
        int paragraphCount = vi8Var.getParagraphCount();
        for (int i = 0; i < paragraphCount; i++) {
            int paragraphStart = vi8Var.getParagraphStart(i);
            int paragraphEnd = vi8Var.getParagraphEnd(i);
            arrayList.add(new tbe(paragraphStart, paragraphEnd, 0, layout.getLineTop(pi8.getLineForOffset(layout, paragraphStart, false)), layout.getWidth(), layout.getLineBottom(pi8.getLineForOffset(layout, paragraphEnd, true))));
        }
        return arrayList;
    }

    private final List<tbe> breakSegmentWithWord(vi8 vi8Var, boolean z) {
        int i;
        Layout layout = vi8Var.getLayout();
        int iCeil = (int) Math.ceil(layout.getPaint().measureText(f.z));
        List<Integer> listBreakOffsets = breakOffsets(vi8Var, bce.Word);
        if (listBreakOffsets.size() != 0) {
            boolean z2 = true;
            if (listBreakOffsets.size() != 1) {
                ArrayList arrayList = new ArrayList();
                boolean z3 = false;
                Integer num = listBreakOffsets.get(0);
                int lastIndex = t82.getLastIndex(listBreakOffsets);
                int i2 = 0;
                while (i2 < lastIndex) {
                    i2++;
                    Integer num2 = listBreakOffsets.get(i2);
                    int iIntValue = num2.intValue();
                    int iIntValue2 = num.intValue();
                    int lineForOffset = pi8.getLineForOffset(layout, iIntValue2, z3);
                    boolean z4 = layout.getParagraphDirection(lineForOffset) == -1 ? z2 : z3;
                    boolean zIsRtlCharAt = layout.isRtlCharAt(iIntValue2);
                    if (zIsRtlCharAt != z4) {
                        z2 = z3;
                    }
                    int iCeil2 = (int) Math.ceil(vi8Var.getHorizontalPosition(iIntValue2, z2, z3));
                    int iCeil3 = (int) Math.ceil(vi8Var.getHorizontalPosition(iIntValue, zIsRtlCharAt == z4, true));
                    int iMin = Math.min(iCeil2, iCeil3);
                    int iMax = Math.max(iCeil2, iCeil3);
                    if (z && iIntValue != 0 && layout.getText().charAt(iIntValue - 1) == ' ') {
                        i = lineForOffset;
                        if (layout.getLineEnd(i) != iIntValue) {
                            if (zIsRtlCharAt) {
                                iMin += iCeil;
                            } else {
                                iMax -= iCeil;
                            }
                        }
                    } else {
                        i = lineForOffset;
                    }
                    arrayList.add(new tbe(iIntValue2, iIntValue, iMin, layout.getLineTop(i), iMax, layout.getLineBottom(i)));
                    num = num2;
                    z2 = true;
                    z3 = false;
                }
                return arrayList;
            }
        }
        return t82.emptyList();
    }

    private final List<Integer> breakWithBreakIterator(CharSequence charSequence, BreakIterator breakIterator) {
        yt1 yt1Var = new yt1(charSequence, 0, charSequence.length());
        List<Integer> listMutableListOf = t82.mutableListOf(0);
        breakIterator.setText(yt1Var);
        while (breakIterator.next() != -1) {
            listMutableListOf.add(Integer.valueOf(breakIterator.current()));
        }
        return listMutableListOf;
    }

    @dza
    public final List<Integer> breakOffsets(@dza vi8 vi8Var, @dza bce bceVar) {
        Layout layout = vi8Var.getLayout();
        CharSequence text = layout.getText();
        int i = a.a[bceVar.ordinal()];
        int i2 = 0;
        if (i == 1) {
            return t82.listOf((Object[]) new Integer[]{0, Integer.valueOf(text.length())});
        }
        if (i == 2) {
            List<Integer> listMutableListOf = t82.mutableListOf(0);
            int paragraphCount = vi8Var.getParagraphCount();
            while (i2 < paragraphCount) {
                listMutableListOf.add(Integer.valueOf(vi8Var.getParagraphEnd(i2)));
                i2++;
            }
            return listMutableListOf;
        }
        if (i != 3) {
            if (i == 4) {
                return breakInWords(vi8Var);
            }
            if (i == 5) {
                return breakWithBreakIterator(text, BreakIterator.getCharacterInstance(Locale.getDefault()));
            }
            throw new ixa();
        }
        List<Integer> listMutableListOf2 = t82.mutableListOf(0);
        int lineCount = layout.getLineCount();
        while (i2 < lineCount) {
            listMutableListOf2.add(Integer.valueOf(layout.getLineEnd(i2)));
            i2++;
        }
        return listMutableListOf2;
    }

    @dza
    public final List<tbe> breakSegments(@dza vi8 vi8Var, @dza bce bceVar, boolean z) {
        int i = a.a[bceVar.ordinal()];
        if (i == 1) {
            return breakSegmentWithDocument(vi8Var);
        }
        if (i == 2) {
            return breakSegmentWithParagraph(vi8Var);
        }
        if (i == 3) {
            return breakSegmentWithLine(vi8Var, z);
        }
        if (i == 4) {
            return breakSegmentWithWord(vi8Var, z);
        }
        if (i == 5) {
            return breakSegmentWithChar(vi8Var, z);
        }
        throw new ixa();
    }
}
