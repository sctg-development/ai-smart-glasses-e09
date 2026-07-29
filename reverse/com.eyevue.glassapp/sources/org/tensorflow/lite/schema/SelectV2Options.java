package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SelectV2Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SelectV2Options get(int i) {
            return get(new SelectV2Options(), i);
        }

        public SelectV2Options get(SelectV2Options selectV2Options, int i) {
            return selectV2Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endSelectV2Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SelectV2Options getRootAsSelectV2Options(ByteBuffer byteBuffer) {
        return getRootAsSelectV2Options(byteBuffer, new SelectV2Options());
    }

    public static int pack(vr5 vr5Var, SelectV2OptionsT selectV2OptionsT) {
        if (selectV2OptionsT == null) {
            return 0;
        }
        startSelectV2Options(vr5Var);
        return endSelectV2Options(vr5Var);
    }

    public static void startSelectV2Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public SelectV2Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public SelectV2OptionsT unpack() {
        SelectV2OptionsT selectV2OptionsT = new SelectV2OptionsT();
        unpackTo(selectV2OptionsT);
        return selectV2OptionsT;
    }

    public void unpackTo(SelectV2OptionsT selectV2OptionsT) {
    }

    public static SelectV2Options getRootAsSelectV2Options(ByteBuffer byteBuffer, SelectV2Options selectV2Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return selectV2Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
