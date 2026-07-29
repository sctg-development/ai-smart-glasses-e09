package defpackage;

import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Comparator;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutIntrinsics.android.kt\nandroidx/compose/ui/text/android/LayoutIntrinsics_androidKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1855#2,2:170\n*S KotlinDebug\n*F\n+ 1 LayoutIntrinsics.android.kt\nandroidx/compose/ui/text/android/LayoutIntrinsics_androidKt\n*L\n139#1:170,2\n*E\n"})
public final class fj8 {
    public static final float minIntrinsicWidth(@dza CharSequence charSequence, @dza TextPaint textPaint) {
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        int i = 0;
        lineInstance.setText(new yt1(charSequence, 0, charSequence.length()));
        PriorityQueue<zvb> priorityQueue = new PriorityQueue(10, new Comparator() { // from class: ej8
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return fj8.minIntrinsicWidth$lambda$0((zvb) obj, (zvb) obj2);
            }
        });
        int next = lineInstance.next();
        while (true) {
            int i2 = i;
            i = next;
            if (i == -1) {
                break;
            }
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new zvb(Integer.valueOf(i2), Integer.valueOf(i)));
            } else {
                zvb zvbVar = (zvb) priorityQueue.peek();
                if (zvbVar != null && ((Number) zvbVar.getSecond()).intValue() - ((Number) zvbVar.getFirst()).intValue() < i - i2) {
                    priorityQueue.poll();
                    priorityQueue.add(new zvb(Integer.valueOf(i2), Integer.valueOf(i)));
                }
            }
            next = lineInstance.next();
        }
        float fMax = 0.0f;
        for (zvb zvbVar2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) zvbVar2.component1()).intValue(), ((Number) zvbVar2.component2()).intValue(), textPaint));
        }
        return fMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int minIntrinsicWidth$lambda$0(zvb zvbVar, zvb zvbVar2) {
        return (((Number) zvbVar.getSecond()).intValue() - ((Number) zvbVar.getFirst()).intValue()) - (((Number) zvbVar2.getSecond()).intValue() - ((Number) zvbVar2.getFirst()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final boolean shouldIncreaseMaxIntrinsic(float f, CharSequence charSequence, TextPaint textPaint) {
        if (f != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (!paf.hasSpan(spanned, nr8.class) && !paf.hasSpan(spanned, mr8.class)) {
                    if (textPaint.getLetterSpacing() == 0.0f) {
                    }
                }
            } else if (textPaint.getLetterSpacing() == 0.0f) {
            }
            return true;
        }
        return false;
    }
}
