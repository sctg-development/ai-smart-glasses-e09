package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AddNOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AddNOptions get(int i) {
            return get(new AddNOptions(), i);
        }

        public AddNOptions get(AddNOptions addNOptions, int i) {
            return addNOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endAddNOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AddNOptions getRootAsAddNOptions(ByteBuffer byteBuffer) {
        return getRootAsAddNOptions(byteBuffer, new AddNOptions());
    }

    public static int pack(vr5 vr5Var, AddNOptionsT addNOptionsT) {
        if (addNOptionsT == null) {
            return 0;
        }
        startAddNOptions(vr5Var);
        return endAddNOptions(vr5Var);
    }

    public static void startAddNOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public AddNOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AddNOptionsT unpack() {
        AddNOptionsT addNOptionsT = new AddNOptionsT();
        unpackTo(addNOptionsT);
        return addNOptionsT;
    }

    public void unpackTo(AddNOptionsT addNOptionsT) {
    }

    public static AddNOptions getRootAsAddNOptions(ByteBuffer byteBuffer, AddNOptions addNOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return addNOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
