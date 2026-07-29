package org.tensorflow.lite.support.metadata.schema;

import defpackage.vr5;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ModelMetadataT {
    private String name = null;
    private String description = null;
    private String version = null;
    private SubGraphMetadataT[] subgraphMetadata = null;
    private String author = null;
    private String license = null;
    private AssociatedFileT[] associatedFiles = null;
    private String minParserVersion = null;

    public static ModelMetadataT deserializeFromBinary(byte[] bArr) {
        return ModelMetadata.getRootAsModelMetadata(ByteBuffer.wrap(bArr)).unpack();
    }

    public AssociatedFileT[] getAssociatedFiles() {
        return this.associatedFiles;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLicense() {
        return this.license;
    }

    public String getMinParserVersion() {
        return this.minParserVersion;
    }

    public String getName() {
        return this.name;
    }

    public SubGraphMetadataT[] getSubgraphMetadata() {
        return this.subgraphMetadata;
    }

    public String getVersion() {
        return this.version;
    }

    public byte[] serializeToBinary() {
        vr5 vr5Var = new vr5();
        ModelMetadata.finishModelMetadataBuffer(vr5Var, ModelMetadata.pack(vr5Var, this));
        return vr5Var.sizedByteArray();
    }

    public void setAssociatedFiles(AssociatedFileT[] associatedFileTArr) {
        this.associatedFiles = associatedFileTArr;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setLicense(String str) {
        this.license = str;
    }

    public void setMinParserVersion(String str) {
        this.minParserVersion = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSubgraphMetadata(SubGraphMetadataT[] subGraphMetadataTArr) {
        this.subgraphMetadata = subGraphMetadataTArr;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
