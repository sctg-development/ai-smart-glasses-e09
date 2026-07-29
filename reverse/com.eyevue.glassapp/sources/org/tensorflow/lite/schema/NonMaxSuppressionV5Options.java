package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class NonMaxSuppressionV5Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public NonMaxSuppressionV5Options get(int i) {
            return get(new NonMaxSuppressionV5Options(), i);
        }

        public NonMaxSuppressionV5Options get(NonMaxSuppressionV5Options nonMaxSuppressionV5Options, int i) {
            return nonMaxSuppressionV5Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endNonMaxSuppressionV5Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static NonMaxSuppressionV5Options getRootAsNonMaxSuppressionV5Options(ByteBuffer byteBuffer) {
        return getRootAsNonMaxSuppressionV5Options(byteBuffer, new NonMaxSuppressionV5Options());
    }

    public static int pack(vr5 vr5Var, NonMaxSuppressionV5OptionsT nonMaxSuppressionV5OptionsT) {
        if (nonMaxSuppressionV5OptionsT == null) {
            return 0;
        }
        startNonMaxSuppressionV5Options(vr5Var);
        return endNonMaxSuppressionV5Options(vr5Var);
    }

    public static void startNonMaxSuppressionV5Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public NonMaxSuppressionV5Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public NonMaxSuppressionV5OptionsT unpack() {
        NonMaxSuppressionV5OptionsT nonMaxSuppressionV5OptionsT = new NonMaxSuppressionV5OptionsT();
        unpackTo(nonMaxSuppressionV5OptionsT);
        return nonMaxSuppressionV5OptionsT;
    }

    public void unpackTo(NonMaxSuppressionV5OptionsT nonMaxSuppressionV5OptionsT) {
    }

    public static NonMaxSuppressionV5Options getRootAsNonMaxSuppressionV5Options(ByteBuffer byteBuffer, NonMaxSuppressionV5Options nonMaxSuppressionV5Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return nonMaxSuppressionV5Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
