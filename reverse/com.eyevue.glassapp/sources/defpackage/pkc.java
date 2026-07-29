package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPointerInputEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,276:1\n33#2,6:277\n*S KotlinDebug\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n*L\n184#1:277,6\n*E\n"})
public final class pkc {

    @dza
    public final q89<a> a = new q89<>(0, 1, null);

    public static final class a {
        public final long a;
        public final long b;
        public final boolean c;
        public final int d;

        public /* synthetic */ a(long j, long j2, boolean z, int i, oo3 oo3Var) {
            this(j, j2, z, i);
        }

        public final boolean getDown() {
            return this.c;
        }

        /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
        public final long m3866getPositionOnScreenF1C5BW0() {
            return this.b;
        }

        /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
        public final int m3867getTypeT8wyACA() {
            return this.d;
        }

        public final long getUptime() {
            return this.a;
        }

        private a(long j, long j2, boolean z, int i) {
            this.a = j;
            this.b = j2;
            this.c = z;
            this.d = i;
        }
    }

    public final void clear() {
        this.a.clear();
    }

    @dza
    public final ry7 produce(@dza qkc qkcVar, @dza inc incVar) {
        long uptime;
        boolean down;
        long jMo718screenToLocalMKHz9U;
        q89 q89Var = new q89(qkcVar.getPointers().size());
        List<rkc> pointers = qkcVar.getPointers();
        int size = pointers.size();
        for (int i = 0; i < size; i++) {
            rkc rkcVar = pointers.get(i);
            a aVar = this.a.get(rkcVar.m4166getIdJ3iCeTQ());
            if (aVar == null) {
                uptime = rkcVar.getUptime();
                jMo718screenToLocalMKHz9U = rkcVar.m4168getPositionF1C5BW0();
                down = false;
            } else {
                long uptime2 = aVar.getUptime();
                uptime = uptime2;
                down = aVar.getDown();
                jMo718screenToLocalMKHz9U = incVar.mo718screenToLocalMKHz9U(aVar.m3866getPositionOnScreenF1C5BW0());
            }
            q89Var.put(rkcVar.m4166getIdJ3iCeTQ(), new okc(rkcVar.m4166getIdJ3iCeTQ(), rkcVar.getUptime(), rkcVar.m4168getPositionF1C5BW0(), rkcVar.getDown(), rkcVar.getPressure(), uptime, jMo718screenToLocalMKHz9U, down, false, rkcVar.m4171getTypeT8wyACA(), rkcVar.getHistorical(), rkcVar.m4170getScrollDeltaF1C5BW0(), rkcVar.m4167getOriginalEventPositionF1C5BW0(), null));
            if (rkcVar.getDown()) {
                this.a.put(rkcVar.m4166getIdJ3iCeTQ(), new a(rkcVar.getUptime(), rkcVar.m4169getPositionOnScreenF1C5BW0(), rkcVar.getDown(), rkcVar.m4171getTypeT8wyACA(), null));
            } else {
                this.a.remove(rkcVar.m4166getIdJ3iCeTQ());
            }
        }
        return new ry7(q89Var, qkcVar);
    }
}
