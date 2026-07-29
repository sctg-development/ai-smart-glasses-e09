package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class tnd extends nq6<tnd, b> implements und {
    private static final tnd DEFAULT_INSTANCE;
    public static final int HISTORY_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_FIELD_NUMBER = 3;
    private static volatile y0c<tnd> PARSER = null;
    public static final int PATTERN_FIELD_NUMBER = 2;
    public static final int PLURAL_FIELD_NUMBER = 5;
    public static final int SINGULAR_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int history_;
    private String type_ = "";
    private cx7.k<String> pattern_ = nq6.x();
    private String nameField_ = "";
    private String plural_ = "";
    private String singular_ = "";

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

    public static final class b extends nq6.b<tnd, b> implements und {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllPattern(Iterable<String> iterable) {
            e();
            ((tnd) this.b).addAllPattern(iterable);
            return this;
        }

        public b addPattern(String str) {
            e();
            ((tnd) this.b).addPattern(str);
            return this;
        }

        public b addPatternBytes(ui1 ui1Var) {
            e();
            ((tnd) this.b).addPatternBytes(ui1Var);
            return this;
        }

        public b clearHistory() {
            e();
            ((tnd) this.b).clearHistory();
            return this;
        }

        public b clearNameField() {
            e();
            ((tnd) this.b).clearNameField();
            return this;
        }

        public b clearPattern() {
            e();
            ((tnd) this.b).clearPattern();
            return this;
        }

        public b clearPlural() {
            e();
            ((tnd) this.b).clearPlural();
            return this;
        }

        public b clearSingular() {
            e();
            ((tnd) this.b).clearSingular();
            return this;
        }

        public b clearType() {
            e();
            ((tnd) this.b).clearType();
            return this;
        }

        @Override // defpackage.und
        public c getHistory() {
            return ((tnd) this.b).getHistory();
        }

        @Override // defpackage.und
        public int getHistoryValue() {
            return ((tnd) this.b).getHistoryValue();
        }

        @Override // defpackage.und
        public String getNameField() {
            return ((tnd) this.b).getNameField();
        }

        @Override // defpackage.und
        public ui1 getNameFieldBytes() {
            return ((tnd) this.b).getNameFieldBytes();
        }

        @Override // defpackage.und
        public String getPattern(int i) {
            return ((tnd) this.b).getPattern(i);
        }

        @Override // defpackage.und
        public ui1 getPatternBytes(int i) {
            return ((tnd) this.b).getPatternBytes(i);
        }

        @Override // defpackage.und
        public int getPatternCount() {
            return ((tnd) this.b).getPatternCount();
        }

        @Override // defpackage.und
        public List<String> getPatternList() {
            return Collections.unmodifiableList(((tnd) this.b).getPatternList());
        }

        @Override // defpackage.und
        public String getPlural() {
            return ((tnd) this.b).getPlural();
        }

        @Override // defpackage.und
        public ui1 getPluralBytes() {
            return ((tnd) this.b).getPluralBytes();
        }

        @Override // defpackage.und
        public String getSingular() {
            return ((tnd) this.b).getSingular();
        }

        @Override // defpackage.und
        public ui1 getSingularBytes() {
            return ((tnd) this.b).getSingularBytes();
        }

        @Override // defpackage.und
        public String getType() {
            return ((tnd) this.b).getType();
        }

        @Override // defpackage.und
        public ui1 getTypeBytes() {
            return ((tnd) this.b).getTypeBytes();
        }

        public b setHistory(c cVar) {
            e();
            ((tnd) this.b).setHistory(cVar);
            return this;
        }

        public b setHistoryValue(int i) {
            e();
            ((tnd) this.b).setHistoryValue(i);
            return this;
        }

        public b setNameField(String str) {
            e();
            ((tnd) this.b).setNameField(str);
            return this;
        }

        public b setNameFieldBytes(ui1 ui1Var) {
            e();
            ((tnd) this.b).setNameFieldBytes(ui1Var);
            return this;
        }

        public b setPattern(int i, String str) {
            e();
            ((tnd) this.b).setPattern(i, str);
            return this;
        }

        public b setPlural(String str) {
            e();
            ((tnd) this.b).setPlural(str);
            return this;
        }

        public b setPluralBytes(ui1 ui1Var) {
            e();
            ((tnd) this.b).setPluralBytes(ui1Var);
            return this;
        }

        public b setSingular(String str) {
            e();
            ((tnd) this.b).setSingular(str);
            return this;
        }

        public b setSingularBytes(ui1 ui1Var) {
            e();
            ((tnd) this.b).setSingularBytes(ui1Var);
            return this;
        }

        public b setType(String str) {
            e();
            ((tnd) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((tnd) this.b).setTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(tnd.DEFAULT_INSTANCE);
        }
    }

    public enum c implements cx7.d {
        HISTORY_UNSPECIFIED(0),
        ORIGINALLY_SINGLE_PATTERN(1),
        FUTURE_MULTI_PATTERN(2),
        UNRECOGNIZED(-1);

        public static final int C = 2;
        public static final cx7.e<c> F = new a();
        public static final int f = 0;
        public static final int m = 1;
        public final int a;

        public class a implements cx7.e<c> {
            @Override // cx7.e
            public c findValueByNumber(int i) {
                return c.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return c.forNumber(i) != null;
            }
        }

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return HISTORY_UNSPECIFIED;
            }
            if (i == 1) {
                return ORIGINALLY_SINGLE_PATTERN;
            }
            if (i != 2) {
                return null;
            }
            return FUTURE_MULTI_PATTERN;
        }

        public static cx7.e<c> internalGetValueMap() {
            return F;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        tnd tndVar = new tnd();
        DEFAULT_INSTANCE = tndVar;
        nq6.h0(tnd.class, tndVar);
    }

    private tnd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPattern(Iterable<String> iterable) {
        ensurePatternIsMutable();
        e3.b(iterable, this.pattern_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPattern(String str) {
        str.getClass();
        ensurePatternIsMutable();
        this.pattern_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPatternBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensurePatternIsMutable();
        this.pattern_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHistory() {
        this.history_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNameField() {
        this.nameField_ = getDefaultInstance().getNameField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPattern() {
        this.pattern_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlural() {
        this.plural_ = getDefaultInstance().getPlural();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSingular() {
        this.singular_ = getDefaultInstance().getSingular();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    private void ensurePatternIsMutable() {
        cx7.k<String> kVar = this.pattern_;
        if (kVar.isModifiable()) {
            return;
        }
        this.pattern_ = nq6.P(kVar);
    }

    public static tnd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static tnd parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tnd) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tnd parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tnd) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tnd> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHistory(c cVar) {
        this.history_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHistoryValue(int i) {
        this.history_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameField(String str) {
        str.getClass();
        this.nameField_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameFieldBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.nameField_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPattern(int i, String str) {
        str.getClass();
        ensurePatternIsMutable();
        this.pattern_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlural(String str) {
        str.getClass();
        this.plural_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPluralBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.plural_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSingular(String str) {
        str.getClass();
        this.singular_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSingularBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.singular_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.type_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.und
    public c getHistory() {
        c cVarForNumber = c.forNumber(this.history_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.und
    public int getHistoryValue() {
        return this.history_;
    }

    @Override // defpackage.und
    public String getNameField() {
        return this.nameField_;
    }

    @Override // defpackage.und
    public ui1 getNameFieldBytes() {
        return ui1.copyFromUtf8(this.nameField_);
    }

    @Override // defpackage.und
    public String getPattern(int i) {
        return this.pattern_.get(i);
    }

    @Override // defpackage.und
    public ui1 getPatternBytes(int i) {
        return ui1.copyFromUtf8(this.pattern_.get(i));
    }

    @Override // defpackage.und
    public int getPatternCount() {
        return this.pattern_.size();
    }

    @Override // defpackage.und
    public List<String> getPatternList() {
        return this.pattern_;
    }

    @Override // defpackage.und
    public String getPlural() {
        return this.plural_;
    }

    @Override // defpackage.und
    public ui1 getPluralBytes() {
        return ui1.copyFromUtf8(this.plural_);
    }

    @Override // defpackage.und
    public String getSingular() {
        return this.singular_;
    }

    @Override // defpackage.und
    public ui1 getSingularBytes() {
        return ui1.copyFromUtf8(this.singular_);
    }

    @Override // defpackage.und
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.und
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tnd();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003Ȉ\u0004\f\u0005Ȉ\u0006Ȉ", new Object[]{"type_", "pattern_", "nameField_", "history_", "plural_", "singular_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tnd> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tnd.class) {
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

    public static b newBuilder(tnd tndVar) {
        return DEFAULT_INSTANCE.o(tndVar);
    }

    public static tnd parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tnd) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tnd parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tnd) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tnd parseFrom(ui1 ui1Var) throws j18 {
        return (tnd) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static tnd parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tnd) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tnd parseFrom(byte[] bArr) throws j18 {
        return (tnd) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tnd parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tnd) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tnd parseFrom(InputStream inputStream) throws IOException {
        return (tnd) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tnd parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tnd) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tnd parseFrom(o42 o42Var) throws IOException {
        return (tnd) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tnd parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tnd) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
