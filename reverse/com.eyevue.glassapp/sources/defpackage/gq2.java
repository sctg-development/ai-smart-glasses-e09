package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class gq2 extends nq6<gq2, b> implements hq2 {
    public static final int ADVICES_FIELD_NUMBER = 5;
    public static final int CHANGE_TYPE_FIELD_NUMBER = 4;
    private static final gq2 DEFAULT_INSTANCE;
    public static final int ELEMENT_FIELD_NUMBER = 1;
    public static final int NEW_VALUE_FIELD_NUMBER = 3;
    public static final int OLD_VALUE_FIELD_NUMBER = 2;
    private static volatile y0c<gq2> PARSER;
    private int changeType_;
    private String element_ = "";
    private String oldValue_ = "";
    private String newValue_ = "";
    private cx7.k<gi> advices_ = nq6.x();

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

    public static final class b extends nq6.b<gq2, b> implements hq2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAdvices(gi giVar) {
            e();
            ((gq2) this.b).addAdvices(giVar);
            return this;
        }

        public b addAllAdvices(Iterable<? extends gi> iterable) {
            e();
            ((gq2) this.b).addAllAdvices(iterable);
            return this;
        }

        public b clearAdvices() {
            e();
            ((gq2) this.b).clearAdvices();
            return this;
        }

        public b clearChangeType() {
            e();
            ((gq2) this.b).clearChangeType();
            return this;
        }

        public b clearElement() {
            e();
            ((gq2) this.b).clearElement();
            return this;
        }

        public b clearNewValue() {
            e();
            ((gq2) this.b).clearNewValue();
            return this;
        }

        public b clearOldValue() {
            e();
            ((gq2) this.b).clearOldValue();
            return this;
        }

        @Override // defpackage.hq2
        public gi getAdvices(int i) {
            return ((gq2) this.b).getAdvices(i);
        }

        @Override // defpackage.hq2
        public int getAdvicesCount() {
            return ((gq2) this.b).getAdvicesCount();
        }

        @Override // defpackage.hq2
        public List<gi> getAdvicesList() {
            return Collections.unmodifiableList(((gq2) this.b).getAdvicesList());
        }

        @Override // defpackage.hq2
        public yr1 getChangeType() {
            return ((gq2) this.b).getChangeType();
        }

        @Override // defpackage.hq2
        public int getChangeTypeValue() {
            return ((gq2) this.b).getChangeTypeValue();
        }

        @Override // defpackage.hq2
        public String getElement() {
            return ((gq2) this.b).getElement();
        }

        @Override // defpackage.hq2
        public ui1 getElementBytes() {
            return ((gq2) this.b).getElementBytes();
        }

        @Override // defpackage.hq2
        public String getNewValue() {
            return ((gq2) this.b).getNewValue();
        }

        @Override // defpackage.hq2
        public ui1 getNewValueBytes() {
            return ((gq2) this.b).getNewValueBytes();
        }

        @Override // defpackage.hq2
        public String getOldValue() {
            return ((gq2) this.b).getOldValue();
        }

        @Override // defpackage.hq2
        public ui1 getOldValueBytes() {
            return ((gq2) this.b).getOldValueBytes();
        }

        public b removeAdvices(int i) {
            e();
            ((gq2) this.b).removeAdvices(i);
            return this;
        }

        public b setAdvices(int i, gi giVar) {
            e();
            ((gq2) this.b).setAdvices(i, giVar);
            return this;
        }

        public b setChangeType(yr1 yr1Var) {
            e();
            ((gq2) this.b).setChangeType(yr1Var);
            return this;
        }

        public b setChangeTypeValue(int i) {
            e();
            ((gq2) this.b).setChangeTypeValue(i);
            return this;
        }

        public b setElement(String str) {
            e();
            ((gq2) this.b).setElement(str);
            return this;
        }

        public b setElementBytes(ui1 ui1Var) {
            e();
            ((gq2) this.b).setElementBytes(ui1Var);
            return this;
        }

        public b setNewValue(String str) {
            e();
            ((gq2) this.b).setNewValue(str);
            return this;
        }

        public b setNewValueBytes(ui1 ui1Var) {
            e();
            ((gq2) this.b).setNewValueBytes(ui1Var);
            return this;
        }

        public b setOldValue(String str) {
            e();
            ((gq2) this.b).setOldValue(str);
            return this;
        }

        public b setOldValueBytes(ui1 ui1Var) {
            e();
            ((gq2) this.b).setOldValueBytes(ui1Var);
            return this;
        }

        private b() {
            super(gq2.DEFAULT_INSTANCE);
        }

        public b addAdvices(int i, gi giVar) {
            e();
            ((gq2) this.b).addAdvices(i, giVar);
            return this;
        }

        public b setAdvices(int i, gi.b bVar) {
            e();
            ((gq2) this.b).setAdvices(i, bVar.build());
            return this;
        }

        public b addAdvices(gi.b bVar) {
            e();
            ((gq2) this.b).addAdvices(bVar.build());
            return this;
        }

        public b addAdvices(int i, gi.b bVar) {
            e();
            ((gq2) this.b).addAdvices(i, bVar.build());
            return this;
        }
    }

    static {
        gq2 gq2Var = new gq2();
        DEFAULT_INSTANCE = gq2Var;
        nq6.h0(gq2.class, gq2Var);
    }

    private gq2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAdvices(gi giVar) {
        giVar.getClass();
        ensureAdvicesIsMutable();
        this.advices_.add(giVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAdvices(Iterable<? extends gi> iterable) {
        ensureAdvicesIsMutable();
        e3.b(iterable, this.advices_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAdvices() {
        this.advices_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChangeType() {
        this.changeType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearElement() {
        this.element_ = getDefaultInstance().getElement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewValue() {
        this.newValue_ = getDefaultInstance().getNewValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOldValue() {
        this.oldValue_ = getDefaultInstance().getOldValue();
    }

    private void ensureAdvicesIsMutable() {
        cx7.k<gi> kVar = this.advices_;
        if (kVar.isModifiable()) {
            return;
        }
        this.advices_ = nq6.P(kVar);
    }

    public static gq2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static gq2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (gq2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static gq2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (gq2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<gq2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAdvices(int i) {
        ensureAdvicesIsMutable();
        this.advices_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdvices(int i, gi giVar) {
        giVar.getClass();
        ensureAdvicesIsMutable();
        this.advices_.set(i, giVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeType(yr1 yr1Var) {
        this.changeType_ = yr1Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeTypeValue(int i) {
        this.changeType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElement(String str) {
        str.getClass();
        this.element_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElementBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.element_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewValue(String str) {
        str.getClass();
        this.newValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewValueBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.newValue_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOldValue(String str) {
        str.getClass();
        this.oldValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOldValueBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.oldValue_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.hq2
    public gi getAdvices(int i) {
        return this.advices_.get(i);
    }

    @Override // defpackage.hq2
    public int getAdvicesCount() {
        return this.advices_.size();
    }

    @Override // defpackage.hq2
    public List<gi> getAdvicesList() {
        return this.advices_;
    }

    public hi getAdvicesOrBuilder(int i) {
        return this.advices_.get(i);
    }

    public List<? extends hi> getAdvicesOrBuilderList() {
        return this.advices_;
    }

    @Override // defpackage.hq2
    public yr1 getChangeType() {
        yr1 yr1VarForNumber = yr1.forNumber(this.changeType_);
        return yr1VarForNumber == null ? yr1.UNRECOGNIZED : yr1VarForNumber;
    }

    @Override // defpackage.hq2
    public int getChangeTypeValue() {
        return this.changeType_;
    }

    @Override // defpackage.hq2
    public String getElement() {
        return this.element_;
    }

    @Override // defpackage.hq2
    public ui1 getElementBytes() {
        return ui1.copyFromUtf8(this.element_);
    }

    @Override // defpackage.hq2
    public String getNewValue() {
        return this.newValue_;
    }

    @Override // defpackage.hq2
    public ui1 getNewValueBytes() {
        return ui1.copyFromUtf8(this.newValue_);
    }

    @Override // defpackage.hq2
    public String getOldValue() {
        return this.oldValue_;
    }

    @Override // defpackage.hq2
    public ui1 getOldValueBytes() {
        return ui1.copyFromUtf8(this.oldValue_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new gq2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0005\u001b", new Object[]{"element_", "oldValue_", "newValue_", "changeType_", "advices_", gi.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<gq2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (gq2.class) {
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

    public static b newBuilder(gq2 gq2Var) {
        return DEFAULT_INSTANCE.o(gq2Var);
    }

    public static gq2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gq2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gq2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (gq2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static gq2 parseFrom(ui1 ui1Var) throws j18 {
        return (gq2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAdvices(int i, gi giVar) {
        giVar.getClass();
        ensureAdvicesIsMutable();
        this.advices_.add(i, giVar);
    }

    public static gq2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (gq2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static gq2 parseFrom(byte[] bArr) throws j18 {
        return (gq2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static gq2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (gq2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static gq2 parseFrom(InputStream inputStream) throws IOException {
        return (gq2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static gq2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (gq2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static gq2 parseFrom(o42 o42Var) throws IOException {
        return (gq2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static gq2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (gq2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
