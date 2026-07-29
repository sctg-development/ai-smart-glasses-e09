package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@zhe
public final class pag {

    @dza
    public static final b Companion = new b(null);
    public final long a;
    public final long b;
    public final long c;

    @qz3(level = uz3.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements oq6<pag> {

        @dza
        public static final a a;

        @dza
        private static final hhe descriptor;

        static {
            a aVar = new a();
            a = aVar;
            ojc ojcVar = new ojc("com.google.firebase.sessions.Time", aVar, 3);
            ojcVar.addElement("ms", false);
            ojcVar.addElement("us", true);
            ojcVar.addElement("seconds", true);
            descriptor = ojcVar;
        }

        private a() {
        }

        @Override // defpackage.oq6
        @dza
        public final tc8<?>[] childSerializers() {
            n89 n89Var = n89.a;
            return new tc8[]{n89Var, n89Var, n89Var};
        }

        @Override // defpackage.t04
        @dza
        public final pag deserialize(@dza vj3 vj3Var) {
            int i;
            long jDecodeLongElement;
            long j;
            long j2;
            t08.checkNotNullParameter(vj3Var, "decoder");
            hhe hheVar = descriptor;
            vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
            if (vm2VarBeginStructure.decodeSequentially()) {
                long jDecodeLongElement2 = vm2VarBeginStructure.decodeLongElement(hheVar, 0);
                long jDecodeLongElement3 = vm2VarBeginStructure.decodeLongElement(hheVar, 1);
                jDecodeLongElement = vm2VarBeginStructure.decodeLongElement(hheVar, 2);
                i = 7;
                j = jDecodeLongElement2;
                j2 = jDecodeLongElement3;
            } else {
                long jDecodeLongElement4 = 0;
                boolean z = true;
                int i2 = 0;
                long jDecodeLongElement5 = 0;
                long jDecodeLongElement6 = 0;
                while (z) {
                    int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(hheVar);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        jDecodeLongElement5 = vm2VarBeginStructure.decodeLongElement(hheVar, 0);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        jDecodeLongElement6 = vm2VarBeginStructure.decodeLongElement(hheVar, 1);
                        i2 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new j2h(iDecodeElementIndex);
                        }
                        jDecodeLongElement4 = vm2VarBeginStructure.decodeLongElement(hheVar, 2);
                        i2 |= 4;
                    }
                }
                i = i2;
                jDecodeLongElement = jDecodeLongElement4;
                j = jDecodeLongElement5;
                j2 = jDecodeLongElement6;
            }
            vm2VarBeginStructure.endStructure(hheVar);
            return new pag(i, j, j2, jDecodeLongElement, null);
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        @dza
        public final hhe getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.gie
        public final void serialize(@dza et4 et4Var, @dza pag pagVar) {
            t08.checkNotNullParameter(et4Var, "encoder");
            t08.checkNotNullParameter(pagVar, "value");
            hhe hheVar = descriptor;
            ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
            pag.write$Self$com_google_firebase_firebase_sessions(pagVar, ym2VarBeginStructure, hheVar);
            ym2VarBeginStructure.endStructure(hheVar);
        }

        @Override // defpackage.oq6
        @dza
        public tc8<?>[] typeParametersSerializers() {
            return oq6.a.typeParametersSerializers(this);
        }
    }

    public static final class b {
        private b() {
        }

        @dza
        public final tc8<pag> serializer() {
            return a.a;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ pag(int i, long j, long j2, long j3, eie eieVar) {
        if (1 != (i & 1)) {
            jjc.throwMissingFieldException(i, 1, a.a.getDescriptor());
        }
        this.a = j;
        this.b = (i & 2) == 0 ? ((long) 1000) * j : j2;
        if ((i & 4) == 0) {
            this.c = j / ((long) 1000);
        } else {
            this.c = j3;
        }
    }

    public static /* synthetic */ pag copy$default(pag pagVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pagVar.a;
        }
        return pagVar.copy(j);
    }

    @lb8
    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(pag pagVar, ym2 ym2Var, hhe hheVar) {
        ym2Var.encodeLongElement(hheVar, 0, pagVar.a);
        if (ym2Var.shouldEncodeElementDefault(hheVar, 1) || pagVar.b != pagVar.a * ((long) 1000)) {
            ym2Var.encodeLongElement(hheVar, 1, pagVar.b);
        }
        if (!ym2Var.shouldEncodeElementDefault(hheVar, 2) && pagVar.c == pagVar.a / ((long) 1000)) {
            return;
        }
        ym2Var.encodeLongElement(hheVar, 2, pagVar.c);
    }

    public final long component1() {
        return this.a;
    }

    @dza
    public final pag copy(long j) {
        return new pag(j);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pag) && this.a == ((pag) obj).a;
    }

    public final long getMs() {
        return this.a;
    }

    public final long getSeconds() {
        return this.c;
    }

    public final long getUs() {
        return this.b;
    }

    public int hashCode() {
        return Long.hashCode(this.a);
    }

    /* JADX INFO: renamed from: minus-5sfh64U, reason: not valid java name */
    public final long m3841minus5sfh64U(@dza pag pagVar) {
        t08.checkNotNullParameter(pagVar, androidx.appcompat.widget.a.s);
        dl4.a aVar = dl4.b;
        return hl4.toDuration(this.a - pagVar.a, nl4.MILLISECONDS);
    }

    @dza
    public String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public pag(long j) {
        this.a = j;
        long j2 = 1000;
        this.b = j * j2;
        this.c = j / j2;
    }
}
