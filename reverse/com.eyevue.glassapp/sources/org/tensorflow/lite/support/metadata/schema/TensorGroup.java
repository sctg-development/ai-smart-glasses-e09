package org.tensorflow.lite.support.metadata.schema;

import defpackage.flf;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class TensorGroup extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public TensorGroup get(int i) {
            return get(new TensorGroup(), i);
        }

        public TensorGroup get(TensorGroup tensorGroup, int i) {
            return tensorGroup.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addTensorNames(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static int createTensorGroup(vr5 vr5Var, int i, int i2) {
        vr5Var.startTable(2);
        addTensorNames(vr5Var, i2);
        addName(vr5Var, i);
        return endTensorGroup(vr5Var);
    }

    public static int createTensorNamesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endTensorGroup(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static TensorGroup getRootAsTensorGroup(ByteBuffer byteBuffer) {
        return getRootAsTensorGroup(byteBuffer, new TensorGroup());
    }

    public static int pack(vr5 vr5Var, TensorGroupT tensorGroupT) {
        int iCreateTensorNamesVector = 0;
        if (tensorGroupT == null) {
            return 0;
        }
        int iCreateString = tensorGroupT.getName() == null ? 0 : vr5Var.createString(tensorGroupT.getName());
        if (tensorGroupT.getTensorNames() != null) {
            int[] iArr = new int[tensorGroupT.getTensorNames().length];
            String[] tensorNames = tensorGroupT.getTensorNames();
            int length = tensorNames.length;
            int i = 0;
            while (iCreateTensorNamesVector < length) {
                iArr[i] = vr5Var.createString(tensorNames[iCreateTensorNamesVector]);
                i++;
                iCreateTensorNamesVector++;
            }
            iCreateTensorNamesVector = createTensorNamesVector(vr5Var, iArr);
        }
        return createTensorGroup(vr5Var, iCreateString, iCreateTensorNamesVector);
    }

    public static void startTensorGroup(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public static void startTensorNamesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public TensorGroup __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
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

    public String tensorNames(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(__vector(i__offset) + (i * 4));
        }
        return null;
    }

    public int tensorNamesLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public flf tensorNamesVector() {
        return tensorNamesVector(new flf());
    }

    public TensorGroupT unpack() {
        TensorGroupT tensorGroupT = new TensorGroupT();
        unpackTo(tensorGroupT);
        return tensorGroupT;
    }

    public void unpackTo(TensorGroupT tensorGroupT) {
        tensorGroupT.setName(name());
        String[] strArr = new String[tensorNamesLength()];
        for (int i = 0; i < tensorNamesLength(); i++) {
            strArr[i] = tensorNames(i);
        }
        tensorGroupT.setTensorNames(strArr);
    }

    public static TensorGroup getRootAsTensorGroup(ByteBuffer byteBuffer, TensorGroup tensorGroup) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return tensorGroup.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public flf tensorNamesVector(flf flfVar) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return flfVar.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
