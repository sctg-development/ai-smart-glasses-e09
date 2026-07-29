package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@zhe
public final class cme {

    @dza
    public static final b Companion = new b(null);

    @dza
    public final String a;

    @dza
    public final String b;
    public final int c;
    public final long d;

    @qz3(level = uz3.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements oq6<cme> {

        @dza
        public static final a a;

        @dza
        private static final hhe descriptor;

        static {
            a aVar = new a();
            a = aVar;
            ojc ojcVar = new ojc("com.google.firebase.sessions.SessionDetails", aVar, 4);
            ojcVar.addElement("sessionId", false);
            ojcVar.addElement("firstSessionId", false);
            ojcVar.addElement("sessionIndex", false);
            ojcVar.addElement("sessionStartTimestampUs", false);
            descriptor = ojcVar;
        }

        private a() {
        }

        @Override // defpackage.oq6
        @dza
        public final tc8<?>[] childSerializers() {
            vkf vkfVar = vkf.a;
            return new tc8[]{vkfVar, vkfVar, uu7.a, n89.a};
        }

        @Override // defpackage.t04
        @dza
        public final cme deserialize(@dza vj3 vj3Var) {
            String str;
            int i;
            int iDecodeIntElement;
            String str2;
            long jDecodeLongElement;
            t08.checkNotNullParameter(vj3Var, "decoder");
            hhe hheVar = descriptor;
            vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
            if (vm2VarBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = vm2VarBeginStructure.decodeStringElement(hheVar, 0);
                String strDecodeStringElement2 = vm2VarBeginStructure.decodeStringElement(hheVar, 1);
                str = strDecodeStringElement;
                i = 15;
                iDecodeIntElement = vm2VarBeginStructure.decodeIntElement(hheVar, 2);
                str2 = strDecodeStringElement2;
                jDecodeLongElement = vm2VarBeginStructure.decodeLongElement(hheVar, 3);
            } else {
                String strDecodeStringElement3 = null;
                String strDecodeStringElement4 = null;
                boolean z = true;
                long jDecodeLongElement2 = 0;
                int i2 = 0;
                int iDecodeIntElement2 = 0;
                while (z) {
                    int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(hheVar);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        strDecodeStringElement3 = vm2VarBeginStructure.decodeStringElement(hheVar, 0);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        strDecodeStringElement4 = vm2VarBeginStructure.decodeStringElement(hheVar, 1);
                        i2 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        iDecodeIntElement2 = vm2VarBeginStructure.decodeIntElement(hheVar, 2);
                        i2 |= 4;
                    } else {
                        if (iDecodeElementIndex != 3) {
                            throw new j2h(iDecodeElementIndex);
                        }
                        jDecodeLongElement2 = vm2VarBeginStructure.decodeLongElement(hheVar, 3);
                        i2 |= 8;
                    }
                }
                str = strDecodeStringElement3;
                i = i2;
                iDecodeIntElement = iDecodeIntElement2;
                str2 = strDecodeStringElement4;
                jDecodeLongElement = jDecodeLongElement2;
            }
            vm2VarBeginStructure.endStructure(hheVar);
            return new cme(i, str, str2, iDecodeIntElement, jDecodeLongElement, null);
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        @dza
        public final hhe getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.gie
        public final void serialize(@dza et4 et4Var, @dza cme cmeVar) {
            t08.checkNotNullParameter(et4Var, "encoder");
            t08.checkNotNullParameter(cmeVar, "value");
            hhe hheVar = descriptor;
            ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
            cme.write$Self$com_google_firebase_firebase_sessions(cmeVar, ym2VarBeginStructure, hheVar);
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
        public final tc8<cme> serializer() {
            return a.a;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ cme(int i, String str, String str2, int i2, long j, eie eieVar) {
        if (15 != (i & 15)) {
            jjc.throwMissingFieldException(i, 15, a.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public static /* synthetic */ cme copy$default(cme cmeVar, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cmeVar.a;
        }
        if ((i2 & 2) != 0) {
            str2 = cmeVar.b;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = cmeVar.c;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = cmeVar.d;
        }
        return cmeVar.copy(str, str3, i3, j);
    }

    @lb8
    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(cme cmeVar, ym2 ym2Var, hhe hheVar) {
        ym2Var.encodeStringElement(hheVar, 0, cmeVar.a);
        ym2Var.encodeStringElement(hheVar, 1, cmeVar.b);
        ym2Var.encodeIntElement(hheVar, 2, cmeVar.c);
        ym2Var.encodeLongElement(hheVar, 3, cmeVar.d);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final long component4() {
        return this.d;
    }

    @dza
    public final cme copy(@dza String str, @dza String str2, int i, long j) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(str2, "firstSessionId");
        return new cme(str, str2, i, j);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cme)) {
            return false;
        }
        cme cmeVar = (cme) obj;
        return t08.areEqual(this.a, cmeVar.a) && t08.areEqual(this.b, cmeVar.b) && this.c == cmeVar.c && this.d == cmeVar.d;
    }

    @dza
    public final String getFirstSessionId() {
        return this.b;
    }

    @dza
    public final String getSessionId() {
        return this.a;
    }

    public final int getSessionIndex() {
        return this.c;
    }

    public final long getSessionStartTimestampUs() {
        return this.d;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + Long.hashCode(this.d);
    }

    @dza
    public String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public cme(@dza String str, @dza String str2, int i, long j) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(str2, "firstSessionId");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
