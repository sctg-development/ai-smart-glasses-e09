package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class uca<T> implements c7e<T> {
    public final lca a;
    public final l2h<?, ?> b;
    public final boolean c;
    public final u75<?> d;

    private uca(l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, lca defaultInstance) {
        this.b = unknownFieldSchema;
        this.c = extensionSchema.e(defaultInstance);
        this.d = extensionSchema;
        this.a = defaultInstance;
    }

    public static <T> uca<T> a(l2h<?, ?> unknownFieldSchema, u75<?> extensionSchema, lca defaultInstance) {
        return new uca<>(unknownFieldSchema, extensionSchema, defaultInstance);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(l2h<UT, UB> schema, T message) {
        return schema.i(schema.g(message));
    }

    private <UT, UB, ET extends bh5.c<ET>> void mergeFromHelper(l2h<UT, UB> unknownFieldSchema, u75<ET> extensionSchema, T message, c9d reader, q75 extensionRegistry) throws IOException {
        UB ubF = unknownFieldSchema.f(message);
        bh5<ET> bh5VarD = extensionSchema.d(message);
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!parseMessageSetItemOrUnknownField(reader, extensionRegistry, extensionSchema, bh5VarD, unknownFieldSchema, ubF)) {
                    return;
                }
            } finally {
                unknownFieldSchema.n(message, ubF);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends bh5.c<ET>> boolean parseMessageSetItemOrUnknownField(c9d reader, q75 extensionRegistry, u75<ET> extensionSchema, bh5<ET> extensions, l2h<UT, UB> unknownFieldSchema, UB unknownFields) throws IOException {
        int tag = reader.getTag();
        int uInt32 = 0;
        if (tag != jwh.q) {
            if (jwh.getTagWireType(tag) != 2) {
                return reader.skipField();
            }
            Object objB = extensionSchema.b(extensionRegistry, this.a, jwh.getTagFieldNumber(tag));
            if (objB == null) {
                return unknownFieldSchema.l(unknownFields, reader, 0);
            }
            extensionSchema.h(reader, objB, extensionRegistry, extensions);
            return true;
        }
        Object objB2 = null;
        vi1 bytes = null;
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == jwh.s) {
                uInt32 = reader.readUInt32();
                objB2 = extensionSchema.b(extensionRegistry, this.a, uInt32);
            } else if (tag2 == jwh.t) {
                if (objB2 != null) {
                    extensionSchema.h(reader, objB2, extensionRegistry, extensions);
                } else {
                    bytes = reader.readBytes();
                }
            } else if (!reader.skipField()) {
                break;
            }
        }
        if (reader.getTag() != jwh.r) {
            throw i18.b();
        }
        if (bytes != null) {
            if (objB2 != null) {
                extensionSchema.i(bytes, objB2, extensionRegistry, extensions);
            } else {
                unknownFieldSchema.d(unknownFields, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void writeUnknownFieldsHelper(l2h<UT, UB> unknownFieldSchema, T message, rzh writer) throws IOException {
        unknownFieldSchema.r(unknownFieldSchema.g(message), writer);
    }

    @Override // defpackage.c7e
    public boolean equals(T message, T other) {
        if (!this.b.g(message).equals(this.b.g(other))) {
            return false;
        }
        if (this.c) {
            return this.d.c(message).equals(this.d.c(other));
        }
        return true;
    }

    @Override // defpackage.c7e
    public int getSerializedSize(T message) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.b, message);
        return this.c ? unknownFieldsSerializedSize + this.d.c(message).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // defpackage.c7e
    public int hashCode(T message) {
        int iHashCode = this.b.g(message).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(message).hashCode() : iHashCode;
    }

    @Override // defpackage.c7e
    public final boolean isInitialized(T message) {
        return this.d.c(message).isInitialized();
    }

    @Override // defpackage.c7e
    public void makeImmutable(T message) {
        this.b.j(message);
        this.d.f(message);
    }

    @Override // defpackage.c7e
    public void mergeFrom(T message, T other) {
        q7e.G(this.b, message, other);
        if (this.c) {
            q7e.E(this.d, message, other);
        }
    }

    @Override // defpackage.c7e
    public T newInstance() {
        lca lcaVar = this.a;
        return lcaVar instanceof mq6 ? (T) ((mq6) lcaVar).Q() : (T) lcaVar.newBuilderForType().buildPartial();
    }

    @Override // defpackage.c7e
    public void writeTo(T message, rzh writer) throws IOException {
        for (T t : this.d.c(message)) {
            bh5.c cVar = (bh5.c) t.getKey();
            if (cVar.getLiteJavaType() != jwh.c.MESSAGE || cVar.isRepeated() || cVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t instanceof sk8.b) {
                writer.writeMessageSetItem(cVar.getNumber(), ((sk8.b) t).getField().toByteString());
            } else {
                writer.writeMessageSetItem(cVar.getNumber(), t.getValue());
            }
        }
        writeUnknownFieldsHelper(this.b, message, writer);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c7e
    public void mergeFrom(T message, byte[] data, int position, int limit, y50.b registers) throws IOException {
        mq6 mq6Var = (mq6) message;
        n2h n2hVarG = mq6Var.unknownFields;
        if (n2hVarG == n2h.getDefaultInstance()) {
            n2hVarG = n2h.g();
            mq6Var.unknownFields = n2hVarG;
        }
        bh5<mq6.g> bh5VarI0 = ((mq6.e) message).i0();
        mq6.h hVar = null;
        while (position < limit) {
            int I = y50.I(data, position, registers);
            int i = registers.a;
            if (i == jwh.q) {
                int i2 = 0;
                vi1 vi1Var = null;
                while (I < limit) {
                    I = y50.I(data, I, registers);
                    int i3 = registers.a;
                    int tagFieldNumber = jwh.getTagFieldNumber(i3);
                    int tagWireType = jwh.getTagWireType(i3);
                    if (tagFieldNumber != 2) {
                        if (tagFieldNumber == 3) {
                            if (hVar != null) {
                                I = y50.p(ezc.getInstance().schemaFor((Class) hVar.getMessageDefaultInstance().getClass()), data, I, limit, registers);
                                bh5VarI0.setField(hVar.d, registers.c);
                            } else if (tagWireType == 2) {
                                I = y50.b(data, I, registers);
                                vi1Var = (vi1) registers.c;
                            }
                        }
                        if (i3 == jwh.r) {
                            break;
                        } else {
                            I = y50.P(i3, data, I, limit, registers);
                        }
                    } else if (tagWireType == 0) {
                        I = y50.I(data, I, registers);
                        i2 = registers.a;
                        hVar = (mq6.h) this.d.b(registers.d, this.a, i2);
                    } else {
                        if (i3 == jwh.r) {
                            break;
                            break;
                        }
                        I = y50.P(i3, data, I, limit, registers);
                    }
                }
                if (vi1Var != null) {
                    n2hVarG.i(jwh.a(i2, 2), vi1Var);
                }
                position = I;
            } else if (jwh.getTagWireType(i) == 2) {
                mq6.h hVar2 = (mq6.h) this.d.b(registers.d, this.a, jwh.getTagFieldNumber(i));
                if (hVar2 != null) {
                    position = y50.p(ezc.getInstance().schemaFor((Class) hVar2.getMessageDefaultInstance().getClass()), data, I, limit, registers);
                    bh5VarI0.setField(hVar2.d, registers.c);
                } else {
                    position = y50.G(i, data, I, limit, n2hVarG, registers);
                }
                hVar = hVar2;
            } else {
                position = y50.P(i, data, I, limit, registers);
            }
        }
        if (position != limit) {
            throw i18.h();
        }
    }

    @Override // defpackage.c7e
    public void mergeFrom(T message, c9d reader, q75 extensionRegistry) throws IOException {
        mergeFromHelper(this.b, this.d, message, reader, extensionRegistry);
    }
}
