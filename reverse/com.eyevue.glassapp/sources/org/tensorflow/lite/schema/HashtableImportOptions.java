package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class HashtableImportOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public HashtableImportOptions get(int i) {
            return get(new HashtableImportOptions(), i);
        }

        public HashtableImportOptions get(HashtableImportOptions hashtableImportOptions, int i) {
            return hashtableImportOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endHashtableImportOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static HashtableImportOptions getRootAsHashtableImportOptions(ByteBuffer byteBuffer) {
        return getRootAsHashtableImportOptions(byteBuffer, new HashtableImportOptions());
    }

    public static int pack(vr5 vr5Var, HashtableImportOptionsT hashtableImportOptionsT) {
        if (hashtableImportOptionsT == null) {
            return 0;
        }
        startHashtableImportOptions(vr5Var);
        return endHashtableImportOptions(vr5Var);
    }

    public static void startHashtableImportOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public HashtableImportOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public HashtableImportOptionsT unpack() {
        HashtableImportOptionsT hashtableImportOptionsT = new HashtableImportOptionsT();
        unpackTo(hashtableImportOptionsT);
        return hashtableImportOptionsT;
    }

    public void unpackTo(HashtableImportOptionsT hashtableImportOptionsT) {
    }

    public static HashtableImportOptions getRootAsHashtableImportOptions(ByteBuffer byteBuffer, HashtableImportOptions hashtableImportOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return hashtableImportOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
