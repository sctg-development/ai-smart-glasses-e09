package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SignatureDef extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SignatureDef get(int i) {
            return get(new SignatureDef(), i);
        }

        public SignatureDef get(SignatureDef signatureDef, int i) {
            return signatureDef.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addInputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static void addOutputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addSignatureKey(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addSubgraphIndex(vr5 vr5Var, long j) {
        vr5Var.addInt(4, (int) j, 0);
    }

    public static int createInputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOutputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSignatureDef(vr5 vr5Var, int i, int i2, int i3, long j) {
        vr5Var.startTable(5);
        addSubgraphIndex(vr5Var, j);
        addSignatureKey(vr5Var, i3);
        addOutputs(vr5Var, i2);
        addInputs(vr5Var, i);
        return endSignatureDef(vr5Var);
    }

    public static int endSignatureDef(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SignatureDef getRootAsSignatureDef(ByteBuffer byteBuffer) {
        return getRootAsSignatureDef(byteBuffer, new SignatureDef());
    }

    public static int pack(vr5 vr5Var, SignatureDefT signatureDefT) {
        int iCreateInputsVector;
        int iCreateOutputsVector;
        if (signatureDefT == null) {
            return 0;
        }
        if (signatureDefT.getInputs() != null) {
            int[] iArr = new int[signatureDefT.getInputs().length];
            int i = 0;
            for (TensorMapT tensorMapT : signatureDefT.getInputs()) {
                iArr[i] = TensorMap.pack(vr5Var, tensorMapT);
                i++;
            }
            iCreateInputsVector = createInputsVector(vr5Var, iArr);
        } else {
            iCreateInputsVector = 0;
        }
        if (signatureDefT.getOutputs() != null) {
            int[] iArr2 = new int[signatureDefT.getOutputs().length];
            int i2 = 0;
            for (TensorMapT tensorMapT2 : signatureDefT.getOutputs()) {
                iArr2[i2] = TensorMap.pack(vr5Var, tensorMapT2);
                i2++;
            }
            iCreateOutputsVector = createOutputsVector(vr5Var, iArr2);
        } else {
            iCreateOutputsVector = 0;
        }
        return createSignatureDef(vr5Var, iCreateInputsVector, iCreateOutputsVector, signatureDefT.getSignatureKey() != null ? vr5Var.createString(signatureDefT.getSignatureKey()) : 0, signatureDefT.getSubgraphIndex());
    }

    public static void startInputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOutputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSignatureDef(vr5 vr5Var) {
        vr5Var.startTable(5);
    }

    public SignatureDef __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public TensorMap inputs(int i) {
        return inputs(new TensorMap(), i);
    }

    public int inputsLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorMap.Vector inputsVector() {
        return inputsVector(new TensorMap.Vector());
    }

    public TensorMap outputs(int i) {
        return outputs(new TensorMap(), i);
    }

    public int outputsLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public TensorMap.Vector outputsVector() {
        return outputsVector(new TensorMap.Vector());
    }

    public String signatureKey() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer signatureKeyAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer signatureKeyInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public long subgraphIndex() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public SignatureDefT unpack() {
        SignatureDefT signatureDefT = new SignatureDefT();
        unpackTo(signatureDefT);
        return signatureDefT;
    }

    public void unpackTo(SignatureDefT signatureDefT) {
        TensorMapT[] tensorMapTArr = new TensorMapT[inputsLength()];
        int i = 0;
        while (true) {
            TensorMapT tensorMapTUnpack = null;
            if (i >= inputsLength()) {
                break;
            }
            if (inputs(i) != null) {
                tensorMapTUnpack = inputs(i).unpack();
            }
            tensorMapTArr[i] = tensorMapTUnpack;
            i++;
        }
        signatureDefT.setInputs(tensorMapTArr);
        TensorMapT[] tensorMapTArr2 = new TensorMapT[outputsLength()];
        for (int i2 = 0; i2 < outputsLength(); i2++) {
            tensorMapTArr2[i2] = outputs(i2) != null ? outputs(i2).unpack() : null;
        }
        signatureDefT.setOutputs(tensorMapTArr2);
        signatureDefT.setSignatureKey(signatureKey());
        signatureDefT.setSubgraphIndex(subgraphIndex());
    }

    public static SignatureDef getRootAsSignatureDef(ByteBuffer byteBuffer, SignatureDef signatureDef) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return signatureDef.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public TensorMap inputs(TensorMap tensorMap, int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return tensorMap.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorMap.Vector inputsVector(TensorMap.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public TensorMap outputs(TensorMap tensorMap, int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return tensorMap.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public TensorMap.Vector outputsVector(TensorMap.Vector vector) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
