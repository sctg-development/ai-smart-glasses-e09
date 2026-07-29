package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AssociatedFile extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AssociatedFile get(int i) {
            return get(new AssociatedFile(), i);
        }

        public AssociatedFile get(AssociatedFile associatedFile, int i) {
            return associatedFile.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addDescription(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addLocale(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addType(vr5 vr5Var, byte b) {
        vr5Var.addByte(2, b, 0);
    }

    public static void addVersion(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static int createAssociatedFile(vr5 vr5Var, int i, int i2, byte b, int i3, int i4) {
        vr5Var.startTable(5);
        addVersion(vr5Var, i4);
        addLocale(vr5Var, i3);
        addDescription(vr5Var, i2);
        addName(vr5Var, i);
        addType(vr5Var, b);
        return endAssociatedFile(vr5Var);
    }

    public static int endAssociatedFile(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AssociatedFile getRootAsAssociatedFile(ByteBuffer byteBuffer) {
        return getRootAsAssociatedFile(byteBuffer, new AssociatedFile());
    }

    public static int pack(vr5 vr5Var, AssociatedFileT associatedFileT) {
        if (associatedFileT == null) {
            return 0;
        }
        return createAssociatedFile(vr5Var, associatedFileT.getName() == null ? 0 : vr5Var.createString(associatedFileT.getName()), associatedFileT.getDescription() == null ? 0 : vr5Var.createString(associatedFileT.getDescription()), associatedFileT.getType(), associatedFileT.getLocale() == null ? 0 : vr5Var.createString(associatedFileT.getLocale()), associatedFileT.getVersion() != null ? vr5Var.createString(associatedFileT.getVersion()) : 0);
    }

    public static void startAssociatedFile(vr5 vr5Var) {
        vr5Var.startTable(5);
    }

    public AssociatedFile __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public String description() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer descriptionAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer descriptionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public String locale() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer localeAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer localeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 1);
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public byte type() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public AssociatedFileT unpack() {
        AssociatedFileT associatedFileT = new AssociatedFileT();
        unpackTo(associatedFileT);
        return associatedFileT;
    }

    public void unpackTo(AssociatedFileT associatedFileT) {
        associatedFileT.setName(name());
        associatedFileT.setDescription(description());
        associatedFileT.setType(type());
        associatedFileT.setLocale(locale());
        associatedFileT.setVersion(version());
    }

    public String version() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer versionAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer versionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public static AssociatedFile getRootAsAssociatedFile(ByteBuffer byteBuffer, AssociatedFile associatedFile) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return associatedFile.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
