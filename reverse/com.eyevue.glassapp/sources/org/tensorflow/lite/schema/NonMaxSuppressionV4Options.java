package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class NonMaxSuppressionV4Options extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public NonMaxSuppressionV4Options get(int i) {
            return get(new NonMaxSuppressionV4Options(), i);
        }

        public NonMaxSuppressionV4Options get(NonMaxSuppressionV4Options nonMaxSuppressionV4Options, int i) {
            return nonMaxSuppressionV4Options.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endNonMaxSuppressionV4Options(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static NonMaxSuppressionV4Options getRootAsNonMaxSuppressionV4Options(ByteBuffer byteBuffer) {
        return getRootAsNonMaxSuppressionV4Options(byteBuffer, new NonMaxSuppressionV4Options());
    }

    public static int pack(vr5 vr5Var, NonMaxSuppressionV4OptionsT nonMaxSuppressionV4OptionsT) {
        if (nonMaxSuppressionV4OptionsT == null) {
            return 0;
        }
        startNonMaxSuppressionV4Options(vr5Var);
        return endNonMaxSuppressionV4Options(vr5Var);
    }

    public static void startNonMaxSuppressionV4Options(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public NonMaxSuppressionV4Options __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public NonMaxSuppressionV4OptionsT unpack() {
        NonMaxSuppressionV4OptionsT nonMaxSuppressionV4OptionsT = new NonMaxSuppressionV4OptionsT();
        unpackTo(nonMaxSuppressionV4OptionsT);
        return nonMaxSuppressionV4OptionsT;
    }

    public void unpackTo(NonMaxSuppressionV4OptionsT nonMaxSuppressionV4OptionsT) {
    }

    public static NonMaxSuppressionV4Options getRootAsNonMaxSuppressionV4Options(ByteBuffer byteBuffer, NonMaxSuppressionV4Options nonMaxSuppressionV4Options) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return nonMaxSuppressionV4Options.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
