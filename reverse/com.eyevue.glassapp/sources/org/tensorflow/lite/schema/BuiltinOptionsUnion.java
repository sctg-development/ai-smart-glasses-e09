package org.tensorflow.lite.schema;

import defpackage.vr5;

/* JADX INFO: loaded from: classes7.dex */
public class BuiltinOptionsUnion {
    private byte type = 0;
    private Object value = null;

    public static int pack(vr5 vr5Var, BuiltinOptionsUnion builtinOptionsUnion) {
        switch (builtinOptionsUnion.type) {
            case 1:
                return Conv2DOptions.pack(vr5Var, builtinOptionsUnion.asConv2DOptions());
            case 2:
                return DepthwiseConv2DOptions.pack(vr5Var, builtinOptionsUnion.asDepthwiseConv2DOptions());
            case 3:
                return ConcatEmbeddingsOptions.pack(vr5Var, builtinOptionsUnion.asConcatEmbeddingsOptions());
            case 4:
                return LSHProjectionOptions.pack(vr5Var, builtinOptionsUnion.asLSHProjectionOptions());
            case 5:
                return Pool2DOptions.pack(vr5Var, builtinOptionsUnion.asPool2DOptions());
            case 6:
                return SVDFOptions.pack(vr5Var, builtinOptionsUnion.asSVDFOptions());
            case 7:
                return RNNOptions.pack(vr5Var, builtinOptionsUnion.asRNNOptions());
            case 8:
                return FullyConnectedOptions.pack(vr5Var, builtinOptionsUnion.asFullyConnectedOptions());
            case 9:
                return SoftmaxOptions.pack(vr5Var, builtinOptionsUnion.asSoftmaxOptions());
            case 10:
                return ConcatenationOptions.pack(vr5Var, builtinOptionsUnion.asConcatenationOptions());
            case 11:
                return AddOptions.pack(vr5Var, builtinOptionsUnion.asAddOptions());
            case 12:
                return L2NormOptions.pack(vr5Var, builtinOptionsUnion.asL2NormOptions());
            case 13:
                return LocalResponseNormalizationOptions.pack(vr5Var, builtinOptionsUnion.asLocalResponseNormalizationOptions());
            case 14:
                return LSTMOptions.pack(vr5Var, builtinOptionsUnion.asLSTMOptions());
            case 15:
                return ResizeBilinearOptions.pack(vr5Var, builtinOptionsUnion.asResizeBilinearOptions());
            case 16:
                return CallOptions.pack(vr5Var, builtinOptionsUnion.asCallOptions());
            case 17:
                return ReshapeOptions.pack(vr5Var, builtinOptionsUnion.asReshapeOptions());
            case 18:
                return SkipGramOptions.pack(vr5Var, builtinOptionsUnion.asSkipGramOptions());
            case 19:
                return SpaceToDepthOptions.pack(vr5Var, builtinOptionsUnion.asSpaceToDepthOptions());
            case 20:
                return EmbeddingLookupSparseOptions.pack(vr5Var, builtinOptionsUnion.asEmbeddingLookupSparseOptions());
            case 21:
                return MulOptions.pack(vr5Var, builtinOptionsUnion.asMulOptions());
            case 22:
                return PadOptions.pack(vr5Var, builtinOptionsUnion.asPadOptions());
            case 23:
                return GatherOptions.pack(vr5Var, builtinOptionsUnion.asGatherOptions());
            case 24:
                return BatchToSpaceNDOptions.pack(vr5Var, builtinOptionsUnion.asBatchToSpaceNDOptions());
            case 25:
                return SpaceToBatchNDOptions.pack(vr5Var, builtinOptionsUnion.asSpaceToBatchNDOptions());
            case 26:
                return TransposeOptions.pack(vr5Var, builtinOptionsUnion.asTransposeOptions());
            case 27:
                return ReducerOptions.pack(vr5Var, builtinOptionsUnion.asReducerOptions());
            case 28:
                return SubOptions.pack(vr5Var, builtinOptionsUnion.asSubOptions());
            case 29:
                return DivOptions.pack(vr5Var, builtinOptionsUnion.asDivOptions());
            case 30:
                return SqueezeOptions.pack(vr5Var, builtinOptionsUnion.asSqueezeOptions());
            case 31:
                return SequenceRNNOptions.pack(vr5Var, builtinOptionsUnion.asSequenceRNNOptions());
            case 32:
                return StridedSliceOptions.pack(vr5Var, builtinOptionsUnion.asStridedSliceOptions());
            case 33:
                return ExpOptions.pack(vr5Var, builtinOptionsUnion.asExpOptions());
            case 34:
                return TopKV2Options.pack(vr5Var, builtinOptionsUnion.asTopKV2Options());
            case 35:
                return SplitOptions.pack(vr5Var, builtinOptionsUnion.asSplitOptions());
            case 36:
                return LogSoftmaxOptions.pack(vr5Var, builtinOptionsUnion.asLogSoftmaxOptions());
            case 37:
                return CastOptions.pack(vr5Var, builtinOptionsUnion.asCastOptions());
            case 38:
                return DequantizeOptions.pack(vr5Var, builtinOptionsUnion.asDequantizeOptions());
            case 39:
                return MaximumMinimumOptions.pack(vr5Var, builtinOptionsUnion.asMaximumMinimumOptions());
            case 40:
                return ArgMaxOptions.pack(vr5Var, builtinOptionsUnion.asArgMaxOptions());
            case 41:
                return LessOptions.pack(vr5Var, builtinOptionsUnion.asLessOptions());
            case 42:
                return NegOptions.pack(vr5Var, builtinOptionsUnion.asNegOptions());
            case 43:
                return PadV2Options.pack(vr5Var, builtinOptionsUnion.asPadV2Options());
            case 44:
                return GreaterOptions.pack(vr5Var, builtinOptionsUnion.asGreaterOptions());
            case 45:
                return GreaterEqualOptions.pack(vr5Var, builtinOptionsUnion.asGreaterEqualOptions());
            case 46:
                return LessEqualOptions.pack(vr5Var, builtinOptionsUnion.asLessEqualOptions());
            case 47:
                return SelectOptions.pack(vr5Var, builtinOptionsUnion.asSelectOptions());
            case 48:
                return SliceOptions.pack(vr5Var, builtinOptionsUnion.asSliceOptions());
            case 49:
                return TransposeConvOptions.pack(vr5Var, builtinOptionsUnion.asTransposeConvOptions());
            case 50:
                return SparseToDenseOptions.pack(vr5Var, builtinOptionsUnion.asSparseToDenseOptions());
            case 51:
                return TileOptions.pack(vr5Var, builtinOptionsUnion.asTileOptions());
            case 52:
                return ExpandDimsOptions.pack(vr5Var, builtinOptionsUnion.asExpandDimsOptions());
            case 53:
                return EqualOptions.pack(vr5Var, builtinOptionsUnion.asEqualOptions());
            case 54:
                return NotEqualOptions.pack(vr5Var, builtinOptionsUnion.asNotEqualOptions());
            case 55:
                return ShapeOptions.pack(vr5Var, builtinOptionsUnion.asShapeOptions());
            case 56:
                return PowOptions.pack(vr5Var, builtinOptionsUnion.asPowOptions());
            case 57:
                return ArgMinOptions.pack(vr5Var, builtinOptionsUnion.asArgMinOptions());
            case 58:
                return FakeQuantOptions.pack(vr5Var, builtinOptionsUnion.asFakeQuantOptions());
            case 59:
                return PackOptions.pack(vr5Var, builtinOptionsUnion.asPackOptions());
            case 60:
                return LogicalOrOptions.pack(vr5Var, builtinOptionsUnion.asLogicalOrOptions());
            case 61:
                return OneHotOptions.pack(vr5Var, builtinOptionsUnion.asOneHotOptions());
            case 62:
                return LogicalAndOptions.pack(vr5Var, builtinOptionsUnion.asLogicalAndOptions());
            case 63:
                return LogicalNotOptions.pack(vr5Var, builtinOptionsUnion.asLogicalNotOptions());
            case 64:
                return UnpackOptions.pack(vr5Var, builtinOptionsUnion.asUnpackOptions());
            case 65:
                return FloorDivOptions.pack(vr5Var, builtinOptionsUnion.asFloorDivOptions());
            case 66:
                return SquareOptions.pack(vr5Var, builtinOptionsUnion.asSquareOptions());
            case 67:
                return ZerosLikeOptions.pack(vr5Var, builtinOptionsUnion.asZerosLikeOptions());
            case 68:
                return FillOptions.pack(vr5Var, builtinOptionsUnion.asFillOptions());
            case 69:
                return BidirectionalSequenceLSTMOptions.pack(vr5Var, builtinOptionsUnion.asBidirectionalSequenceLSTMOptions());
            case 70:
                return BidirectionalSequenceRNNOptions.pack(vr5Var, builtinOptionsUnion.asBidirectionalSequenceRNNOptions());
            case 71:
                return UnidirectionalSequenceLSTMOptions.pack(vr5Var, builtinOptionsUnion.asUnidirectionalSequenceLSTMOptions());
            case 72:
                return FloorModOptions.pack(vr5Var, builtinOptionsUnion.asFloorModOptions());
            case 73:
                return RangeOptions.pack(vr5Var, builtinOptionsUnion.asRangeOptions());
            case 74:
                return ResizeNearestNeighborOptions.pack(vr5Var, builtinOptionsUnion.asResizeNearestNeighborOptions());
            case 75:
                return LeakyReluOptions.pack(vr5Var, builtinOptionsUnion.asLeakyReluOptions());
            case 76:
                return SquaredDifferenceOptions.pack(vr5Var, builtinOptionsUnion.asSquaredDifferenceOptions());
            case 77:
                return MirrorPadOptions.pack(vr5Var, builtinOptionsUnion.asMirrorPadOptions());
            case 78:
                return AbsOptions.pack(vr5Var, builtinOptionsUnion.asAbsOptions());
            case 79:
                return SplitVOptions.pack(vr5Var, builtinOptionsUnion.asSplitVOptions());
            case 80:
                return UniqueOptions.pack(vr5Var, builtinOptionsUnion.asUniqueOptions());
            case 81:
                return ReverseV2Options.pack(vr5Var, builtinOptionsUnion.asReverseV2Options());
            case 82:
                return AddNOptions.pack(vr5Var, builtinOptionsUnion.asAddNOptions());
            case 83:
                return GatherNdOptions.pack(vr5Var, builtinOptionsUnion.asGatherNdOptions());
            case 84:
                return CosOptions.pack(vr5Var, builtinOptionsUnion.asCosOptions());
            case 85:
                return WhereOptions.pack(vr5Var, builtinOptionsUnion.asWhereOptions());
            case 86:
                return RankOptions.pack(vr5Var, builtinOptionsUnion.asRankOptions());
            case 87:
                return ReverseSequenceOptions.pack(vr5Var, builtinOptionsUnion.asReverseSequenceOptions());
            case 88:
                return MatrixDiagOptions.pack(vr5Var, builtinOptionsUnion.asMatrixDiagOptions());
            case 89:
                return QuantizeOptions.pack(vr5Var, builtinOptionsUnion.asQuantizeOptions());
            case 90:
                return MatrixSetDiagOptions.pack(vr5Var, builtinOptionsUnion.asMatrixSetDiagOptions());
            case 91:
                return HardSwishOptions.pack(vr5Var, builtinOptionsUnion.asHardSwishOptions());
            case 92:
                return IfOptions.pack(vr5Var, builtinOptionsUnion.asIfOptions());
            case 93:
                return WhileOptions.pack(vr5Var, builtinOptionsUnion.asWhileOptions());
            case 94:
                return DepthToSpaceOptions.pack(vr5Var, builtinOptionsUnion.asDepthToSpaceOptions());
            case 95:
                return NonMaxSuppressionV4Options.pack(vr5Var, builtinOptionsUnion.asNonMaxSuppressionV4Options());
            case 96:
                return NonMaxSuppressionV5Options.pack(vr5Var, builtinOptionsUnion.asNonMaxSuppressionV5Options());
            case 97:
                return ScatterNdOptions.pack(vr5Var, builtinOptionsUnion.asScatterNdOptions());
            case 98:
                return SelectV2Options.pack(vr5Var, builtinOptionsUnion.asSelectV2Options());
            case 99:
                return DensifyOptions.pack(vr5Var, builtinOptionsUnion.asDensifyOptions());
            case 100:
                return SegmentSumOptions.pack(vr5Var, builtinOptionsUnion.asSegmentSumOptions());
            case 101:
                return BatchMatMulOptions.pack(vr5Var, builtinOptionsUnion.asBatchMatMulOptions());
            case 102:
                return CumsumOptions.pack(vr5Var, builtinOptionsUnion.asCumsumOptions());
            case 103:
                return CallOnceOptions.pack(vr5Var, builtinOptionsUnion.asCallOnceOptions());
            case 104:
                return BroadcastToOptions.pack(vr5Var, builtinOptionsUnion.asBroadcastToOptions());
            case 105:
                return Rfft2dOptions.pack(vr5Var, builtinOptionsUnion.asRfft2dOptions());
            case 106:
                return Conv3DOptions.pack(vr5Var, builtinOptionsUnion.asConv3DOptions());
            case BuiltinOperator.GATHER_ND /* 107 */:
                return HashtableOptions.pack(vr5Var, builtinOptionsUnion.asHashtableOptions());
            case 108:
                return HashtableFindOptions.pack(vr5Var, builtinOptionsUnion.asHashtableFindOptions());
            case 109:
                return HashtableImportOptions.pack(vr5Var, builtinOptionsUnion.asHashtableImportOptions());
            case BuiltinOperator.RANK /* 110 */:
                return HashtableSizeOptions.pack(vr5Var, builtinOptionsUnion.asHashtableSizeOptions());
            case 111:
                return VarHandleOptions.pack(vr5Var, builtinOptionsUnion.asVarHandleOptions());
            case 112:
                return ReadVariableOptions.pack(vr5Var, builtinOptionsUnion.asReadVariableOptions());
            case 113:
                return AssignVariableOptions.pack(vr5Var, builtinOptionsUnion.asAssignVariableOptions());
            case 114:
                return RandomOptions.pack(vr5Var, builtinOptionsUnion.asRandomOptions());
            case BuiltinOperator.MATRIX_SET_DIAG /* 115 */:
                return BucketizeOptions.pack(vr5Var, builtinOptionsUnion.asBucketizeOptions());
            case 116:
                return GeluOptions.pack(vr5Var, builtinOptionsUnion.asGeluOptions());
            case 117:
                return DynamicUpdateSliceOptions.pack(vr5Var, builtinOptionsUnion.asDynamicUpdateSliceOptions());
            case 118:
                return UnsortedSegmentProdOptions.pack(vr5Var, builtinOptionsUnion.asUnsortedSegmentProdOptions());
            case 119:
                return UnsortedSegmentMaxOptions.pack(vr5Var, builtinOptionsUnion.asUnsortedSegmentMaxOptions());
            case 120:
                return UnsortedSegmentMinOptions.pack(vr5Var, builtinOptionsUnion.asUnsortedSegmentMinOptions());
            case 121:
                return UnsortedSegmentSumOptions.pack(vr5Var, builtinOptionsUnion.asUnsortedSegmentSumOptions());
            case 122:
                return ATan2Options.pack(vr5Var, builtinOptionsUnion.asATan2Options());
            case 123:
                return SignOptions.pack(vr5Var, builtinOptionsUnion.asSignOptions());
            case 124:
                return BitcastOptions.pack(vr5Var, builtinOptionsUnion.asBitcastOptions());
            case 125:
                return BitwiseXorOptions.pack(vr5Var, builtinOptionsUnion.asBitwiseXorOptions());
            case 126:
                return RightShiftOptions.pack(vr5Var, builtinOptionsUnion.asRightShiftOptions());
            default:
                return 0;
        }
    }

    public ATan2OptionsT asATan2Options() {
        return (ATan2OptionsT) this.value;
    }

    public AbsOptionsT asAbsOptions() {
        return (AbsOptionsT) this.value;
    }

    public AddNOptionsT asAddNOptions() {
        return (AddNOptionsT) this.value;
    }

    public AddOptionsT asAddOptions() {
        return (AddOptionsT) this.value;
    }

    public ArgMaxOptionsT asArgMaxOptions() {
        return (ArgMaxOptionsT) this.value;
    }

    public ArgMinOptionsT asArgMinOptions() {
        return (ArgMinOptionsT) this.value;
    }

    public AssignVariableOptionsT asAssignVariableOptions() {
        return (AssignVariableOptionsT) this.value;
    }

    public BatchMatMulOptionsT asBatchMatMulOptions() {
        return (BatchMatMulOptionsT) this.value;
    }

    public BatchToSpaceNDOptionsT asBatchToSpaceNDOptions() {
        return (BatchToSpaceNDOptionsT) this.value;
    }

    public BidirectionalSequenceLSTMOptionsT asBidirectionalSequenceLSTMOptions() {
        return (BidirectionalSequenceLSTMOptionsT) this.value;
    }

    public BidirectionalSequenceRNNOptionsT asBidirectionalSequenceRNNOptions() {
        return (BidirectionalSequenceRNNOptionsT) this.value;
    }

    public BitcastOptionsT asBitcastOptions() {
        return (BitcastOptionsT) this.value;
    }

    public BitwiseXorOptionsT asBitwiseXorOptions() {
        return (BitwiseXorOptionsT) this.value;
    }

    public BroadcastToOptionsT asBroadcastToOptions() {
        return (BroadcastToOptionsT) this.value;
    }

    public BucketizeOptionsT asBucketizeOptions() {
        return (BucketizeOptionsT) this.value;
    }

    public CallOnceOptionsT asCallOnceOptions() {
        return (CallOnceOptionsT) this.value;
    }

    public CallOptionsT asCallOptions() {
        return (CallOptionsT) this.value;
    }

    public CastOptionsT asCastOptions() {
        return (CastOptionsT) this.value;
    }

    public ConcatEmbeddingsOptionsT asConcatEmbeddingsOptions() {
        return (ConcatEmbeddingsOptionsT) this.value;
    }

    public ConcatenationOptionsT asConcatenationOptions() {
        return (ConcatenationOptionsT) this.value;
    }

    public Conv2DOptionsT asConv2DOptions() {
        return (Conv2DOptionsT) this.value;
    }

    public Conv3DOptionsT asConv3DOptions() {
        return (Conv3DOptionsT) this.value;
    }

    public CosOptionsT asCosOptions() {
        return (CosOptionsT) this.value;
    }

    public CumsumOptionsT asCumsumOptions() {
        return (CumsumOptionsT) this.value;
    }

    public DensifyOptionsT asDensifyOptions() {
        return (DensifyOptionsT) this.value;
    }

    public DepthToSpaceOptionsT asDepthToSpaceOptions() {
        return (DepthToSpaceOptionsT) this.value;
    }

    public DepthwiseConv2DOptionsT asDepthwiseConv2DOptions() {
        return (DepthwiseConv2DOptionsT) this.value;
    }

    public DequantizeOptionsT asDequantizeOptions() {
        return (DequantizeOptionsT) this.value;
    }

    public DivOptionsT asDivOptions() {
        return (DivOptionsT) this.value;
    }

    public DynamicUpdateSliceOptionsT asDynamicUpdateSliceOptions() {
        return (DynamicUpdateSliceOptionsT) this.value;
    }

    public EmbeddingLookupSparseOptionsT asEmbeddingLookupSparseOptions() {
        return (EmbeddingLookupSparseOptionsT) this.value;
    }

    public EqualOptionsT asEqualOptions() {
        return (EqualOptionsT) this.value;
    }

    public ExpOptionsT asExpOptions() {
        return (ExpOptionsT) this.value;
    }

    public ExpandDimsOptionsT asExpandDimsOptions() {
        return (ExpandDimsOptionsT) this.value;
    }

    public FakeQuantOptionsT asFakeQuantOptions() {
        return (FakeQuantOptionsT) this.value;
    }

    public FillOptionsT asFillOptions() {
        return (FillOptionsT) this.value;
    }

    public FloorDivOptionsT asFloorDivOptions() {
        return (FloorDivOptionsT) this.value;
    }

    public FloorModOptionsT asFloorModOptions() {
        return (FloorModOptionsT) this.value;
    }

    public FullyConnectedOptionsT asFullyConnectedOptions() {
        return (FullyConnectedOptionsT) this.value;
    }

    public GatherNdOptionsT asGatherNdOptions() {
        return (GatherNdOptionsT) this.value;
    }

    public GatherOptionsT asGatherOptions() {
        return (GatherOptionsT) this.value;
    }

    public GeluOptionsT asGeluOptions() {
        return (GeluOptionsT) this.value;
    }

    public GreaterEqualOptionsT asGreaterEqualOptions() {
        return (GreaterEqualOptionsT) this.value;
    }

    public GreaterOptionsT asGreaterOptions() {
        return (GreaterOptionsT) this.value;
    }

    public HardSwishOptionsT asHardSwishOptions() {
        return (HardSwishOptionsT) this.value;
    }

    public HashtableFindOptionsT asHashtableFindOptions() {
        return (HashtableFindOptionsT) this.value;
    }

    public HashtableImportOptionsT asHashtableImportOptions() {
        return (HashtableImportOptionsT) this.value;
    }

    public HashtableOptionsT asHashtableOptions() {
        return (HashtableOptionsT) this.value;
    }

    public HashtableSizeOptionsT asHashtableSizeOptions() {
        return (HashtableSizeOptionsT) this.value;
    }

    public IfOptionsT asIfOptions() {
        return (IfOptionsT) this.value;
    }

    public L2NormOptionsT asL2NormOptions() {
        return (L2NormOptionsT) this.value;
    }

    public LSHProjectionOptionsT asLSHProjectionOptions() {
        return (LSHProjectionOptionsT) this.value;
    }

    public LSTMOptionsT asLSTMOptions() {
        return (LSTMOptionsT) this.value;
    }

    public LeakyReluOptionsT asLeakyReluOptions() {
        return (LeakyReluOptionsT) this.value;
    }

    public LessEqualOptionsT asLessEqualOptions() {
        return (LessEqualOptionsT) this.value;
    }

    public LessOptionsT asLessOptions() {
        return (LessOptionsT) this.value;
    }

    public LocalResponseNormalizationOptionsT asLocalResponseNormalizationOptions() {
        return (LocalResponseNormalizationOptionsT) this.value;
    }

    public LogSoftmaxOptionsT asLogSoftmaxOptions() {
        return (LogSoftmaxOptionsT) this.value;
    }

    public LogicalAndOptionsT asLogicalAndOptions() {
        return (LogicalAndOptionsT) this.value;
    }

    public LogicalNotOptionsT asLogicalNotOptions() {
        return (LogicalNotOptionsT) this.value;
    }

    public LogicalOrOptionsT asLogicalOrOptions() {
        return (LogicalOrOptionsT) this.value;
    }

    public MatrixDiagOptionsT asMatrixDiagOptions() {
        return (MatrixDiagOptionsT) this.value;
    }

    public MatrixSetDiagOptionsT asMatrixSetDiagOptions() {
        return (MatrixSetDiagOptionsT) this.value;
    }

    public MaximumMinimumOptionsT asMaximumMinimumOptions() {
        return (MaximumMinimumOptionsT) this.value;
    }

    public MirrorPadOptionsT asMirrorPadOptions() {
        return (MirrorPadOptionsT) this.value;
    }

    public MulOptionsT asMulOptions() {
        return (MulOptionsT) this.value;
    }

    public NegOptionsT asNegOptions() {
        return (NegOptionsT) this.value;
    }

    public NonMaxSuppressionV4OptionsT asNonMaxSuppressionV4Options() {
        return (NonMaxSuppressionV4OptionsT) this.value;
    }

    public NonMaxSuppressionV5OptionsT asNonMaxSuppressionV5Options() {
        return (NonMaxSuppressionV5OptionsT) this.value;
    }

    public NotEqualOptionsT asNotEqualOptions() {
        return (NotEqualOptionsT) this.value;
    }

    public OneHotOptionsT asOneHotOptions() {
        return (OneHotOptionsT) this.value;
    }

    public PackOptionsT asPackOptions() {
        return (PackOptionsT) this.value;
    }

    public PadOptionsT asPadOptions() {
        return (PadOptionsT) this.value;
    }

    public PadV2OptionsT asPadV2Options() {
        return (PadV2OptionsT) this.value;
    }

    public Pool2DOptionsT asPool2DOptions() {
        return (Pool2DOptionsT) this.value;
    }

    public PowOptionsT asPowOptions() {
        return (PowOptionsT) this.value;
    }

    public QuantizeOptionsT asQuantizeOptions() {
        return (QuantizeOptionsT) this.value;
    }

    public RNNOptionsT asRNNOptions() {
        return (RNNOptionsT) this.value;
    }

    public RandomOptionsT asRandomOptions() {
        return (RandomOptionsT) this.value;
    }

    public RangeOptionsT asRangeOptions() {
        return (RangeOptionsT) this.value;
    }

    public RankOptionsT asRankOptions() {
        return (RankOptionsT) this.value;
    }

    public ReadVariableOptionsT asReadVariableOptions() {
        return (ReadVariableOptionsT) this.value;
    }

    public ReducerOptionsT asReducerOptions() {
        return (ReducerOptionsT) this.value;
    }

    public ReshapeOptionsT asReshapeOptions() {
        return (ReshapeOptionsT) this.value;
    }

    public ResizeBilinearOptionsT asResizeBilinearOptions() {
        return (ResizeBilinearOptionsT) this.value;
    }

    public ResizeNearestNeighborOptionsT asResizeNearestNeighborOptions() {
        return (ResizeNearestNeighborOptionsT) this.value;
    }

    public ReverseSequenceOptionsT asReverseSequenceOptions() {
        return (ReverseSequenceOptionsT) this.value;
    }

    public ReverseV2OptionsT asReverseV2Options() {
        return (ReverseV2OptionsT) this.value;
    }

    public Rfft2dOptionsT asRfft2dOptions() {
        return (Rfft2dOptionsT) this.value;
    }

    public RightShiftOptionsT asRightShiftOptions() {
        return (RightShiftOptionsT) this.value;
    }

    public SVDFOptionsT asSVDFOptions() {
        return (SVDFOptionsT) this.value;
    }

    public ScatterNdOptionsT asScatterNdOptions() {
        return (ScatterNdOptionsT) this.value;
    }

    public SegmentSumOptionsT asSegmentSumOptions() {
        return (SegmentSumOptionsT) this.value;
    }

    public SelectOptionsT asSelectOptions() {
        return (SelectOptionsT) this.value;
    }

    public SelectV2OptionsT asSelectV2Options() {
        return (SelectV2OptionsT) this.value;
    }

    public SequenceRNNOptionsT asSequenceRNNOptions() {
        return (SequenceRNNOptionsT) this.value;
    }

    public ShapeOptionsT asShapeOptions() {
        return (ShapeOptionsT) this.value;
    }

    public SignOptionsT asSignOptions() {
        return (SignOptionsT) this.value;
    }

    public SkipGramOptionsT asSkipGramOptions() {
        return (SkipGramOptionsT) this.value;
    }

    public SliceOptionsT asSliceOptions() {
        return (SliceOptionsT) this.value;
    }

    public SoftmaxOptionsT asSoftmaxOptions() {
        return (SoftmaxOptionsT) this.value;
    }

    public SpaceToBatchNDOptionsT asSpaceToBatchNDOptions() {
        return (SpaceToBatchNDOptionsT) this.value;
    }

    public SpaceToDepthOptionsT asSpaceToDepthOptions() {
        return (SpaceToDepthOptionsT) this.value;
    }

    public SparseToDenseOptionsT asSparseToDenseOptions() {
        return (SparseToDenseOptionsT) this.value;
    }

    public SplitOptionsT asSplitOptions() {
        return (SplitOptionsT) this.value;
    }

    public SplitVOptionsT asSplitVOptions() {
        return (SplitVOptionsT) this.value;
    }

    public SquareOptionsT asSquareOptions() {
        return (SquareOptionsT) this.value;
    }

    public SquaredDifferenceOptionsT asSquaredDifferenceOptions() {
        return (SquaredDifferenceOptionsT) this.value;
    }

    public SqueezeOptionsT asSqueezeOptions() {
        return (SqueezeOptionsT) this.value;
    }

    public StridedSliceOptionsT asStridedSliceOptions() {
        return (StridedSliceOptionsT) this.value;
    }

    public SubOptionsT asSubOptions() {
        return (SubOptionsT) this.value;
    }

    public TileOptionsT asTileOptions() {
        return (TileOptionsT) this.value;
    }

    public TopKV2OptionsT asTopKV2Options() {
        return (TopKV2OptionsT) this.value;
    }

    public TransposeConvOptionsT asTransposeConvOptions() {
        return (TransposeConvOptionsT) this.value;
    }

    public TransposeOptionsT asTransposeOptions() {
        return (TransposeOptionsT) this.value;
    }

    public UnidirectionalSequenceLSTMOptionsT asUnidirectionalSequenceLSTMOptions() {
        return (UnidirectionalSequenceLSTMOptionsT) this.value;
    }

    public UniqueOptionsT asUniqueOptions() {
        return (UniqueOptionsT) this.value;
    }

    public UnpackOptionsT asUnpackOptions() {
        return (UnpackOptionsT) this.value;
    }

    public UnsortedSegmentMaxOptionsT asUnsortedSegmentMaxOptions() {
        return (UnsortedSegmentMaxOptionsT) this.value;
    }

    public UnsortedSegmentMinOptionsT asUnsortedSegmentMinOptions() {
        return (UnsortedSegmentMinOptionsT) this.value;
    }

    public UnsortedSegmentProdOptionsT asUnsortedSegmentProdOptions() {
        return (UnsortedSegmentProdOptionsT) this.value;
    }

    public UnsortedSegmentSumOptionsT asUnsortedSegmentSumOptions() {
        return (UnsortedSegmentSumOptionsT) this.value;
    }

    public VarHandleOptionsT asVarHandleOptions() {
        return (VarHandleOptionsT) this.value;
    }

    public WhereOptionsT asWhereOptions() {
        return (WhereOptionsT) this.value;
    }

    public WhileOptionsT asWhileOptions() {
        return (WhileOptionsT) this.value;
    }

    public ZerosLikeOptionsT asZerosLikeOptions() {
        return (ZerosLikeOptionsT) this.value;
    }

    public byte getType() {
        return this.type;
    }

    public Object getValue() {
        return this.value;
    }

    public void setType(byte b) {
        this.type = b;
    }

    public void setValue(Object obj) {
        this.value = obj;
    }
}
