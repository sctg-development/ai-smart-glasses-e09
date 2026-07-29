package org.tensorflow.lite.schema;

import defpackage.ev7;
import defpackage.jvf;
import defpackage.m91;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import defpackage.zi1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Operator extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public Operator get(int i) {
            return get(new Operator(), i);
        }

        public Operator get(Operator operator, int i) {
            return operator.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addBuiltinOptions(vr5 vr5Var, int i) {
        vr5Var.addOffset(4, i, 0);
    }

    public static void addBuiltinOptionsType(vr5 vr5Var, byte b) {
        vr5Var.addByte(3, b, 0);
    }

    public static void addCustomOptions(vr5 vr5Var, int i) {
        vr5Var.addOffset(5, i, 0);
    }

    public static void addCustomOptionsFormat(vr5 vr5Var, byte b) {
        vr5Var.addByte(6, b, 0);
    }

    public static void addInputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(1, i, 0);
    }

    public static void addIntermediates(vr5 vr5Var, int i) {
        vr5Var.addOffset(8, i, 0);
    }

    public static void addMutatingVariableInputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(7, i, 0);
    }

    public static void addOpcodeIndex(vr5 vr5Var, long j) {
        vr5Var.addInt(0, (int) j, 0);
    }

    public static void addOutputs(vr5 vr5Var, int i) {
        vr5Var.addOffset(2, i, 0);
    }

    public static int createCustomOptionsVector(vr5 vr5Var, byte[] bArr) {
        return vr5Var.createByteVector(bArr);
    }

    public static int createInputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createIntermediatesVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createMutatingVariableInputsVector(vr5 vr5Var, boolean[] zArr) {
        vr5Var.startVector(1, zArr.length, 1);
        for (int length = zArr.length - 1; length >= 0; length--) {
            vr5Var.addBoolean(zArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int createOperator(vr5 vr5Var, long j, int i, int i2, byte b, int i3, int i4, byte b2, int i5, int i6) {
        vr5Var.startTable(9);
        addIntermediates(vr5Var, i6);
        addMutatingVariableInputs(vr5Var, i5);
        addCustomOptions(vr5Var, i4);
        addBuiltinOptions(vr5Var, i3);
        addOutputs(vr5Var, i2);
        addInputs(vr5Var, i);
        addOpcodeIndex(vr5Var, j);
        addCustomOptionsFormat(vr5Var, b2);
        addBuiltinOptionsType(vr5Var, b);
        return endOperator(vr5Var);
    }

    public static int createOutputsVector(vr5 vr5Var, int[] iArr) {
        vr5Var.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            vr5Var.addInt(iArr[length]);
        }
        return vr5Var.endVector();
    }

    public static int endOperator(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static Operator getRootAsOperator(ByteBuffer byteBuffer) {
        return getRootAsOperator(byteBuffer, new Operator());
    }

    public static int pack(vr5 vr5Var, OperatorT operatorT) {
        int iCreateCustomOptionsVector;
        if (operatorT == null) {
            return 0;
        }
        int iCreateInputsVector = operatorT.getInputs() != null ? createInputsVector(vr5Var, operatorT.getInputs()) : 0;
        int iCreateOutputsVector = operatorT.getOutputs() != null ? createOutputsVector(vr5Var, operatorT.getOutputs()) : 0;
        byte type = operatorT.getBuiltinOptions() == null ? (byte) 0 : operatorT.getBuiltinOptions().getType();
        int iPack = operatorT.getBuiltinOptions() == null ? 0 : BuiltinOptionsUnion.pack(vr5Var, operatorT.getBuiltinOptions());
        if (operatorT.getCustomOptions() != null) {
            byte[] bArr = new byte[operatorT.getCustomOptions().length];
            int i = 0;
            for (int i2 : operatorT.getCustomOptions()) {
                bArr[i] = (byte) i2;
                i++;
            }
            iCreateCustomOptionsVector = createCustomOptionsVector(vr5Var, bArr);
        } else {
            iCreateCustomOptionsVector = 0;
        }
        return createOperator(vr5Var, operatorT.getOpcodeIndex(), iCreateInputsVector, iCreateOutputsVector, type, iPack, iCreateCustomOptionsVector, operatorT.getCustomOptionsFormat(), operatorT.getMutatingVariableInputs() != null ? createMutatingVariableInputsVector(vr5Var, operatorT.getMutatingVariableInputs()) : 0, operatorT.getIntermediates() != null ? createIntermediatesVector(vr5Var, operatorT.getIntermediates()) : 0);
    }

    public static void startCustomOptionsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public static void startInputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startIntermediatesVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public static void startMutatingVariableInputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(1, i, 1);
    }

    public static void startOperator(vr5 vr5Var) {
        vr5Var.startTable(9);
    }

    public static void startOutputsVector(vr5 vr5Var, int i) {
        vr5Var.startVector(4, i, 4);
    }

    public Operator __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public jvf builtinOptions(jvf jvfVar) {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __union(jvfVar, i__offset + this.bb_pos);
        }
        return null;
    }

    public byte builtinOptionsType() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public int customOptions(int i) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i) & 255;
        }
        return 0;
    }

    public ByteBuffer customOptionsAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public byte customOptionsFormat() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos);
        }
        return (byte) 0;
    }

    public ByteBuffer customOptionsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 14, 1);
    }

    public int customOptionsLength() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public zi1 customOptionsVector() {
        return customOptionsVector(new zi1());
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

    public int intermediates(int i) {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return this.bb.getInt(__vector(i__offset) + (i * 4));
        }
        return 0;
    }

    public ByteBuffer intermediatesAsByteBuffer() {
        return __vector_as_bytebuffer(20, 4);
    }

    public ByteBuffer intermediatesInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 20, 4);
    }

    public int intermediatesLength() {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ev7 intermediatesVector() {
        return intermediatesVector(new ev7());
    }

    public boolean mutatingVariableInputs(int i) {
        int i__offset = __offset(18);
        return (i__offset == 0 || this.bb.get(__vector(i__offset) + i) == 0) ? false : true;
    }

    public ByteBuffer mutatingVariableInputsAsByteBuffer() {
        return __vector_as_bytebuffer(18, 1);
    }

    public ByteBuffer mutatingVariableInputsInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 18, 1);
    }

    public int mutatingVariableInputsLength() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public m91 mutatingVariableInputsVector() {
        return mutatingVariableInputsVector(new m91());
    }

    public long opcodeIndex() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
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

    public OperatorT unpack() {
        OperatorT operatorT = new OperatorT();
        unpackTo(operatorT);
        return operatorT;
    }

    public void unpackTo(OperatorT operatorT) {
        operatorT.setOpcodeIndex(opcodeIndex());
        int[] iArr = new int[inputsLength()];
        for (int i = 0; i < inputsLength(); i++) {
            iArr[i] = inputs(i);
        }
        operatorT.setInputs(iArr);
        int[] iArr2 = new int[outputsLength()];
        for (int i2 = 0; i2 < outputsLength(); i2++) {
            iArr2[i2] = outputs(i2);
        }
        operatorT.setOutputs(iArr2);
        BuiltinOptionsUnion builtinOptionsUnion = new BuiltinOptionsUnion();
        byte bBuiltinOptionsType = builtinOptionsType();
        builtinOptionsUnion.setType(bBuiltinOptionsType);
        switch (bBuiltinOptionsType) {
            case 1:
                jvf jvfVarBuiltinOptions = builtinOptions(new Conv2DOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions != null ? ((Conv2DOptions) jvfVarBuiltinOptions).unpack() : null);
                break;
            case 2:
                jvf jvfVarBuiltinOptions2 = builtinOptions(new DepthwiseConv2DOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions2 != null ? ((DepthwiseConv2DOptions) jvfVarBuiltinOptions2).unpack() : null);
                break;
            case 3:
                jvf jvfVarBuiltinOptions3 = builtinOptions(new ConcatEmbeddingsOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions3 != null ? ((ConcatEmbeddingsOptions) jvfVarBuiltinOptions3).unpack() : null);
                break;
            case 4:
                jvf jvfVarBuiltinOptions4 = builtinOptions(new LSHProjectionOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions4 != null ? ((LSHProjectionOptions) jvfVarBuiltinOptions4).unpack() : null);
                break;
            case 5:
                jvf jvfVarBuiltinOptions5 = builtinOptions(new Pool2DOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions5 != null ? ((Pool2DOptions) jvfVarBuiltinOptions5).unpack() : null);
                break;
            case 6:
                jvf jvfVarBuiltinOptions6 = builtinOptions(new SVDFOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions6 != null ? ((SVDFOptions) jvfVarBuiltinOptions6).unpack() : null);
                break;
            case 7:
                jvf jvfVarBuiltinOptions7 = builtinOptions(new RNNOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions7 != null ? ((RNNOptions) jvfVarBuiltinOptions7).unpack() : null);
                break;
            case 8:
                jvf jvfVarBuiltinOptions8 = builtinOptions(new FullyConnectedOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions8 != null ? ((FullyConnectedOptions) jvfVarBuiltinOptions8).unpack() : null);
                break;
            case 9:
                jvf jvfVarBuiltinOptions9 = builtinOptions(new SoftmaxOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions9 != null ? ((SoftmaxOptions) jvfVarBuiltinOptions9).unpack() : null);
                break;
            case 10:
                jvf jvfVarBuiltinOptions10 = builtinOptions(new ConcatenationOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions10 != null ? ((ConcatenationOptions) jvfVarBuiltinOptions10).unpack() : null);
                break;
            case 11:
                jvf jvfVarBuiltinOptions11 = builtinOptions(new AddOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions11 != null ? ((AddOptions) jvfVarBuiltinOptions11).unpack() : null);
                break;
            case 12:
                jvf jvfVarBuiltinOptions12 = builtinOptions(new L2NormOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions12 != null ? ((L2NormOptions) jvfVarBuiltinOptions12).unpack() : null);
                break;
            case 13:
                jvf jvfVarBuiltinOptions13 = builtinOptions(new LocalResponseNormalizationOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions13 != null ? ((LocalResponseNormalizationOptions) jvfVarBuiltinOptions13).unpack() : null);
                break;
            case 14:
                jvf jvfVarBuiltinOptions14 = builtinOptions(new LSTMOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions14 != null ? ((LSTMOptions) jvfVarBuiltinOptions14).unpack() : null);
                break;
            case 15:
                jvf jvfVarBuiltinOptions15 = builtinOptions(new ResizeBilinearOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions15 != null ? ((ResizeBilinearOptions) jvfVarBuiltinOptions15).unpack() : null);
                break;
            case 16:
                jvf jvfVarBuiltinOptions16 = builtinOptions(new CallOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions16 != null ? ((CallOptions) jvfVarBuiltinOptions16).unpack() : null);
                break;
            case 17:
                jvf jvfVarBuiltinOptions17 = builtinOptions(new ReshapeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions17 != null ? ((ReshapeOptions) jvfVarBuiltinOptions17).unpack() : null);
                break;
            case 18:
                jvf jvfVarBuiltinOptions18 = builtinOptions(new SkipGramOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions18 != null ? ((SkipGramOptions) jvfVarBuiltinOptions18).unpack() : null);
                break;
            case 19:
                jvf jvfVarBuiltinOptions19 = builtinOptions(new SpaceToDepthOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions19 != null ? ((SpaceToDepthOptions) jvfVarBuiltinOptions19).unpack() : null);
                break;
            case 20:
                jvf jvfVarBuiltinOptions20 = builtinOptions(new EmbeddingLookupSparseOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions20 != null ? ((EmbeddingLookupSparseOptions) jvfVarBuiltinOptions20).unpack() : null);
                break;
            case 21:
                jvf jvfVarBuiltinOptions21 = builtinOptions(new MulOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions21 != null ? ((MulOptions) jvfVarBuiltinOptions21).unpack() : null);
                break;
            case 22:
                jvf jvfVarBuiltinOptions22 = builtinOptions(new PadOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions22 != null ? ((PadOptions) jvfVarBuiltinOptions22).unpack() : null);
                break;
            case 23:
                jvf jvfVarBuiltinOptions23 = builtinOptions(new GatherOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions23 != null ? ((GatherOptions) jvfVarBuiltinOptions23).unpack() : null);
                break;
            case 24:
                jvf jvfVarBuiltinOptions24 = builtinOptions(new BatchToSpaceNDOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions24 != null ? ((BatchToSpaceNDOptions) jvfVarBuiltinOptions24).unpack() : null);
                break;
            case 25:
                jvf jvfVarBuiltinOptions25 = builtinOptions(new SpaceToBatchNDOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions25 != null ? ((SpaceToBatchNDOptions) jvfVarBuiltinOptions25).unpack() : null);
                break;
            case 26:
                jvf jvfVarBuiltinOptions26 = builtinOptions(new TransposeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions26 != null ? ((TransposeOptions) jvfVarBuiltinOptions26).unpack() : null);
                break;
            case 27:
                jvf jvfVarBuiltinOptions27 = builtinOptions(new ReducerOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions27 != null ? ((ReducerOptions) jvfVarBuiltinOptions27).unpack() : null);
                break;
            case 28:
                jvf jvfVarBuiltinOptions28 = builtinOptions(new SubOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions28 != null ? ((SubOptions) jvfVarBuiltinOptions28).unpack() : null);
                break;
            case 29:
                jvf jvfVarBuiltinOptions29 = builtinOptions(new DivOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions29 != null ? ((DivOptions) jvfVarBuiltinOptions29).unpack() : null);
                break;
            case 30:
                jvf jvfVarBuiltinOptions30 = builtinOptions(new SqueezeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions30 != null ? ((SqueezeOptions) jvfVarBuiltinOptions30).unpack() : null);
                break;
            case 31:
                jvf jvfVarBuiltinOptions31 = builtinOptions(new SequenceRNNOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions31 != null ? ((SequenceRNNOptions) jvfVarBuiltinOptions31).unpack() : null);
                break;
            case 32:
                jvf jvfVarBuiltinOptions32 = builtinOptions(new StridedSliceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions32 != null ? ((StridedSliceOptions) jvfVarBuiltinOptions32).unpack() : null);
                break;
            case 33:
                jvf jvfVarBuiltinOptions33 = builtinOptions(new ExpOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions33 != null ? ((ExpOptions) jvfVarBuiltinOptions33).unpack() : null);
                break;
            case 34:
                jvf jvfVarBuiltinOptions34 = builtinOptions(new TopKV2Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions34 != null ? ((TopKV2Options) jvfVarBuiltinOptions34).unpack() : null);
                break;
            case 35:
                jvf jvfVarBuiltinOptions35 = builtinOptions(new SplitOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions35 != null ? ((SplitOptions) jvfVarBuiltinOptions35).unpack() : null);
                break;
            case 36:
                jvf jvfVarBuiltinOptions36 = builtinOptions(new LogSoftmaxOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions36 != null ? ((LogSoftmaxOptions) jvfVarBuiltinOptions36).unpack() : null);
                break;
            case 37:
                jvf jvfVarBuiltinOptions37 = builtinOptions(new CastOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions37 != null ? ((CastOptions) jvfVarBuiltinOptions37).unpack() : null);
                break;
            case 38:
                jvf jvfVarBuiltinOptions38 = builtinOptions(new DequantizeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions38 != null ? ((DequantizeOptions) jvfVarBuiltinOptions38).unpack() : null);
                break;
            case 39:
                jvf jvfVarBuiltinOptions39 = builtinOptions(new MaximumMinimumOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions39 != null ? ((MaximumMinimumOptions) jvfVarBuiltinOptions39).unpack() : null);
                break;
            case 40:
                jvf jvfVarBuiltinOptions40 = builtinOptions(new ArgMaxOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions40 != null ? ((ArgMaxOptions) jvfVarBuiltinOptions40).unpack() : null);
                break;
            case 41:
                jvf jvfVarBuiltinOptions41 = builtinOptions(new LessOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions41 != null ? ((LessOptions) jvfVarBuiltinOptions41).unpack() : null);
                break;
            case 42:
                jvf jvfVarBuiltinOptions42 = builtinOptions(new NegOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions42 != null ? ((NegOptions) jvfVarBuiltinOptions42).unpack() : null);
                break;
            case 43:
                jvf jvfVarBuiltinOptions43 = builtinOptions(new PadV2Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions43 != null ? ((PadV2Options) jvfVarBuiltinOptions43).unpack() : null);
                break;
            case 44:
                jvf jvfVarBuiltinOptions44 = builtinOptions(new GreaterOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions44 != null ? ((GreaterOptions) jvfVarBuiltinOptions44).unpack() : null);
                break;
            case 45:
                jvf jvfVarBuiltinOptions45 = builtinOptions(new GreaterEqualOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions45 != null ? ((GreaterEqualOptions) jvfVarBuiltinOptions45).unpack() : null);
                break;
            case 46:
                jvf jvfVarBuiltinOptions46 = builtinOptions(new LessEqualOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions46 != null ? ((LessEqualOptions) jvfVarBuiltinOptions46).unpack() : null);
                break;
            case 47:
                jvf jvfVarBuiltinOptions47 = builtinOptions(new SelectOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions47 != null ? ((SelectOptions) jvfVarBuiltinOptions47).unpack() : null);
                break;
            case 48:
                jvf jvfVarBuiltinOptions48 = builtinOptions(new SliceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions48 != null ? ((SliceOptions) jvfVarBuiltinOptions48).unpack() : null);
                break;
            case 49:
                jvf jvfVarBuiltinOptions49 = builtinOptions(new TransposeConvOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions49 != null ? ((TransposeConvOptions) jvfVarBuiltinOptions49).unpack() : null);
                break;
            case 50:
                jvf jvfVarBuiltinOptions50 = builtinOptions(new SparseToDenseOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions50 != null ? ((SparseToDenseOptions) jvfVarBuiltinOptions50).unpack() : null);
                break;
            case 51:
                jvf jvfVarBuiltinOptions51 = builtinOptions(new TileOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions51 != null ? ((TileOptions) jvfVarBuiltinOptions51).unpack() : null);
                break;
            case 52:
                jvf jvfVarBuiltinOptions52 = builtinOptions(new ExpandDimsOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions52 != null ? ((ExpandDimsOptions) jvfVarBuiltinOptions52).unpack() : null);
                break;
            case 53:
                jvf jvfVarBuiltinOptions53 = builtinOptions(new EqualOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions53 != null ? ((EqualOptions) jvfVarBuiltinOptions53).unpack() : null);
                break;
            case 54:
                jvf jvfVarBuiltinOptions54 = builtinOptions(new NotEqualOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions54 != null ? ((NotEqualOptions) jvfVarBuiltinOptions54).unpack() : null);
                break;
            case 55:
                jvf jvfVarBuiltinOptions55 = builtinOptions(new ShapeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions55 != null ? ((ShapeOptions) jvfVarBuiltinOptions55).unpack() : null);
                break;
            case 56:
                jvf jvfVarBuiltinOptions56 = builtinOptions(new PowOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions56 != null ? ((PowOptions) jvfVarBuiltinOptions56).unpack() : null);
                break;
            case 57:
                jvf jvfVarBuiltinOptions57 = builtinOptions(new ArgMinOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions57 != null ? ((ArgMinOptions) jvfVarBuiltinOptions57).unpack() : null);
                break;
            case 58:
                jvf jvfVarBuiltinOptions58 = builtinOptions(new FakeQuantOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions58 != null ? ((FakeQuantOptions) jvfVarBuiltinOptions58).unpack() : null);
                break;
            case 59:
                jvf jvfVarBuiltinOptions59 = builtinOptions(new PackOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions59 != null ? ((PackOptions) jvfVarBuiltinOptions59).unpack() : null);
                break;
            case 60:
                jvf jvfVarBuiltinOptions60 = builtinOptions(new LogicalOrOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions60 != null ? ((LogicalOrOptions) jvfVarBuiltinOptions60).unpack() : null);
                break;
            case 61:
                jvf jvfVarBuiltinOptions61 = builtinOptions(new OneHotOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions61 != null ? ((OneHotOptions) jvfVarBuiltinOptions61).unpack() : null);
                break;
            case 62:
                jvf jvfVarBuiltinOptions62 = builtinOptions(new LogicalAndOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions62 != null ? ((LogicalAndOptions) jvfVarBuiltinOptions62).unpack() : null);
                break;
            case 63:
                jvf jvfVarBuiltinOptions63 = builtinOptions(new LogicalNotOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions63 != null ? ((LogicalNotOptions) jvfVarBuiltinOptions63).unpack() : null);
                break;
            case 64:
                jvf jvfVarBuiltinOptions64 = builtinOptions(new UnpackOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions64 != null ? ((UnpackOptions) jvfVarBuiltinOptions64).unpack() : null);
                break;
            case 65:
                jvf jvfVarBuiltinOptions65 = builtinOptions(new FloorDivOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions65 != null ? ((FloorDivOptions) jvfVarBuiltinOptions65).unpack() : null);
                break;
            case 66:
                jvf jvfVarBuiltinOptions66 = builtinOptions(new SquareOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions66 != null ? ((SquareOptions) jvfVarBuiltinOptions66).unpack() : null);
                break;
            case 67:
                jvf jvfVarBuiltinOptions67 = builtinOptions(new ZerosLikeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions67 != null ? ((ZerosLikeOptions) jvfVarBuiltinOptions67).unpack() : null);
                break;
            case 68:
                jvf jvfVarBuiltinOptions68 = builtinOptions(new FillOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions68 != null ? ((FillOptions) jvfVarBuiltinOptions68).unpack() : null);
                break;
            case 69:
                jvf jvfVarBuiltinOptions69 = builtinOptions(new BidirectionalSequenceLSTMOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions69 != null ? ((BidirectionalSequenceLSTMOptions) jvfVarBuiltinOptions69).unpack() : null);
                break;
            case 70:
                jvf jvfVarBuiltinOptions70 = builtinOptions(new BidirectionalSequenceRNNOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions70 != null ? ((BidirectionalSequenceRNNOptions) jvfVarBuiltinOptions70).unpack() : null);
                break;
            case 71:
                jvf jvfVarBuiltinOptions71 = builtinOptions(new UnidirectionalSequenceLSTMOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions71 != null ? ((UnidirectionalSequenceLSTMOptions) jvfVarBuiltinOptions71).unpack() : null);
                break;
            case 72:
                jvf jvfVarBuiltinOptions72 = builtinOptions(new FloorModOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions72 != null ? ((FloorModOptions) jvfVarBuiltinOptions72).unpack() : null);
                break;
            case 73:
                jvf jvfVarBuiltinOptions73 = builtinOptions(new RangeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions73 != null ? ((RangeOptions) jvfVarBuiltinOptions73).unpack() : null);
                break;
            case 74:
                jvf jvfVarBuiltinOptions74 = builtinOptions(new ResizeNearestNeighborOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions74 != null ? ((ResizeNearestNeighborOptions) jvfVarBuiltinOptions74).unpack() : null);
                break;
            case 75:
                jvf jvfVarBuiltinOptions75 = builtinOptions(new LeakyReluOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions75 != null ? ((LeakyReluOptions) jvfVarBuiltinOptions75).unpack() : null);
                break;
            case 76:
                jvf jvfVarBuiltinOptions76 = builtinOptions(new SquaredDifferenceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions76 != null ? ((SquaredDifferenceOptions) jvfVarBuiltinOptions76).unpack() : null);
                break;
            case 77:
                jvf jvfVarBuiltinOptions77 = builtinOptions(new MirrorPadOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions77 != null ? ((MirrorPadOptions) jvfVarBuiltinOptions77).unpack() : null);
                break;
            case 78:
                jvf jvfVarBuiltinOptions78 = builtinOptions(new AbsOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions78 != null ? ((AbsOptions) jvfVarBuiltinOptions78).unpack() : null);
                break;
            case 79:
                jvf jvfVarBuiltinOptions79 = builtinOptions(new SplitVOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions79 != null ? ((SplitVOptions) jvfVarBuiltinOptions79).unpack() : null);
                break;
            case 80:
                jvf jvfVarBuiltinOptions80 = builtinOptions(new UniqueOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions80 != null ? ((UniqueOptions) jvfVarBuiltinOptions80).unpack() : null);
                break;
            case 81:
                jvf jvfVarBuiltinOptions81 = builtinOptions(new ReverseV2Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions81 != null ? ((ReverseV2Options) jvfVarBuiltinOptions81).unpack() : null);
                break;
            case 82:
                jvf jvfVarBuiltinOptions82 = builtinOptions(new AddNOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions82 != null ? ((AddNOptions) jvfVarBuiltinOptions82).unpack() : null);
                break;
            case 83:
                jvf jvfVarBuiltinOptions83 = builtinOptions(new GatherNdOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions83 != null ? ((GatherNdOptions) jvfVarBuiltinOptions83).unpack() : null);
                break;
            case 84:
                jvf jvfVarBuiltinOptions84 = builtinOptions(new CosOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions84 != null ? ((CosOptions) jvfVarBuiltinOptions84).unpack() : null);
                break;
            case 85:
                jvf jvfVarBuiltinOptions85 = builtinOptions(new WhereOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions85 != null ? ((WhereOptions) jvfVarBuiltinOptions85).unpack() : null);
                break;
            case 86:
                jvf jvfVarBuiltinOptions86 = builtinOptions(new RankOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions86 != null ? ((RankOptions) jvfVarBuiltinOptions86).unpack() : null);
                break;
            case 87:
                jvf jvfVarBuiltinOptions87 = builtinOptions(new ReverseSequenceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions87 != null ? ((ReverseSequenceOptions) jvfVarBuiltinOptions87).unpack() : null);
                break;
            case 88:
                jvf jvfVarBuiltinOptions88 = builtinOptions(new MatrixDiagOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions88 != null ? ((MatrixDiagOptions) jvfVarBuiltinOptions88).unpack() : null);
                break;
            case 89:
                jvf jvfVarBuiltinOptions89 = builtinOptions(new QuantizeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions89 != null ? ((QuantizeOptions) jvfVarBuiltinOptions89).unpack() : null);
                break;
            case 90:
                jvf jvfVarBuiltinOptions90 = builtinOptions(new MatrixSetDiagOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions90 != null ? ((MatrixSetDiagOptions) jvfVarBuiltinOptions90).unpack() : null);
                break;
            case 91:
                jvf jvfVarBuiltinOptions91 = builtinOptions(new HardSwishOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions91 != null ? ((HardSwishOptions) jvfVarBuiltinOptions91).unpack() : null);
                break;
            case 92:
                jvf jvfVarBuiltinOptions92 = builtinOptions(new IfOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions92 != null ? ((IfOptions) jvfVarBuiltinOptions92).unpack() : null);
                break;
            case 93:
                jvf jvfVarBuiltinOptions93 = builtinOptions(new WhileOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions93 != null ? ((WhileOptions) jvfVarBuiltinOptions93).unpack() : null);
                break;
            case 94:
                jvf jvfVarBuiltinOptions94 = builtinOptions(new DepthToSpaceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions94 != null ? ((DepthToSpaceOptions) jvfVarBuiltinOptions94).unpack() : null);
                break;
            case 95:
                jvf jvfVarBuiltinOptions95 = builtinOptions(new NonMaxSuppressionV4Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions95 != null ? ((NonMaxSuppressionV4Options) jvfVarBuiltinOptions95).unpack() : null);
                break;
            case 96:
                jvf jvfVarBuiltinOptions96 = builtinOptions(new NonMaxSuppressionV5Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions96 != null ? ((NonMaxSuppressionV5Options) jvfVarBuiltinOptions96).unpack() : null);
                break;
            case 97:
                jvf jvfVarBuiltinOptions97 = builtinOptions(new ScatterNdOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions97 != null ? ((ScatterNdOptions) jvfVarBuiltinOptions97).unpack() : null);
                break;
            case 98:
                jvf jvfVarBuiltinOptions98 = builtinOptions(new SelectV2Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions98 != null ? ((SelectV2Options) jvfVarBuiltinOptions98).unpack() : null);
                break;
            case 99:
                jvf jvfVarBuiltinOptions99 = builtinOptions(new DensifyOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions99 != null ? ((DensifyOptions) jvfVarBuiltinOptions99).unpack() : null);
                break;
            case 100:
                jvf jvfVarBuiltinOptions100 = builtinOptions(new SegmentSumOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions100 != null ? ((SegmentSumOptions) jvfVarBuiltinOptions100).unpack() : null);
                break;
            case 101:
                jvf jvfVarBuiltinOptions101 = builtinOptions(new BatchMatMulOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions101 != null ? ((BatchMatMulOptions) jvfVarBuiltinOptions101).unpack() : null);
                break;
            case 102:
                jvf jvfVarBuiltinOptions102 = builtinOptions(new CumsumOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions102 != null ? ((CumsumOptions) jvfVarBuiltinOptions102).unpack() : null);
                break;
            case 103:
                jvf jvfVarBuiltinOptions103 = builtinOptions(new CallOnceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions103 != null ? ((CallOnceOptions) jvfVarBuiltinOptions103).unpack() : null);
                break;
            case 104:
                jvf jvfVarBuiltinOptions104 = builtinOptions(new BroadcastToOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions104 != null ? ((BroadcastToOptions) jvfVarBuiltinOptions104).unpack() : null);
                break;
            case 105:
                jvf jvfVarBuiltinOptions105 = builtinOptions(new Rfft2dOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions105 != null ? ((Rfft2dOptions) jvfVarBuiltinOptions105).unpack() : null);
                break;
            case 106:
                jvf jvfVarBuiltinOptions106 = builtinOptions(new Conv3DOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions106 != null ? ((Conv3DOptions) jvfVarBuiltinOptions106).unpack() : null);
                break;
            case BuiltinOperator.GATHER_ND /* 107 */:
                jvf jvfVarBuiltinOptions107 = builtinOptions(new HashtableOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions107 != null ? ((HashtableOptions) jvfVarBuiltinOptions107).unpack() : null);
                break;
            case 108:
                jvf jvfVarBuiltinOptions108 = builtinOptions(new HashtableFindOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions108 != null ? ((HashtableFindOptions) jvfVarBuiltinOptions108).unpack() : null);
                break;
            case 109:
                jvf jvfVarBuiltinOptions109 = builtinOptions(new HashtableImportOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions109 != null ? ((HashtableImportOptions) jvfVarBuiltinOptions109).unpack() : null);
                break;
            case BuiltinOperator.RANK /* 110 */:
                jvf jvfVarBuiltinOptions110 = builtinOptions(new HashtableSizeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions110 != null ? ((HashtableSizeOptions) jvfVarBuiltinOptions110).unpack() : null);
                break;
            case 111:
                jvf jvfVarBuiltinOptions111 = builtinOptions(new VarHandleOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions111 != null ? ((VarHandleOptions) jvfVarBuiltinOptions111).unpack() : null);
                break;
            case 112:
                jvf jvfVarBuiltinOptions112 = builtinOptions(new ReadVariableOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions112 != null ? ((ReadVariableOptions) jvfVarBuiltinOptions112).unpack() : null);
                break;
            case 113:
                jvf jvfVarBuiltinOptions113 = builtinOptions(new AssignVariableOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions113 != null ? ((AssignVariableOptions) jvfVarBuiltinOptions113).unpack() : null);
                break;
            case 114:
                jvf jvfVarBuiltinOptions114 = builtinOptions(new RandomOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions114 != null ? ((RandomOptions) jvfVarBuiltinOptions114).unpack() : null);
                break;
            case BuiltinOperator.MATRIX_SET_DIAG /* 115 */:
                jvf jvfVarBuiltinOptions115 = builtinOptions(new BucketizeOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions115 != null ? ((BucketizeOptions) jvfVarBuiltinOptions115).unpack() : null);
                break;
            case 116:
                jvf jvfVarBuiltinOptions116 = builtinOptions(new GeluOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions116 != null ? ((GeluOptions) jvfVarBuiltinOptions116).unpack() : null);
                break;
            case 117:
                jvf jvfVarBuiltinOptions117 = builtinOptions(new DynamicUpdateSliceOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions117 != null ? ((DynamicUpdateSliceOptions) jvfVarBuiltinOptions117).unpack() : null);
                break;
            case 118:
                jvf jvfVarBuiltinOptions118 = builtinOptions(new UnsortedSegmentProdOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions118 != null ? ((UnsortedSegmentProdOptions) jvfVarBuiltinOptions118).unpack() : null);
                break;
            case 119:
                jvf jvfVarBuiltinOptions119 = builtinOptions(new UnsortedSegmentMaxOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions119 != null ? ((UnsortedSegmentMaxOptions) jvfVarBuiltinOptions119).unpack() : null);
                break;
            case 120:
                jvf jvfVarBuiltinOptions120 = builtinOptions(new UnsortedSegmentMinOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions120 != null ? ((UnsortedSegmentMinOptions) jvfVarBuiltinOptions120).unpack() : null);
                break;
            case 121:
                jvf jvfVarBuiltinOptions121 = builtinOptions(new UnsortedSegmentSumOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions121 != null ? ((UnsortedSegmentSumOptions) jvfVarBuiltinOptions121).unpack() : null);
                break;
            case 122:
                jvf jvfVarBuiltinOptions122 = builtinOptions(new ATan2Options());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions122 != null ? ((ATan2Options) jvfVarBuiltinOptions122).unpack() : null);
                break;
            case 123:
                jvf jvfVarBuiltinOptions123 = builtinOptions(new SignOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions123 != null ? ((SignOptions) jvfVarBuiltinOptions123).unpack() : null);
                break;
            case 124:
                jvf jvfVarBuiltinOptions124 = builtinOptions(new BitcastOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions124 != null ? ((BitcastOptions) jvfVarBuiltinOptions124).unpack() : null);
                break;
            case 125:
                jvf jvfVarBuiltinOptions125 = builtinOptions(new BitwiseXorOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions125 != null ? ((BitwiseXorOptions) jvfVarBuiltinOptions125).unpack() : null);
                break;
            case 126:
                jvf jvfVarBuiltinOptions126 = builtinOptions(new RightShiftOptions());
                builtinOptionsUnion.setValue(jvfVarBuiltinOptions126 != null ? ((RightShiftOptions) jvfVarBuiltinOptions126).unpack() : null);
                break;
        }
        operatorT.setBuiltinOptions(builtinOptionsUnion);
        int[] iArr3 = new int[customOptionsLength()];
        for (int i3 = 0; i3 < customOptionsLength(); i3++) {
            iArr3[i3] = customOptions(i3);
        }
        operatorT.setCustomOptions(iArr3);
        operatorT.setCustomOptionsFormat(customOptionsFormat());
        boolean[] zArr = new boolean[mutatingVariableInputsLength()];
        for (int i4 = 0; i4 < mutatingVariableInputsLength(); i4++) {
            zArr[i4] = mutatingVariableInputs(i4);
        }
        operatorT.setMutatingVariableInputs(zArr);
        int[] iArr4 = new int[intermediatesLength()];
        for (int i5 = 0; i5 < intermediatesLength(); i5++) {
            iArr4[i5] = intermediates(i5);
        }
        operatorT.setIntermediates(iArr4);
    }

    public static int createCustomOptionsVector(vr5 vr5Var, ByteBuffer byteBuffer) {
        return vr5Var.createByteVector(byteBuffer);
    }

    public static Operator getRootAsOperator(ByteBuffer byteBuffer, Operator operator) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return operator.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public zi1 customOptionsVector(zi1 zi1Var) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return zi1Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public ev7 inputsVector(ev7 ev7Var) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public ev7 intermediatesVector(ev7 ev7Var) {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return ev7Var.__assign(__vector(i__offset), this.bb);
        }
        return null;
    }

    public m91 mutatingVariableInputsVector(m91 m91Var) {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return m91Var.__assign(__vector(i__offset), this.bb);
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
}
