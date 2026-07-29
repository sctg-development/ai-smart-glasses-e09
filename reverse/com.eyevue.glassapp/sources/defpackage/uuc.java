package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@zhe
public final class uuc {

    @dza
    public static final b Companion = new b(null);
    public final int a;

    @dza
    public final String b;

    @qz3(level = uz3.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements oq6<uuc> {

        @dza
        public static final a a;

        @dza
        private static final hhe descriptor;

        static {
            a aVar = new a();
            a = aVar;
            ojc ojcVar = new ojc("com.google.firebase.sessions.ProcessData", aVar, 2);
            ojcVar.addElement("pid", false);
            ojcVar.addElement("uuid", false);
            descriptor = ojcVar;
        }

        private a() {
        }

        @Override // defpackage.oq6
        @dza
        public final tc8<?>[] childSerializers() {
            return new tc8[]{uu7.a, vkf.a};
        }

        @Override // defpackage.t04
        @dza
        public final uuc deserialize(@dza vj3 vj3Var) {
            int iDecodeIntElement;
            String strDecodeStringElement;
            int i;
            t08.checkNotNullParameter(vj3Var, "decoder");
            hhe hheVar = descriptor;
            vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
            eie eieVar = null;
            if (vm2VarBeginStructure.decodeSequentially()) {
                iDecodeIntElement = vm2VarBeginStructure.decodeIntElement(hheVar, 0);
                strDecodeStringElement = vm2VarBeginStructure.decodeStringElement(hheVar, 1);
                i = 3;
            } else {
                boolean z = true;
                iDecodeIntElement = 0;
                int i2 = 0;
                String strDecodeStringElement2 = null;
                while (z) {
                    int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(hheVar);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        iDecodeIntElement = vm2VarBeginStructure.decodeIntElement(hheVar, 0);
                        i2 |= 1;
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new j2h(iDecodeElementIndex);
                        }
                        strDecodeStringElement2 = vm2VarBeginStructure.decodeStringElement(hheVar, 1);
                        i2 |= 2;
                    }
                }
                strDecodeStringElement = strDecodeStringElement2;
                i = i2;
            }
            vm2VarBeginStructure.endStructure(hheVar);
            return new uuc(i, iDecodeIntElement, strDecodeStringElement, eieVar);
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        @dza
        public final hhe getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.gie
        public final void serialize(@dza et4 et4Var, @dza uuc uucVar) {
            t08.checkNotNullParameter(et4Var, "encoder");
            t08.checkNotNullParameter(uucVar, "value");
            hhe hheVar = descriptor;
            ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
            uuc.write$Self$com_google_firebase_firebase_sessions(uucVar, ym2VarBeginStructure, hheVar);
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
        public final tc8<uuc> serializer() {
            return a.a;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ uuc(int i, int i2, String str, eie eieVar) {
        if (3 != (i & 3)) {
            jjc.throwMissingFieldException(i, 3, a.a.getDescriptor());
        }
        this.a = i2;
        this.b = str;
    }

    public static /* synthetic */ uuc copy$default(uuc uucVar, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = uucVar.a;
        }
        if ((i2 & 2) != 0) {
            str = uucVar.b;
        }
        return uucVar.copy(i, str);
    }

    @lb8
    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(uuc uucVar, ym2 ym2Var, hhe hheVar) {
        ym2Var.encodeIntElement(hheVar, 0, uucVar.a);
        ym2Var.encodeStringElement(hheVar, 1, uucVar.b);
    }

    public final int component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    @dza
    public final uuc copy(int i, @dza String str) {
        t08.checkNotNullParameter(str, "uuid");
        return new uuc(i, str);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uuc)) {
            return false;
        }
        uuc uucVar = (uuc) obj;
        return this.a == uucVar.a && t08.areEqual(this.b, uucVar.b);
    }

    public final int getPid() {
        return this.a;
    }

    @dza
    public final String getUuid() {
        return this.b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public uuc(int i, @dza String str) {
        t08.checkNotNullParameter(str, "uuid");
        this.a = i;
        this.b = str;
    }
}
