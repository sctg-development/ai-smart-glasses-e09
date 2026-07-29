package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Metadata extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Metadata get(int i) {
            return get(new Metadata(), i);
        }

        public Metadata get(Metadata metadata, int i) {
            return metadata.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBuffer(vr5 vr5Var, long j) {
        vr5Var.addInt(1, (int) j, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createMetadata(vr5 vr5Var, int i, long j) {
        vr5Var.startTable(2);
        addBuffer(vr5Var, j);
        addName(vr5Var, i);
        return endMetadata(vr5Var);
    }

    public static int endMetadata(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Metadata getRootAsMetadata(ByteBuffer byteBuffer) {
        return getRootAsMetadata(byteBuffer, new Metadata());
    }

    public static int pack(vr5 vr5Var, MetadataT metadataT) {
        if (metadataT == null) {
            return 0;
        }
        return createMetadata(vr5Var, metadataT.getName() != null ? vr5Var.createString(metadataT.getName()) : 0, metadataT.getBuffer());
    }

    public static void startMetadata(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public Metadata __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long buffer() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public MetadataT unpack() {
        MetadataT metadataT = new MetadataT();
        unpackTo(metadataT);
        return metadataT;
    }

    public void unpackTo(MetadataT metadataT) {
        metadataT.setName(name());
        metadataT.setBuffer(buffer());
    }

    public static Metadata getRootAsMetadata(ByteBuffer byteBuffer, Metadata metadata) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadata.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
