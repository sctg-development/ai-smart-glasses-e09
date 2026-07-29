package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class HashtableFindOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public HashtableFindOptions get(int i) {
            return get(new HashtableFindOptions(), i);
        }

        public HashtableFindOptions get(HashtableFindOptions hashtableFindOptions, int i) {
            return hashtableFindOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endHashtableFindOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static HashtableFindOptions getRootAsHashtableFindOptions(ByteBuffer byteBuffer) {
        return getRootAsHashtableFindOptions(byteBuffer, new HashtableFindOptions());
    }

    public static int pack(vr5 vr5Var, HashtableFindOptionsT hashtableFindOptionsT) {
        if (hashtableFindOptionsT == null) {
            return 0;
        }
        startHashtableFindOptions(vr5Var);
        return endHashtableFindOptions(vr5Var);
    }

    public static void startHashtableFindOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public HashtableFindOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public HashtableFindOptionsT unpack() {
        HashtableFindOptionsT hashtableFindOptionsT = new HashtableFindOptionsT();
        unpackTo(hashtableFindOptionsT);
        return hashtableFindOptionsT;
    }

    public void unpackTo(HashtableFindOptionsT hashtableFindOptionsT) {
    }

    public static HashtableFindOptions getRootAsHashtableFindOptions(ByteBuffer byteBuffer, HashtableFindOptions hashtableFindOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return hashtableFindOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
