package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class SubGraph extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public SubGraph get(int i) {
            return get(new SubGraph(), i);
        }

        public SubGraph get(SubGraph subGraph, int i) {
            return subGraph.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addInputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addName(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addOperators(vr5 vr5Var, int i) {
        vr5Var.addOffset(3, i, 0);
    }

    public static void addOutputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static void addTensors(vr5 vr5Var, int i) {
        vr5Var.addOffset(0, i, 0);
    }

    public static int createInputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOperatorsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOutputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createSubGraph(vr5 vr5Var, int i, int i2, int i3, int i4, int i5) {
        vr5Var.startTable(5);
        addName(vr5Var, i5);
        addOperators(vr5Var, i4);
        addOutputs(vr5Var, i3);
        addInputs(vr5Var, i2);
        addTensors(vr5Var, i);
        return endSubGraph(vr5Var);
    }

    public static int createTensorsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addOffset(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endSubGraph(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static SubGraph getRootAsSubGraph(ByteBuffer byteBuffer) {
        return getRootAsSubGraph(byteBuffer, new SubGraph());
    }

    public static int pack(vr5 vr5Var, SubGraphT subGraphT) {
        int iCreateTensorsVector;
        int iCreateOperatorsVector;
        if (subGraphT == null) {
            return 0;
        }
        if (subGraphT.getTensors() != null) {
            int[] iArr = new int[subGraphT.getTensors().length];
            int i = 0;
            for (TensorT tensorT : subGraphT.getTensors()) {
                iArr[i] = Tensor.pack(vr5Var, tensorT);
                i++;
            }
            iCreateTensorsVector = createTensorsVector(vr5Var, iArr);
        } else {
            iCreateTensorsVector = 0;
        }
        int iCreateInputsVector = subGraphT.getInputs() != null ? createInputsVector(vr5Var, subGraphT.getInputs()) : 0;
        int iCreateOutputsVector = subGraphT.getOutputs() != null ? createOutputsVector(vr5Var, subGraphT.getOutputs()) : 0;
        if (subGraphT.getOperators() != null) {
            int[] iArr2 = new int[subGraphT.getOperators().length];
            int i2 = 0;
            for (OperatorT operatorT : subGraphT.getOperators()) {
                iArr2[i2] = Operator.pack(vr5Var, operatorT);
                i2++;
            }
            iCreateOperatorsVector = createOperatorsVector(vr5Var, iArr2);
        } else {
            iCreateOperatorsVector = 0;
        }
        return createSubGraph(vr5Var, iCreateTensorsVector, iCreateInputsVector, iCreateOutputsVector, iCreateOperatorsVector, subGraphT.getName() != null ? vr5Var.createString(subGraphT.getName()) : 0);
    }

    public static void startInputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOperatorsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startOutputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startSubGraph(vr5 vr5Var) {
        vr5Var.startTable(5);
    }

    public static void startTensorsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public SubGraph __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public int inputs(int i) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer inputsAsByteBuffer() {
        return __vector_as_bytebuffer(6, 4);
    }

    public ByteBuffer inputsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 4);
    }

    public int inputsLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 inputsVector() {
        return inputsVector(new ev7());
    }

    public String name() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public Operator operators(int i) {
        return operators(new Operator(), i);
    }

    public int operatorsLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public Operator.Vector operatorsVector() {
        return operatorsVector(new Operator.Vector());
    }

    public int outputs(int i) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer outputsAsByteBuffer() {
        return __vector_as_bytebuffer(8, 4);
    }

    public ByteBuffer outputsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 4);
    }

    public int outputsLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 outputsVector() {
        return outputsVector(new ev7());
    }

    public Tensor tensors(int i) {
        return tensors(new Tensor(), i);
    }

    public int tensorsLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public Tensor.Vector tensorsVector() {
        return tensorsVector(new Tensor.Vector());
    }

    public SubGraphT unpack() {
        SubGraphT subGraphT = new SubGraphT();
        unpackTo(subGraphT);
        return subGraphT;
    }

    public void unpackTo(SubGraphT subGraphT) {
        TensorT[] tensorTArr = new TensorT[tensorsLength()];
        int i = 0;
        while (true) {
            TensorT tensorTUnpack = null;
            if (i >= tensorsLength()) {
                break;
            }
            if (tensors(i) != null) {
                tensorTUnpack = tensors(i).unpack();
            }
            tensorTArr[i] = tensorTUnpack;
            i++;
        }
        subGraphT.setTensors(tensorTArr);
        int[] iArr = new int[inputsLength()];
        for (int i2 = 0; i2 < inputsLength(); i2++) {
            iArr[i2] = inputs(i2);
        }
        subGraphT.setInputs(iArr);
        int[] iArr2 = new int[outputsLength()];
        for (int i3 = 0; i3 < outputsLength(); i3++) {
            iArr2[i3] = outputs(i3);
        }
        subGraphT.setOutputs(iArr2);
        OperatorT[] operatorTArr = new OperatorT[operatorsLength()];
        for (int i4 = 0; i4 < operatorsLength(); i4++) {
            operatorTArr[i4] = operators(i4) != null ? operators(i4).unpack() : null;
        }
        subGraphT.setOperators(operatorTArr);
        subGraphT.setName(name());
    }

    public static SubGraph getRootAsSubGraph(ByteBuffer byteBuffer, SubGraph subGraph) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return subGraph.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public ev7 inputsVector(ev7 ev7Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public Operator operators(Operator operator, int i) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return operator.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public Operator.Vector operatorsVector(Operator.Vector vector) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }

    public ev7 outputsVector(ev7 ev7Var) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public Tensor tensors(Tensor tensor, int i) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return tensor.__assign(__indirect(__vector(i__offset) + (i * 4)), this.bb);
        }
        return null;
    }

    public Tensor.Vector tensorsVector(Tensor.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
