package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class OperatorCode extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public OperatorCode get(int i) {
            return get(new OperatorCode(), i);
        }

        public OperatorCode get(OperatorCode operatorCode, int i) {
            return operatorCode.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBuiltinCode(vr5 vr5Var, int i) {
        vr5Var.addInt(3, i, 0);
    }

    public static void addCustomCode(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addDeprecatedBuiltinCode(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addVersion(vr5 vr5Var, int i) {
        vr5Var.addInt(2, i, 1);
    }

    public static int createOperatorCode(vr5 vr5Var, byte b, int i, int i2, int i3) {
        vr5Var.startTable(4);
        addBuiltinCode(vr5Var, i3);
        addVersion(vr5Var, i2);
        addCustomCode(vr5Var, i);
        addDeprecatedBuiltinCode(vr5Var, b);
        return endOperatorCode(vr5Var);
    }

    public static int endOperatorCode(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static OperatorCode getRootAsOperatorCode(ByteBuffer byteBuffer) {
        return getRootAsOperatorCode(byteBuffer, new OperatorCode());
    }

    public static int pack(vr5 vr5Var, OperatorCodeT operatorCodeT) {
        if (operatorCodeT == null) {
            return 0;
        }
        return createOperatorCode(vr5Var, operatorCodeT.getDeprecatedBuiltinCode(), operatorCodeT.getCustomCode() != null ? vr5Var.createString(operatorCodeT.getCustomCode()) : 0, operatorCodeT.getVersion(), operatorCodeT.getBuiltinCode());
    }

    public static void startOperatorCode(vr5 vr5Var) {
        vr5Var.startTable(4);
    }

    public OperatorCode __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int builtinCode() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public String customCode() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer customCodeAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer customCodeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public byte deprecatedBuiltinCode() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public OperatorCodeT unpack() {
        OperatorCodeT operatorCodeT = new OperatorCodeT();
        unpackTo(operatorCodeT);
        return operatorCodeT;
    }

    public void unpackTo(OperatorCodeT operatorCodeT) {
        operatorCodeT.setDeprecatedBuiltinCode(deprecatedBuiltinCode());
        operatorCodeT.setCustomCode(customCode());
        operatorCodeT.setVersion(version());
        operatorCodeT.setBuiltinCode(builtinCode());
    }

    public int version() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 1;
    }

    public static OperatorCode getRootAsOperatorCode(ByteBuffer byteBuffer, OperatorCode operatorCode) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return operatorCode.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
