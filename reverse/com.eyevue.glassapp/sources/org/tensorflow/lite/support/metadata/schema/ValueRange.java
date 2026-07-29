package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class ValueRange extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public ValueRange get(int i) {
            return get(new ValueRange(), i);
        }

        public ValueRange get(ValueRange valueRange, int i) {
            return valueRange.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addMax(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addMin(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createValueRange(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addMax(vr5Var, i2);
        addMin(vr5Var, i);
        return endValueRange(vr5Var);
    }

    public static int endValueRange(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static ValueRange getRootAsValueRange(ByteBuffer byteBuffer) {
        return getRootAsValueRange(byteBuffer, new ValueRange());
    }

    public static int pack(vr5 vr5Var, ValueRangeT valueRangeT) {
        if (valueRangeT == null) {
            return 0;
        }
        return createValueRange(vr5Var, valueRangeT.getMin(), valueRangeT.getMax());
    }

    public static void startValueRange(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public ValueRange __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int max() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int min() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public ValueRangeT unpack() {
        ValueRangeT valueRangeT = new ValueRangeT();
        unpackTo(valueRangeT);
        return valueRangeT;
    }

    public void unpackTo(ValueRangeT valueRangeT) {
        valueRangeT.setMin(min());
        valueRangeT.setMax(max());
    }

    public static ValueRange getRootAsValueRange(ByteBuffer byteBuffer, ValueRange valueRange) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return valueRange.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
