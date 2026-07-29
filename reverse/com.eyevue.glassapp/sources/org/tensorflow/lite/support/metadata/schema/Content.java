package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Content extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Content get(int i) {
            return get(new Content(), i);
        }

        public Content get(Content content, int i) {
            return content.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addContentProperties(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addContentPropertiesType(vr5 vr5Var, byte b) {
        vr5Var.addByte(0, b, 0);
    }

    public static void addRange(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static int createContent(vr5 vr5Var, byte b, int i, int i2) {
        vr5Var.startTable(3);
        addRange(vr5Var, i2);
        addContentProperties(vr5Var, i);
        addContentPropertiesType(vr5Var, b);
        return endContent(vr5Var);
    }

    public static int endContent(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Content getRootAsContent(ByteBuffer byteBuffer) {
        return getRootAsContent(byteBuffer, new Content());
    }

    public static int pack(vr5 vr5Var, ContentT contentT) {
        if (contentT == null) {
            return 0;
        }
        return createContent(vr5Var, contentT.getContentProperties() == null ? (byte) 0 : contentT.getContentProperties().getType(), contentT.getContentProperties() == null ? 0 : ContentPropertiesUnion.pack(vr5Var, contentT.getContentProperties()), contentT.getRange() != null ? ValueRange.pack(vr5Var, contentT.getRange()) : 0);
    }

    public static void startContent(vr5 vr5Var) {
        vr5Var.startTable(3);
    }

    public Content __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public jvf contentProperties(jvf jvfVar) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte contentPropertiesType() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ValueRange range() {
        return range(new ValueRange());
    }

    public ContentT unpack() {
        ContentT contentT = new ContentT();
        unpackTo(contentT);
        return contentT;
    }

    public void unpackTo(ContentT contentT) {
        ContentPropertiesUnion contentPropertiesUnion = new ContentPropertiesUnion();
        byte bContentPropertiesType = contentPropertiesType();
        contentPropertiesUnion.setType(bContentPropertiesType);
        if (bContentPropertiesType == 1) {
            jvf jvfVarContentProperties = contentProperties(new FeatureProperties());
            contentPropertiesUnion.setValue(jvfVarContentProperties != null ? ((FeatureProperties) jvfVarContentProperties).unpack() : null);
        } else if (bContentPropertiesType == 2) {
            jvf jvfVarContentProperties2 = contentProperties(new ImageProperties());
            contentPropertiesUnion.setValue(jvfVarContentProperties2 != null ? ((ImageProperties) jvfVarContentProperties2).unpack() : null);
        } else if (bContentPropertiesType == 3) {
            jvf jvfVarContentProperties3 = contentProperties(new BoundingBoxProperties());
            contentPropertiesUnion.setValue(jvfVarContentProperties3 != null ? ((BoundingBoxProperties) jvfVarContentProperties3).unpack() : null);
        } else if (bContentPropertiesType == 4) {
            jvf jvfVarContentProperties4 = contentProperties(new AudioProperties());
            contentPropertiesUnion.setValue(jvfVarContentProperties4 != null ? ((AudioProperties) jvfVarContentProperties4).unpack() : null);
        }
        contentT.setContentProperties(contentPropertiesUnion);
        if (range() != null) {
            contentT.setRange(range().unpack());
        } else {
            contentT.setRange(null);
        }
    }

    public static Content getRootAsContent(ByteBuffer byteBuffer, Content content) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return content.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ValueRange range(ValueRange valueRange) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return valueRange.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }
}
