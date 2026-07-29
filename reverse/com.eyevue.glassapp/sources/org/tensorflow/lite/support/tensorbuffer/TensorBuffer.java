package org.tensorflow.lite.support.tensorbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TensorBuffer {
    protected ByteBuffer buffer;
    protected int flatSize = -1;
    protected final boolean isDynamic = true;
    protected int[] shape;

    /* JADX INFO: renamed from: org.tensorflow.lite.support.tensorbuffer.TensorBuffer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$tensorflow$lite$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$org$tensorflow$lite$DataType = iArr;
            try {
                iArr[DataType.FLOAT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$tensorflow$lite$DataType[DataType.UINT8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public TensorBuffer(int[] shape) {
        allocateMemory(shape);
    }

    private void allocateMemory(int[] shape) {
        SupportPreconditions.checkNotNull(shape, "TensorBuffer shape cannot be null.");
        SupportPreconditions.checkArgument(isShapeValid(shape), "Values in TensorBuffer shape should be non-negative.");
        int iComputeFlatSize = computeFlatSize(shape);
        this.shape = (int[]) shape.clone();
        if (this.flatSize == iComputeFlatSize) {
            return;
        }
        this.flatSize = iComputeFlatSize;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iComputeFlatSize * getTypeSize());
        this.buffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
    }

    private void assertShapeIsCorrect() {
        SupportPreconditions.checkState(this.buffer.limit() == getTypeSize() * computeFlatSize(this.shape), String.format("The size of underlying ByteBuffer (%d) and the shape (%s) do not match. The ByteBuffer may have been changed.", Integer.valueOf(this.buffer.limit()), Arrays.toString(this.shape)));
    }

    public static int computeFlatSize(int[] shape) {
        SupportPreconditions.checkNotNull(shape, "Shape cannot be null.");
        int i = 1;
        for (int i2 : shape) {
            i *= i2;
        }
        return i;
    }

    public static TensorBuffer createDynamic(DataType dataType) {
        int i = AnonymousClass1.$SwitchMap$org$tensorflow$lite$DataType[dataType.ordinal()];
        if (i == 1) {
            return new TensorBufferFloat();
        }
        if (i == 2) {
            return new TensorBufferUint8();
        }
        throw new AssertionError("TensorBuffer does not support data type: " + dataType);
    }

    public static TensorBuffer createFixedSize(int[] shape, DataType dataType) {
        int i = AnonymousClass1.$SwitchMap$org$tensorflow$lite$DataType[dataType.ordinal()];
        if (i == 1) {
            return new TensorBufferFloat(shape);
        }
        if (i == 2) {
            return new TensorBufferUint8(shape);
        }
        throw new AssertionError("TensorBuffer does not support data type: " + dataType);
    }

    public static TensorBuffer createFrom(TensorBuffer buffer, DataType dataType) {
        SupportPreconditions.checkNotNull(buffer, "Cannot create a buffer from null");
        TensorBuffer tensorBufferCreateDynamic = buffer.isDynamic() ? createDynamic(dataType) : createFixedSize(buffer.shape, dataType);
        DataType dataType2 = buffer.getDataType();
        DataType dataType3 = DataType.FLOAT32;
        if (dataType2 == dataType3 && dataType == dataType3) {
            tensorBufferCreateDynamic.loadArray(buffer.getFloatArray(), buffer.shape);
        } else {
            tensorBufferCreateDynamic.loadArray(buffer.getIntArray(), buffer.shape);
        }
        return tensorBufferCreateDynamic;
    }

    private static boolean isShapeValid(int[] shape) {
        if (shape.length == 0) {
            return true;
        }
        for (int i : shape) {
            if (i < 0) {
                return false;
            }
        }
        return true;
    }

    public synchronized void copyByteBufferIfReadOnly() {
        if (this.buffer.isReadOnly()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.buffer.capacity());
            byteBufferAllocateDirect.order(this.buffer.order());
            byteBufferAllocateDirect.put(this.buffer);
            byteBufferAllocateDirect.rewind();
            this.buffer = byteBufferAllocateDirect;
        }
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public abstract DataType getDataType();

    public int getFlatSize() {
        assertShapeIsCorrect();
        return this.flatSize;
    }

    public abstract float[] getFloatArray();

    public abstract float getFloatValue(int absIndex);

    public abstract int[] getIntArray();

    public abstract int getIntValue(int absIndex);

    public int[] getShape() {
        assertShapeIsCorrect();
        int[] iArr = this.shape;
        return Arrays.copyOf(iArr, iArr.length);
    }

    public abstract int getTypeSize();

    public boolean isDynamic() {
        return this.isDynamic;
    }

    public abstract void loadArray(float[] src, int[] shape);

    public void loadArray(int[] src) {
        loadArray(src, this.shape);
    }

    public abstract void loadArray(int[] src, int[] shape);

    public void loadBuffer(ByteBuffer buffer, int[] shape) {
        SupportPreconditions.checkNotNull(buffer, "Byte buffer cannot be null.");
        SupportPreconditions.checkArgument(isShapeValid(shape), "Values in TensorBuffer shape should be non-negative.");
        int iComputeFlatSize = computeFlatSize(shape);
        SupportPreconditions.checkArgument(buffer.limit() == getTypeSize() * iComputeFlatSize, "The size of byte buffer and the shape do not match. Expected: " + (getTypeSize() * iComputeFlatSize) + " Actual: " + buffer.limit());
        if (!this.isDynamic) {
            SupportPreconditions.checkArgument(Arrays.equals(shape, this.shape));
        }
        this.shape = (int[]) shape.clone();
        this.flatSize = iComputeFlatSize;
        buffer.rewind();
        this.buffer = buffer;
    }

    public void resize(int[] shape) {
        if (this.isDynamic) {
            allocateMemory(shape);
        } else {
            SupportPreconditions.checkArgument(Arrays.equals(shape, this.shape));
            this.shape = (int[]) shape.clone();
        }
    }

    public void loadArray(float[] src) {
        loadArray(src, this.shape);
    }

    public TensorBuffer() {
        allocateMemory(new int[]{0});
    }

    public void loadBuffer(ByteBuffer buffer) {
        loadBuffer(buffer, this.shape);
    }
}
