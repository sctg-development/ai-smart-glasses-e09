package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class b5f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", i = {0, 0, 0, 2, 2, 3, 3}, l = {34, 40, 49, 55, 58}, m = "invokeSuspend", n = {"$this$iterator", "buffer", "gap", "$this$iterator", "buffer", "$this$iterator", "buffer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1"})
    public static final class a<T> extends jpd implements wm6<age<? super List<? extends T>>, uy2<? super u1h>, Object> {
        public final /* synthetic */ Iterator<T> C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ boolean H;
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, int i2, Iterator<? extends T> it, boolean z, boolean z2, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.f = i;
            this.m = i2;
            this.C = it;
            this.F = z;
            this.H = z2;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.f, this.m, this.C, this.F, this.H, uy2Var);
            aVar.e = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super List<? extends T>> ageVar, uy2<? super u1h> uy2Var) {
            return ((a) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:54:0x0104  */
        /* JADX WARN: Code duplicated, block: B:55:0x0106  */
        /* JADX WARN: Code duplicated, block: B:58:0x0119 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x00f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0117 -> B:59:0x011a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0145 -> B:72:0x0148). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: b5f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SlidingWindow.kt\nkotlin/collections/SlidingWindowKt\n*L\n1#1,22:1\n19#2:23\n*E\n"})
    public static final class b<T> implements yfe<List<? extends T>> {
        public final /* synthetic */ yfe a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;

        public b(yfe yfeVar, int i, int i2, boolean z, boolean z2) {
            this.a = yfeVar;
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = z2;
        }

        @Override // defpackage.yfe
        public Iterator<List<? extends T>> iterator() {
            return b5f.windowedIterator(this.a.iterator(), this.b, this.c, this.d, this.e);
        }
    }

    public static final void checkWindowSizeStep(int i, int i2) {
        String str;
        if (i <= 0 || i2 <= 0) {
            if (i != i2) {
                str = "Both size " + i + " and step " + i2 + " must be greater than zero.";
            } else {
                str = "size " + i + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @dza
    public static final <T> Iterator<List<T>> windowedIterator(@dza Iterator<? extends T> it, int i, int i2, boolean z, boolean z2) {
        t08.checkNotNullParameter(it, "iterator");
        return !it.hasNext() ? zr4.a : dge.iterator(new a(i, i2, it, z2, z, null));
    }

    @dza
    public static final <T> yfe<List<T>> windowedSequence(@dza yfe<? extends T> yfeVar, int i, int i2, boolean z, boolean z2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        checkWindowSizeStep(i, i2);
        return new b(yfeVar, i, i2, z, z2);
    }
}
