package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class uha extends nq6<uha, b> implements vha {
    private static final uha DEFAULT_INSTANCE;
    private static volatile y0c<uha> PARSER = null;
    public static final int SYSTEM_LABELS_FIELD_NUMBER = 1;
    public static final int USER_LABELS_FIELD_NUMBER = 2;
    private int bitField0_;
    private cnf systemLabels_;
    private lf9<String, String> userLabels_ = lf9.emptyMapField();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nq6.i.values().length];
            a = iArr;
            try {
                iArr[nq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[nq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[nq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[nq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[nq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends nq6.b<uha, b> implements vha {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearSystemLabels() {
            e();
            ((uha) this.b).clearSystemLabels();
            return this;
        }

        public b clearUserLabels() {
            e();
            ((uha) this.b).getMutableUserLabelsMap().clear();
            return this;
        }

        @Override // defpackage.vha
        public boolean containsUserLabels(String str) {
            str.getClass();
            return ((uha) this.b).getUserLabelsMap().containsKey(str);
        }

        @Override // defpackage.vha
        public cnf getSystemLabels() {
            return ((uha) this.b).getSystemLabels();
        }

        @Override // defpackage.vha
        @Deprecated
        public Map<String, String> getUserLabels() {
            return getUserLabelsMap();
        }

        @Override // defpackage.vha
        public int getUserLabelsCount() {
            return ((uha) this.b).getUserLabelsMap().size();
        }

        @Override // defpackage.vha
        public Map<String, String> getUserLabelsMap() {
            return Collections.unmodifiableMap(((uha) this.b).getUserLabelsMap());
        }

        @Override // defpackage.vha
        public String getUserLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> userLabelsMap = ((uha) this.b).getUserLabelsMap();
            return userLabelsMap.containsKey(str) ? userLabelsMap.get(str) : str2;
        }

        @Override // defpackage.vha
        public String getUserLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> userLabelsMap = ((uha) this.b).getUserLabelsMap();
            if (userLabelsMap.containsKey(str)) {
                return userLabelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.vha
        public boolean hasSystemLabels() {
            return ((uha) this.b).hasSystemLabels();
        }

        public b mergeSystemLabels(cnf cnfVar) {
            e();
            ((uha) this.b).mergeSystemLabels(cnfVar);
            return this;
        }

        public b putAllUserLabels(Map<String, String> map) {
            e();
            ((uha) this.b).getMutableUserLabelsMap().putAll(map);
            return this;
        }

        public b putUserLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((uha) this.b).getMutableUserLabelsMap().put(str, str2);
            return this;
        }

        public b removeUserLabels(String str) {
            str.getClass();
            e();
            ((uha) this.b).getMutableUserLabelsMap().remove(str);
            return this;
        }

        public b setSystemLabels(cnf cnfVar) {
            e();
            ((uha) this.b).setSystemLabels(cnfVar);
            return this;
        }

        private b() {
            super(uha.DEFAULT_INSTANCE);
        }

        public b setSystemLabels(cnf.b bVar) {
            e();
            ((uha) this.b).setSystemLabels(bVar.build());
            return this;
        }
    }

    public static final class c {
        public static final hf9<String, String> a;

        static {
            kwh.b bVar = kwh.b.L;
            a = hf9.newDefaultInstance(bVar, "", bVar, "");
        }

        private c() {
        }
    }

    static {
        uha uhaVar = new uha();
        DEFAULT_INSTANCE = uhaVar;
        nq6.h0(uha.class, uhaVar);
    }

    private uha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSystemLabels() {
        this.systemLabels_ = null;
        this.bitField0_ &= -2;
    }

    public static uha getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableUserLabelsMap() {
        return internalGetMutableUserLabels();
    }

    private lf9<String, String> internalGetMutableUserLabels() {
        if (!this.userLabels_.isMutable()) {
            this.userLabels_ = this.userLabels_.mutableCopy();
        }
        return this.userLabels_;
    }

    private lf9<String, String> internalGetUserLabels() {
        return this.userLabels_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSystemLabels(cnf cnfVar) {
        cnfVar.getClass();
        cnf cnfVar2 = this.systemLabels_;
        if (cnfVar2 == null || cnfVar2 == cnf.getDefaultInstance()) {
            this.systemLabels_ = cnfVar;
        } else {
            this.systemLabels_ = cnf.newBuilder(this.systemLabels_).mergeFrom(cnfVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static uha parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (uha) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static uha parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (uha) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<uha> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSystemLabels(cnf cnfVar) {
        cnfVar.getClass();
        this.systemLabels_ = cnfVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.vha
    public boolean containsUserLabels(String str) {
        str.getClass();
        return internalGetUserLabels().containsKey(str);
    }

    @Override // defpackage.vha
    public cnf getSystemLabels() {
        cnf cnfVar = this.systemLabels_;
        return cnfVar == null ? cnf.getDefaultInstance() : cnfVar;
    }

    @Override // defpackage.vha
    @Deprecated
    public Map<String, String> getUserLabels() {
        return getUserLabelsMap();
    }

    @Override // defpackage.vha
    public int getUserLabelsCount() {
        return internalGetUserLabels().size();
    }

    @Override // defpackage.vha
    public Map<String, String> getUserLabelsMap() {
        return Collections.unmodifiableMap(internalGetUserLabels());
    }

    @Override // defpackage.vha
    public String getUserLabelsOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetUserLabels = internalGetUserLabels();
        return lf9VarInternalGetUserLabels.containsKey(str) ? lf9VarInternalGetUserLabels.get(str) : str2;
    }

    @Override // defpackage.vha
    public String getUserLabelsOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetUserLabels = internalGetUserLabels();
        if (lf9VarInternalGetUserLabels.containsKey(str)) {
            return lf9VarInternalGetUserLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.vha
    public boolean hasSystemLabels() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new uha();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဉ\u0000\u00022", new Object[]{"bitField0_", "systemLabels_", "userLabels_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<uha> cVar = PARSER;
                if (cVar == null) {
                    synchronized (uha.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static b newBuilder(uha uhaVar) {
        return DEFAULT_INSTANCE.o(uhaVar);
    }

    public static uha parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (uha) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static uha parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (uha) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static uha parseFrom(ui1 ui1Var) throws j18 {
        return (uha) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static uha parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (uha) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static uha parseFrom(byte[] bArr) throws j18 {
        return (uha) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static uha parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (uha) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static uha parseFrom(InputStream inputStream) throws IOException {
        return (uha) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static uha parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (uha) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static uha parseFrom(o42 o42Var) throws IOException {
        return (uha) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static uha parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (uha) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
