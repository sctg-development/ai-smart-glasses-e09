package org.apache.commons.compress.harmony.unpack200;

import defpackage.wja;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;

/* JADX INFO: loaded from: classes7.dex */
public class SegmentHeader {
    private static final int[] magic = {202, 254, 208, 13};
    private int archiveMajor;
    private int archiveMinor;
    private long archiveModtime;
    private long archiveSize;
    private int archiveSizeOffset;
    private int attributeDefinitionCount;
    private InputStream bandHeadersInputStream;
    private int bandHeadersSize;
    private int classCount;
    private int cpClassCount;
    private int cpDescriptorCount;
    private int cpDoubleCount;
    private int cpFieldCount;
    private int cpFloatCount;
    private int cpIMethodCount;
    private int cpIntCount;
    private int cpLongCount;
    private int cpMethodCount;
    private int cpSignatureCount;
    private int cpStringCount;
    private int cpUTF8Count;
    private int defaultClassMajorVersion;
    private int defaultClassMinorVersion;
    private int innerClassCount;
    private int numberOfFiles;
    private SegmentOptions options;
    private final Segment segment;
    private int segmentsRemaining;

    public SegmentHeader(Segment segment) {
        this.segment = segment;
    }

    private int decodeScalar(String str, InputStream inputStream, BHSDCodec bHSDCodec) throws Pack200Exception, IOException {
        int iDecode = bHSDCodec.decode(inputStream);
        this.segment.log(2, "Parsed #" + str + " as " + iDecode);
        return iDecode;
    }

    private void parseArchiveFileCounts(InputStream inputStream) throws Pack200Exception, IOException {
        if (this.options.hasArchiveFileCounts()) {
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            setArchiveSize((((long) decodeScalar("archive_size_hi", inputStream, bHSDCodec)) << 32) | ((long) decodeScalar("archive_size_lo", inputStream, bHSDCodec)));
            this.archiveSizeOffset = inputStream.available();
            setSegmentsRemaining(decodeScalar("archive_next_count", inputStream, bHSDCodec));
            setArchiveModtime(decodeScalar("archive_modtime", inputStream, bHSDCodec));
            this.numberOfFiles = decodeScalar("file_count", inputStream, bHSDCodec);
        }
    }

    private void parseArchiveSpecialCounts(InputStream inputStream) throws Pack200Exception, IOException {
        if (getOptions().hasSpecialFormats()) {
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            this.bandHeadersSize = decodeScalar("band_headers_size", inputStream, bHSDCodec);
            setAttributeDefinitionCount(decodeScalar("attr_definition_count", inputStream, bHSDCodec));
        }
    }

    private void parseClassCounts(InputStream inputStream) throws Pack200Exception, IOException {
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        this.innerClassCount = decodeScalar("ic_count", inputStream, bHSDCodec);
        this.defaultClassMinorVersion = decodeScalar("default_class_minver", inputStream, bHSDCodec);
        this.defaultClassMajorVersion = decodeScalar("default_class_majver", inputStream, bHSDCodec);
        this.classCount = decodeScalar("class_count", inputStream, bHSDCodec);
    }

    private void parseCpCounts(InputStream inputStream) throws Pack200Exception, IOException {
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        this.cpUTF8Count = decodeScalar("cp_Utf8_count", inputStream, bHSDCodec);
        if (getOptions().hasCPNumberCounts()) {
            this.cpIntCount = decodeScalar("cp_Int_count", inputStream, bHSDCodec);
            this.cpFloatCount = decodeScalar("cp_Float_count", inputStream, bHSDCodec);
            this.cpLongCount = decodeScalar("cp_Long_count", inputStream, bHSDCodec);
            this.cpDoubleCount = decodeScalar("cp_Double_count", inputStream, bHSDCodec);
        }
        this.cpStringCount = decodeScalar("cp_String_count", inputStream, bHSDCodec);
        this.cpClassCount = decodeScalar("cp_Class_count", inputStream, bHSDCodec);
        this.cpSignatureCount = decodeScalar("cp_Signature_count", inputStream, bHSDCodec);
        this.cpDescriptorCount = decodeScalar("cp_Descr_count", inputStream, bHSDCodec);
        this.cpFieldCount = decodeScalar("cp_Field_count", inputStream, bHSDCodec);
        this.cpMethodCount = decodeScalar("cp_Method_count", inputStream, bHSDCodec);
        this.cpIMethodCount = decodeScalar("cp_Imethod_count", inputStream, bHSDCodec);
    }

    private void readFully(InputStream inputStream, byte[] bArr) throws IOException {
        int i = inputStream.read(bArr);
        if (i == -1) {
            throw new EOFException("Failed to read any data from input stream");
        }
        while (i < bArr.length) {
            int i2 = inputStream.read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException("Failed to read some data from input stream");
            }
            i += i2;
        }
    }

    private void setArchiveMajorVersion(int i) throws Pack200Exception {
        if (i == 150) {
            this.archiveMajor = i;
            return;
        }
        throw new Pack200Exception("Invalid segment major version: " + i);
    }

    private void setArchiveMinorVersion(int i) throws Pack200Exception {
        if (i != 7) {
            throw new Pack200Exception("Invalid segment minor version");
        }
        this.archiveMinor = i;
    }

    private void setAttributeDefinitionCount(long j) {
        this.attributeDefinitionCount = (int) j;
    }

    private void setBandHeadersData(byte[] bArr) {
        this.bandHeadersInputStream = new ByteArrayInputStream(bArr);
    }

    public long getArchiveModtime() {
        return this.archiveModtime;
    }

    public long getArchiveSize() {
        return this.archiveSize;
    }

    public int getArchiveSizeOffset() {
        return this.archiveSizeOffset;
    }

    public int getAttributeDefinitionCount() {
        return this.attributeDefinitionCount;
    }

    public InputStream getBandHeadersInputStream() {
        if (this.bandHeadersInputStream == null) {
            this.bandHeadersInputStream = new ByteArrayInputStream(new byte[0]);
        }
        return this.bandHeadersInputStream;
    }

    public int getBandHeadersSize() {
        return this.bandHeadersSize;
    }

    public int getClassCount() {
        return this.classCount;
    }

    public int getCpClassCount() {
        return this.cpClassCount;
    }

    public int getCpDescriptorCount() {
        return this.cpDescriptorCount;
    }

    public int getCpDoubleCount() {
        return this.cpDoubleCount;
    }

    public int getCpFieldCount() {
        return this.cpFieldCount;
    }

    public int getCpFloatCount() {
        return this.cpFloatCount;
    }

    public int getCpIMethodCount() {
        return this.cpIMethodCount;
    }

    public int getCpIntCount() {
        return this.cpIntCount;
    }

    public int getCpLongCount() {
        return this.cpLongCount;
    }

    public int getCpMethodCount() {
        return this.cpMethodCount;
    }

    public int getCpSignatureCount() {
        return this.cpSignatureCount;
    }

    public int getCpStringCount() {
        return this.cpStringCount;
    }

    public int getCpUTF8Count() {
        return this.cpUTF8Count;
    }

    public int getDefaultClassMajorVersion() {
        return this.defaultClassMajorVersion;
    }

    public int getDefaultClassMinorVersion() {
        return this.defaultClassMinorVersion;
    }

    public int getInnerClassCount() {
        return this.innerClassCount;
    }

    public int getNumberOfFiles() {
        return this.numberOfFiles;
    }

    public SegmentOptions getOptions() {
        return this.options;
    }

    public int getSegmentsRemaining() {
        return this.segmentsRemaining;
    }

    public void read(InputStream inputStream) throws Pack200Exception, Error, IOException {
        int[] iArrDecodeScalar = decodeScalar("archive_magic_word", inputStream, Codec.BYTE1, magic.length);
        int i = 0;
        while (true) {
            int[] iArr = magic;
            if (i >= iArr.length) {
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                setArchiveMinorVersion(decodeScalar("archive_minver", inputStream, bHSDCodec));
                setArchiveMajorVersion(decodeScalar("archive_majver", inputStream, bHSDCodec));
                this.options = new SegmentOptions(decodeScalar("archive_options", inputStream, bHSDCodec));
                parseArchiveFileCounts(inputStream);
                parseArchiveSpecialCounts(inputStream);
                parseCpCounts(inputStream);
                parseClassCounts(inputStream);
                if (getBandHeadersSize() > 0) {
                    byte[] bArr = new byte[getBandHeadersSize()];
                    readFully(inputStream, bArr);
                    setBandHeadersData(bArr);
                }
                this.archiveSizeOffset -= inputStream.available();
                return;
            }
            if (iArrDecodeScalar[i] != iArr[i]) {
                throw new Error("Bad header");
            }
            i++;
        }
    }

    public void setArchiveModtime(long j) {
        this.archiveModtime = j;
    }

    public void setArchiveSize(long j) {
        this.archiveSize = j;
    }

    public void setSegmentsRemaining(long j) {
        this.segmentsRemaining = (int) j;
    }

    public void unpack() {
    }

    private int[] decodeScalar(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i) throws Pack200Exception, IOException {
        this.segment.log(2, "Parsed #" + str + " (" + i + wja.d);
        return bHSDCodec.decodeInts(i, inputStream);
    }
}
