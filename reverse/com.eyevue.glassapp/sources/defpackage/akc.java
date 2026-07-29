package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,202:1\n33#2,6:203\n33#2,6:209\n*S KotlinDebug\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n*L\n72#1:203,6\n97#1:209,6\n*E\n"})
public final class akc {
    public static final int f = 8;

    @dza
    public final List<okc> a;

    @k1b
    public final ry7 b;
    public final int c;
    public final int d;
    public int e;

    public akc(@dza List<okc> list, @k1b ry7 ry7Var) {
        this.a = list;
        this.b = ry7Var;
        MotionEvent motionEvent$ui_release = getMotionEvent$ui_release();
        this.c = zjc.m5618constructorimpl(motionEvent$ui_release != null ? motionEvent$ui_release.getButtonState() : 0);
        MotionEvent motionEvent$ui_release2 = getMotionEvent$ui_release();
        this.d = elc.m1699constructorimpl(motionEvent$ui_release2 != null ? motionEvent$ui_release2.getMetaState() : 0);
        this.e = m172calculatePointerEventType7fucELk();
    }

    /* JADX INFO: renamed from: calculatePointerEventType-7fucELk, reason: not valid java name */
    private final int m172calculatePointerEventType7fucELk() {
        MotionEvent motionEvent$ui_release = getMotionEvent$ui_release();
        if (motionEvent$ui_release == null) {
            List<okc> list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                okc okcVar = list.get(i);
                if (bkc.changedToUpIgnoreConsumed(okcVar)) {
                    return ekc.b.m1694getRelease7fucELk();
                }
                if (bkc.changedToDownIgnoreConsumed(okcVar)) {
                    return ekc.b.m1693getPress7fucELk();
                }
            }
            return ekc.b.m1692getMove7fucELk();
        }
        int actionMasked = motionEvent$ui_release.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return ekc.b.m1695getScroll7fucELk();
                        case 9:
                            return ekc.b.m1690getEnter7fucELk();
                        case 10:
                            return ekc.b.m1691getExit7fucELk();
                        default:
                            return ekc.b.m1696getUnknown7fucELk();
                    }
                }
                return ekc.b.m1692getMove7fucELk();
            }
            return ekc.b.m1694getRelease7fucELk();
        }
        return ekc.b.m1693getPress7fucELk();
    }

    @dza
    public final List<okc> component1() {
        return this.a;
    }

    @dza
    public final akc copy(@dza List<okc> list, @k1b MotionEvent motionEvent) {
        if (motionEvent == null) {
            return new akc(list, null);
        }
        if (t08.areEqual(motionEvent, getMotionEvent$ui_release())) {
            return new akc(list, this.b);
        }
        q89 q89Var = new q89(list.size());
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            okc okcVar = list.get(i);
            q89Var.put(okcVar.m3604getIdJ3iCeTQ(), okcVar);
            long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
            long uptimeMillis = okcVar.getUptimeMillis();
            long jM3606getPositionF1C5BW0 = okcVar.m3606getPositionF1C5BW0();
            long jM3606getPositionF1C5BW1 = okcVar.m3606getPositionF1C5BW0();
            boolean pressed = okcVar.getPressed();
            float pressure = okcVar.getPressure();
            int iM3609getTypeT8wyACA = okcVar.m3609getTypeT8wyACA();
            ry7 ry7Var = this.b;
            int i2 = i;
            arrayList.add(new rkc(jM3604getIdJ3iCeTQ, uptimeMillis, jM3606getPositionF1C5BW0, jM3606getPositionF1C5BW1, pressed, pressure, iM3609getTypeT8wyACA, ry7Var != null && ry7Var.m4251activeHoverEvent0FcD4WY(okcVar.m3604getIdJ3iCeTQ()), null, 0L, 0L, lz0.b.f, null));
            i = i2 + 1;
        }
        return new akc(list, new ry7(q89Var, new qkc(motionEvent.getEventTime(), arrayList, motionEvent)));
    }

    /* JADX INFO: renamed from: getButtons-ry648PA, reason: not valid java name */
    public final int m173getButtonsry648PA() {
        return this.c;
    }

    @dza
    public final List<okc> getChanges() {
        return this.a;
    }

    @k1b
    public final ry7 getInternalPointerEvent$ui_release() {
        return this.b;
    }

    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    public final int m174getKeyboardModifiersk7X9c1A() {
        return this.d;
    }

    @k1b
    public final MotionEvent getMotionEvent$ui_release() {
        ry7 ry7Var = this.b;
        if (ry7Var != null) {
            return ry7Var.getMotionEvent();
        }
        return null;
    }

    /* JADX INFO: renamed from: getType-7fucELk, reason: not valid java name */
    public final int m175getType7fucELk() {
        return this.e;
    }

    /* JADX INFO: renamed from: setType-EhbLWgg$ui_release, reason: not valid java name */
    public final void m176setTypeEhbLWgg$ui_release(int i) {
        this.e = i;
    }

    public akc(@dza List<okc> list) {
        this(list, null);
    }
}
