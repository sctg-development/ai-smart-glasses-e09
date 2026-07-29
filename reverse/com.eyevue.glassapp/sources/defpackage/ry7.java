package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nInternalPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalPointerEvent.android.kt\nandroidx/compose/ui/input/pointer/InternalPointerEvent\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,39:1\n116#2,2:40\n33#2,6:42\n118#2:48\n*S KotlinDebug\n*F\n+ 1 InternalPointerEvent.android.kt\nandroidx/compose/ui/input/pointer/InternalPointerEvent\n*L\n33#1:40,2\n33#1:42,6\n33#1:48\n*E\n"})
public final class ry7 {
    public static final int d = 8;

    @dza
    public final q89<okc> a;

    @dza
    public final qkc b;
    public boolean c;

    public ry7(@dza q89<okc> q89Var, @dza qkc qkcVar) {
        this.a = q89Var;
        this.b = qkcVar;
    }

    /* JADX INFO: renamed from: activeHoverEvent-0FcD4WY, reason: not valid java name */
    public final boolean m4251activeHoverEvent0FcD4WY(long j) {
        rkc rkcVar;
        List<rkc> pointers = this.b.getPointers();
        int size = pointers.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                rkcVar = null;
                break;
            }
            rkcVar = pointers.get(i);
            if (mkc.m3288equalsimpl0(rkcVar.m4166getIdJ3iCeTQ(), j)) {
                break;
            }
            i++;
        }
        rkc rkcVar2 = rkcVar;
        if (rkcVar2 != null) {
            return rkcVar2.getActiveHover();
        }
        return false;
    }

    @dza
    public final q89<okc> getChanges() {
        return this.a;
    }

    @dza
    public final MotionEvent getMotionEvent() {
        return this.b.getMotionEvent();
    }

    @dza
    public final qkc getPointerInputEvent() {
        return this.b;
    }

    public final boolean getSuppressMovementConsumption() {
        return this.c;
    }

    public final void setSuppressMovementConsumption(boolean z) {
        this.c = z;
    }
}
