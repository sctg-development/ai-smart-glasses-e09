package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class HashtableOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public HashtableOptions get(int i) {
            return get(new HashtableOptions(), i);
        }

        public HashtableOptions get(HashtableOptions hashtableOptions, int i) {
            return hashtableOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addKeyDtype(vr5 vr5Var, byte b) {
        vr5Var.addByte(1, b, 0);
    }

    public static void addTableId(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static void addValueDtype(vr5 vr5Var, byte b) {
        vr5Var.addByte(2, b, 0);
    }

    public static int createHashtableOptions(vr5 vr5Var, int i, byte b, byte b2) {
        vr5Var.startTable(3);
        addTableId(vr5Var, i);
        addValueDtype(vr5Var, b2);
        addKeyDtype(vr5Var, b);
        return endHashtableOptions(vr5Var);
    }

    public static int endHashtableOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static HashtableOptions getRootAsHashtableOptions(ByteBuffer byteBuffer) {
        return getRootAsHashtableOptions(byteBuffer, new HashtableOptions());
    }

    public static int pack(vr5 vr5Var, HashtableOptionsT hashtableOptionsT) {
        if (hashtableOptionsT == null) {
            return 0;
        }
        return createHashtableOptions(vr5Var, hashtableOptionsT.getTableId(), hashtableOptionsT.getKeyDtype(), hashtableOptionsT.getValueDtype());
    }

    public static void startHashtableOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public HashtableOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public byte keyDtype() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public int tableId() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public HashtableOptionsT unpack() {
        HashtableOptionsT hashtableOptionsT = new HashtableOptionsT();
        unpackTo(hashtableOptionsT);
        return hashtableOptionsT;
    }

    public void unpackTo(HashtableOptionsT hashtableOptionsT) {
        hashtableOptionsT.setTableId(tableId());
        hashtableOptionsT.setKeyDtype(keyDtype());
        hashtableOptionsT.setValueDtype(valueDtype());
    }

    public byte valueDtype() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public static HashtableOptions getRootAsHashtableOptions(ByteBuffer byteBuffer, HashtableOptions hashtableOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return hashtableOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
