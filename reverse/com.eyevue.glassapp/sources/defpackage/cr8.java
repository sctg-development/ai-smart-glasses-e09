package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class cr8 {
    private cr8() {
    }

    private static int getStartIndex(npf npfVar, long j) {
        if (j == ij1.b) {
            return 0;
        }
        int nextEventTimeIndex = npfVar.getNextEventTimeIndex(j);
        if (nextEventTimeIndex == -1) {
            nextEventTimeIndex = npfVar.getEventTimeCount();
        }
        return (nextEventTimeIndex <= 0 || npfVar.getEventTime(nextEventTimeIndex + (-1)) != j) ? nextEventTimeIndex : nextEventTimeIndex - 1;
    }

    private static void outputSubtitleEvent(npf npfVar, int i, qu2<m93> qu2Var) {
        long eventTime = npfVar.getEventTime(i);
        List<d93> cues = npfVar.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i == npfVar.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = npfVar.getEventTime(i + 1) - npfVar.getEventTime(i);
        if (eventTime2 > 0) {
            qu2Var.accept(new m93(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    public static void toCuesWithTiming(npf npfVar, xpf.b bVar, qu2<m93> qu2Var) {
        boolean z;
        int startIndex = getStartIndex(npfVar, bVar.a);
        if (bVar.a == ij1.b || startIndex >= npfVar.getEventTimeCount()) {
            z = false;
        } else {
            List<d93> cues = npfVar.getCues(bVar.a);
            long eventTime = npfVar.getEventTime(startIndex);
            if (cues.isEmpty()) {
                z = false;
            } else {
                long j = bVar.a;
                if (j < eventTime) {
                    qu2Var.accept(new m93(cues, j, eventTime - j));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = startIndex; i < npfVar.getEventTimeCount(); i++) {
            outputSubtitleEvent(npfVar, i, qu2Var);
        }
        if (bVar.b) {
            if (z) {
                startIndex--;
            }
            for (int i2 = 0; i2 < startIndex; i2++) {
                outputSubtitleEvent(npfVar, i2, qu2Var);
            }
            if (z) {
                qu2Var.accept(new m93(npfVar.getCues(bVar.a), npfVar.getEventTime(startIndex), bVar.a - npfVar.getEventTime(startIndex)));
            }
        }
    }
}
