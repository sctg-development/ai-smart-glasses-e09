package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicUpdateSliceOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public DynamicUpdateSliceOptions get(int i) {
            return get(new DynamicUpdateSliceOptions(), i);
        }

        public DynamicUpdateSliceOptions get(DynamicUpdateSliceOptions dynamicUpdateSliceOptions, int i) {
            return dynamicUpdateSliceOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endDynamicUpdateSliceOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static DynamicUpdateSliceOptions getRootAsDynamicUpdateSliceOptions(ByteBuffer byteBuffer) {
        return getRootAsDynamicUpdateSliceOptions(byteBuffer, new DynamicUpdateSliceOptions());
    }

    public static int pack(vr5 vr5Var, DynamicUpdateSliceOptionsT dynamicUpdateSliceOptionsT) {
        if (dynamicUpdateSliceOptionsT == null) {
            return 0;
        }
        startDynamicUpdateSliceOptions(vr5Var);
        return endDynamicUpdateSliceOptions(vr5Var);
    }

    public static void startDynamicUpdateSliceOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public DynamicUpdateSliceOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public DynamicUpdateSliceOptionsT unpack() {
        DynamicUpdateSliceOptionsT dynamicUpdateSliceOptionsT = new DynamicUpdateSliceOptionsT();
        unpackTo(dynamicUpdateSliceOptionsT);
        return dynamicUpdateSliceOptionsT;
    }

    public void unpackTo(DynamicUpdateSliceOptionsT dynamicUpdateSliceOptionsT) {
    }

    public static DynamicUpdateSliceOptions getRootAsDynamicUpdateSliceOptions(ByteBuffer byteBuffer, DynamicUpdateSliceOptions dynamicUpdateSliceOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return dynamicUpdateSliceOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
