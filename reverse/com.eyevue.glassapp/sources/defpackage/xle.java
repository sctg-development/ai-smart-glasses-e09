package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@zhe
public final class xle {

    @dza
    public static final b Companion = new b(null);

    @k1b
    public final Boolean a;

    @k1b
    public final Double b;

    @k1b
    public final Integer c;

    @k1b
    public final Integer d;

    @k1b
    public final Long e;

    @qz3(level = uz3.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements oq6<xle> {

        @dza
        public static final a a;

        @dza
        private static final hhe descriptor;

        static {
            a aVar = new a();
            a = aVar;
            ojc ojcVar = new ojc("com.google.firebase.sessions.settings.SessionConfigs", aVar, 5);
            ojcVar.addElement("sessionsEnabled", false);
            ojcVar.addElement("sessionSamplingRate", false);
            ojcVar.addElement("sessionTimeoutSeconds", false);
            ojcVar.addElement("cacheDurationSeconds", false);
            ojcVar.addElement("cacheUpdatedTimeSeconds", false);
            descriptor = ojcVar;
        }

        private a() {
        }

        @Override // defpackage.oq6
        @dza
        public final tc8<?>[] childSerializers() {
            tc8<?> nullable = qf1.getNullable(f91.a);
            tc8<?> nullable2 = qf1.getNullable(nd4.a);
            uu7 uu7Var = uu7.a;
            return new tc8[]{nullable, nullable2, qf1.getNullable(uu7Var), qf1.getNullable(uu7Var), qf1.getNullable(n89.a)};
        }

        @Override // defpackage.t04
        @dza
        public final xle deserialize(@dza vj3 vj3Var) {
            int i;
            Boolean bool;
            Double d;
            Integer num;
            Integer num2;
            Long l;
            t08.checkNotNullParameter(vj3Var, "decoder");
            hhe hheVar = descriptor;
            vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
            Boolean bool2 = null;
            if (vm2VarBeginStructure.decodeSequentially()) {
                Boolean bool3 = (Boolean) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 0, f91.a, null);
                Double d2 = (Double) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 1, nd4.a, null);
                uu7 uu7Var = uu7.a;
                Integer num3 = (Integer) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 2, uu7Var, null);
                bool = bool3;
                num2 = (Integer) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 3, uu7Var, null);
                l = (Long) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 4, n89.a, null);
                num = num3;
                d = d2;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                Double d3 = null;
                Integer num4 = null;
                Integer num5 = null;
                Long l2 = null;
                while (z) {
                    int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(hheVar);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        bool2 = (Boolean) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 0, f91.a, bool2);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        d3 = (Double) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 1, nd4.a, d3);
                        i2 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        num4 = (Integer) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 2, uu7.a, num4);
                        i2 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        num5 = (Integer) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 3, uu7.a, num5);
                        i2 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new j2h(iDecodeElementIndex);
                        }
                        l2 = (Long) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 4, n89.a, l2);
                        i2 |= 16;
                    }
                }
                i = i2;
                bool = bool2;
                d = d3;
                num = num4;
                num2 = num5;
                l = l2;
            }
            vm2VarBeginStructure.endStructure(hheVar);
            return new xle(i, bool, d, num, num2, l, null);
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        @dza
        public final hhe getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.gie
        public final void serialize(@dza et4 et4Var, @dza xle xleVar) {
            t08.checkNotNullParameter(et4Var, "encoder");
            t08.checkNotNullParameter(xleVar, "value");
            hhe hheVar = descriptor;
            ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
            xle.write$Self$com_google_firebase_firebase_sessions(xleVar, ym2VarBeginStructure, hheVar);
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
        public final tc8<xle> serializer() {
            return a.a;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ xle(int i, Boolean bool, Double d, Integer num, Integer num2, Long l, eie eieVar) {
        if (31 != (i & 31)) {
            jjc.throwMissingFieldException(i, 31, a.a.getDescriptor());
        }
        this.a = bool;
        this.b = d;
        this.c = num;
        this.d = num2;
        this.e = l;
    }

    public static /* synthetic */ xle copy$default(xle xleVar, Boolean bool, Double d, Integer num, Integer num2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = xleVar.a;
        }
        if ((i & 2) != 0) {
            d = xleVar.b;
        }
        Double d2 = d;
        if ((i & 4) != 0) {
            num = xleVar.c;
        }
        Integer num3 = num;
        if ((i & 8) != 0) {
            num2 = xleVar.d;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            l = xleVar.e;
        }
        return xleVar.copy(bool, d2, num3, num4, l);
    }

    @lb8
    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(xle xleVar, ym2 ym2Var, hhe hheVar) {
        ym2Var.encodeNullableSerializableElement(hheVar, 0, f91.a, xleVar.a);
        ym2Var.encodeNullableSerializableElement(hheVar, 1, nd4.a, xleVar.b);
        uu7 uu7Var = uu7.a;
        ym2Var.encodeNullableSerializableElement(hheVar, 2, uu7Var, xleVar.c);
        ym2Var.encodeNullableSerializableElement(hheVar, 3, uu7Var, xleVar.d);
        ym2Var.encodeNullableSerializableElement(hheVar, 4, n89.a, xleVar.e);
    }

    @k1b
    public final Boolean component1() {
        return this.a;
    }

    @k1b
    public final Double component2() {
        return this.b;
    }

    @k1b
    public final Integer component3() {
        return this.c;
    }

    @k1b
    public final Integer component4() {
        return this.d;
    }

    @k1b
    public final Long component5() {
        return this.e;
    }

    @dza
    public final xle copy(@k1b Boolean bool, @k1b Double d, @k1b Integer num, @k1b Integer num2, @k1b Long l) {
        return new xle(bool, d, num, num2, l);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xle)) {
            return false;
        }
        xle xleVar = (xle) obj;
        return t08.areEqual(this.a, xleVar.a) && t08.areEqual((Object) this.b, (Object) xleVar.b) && t08.areEqual(this.c, xleVar.c) && t08.areEqual(this.d, xleVar.d) && t08.areEqual(this.e, xleVar.e);
    }

    @k1b
    public final Integer getCacheDurationSeconds() {
        return this.d;
    }

    @k1b
    public final Long getCacheUpdatedTimeSeconds() {
        return this.e;
    }

    @k1b
    public final Double getSessionSamplingRate() {
        return this.b;
    }

    @k1b
    public final Integer getSessionTimeoutSeconds() {
        return this.c;
    }

    @k1b
    public final Boolean getSessionsEnabled() {
        return this.a;
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.a + ", sessionSamplingRate=" + this.b + ", sessionTimeoutSeconds=" + this.c + ", cacheDurationSeconds=" + this.d + ", cacheUpdatedTimeSeconds=" + this.e + ')';
    }

    public xle(@k1b Boolean bool, @k1b Double d, @k1b Integer num, @k1b Integer num2, @k1b Long l) {
        this.a = bool;
        this.b = d;
        this.c = num;
        this.d = num2;
        this.e = l;
    }
}
