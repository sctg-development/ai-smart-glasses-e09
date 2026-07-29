package org.tensorflow.lite.support.metadata;

import defpackage.j1b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.zip.ZipException;
import org.tensorflow.lite.support.metadata.schema.ModelMetadata;
import org.tensorflow.lite.support.metadata.schema.TensorMetadata;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataExtractor {

    @j1b
    private final ModelMetadataInfo metadataInfo;
    private final ModelInfo modelInfo;

    @j1b
    private final ZipFile zipFile;

    public static class QuantizationParams {
        private final float scale;
        private final int zeroPoint;

        public QuantizationParams(float f, int i) {
            this.scale = f;
            this.zeroPoint = i;
        }

        public float getScale() {
            return this.scale;
        }

        public int getZeroPoint() {
            return this.zeroPoint;
        }
    }

    public MetadataExtractor(ByteBuffer byteBuffer) throws IOException {
        ModelInfo modelInfo = new ModelInfo(byteBuffer);
        this.modelInfo = modelInfo;
        ByteBuffer metadataBuffer = modelInfo.getMetadataBuffer();
        if (metadataBuffer != null) {
            ModelMetadataInfo modelMetadataInfo = new ModelMetadataInfo(metadataBuffer);
            this.metadataInfo = modelMetadataInfo;
            if (!isMinimumParserVersionSatisfied()) {
                System.err.printf("<Warning> Some fields in the metadata belong to a future schema. The minimum parser version required is %s, but the version of the current metadata parser is %s", modelMetadataInfo.getMininumParserVersion(), MetadataParser.VERSION);
            }
            Preconditions.checkArgument(modelInfo.getInputTensorCount() == modelMetadataInfo.getInputTensorCount(), String.format("The number of input tensors in the model is %d. The number of input tensors that recorded in the metadata is %d. These two values does not match.", Integer.valueOf(modelInfo.getInputTensorCount()), Integer.valueOf(modelMetadataInfo.getInputTensorCount())));
            Preconditions.checkArgument(modelInfo.getOutputTensorCount() == modelMetadataInfo.getOutputTensorCount(), String.format("The number of output tensors in the model is %d. The number of output tensors that recorded in the metadata is %d. These two values does not match.", Integer.valueOf(modelInfo.getOutputTensorCount()), Integer.valueOf(modelMetadataInfo.getOutputTensorCount())));
        } else {
            this.metadataInfo = null;
        }
        this.zipFile = createZipFile(byteBuffer);
    }

    private void assertMetadataInfo() {
        if (this.metadataInfo == null) {
            throw new IllegalStateException("This model does not contain model metadata.");
        }
    }

    private void assertZipFile() {
        if (this.zipFile == null) {
            throw new IllegalStateException("This model does not contain associated files, and is not a Zip file.");
        }
    }

    private static int compareVersions(String str, String str2) {
        String[] strArrSplit = str.split("\\.", 0);
        String[] strArrSplit2 = str2.split("\\.", 0);
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            int iCompareTo = Integer.valueOf(i < strArrSplit.length ? Integer.parseInt(strArrSplit[i]) : 0).compareTo(Integer.valueOf(i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i]) : 0));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i++;
        }
        return 0;
    }

    @j1b
    private static ZipFile createZipFile(ByteBuffer byteBuffer) throws IOException {
        try {
            return ZipFile.createFrom(new ByteBufferChannel(byteBuffer));
        } catch (ZipException unused) {
            return null;
        }
    }

    public InputStream getAssociatedFile(String str) {
        assertZipFile();
        return this.zipFile.getRawInputStream(str);
    }

    public Set<String> getAssociatedFileNames() {
        assertZipFile();
        return this.zipFile.getFileNames();
    }

    public int getInputTensorCount() {
        return this.modelInfo.getInputTensorCount();
    }

    @j1b
    public TensorMetadata getInputTensorMetadata(int i) {
        assertMetadataInfo();
        return this.metadataInfo.getInputTensorMetadata(i);
    }

    public QuantizationParams getInputTensorQuantizationParams(int i) {
        return this.modelInfo.getQuantizationParams(this.modelInfo.getInputTensor(i));
    }

    public int[] getInputTensorShape(int i) {
        return this.modelInfo.getInputTensorShape(i);
    }

    public byte getInputTensorType(int i) {
        return this.modelInfo.getInputTensorType(i);
    }

    public ModelMetadata getModelMetadata() {
        assertMetadataInfo();
        return this.metadataInfo.getModelMetadata();
    }

    public int getOutputTensorCount() {
        return this.modelInfo.getOutputTensorCount();
    }

    @j1b
    public TensorMetadata getOutputTensorMetadata(int i) {
        assertMetadataInfo();
        return this.metadataInfo.getOutputTensorMetadata(i);
    }

    public QuantizationParams getOutputTensorQuantizationParams(int i) {
        return this.modelInfo.getQuantizationParams(this.modelInfo.getOutputTensor(i));
    }

    public int[] getOutputTensorShape(int i) {
        return this.modelInfo.getOutputTensorShape(i);
    }

    public byte getOutputTensorType(int i) {
        return this.modelInfo.getOutputTensorType(i);
    }

    public boolean hasMetadata() {
        return this.metadataInfo != null;
    }

    public final boolean isMinimumParserVersionSatisfied() {
        String mininumParserVersion = this.metadataInfo.getMininumParserVersion();
        return mininumParserVersion == null || compareVersions(mininumParserVersion, MetadataParser.VERSION) <= 0;
    }
}
