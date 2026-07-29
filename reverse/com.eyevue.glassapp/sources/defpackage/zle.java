package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@zhe
public final class zle {

    @dza
    public static final b Companion = new b(null);

    @dza
    @cb8
    public static final tc8<Object>[] d = {null, null, new su8(vkf.a, uuc.a.a)};

    @dza
    public final cme a;

    @k1b
    public final pag b;

    @k1b
    public final Map<String, uuc> c;

    @qz3(level = uz3.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements oq6<zle> {

        @dza
        public static final a a;

        @dza
        private static final hhe descriptor;

        static {
            a aVar = new a();
            a = aVar;
            ojc ojcVar = new ojc("com.google.firebase.sessions.SessionData", aVar, 3);
            ojcVar.addElement("sessionDetails", false);
            ojcVar.addElement("backgroundTime", true);
            ojcVar.addElement("processDataMap", true);
            descriptor = ojcVar;
        }

        private a() {
        }

        @Override // defpackage.oq6
        @dza
        public final tc8<?>[] childSerializers() {
            return new tc8[]{cme.a.a, qf1.getNullable(pag.a.a), qf1.getNullable(zle.d[2])};
        }

        @Override // defpackage.t04
        @dza
        public final zle deserialize(@dza vj3 vj3Var) {
            int i;
            cme cmeVar;
            pag pagVar;
            Map map;
            t08.checkNotNullParameter(vj3Var, "decoder");
            hhe hheVar = descriptor;
            vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
            tc8[] tc8VarArr = zle.d;
            cme cmeVar2 = null;
            if (vm2VarBeginStructure.decodeSequentially()) {
                cme cmeVar3 = (cme) vm2VarBeginStructure.decodeSerializableElement(hheVar, 0, cme.a.a, null);
                pag pagVar2 = (pag) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 1, pag.a.a, null);
                map = (Map) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 2, tc8VarArr[2], null);
                cmeVar = cmeVar3;
                i = 7;
                pagVar = pagVar2;
            } else {
                boolean z = true;
                int i2 = 0;
                pag pagVar3 = null;
                Map map2 = null;
                while (z) {
                    int iDecodeElementIndex = vm2VarBeginStructure.decodeElementIndex(hheVar);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        cmeVar2 = (cme) vm2VarBeginStructure.decodeSerializableElement(hheVar, 0, cme.a.a, cmeVar2);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        pagVar3 = (pag) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 1, pag.a.a, pagVar3);
                        i2 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new j2h(iDecodeElementIndex);
                        }
                        map2 = (Map) vm2VarBeginStructure.decodeNullableSerializableElement(hheVar, 2, tc8VarArr[2], map2);
                        i2 |= 4;
                    }
                }
                i = i2;
                cmeVar = cmeVar2;
                pagVar = pagVar3;
                map = map2;
            }
            vm2VarBeginStructure.endStructure(hheVar);
            return new zle(i, cmeVar, pagVar, map, (eie) null);
        }

        @Override // defpackage.tc8, defpackage.gie, defpackage.t04
        @dza
        public final hhe getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.gie
        public final void serialize(@dza et4 et4Var, @dza zle zleVar) {
            t08.checkNotNullParameter(et4Var, "encoder");
            t08.checkNotNullParameter(zleVar, "value");
            hhe hheVar = descriptor;
            ym2 ym2VarBeginStructure = et4Var.beginStructure(hheVar);
            zle.write$Self$com_google_firebase_firebase_sessions(zleVar, ym2VarBeginStructure, hheVar);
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
        public final tc8<zle> serializer() {
            return a.a;
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }
    }

    public /* synthetic */ zle(int i, cme cmeVar, pag pagVar, Map map, eie eieVar) {
        if (1 != (i & 1)) {
            jjc.throwMissingFieldException(i, 1, a.a.getDescriptor());
        }
        this.a = cmeVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = pagVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ zle copy$default(zle zleVar, cme cmeVar, pag pagVar, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            cmeVar = zleVar.a;
        }
        if ((i & 2) != 0) {
            pagVar = zleVar.b;
        }
        if ((i & 4) != 0) {
            map = zleVar.c;
        }
        return zleVar.copy(cmeVar, pagVar, map);
    }

    @lb8
    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(zle zleVar, ym2 ym2Var, hhe hheVar) {
        tc8<Object>[] tc8VarArr = d;
        ym2Var.encodeSerializableElement(hheVar, 0, cme.a.a, zleVar.a);
        if (ym2Var.shouldEncodeElementDefault(hheVar, 1) || zleVar.b != null) {
            ym2Var.encodeNullableSerializableElement(hheVar, 1, pag.a.a, zleVar.b);
        }
        if (!ym2Var.shouldEncodeElementDefault(hheVar, 2) && zleVar.c == null) {
            return;
        }
        ym2Var.encodeNullableSerializableElement(hheVar, 2, tc8VarArr[2], zleVar.c);
    }

    @dza
    public final cme component1() {
        return this.a;
    }

    @k1b
    public final pag component2() {
        return this.b;
    }

    @k1b
    public final Map<String, uuc> component3() {
        return this.c;
    }

    @dza
    public final zle copy(@dza cme cmeVar, @k1b pag pagVar, @k1b Map<String, uuc> map) {
        t08.checkNotNullParameter(cmeVar, "sessionDetails");
        return new zle(cmeVar, pagVar, map);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zle)) {
            return false;
        }
        zle zleVar = (zle) obj;
        return t08.areEqual(this.a, zleVar.a) && t08.areEqual(this.b, zleVar.b) && t08.areEqual(this.c, zleVar.c);
    }

    @k1b
    public final pag getBackgroundTime() {
        return this.b;
    }

    @k1b
    public final Map<String, uuc> getProcessDataMap() {
        return this.c;
    }

    @dza
    public final cme getSessionDetails() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        pag pagVar = this.b;
        int iHashCode2 = (iHashCode + (pagVar == null ? 0 : pagVar.hashCode())) * 31;
        Map<String, uuc> map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public zle(@dza cme cmeVar, @k1b pag pagVar, @k1b Map<String, uuc> map) {
        t08.checkNotNullParameter(cmeVar, "sessionDetails");
        this.a = cmeVar;
        this.b = pagVar;
        this.c = map;
    }

    public /* synthetic */ zle(cme cmeVar, pag pagVar, Map map, int i, oo3 oo3Var) {
        this(cmeVar, (i & 2) != 0 ? null : pagVar, (i & 4) != 0 ? null : map);
    }
}
