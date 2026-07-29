package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class tca<T> implements b7e<T> {
    public final mca a;
    public final k2h<?, ?> b;
    public final boolean c;
    public final t75<?> d;

    private tca(k2h<?, ?> unknownFieldSchema, t75<?> extensionSchema, mca defaultInstance) {
        this.b = unknownFieldSchema;
        this.c = extensionSchema.e(defaultInstance);
        this.d = extensionSchema;
        this.a = defaultInstance;
    }

    public static <T> tca<T> a(k2h<?, ?> unknownFieldSchema, t75<?> extensionSchema, mca defaultInstance) {
        return new tca<>(unknownFieldSchema, extensionSchema, defaultInstance);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(k2h<UT, UB> schema, T message) {
        return schema.i(schema.g(message));
    }

    private <UT, UB, ET extends ch5.c<ET>> void mergeFromHelper(k2h<UT, UB> unknownFieldSchema, t75<ET> extensionSchema, T message, b9d reader, r75 extensionRegistry) throws IOException {
        UB ubF = unknownFieldSchema.f(message);
        ch5<ET> ch5VarD = extensionSchema.d(message);
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!parseMessageSetItemOrUnknownField(reader, extensionRegistry, extensionSchema, ch5VarD, unknownFieldSchema, ubF)) {
                    return;
                }
            } finally {
                unknownFieldSchema.n(message, ubF);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends ch5.c<ET>> boolean parseMessageSetItemOrUnknownField(b9d reader, r75 extensionRegistry, t75<ET> extensionSchema, ch5<ET> extensions, k2h<UT, UB> unknownFieldSchema, UB unknownFields) throws IOException {
        int tag = reader.getTag();
        int uInt32 = 0;
        if (tag != kwh.q) {
            if (kwh.getTagWireType(tag) != 2) {
                return reader.skipField();
            }
            Object objB = extensionSchema.b(extensionRegistry, this.a, kwh.getTagFieldNumber(tag));
            if (objB == null) {
                return unknownFieldSchema.l(unknownFields, reader, 0);
            }
            extensionSchema.h(reader, objB, extensionRegistry, extensions);
            return true;
        }
        Object objB2 = null;
        ui1 bytes = null;
        while (reader.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == kwh.s) {
                uInt32 = reader.readUInt32();
                objB2 = extensionSchema.b(extensionRegistry, this.a, uInt32);
            } else if (tag2 == kwh.t) {
                if (objB2 != null) {
                    extensionSchema.h(reader, objB2, extensionRegistry, extensions);
                } else {
                    bytes = reader.readBytes();
                }
            } else if (!reader.skipField()) {
                break;
            }
        }
        if (reader.getTag() != kwh.r) {
            throw j18.b();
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

    private <UT, UB> void writeUnknownFieldsHelper(k2h<UT, UB> unknownFieldSchema, T message, szh writer) throws IOException {
        unknownFieldSchema.r(unknownFieldSchema.g(message), writer);
    }

    @Override // defpackage.b7e
    public boolean equals(T message, T other) {
        if (!this.b.g(message).equals(this.b.g(other))) {
            return false;
        }
        if (this.c) {
            return this.d.c(message).equals(this.d.c(other));
        }
        return true;
    }

    @Override // defpackage.b7e
    public int getSerializedSize(T message) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.b, message);
        return this.c ? unknownFieldsSerializedSize + this.d.c(message).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // defpackage.b7e
    public int hashCode(T message) {
        int iHashCode = this.b.g(message).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(message).hashCode() : iHashCode;
    }

    @Override // defpackage.b7e
    public final boolean isInitialized(T message) {
        return this.d.c(message).isInitialized();
    }

    @Override // defpackage.b7e
    public void makeImmutable(T message) {
        this.b.j(message);
        this.d.f(message);
    }

    @Override // defpackage.b7e
    public void mergeFrom(T message, T other) {
        p7e.G(this.b, message, other);
        if (this.c) {
            p7e.E(this.d, message, other);
        }
    }

    @Override // defpackage.b7e
    public T newInstance() {
        mca mcaVar = this.a;
        return mcaVar instanceof nq6 ? (T) ((nq6) mcaVar).R() : (T) mcaVar.newBuilderForType().buildPartial();
    }

    @Override // defpackage.b7e
    public void writeTo(T message, szh writer) throws IOException {
        for (T t : this.d.c(message)) {
            ch5.c cVar = (ch5.c) t.getKey();
            if (cVar.getLiteJavaType() != kwh.c.MESSAGE || cVar.isRepeated() || cVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t instanceof tk8.b) {
                writer.writeMessageSetItem(cVar.getNumber(), ((tk8.b) t).getField().toByteString());
            } else {
                writer.writeMessageSetItem(cVar.getNumber(), t.getValue());
            }
        }
        writeUnknownFieldsHelper(this.b, message, writer);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b7e
    public void mergeFrom(T message, byte[] data, int position, int limit, z50.b registers) throws IOException {
        nq6 nq6Var = (nq6) message;
        m2h m2hVarG = nq6Var.unknownFields;
        if (m2hVarG == m2h.getDefaultInstance()) {
            m2hVarG = m2h.g();
            nq6Var.unknownFields = m2hVarG;
        }
        ch5<nq6.g> ch5VarJ0 = ((nq6.e) message).j0();
        nq6.h hVar = null;
        while (position < limit) {
            int I = z50.I(data, position, registers);
            int i = registers.a;
            if (i == kwh.q) {
                int i2 = 0;
                ui1 ui1Var = null;
                while (I < limit) {
                    I = z50.I(data, I, registers);
                    int i3 = registers.a;
                    int tagFieldNumber = kwh.getTagFieldNumber(i3);
                    int tagWireType = kwh.getTagWireType(i3);
                    if (tagFieldNumber != 2) {
                        if (tagFieldNumber == 3) {
                            if (hVar != null) {
                                I = z50.p(dzc.getInstance().schemaFor((Class) hVar.getMessageDefaultInstance().getClass()), data, I, limit, registers);
                                ch5VarJ0.setField(hVar.d, registers.c);
                            } else if (tagWireType == 2) {
                                I = z50.b(data, I, registers);
                                ui1Var = (ui1) registers.c;
                            }
                        }
                        if (i3 == kwh.r) {
                            break;
                        } else {
                            I = z50.P(i3, data, I, limit, registers);
                        }
                    } else if (tagWireType == 0) {
                        I = z50.I(data, I, registers);
                        i2 = registers.a;
                        hVar = (nq6.h) this.d.b(registers.d, this.a, i2);
                    } else {
                        if (i3 == kwh.r) {
                            break;
                            break;
                        }
                        I = z50.P(i3, data, I, limit, registers);
                    }
                }
                if (ui1Var != null) {
                    m2hVarG.i(kwh.a(i2, 2), ui1Var);
                }
                position = I;
            } else if (kwh.getTagWireType(i) == 2) {
                nq6.h hVar2 = (nq6.h) this.d.b(registers.d, this.a, kwh.getTagFieldNumber(i));
                if (hVar2 != null) {
                    position = z50.p(dzc.getInstance().schemaFor((Class) hVar2.getMessageDefaultInstance().getClass()), data, I, limit, registers);
                    ch5VarJ0.setField(hVar2.d, registers.c);
                } else {
                    position = z50.G(i, data, I, limit, m2hVarG, registers);
                }
                hVar = hVar2;
            } else {
                position = z50.P(i, data, I, limit, registers);
            }
        }
        if (position != limit) {
            throw j18.h();
        }
    }

    @Override // defpackage.b7e
    public void mergeFrom(T message, b9d reader, r75 extensionRegistry) throws IOException {
        mergeFromHelper(this.b, this.d, message, reader, extensionRegistry);
    }
}
