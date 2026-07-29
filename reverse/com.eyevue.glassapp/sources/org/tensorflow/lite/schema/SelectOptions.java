package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SelectOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SelectOptions get(int i) {
            return get(new SelectOptions(), i);
        }

        public SelectOptions get(SelectOptions selectOptions, int i) {
            return selectOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSelectOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SelectOptions getRootAsSelectOptions(ByteBuffer byteBuffer) {
        return getRootAsSelectOptions(byteBuffer, new SelectOptions());
    }

    public static int pack(vr5 vr5Var, SelectOptionsT selectOptionsT) {
        if (selectOptionsT == null) {
            return 0;
        }
        startSelectOptions(vr5Var);
        return endSelectOptions(vr5Var);
    }

    public static void startSelectOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SelectOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SelectOptionsT unpack() {
        SelectOptionsT selectOptionsT = new SelectOptionsT();
        unpackTo(selectOptionsT);
        return selectOptionsT;
    }

    public void unpackTo(SelectOptionsT selectOptionsT) {
    }

    public static SelectOptions getRootAsSelectOptions(ByteBuffer byteBuffer, SelectOptions selectOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return selectOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
