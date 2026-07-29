package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class HashtableSizeOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public HashtableSizeOptions get(int i) {
            return get(new HashtableSizeOptions(), i);
        }

        public HashtableSizeOptions get(HashtableSizeOptions hashtableSizeOptions, int i) {
            return hashtableSizeOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endHashtableSizeOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static HashtableSizeOptions getRootAsHashtableSizeOptions(ByteBuffer byteBuffer) {
        return getRootAsHashtableSizeOptions(byteBuffer, new HashtableSizeOptions());
    }

    public static int pack(vr5 vr5Var, HashtableSizeOptionsT hashtableSizeOptionsT) {
        if (hashtableSizeOptionsT == null) {
            return 0;
        }
        startHashtableSizeOptions(vr5Var);
        return endHashtableSizeOptions(vr5Var);
    }

    public static void startHashtableSizeOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public HashtableSizeOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public HashtableSizeOptionsT unpack() {
        HashtableSizeOptionsT hashtableSizeOptionsT = new HashtableSizeOptionsT();
        unpackTo(hashtableSizeOptionsT);
        return hashtableSizeOptionsT;
    }

    public void unpackTo(HashtableSizeOptionsT hashtableSizeOptionsT) {
    }

    public static HashtableSizeOptions getRootAsHashtableSizeOptions(ByteBuffer byteBuffer, HashtableSizeOptions hashtableSizeOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return hashtableSizeOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
