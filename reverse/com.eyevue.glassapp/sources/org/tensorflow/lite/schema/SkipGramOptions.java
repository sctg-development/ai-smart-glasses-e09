package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SkipGramOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SkipGramOptions get(int i) {
            return get(new SkipGramOptions(), i);
        }

        public SkipGramOptions get(SkipGramOptions skipGramOptions, int i) {
            return skipGramOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addIncludeAllNgrams(vr5 vr5Var, boolean z) {
        vr5Var.addBoolean(2, z, false);
    }

    public static void addMaxSkipSize(vr5 vr5Var, int i) {
        vr5Var.addInt(1, i, 0);
    }

    public static void addNgramSize(vr5 vr5Var, int i) {
        vr5Var.addInt(0, i, 0);
    }

    public static int createSkipGramOptions(vr5 vr5Var, int i, int i2, boolean z) {
        vr5Var.startTable(3);
        addMaxSkipSize(vr5Var, i2);
        addNgramSize(vr5Var, i);
        addIncludeAllNgrams(vr5Var, z);
        return endSkipGramOptions(vr5Var);
    }

    public static int endSkipGramOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SkipGramOptions getRootAsSkipGramOptions(ByteBuffer byteBuffer) {
        return getRootAsSkipGramOptions(byteBuffer, new SkipGramOptions());
    }

    public static int pack(vr5 vr5Var, SkipGramOptionsT skipGramOptionsT) {
        if (skipGramOptionsT == null) {
            return 0;
        }
        return createSkipGramOptions(vr5Var, skipGramOptionsT.getNgramSize(), skipGramOptionsT.getMaxSkipSize(), skipGramOptionsT.getIncludeAllNgrams());
    }

    public static void startSkipGramOptions(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public SkipGramOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public boolean includeAllNgrams() {
        int i__offset = __offset(8);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public int maxSkipSize() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public int ngramSize() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public SkipGramOptionsT unpack() {
        SkipGramOptionsT skipGramOptionsT = new SkipGramOptionsT();
        unpackTo(skipGramOptionsT);
        return skipGramOptionsT;
    }

    public void unpackTo(SkipGramOptionsT skipGramOptionsT) {
        skipGramOptionsT.setNgramSize(ngramSize());
        skipGramOptionsT.setMaxSkipSize(maxSkipSize());
        skipGramOptionsT.setIncludeAllNgrams(includeAllNgrams());
    }

    public static SkipGramOptions getRootAsSkipGramOptions(ByteBuffer byteBuffer, SkipGramOptions skipGramOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return skipGramOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
