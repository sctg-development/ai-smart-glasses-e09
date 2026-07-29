package org.apache.commons.compress.archivers.zip;

import defpackage.bib;
import defpackage.u33;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.apache.commons.compress.utils.FileNameUtils;

/* JADX INFO: loaded from: classes7.dex */
class ZipSplitOutputStream extends OutputStream {
    private static final long ZIP_SEGMENT_MAX_SIZE = 4294967295L;
    private static final long ZIP_SEGMENT_MIN_SIZE = 65536;
    private long currentSplitSegmentBytesWritten;
    private int currentSplitSegmentIndex;
    private boolean finished;
    private OutputStream outputStream;
    private final byte[] singleByte;
    private final long splitSize;
    private Path zipFile;

    public ZipSplitOutputStream(File file, long j) throws IOException, IllegalArgumentException {
        this(file.toPath(), j);
    }

    private Path createNewSplitSegmentFile(Integer num) throws IOException {
        String str;
        int iIntValue = num == null ? this.currentSplitSegmentIndex + 2 : num.intValue();
        String baseName = FileNameUtils.getBaseName(this.zipFile);
        if (iIntValue <= 9) {
            str = ".z" + u33.l + iIntValue;
        } else {
            str = ".z" + iIntValue;
        }
        Path parent = this.zipFile.getParent();
        String string = parent != null ? parent.toAbsolutePath().toString() : ".";
        Path path = this.zipFile.getFileSystem().getPath(string, baseName + str);
        if (!Files.exists(path, new LinkOption[0])) {
            return path;
        }
        throw new IOException("split ZIP segment " + baseName + str + " already exists");
    }

    private void finish() throws IOException {
        if (this.finished) {
            throw new IOException("This archive has already been finished");
        }
        String baseName = FileNameUtils.getBaseName(this.zipFile);
        this.outputStream.close();
        Path path = this.zipFile;
        Files.move(path, path.resolveSibling(baseName + bib.h), StandardCopyOption.ATOMIC_MOVE);
        this.finished = true;
    }

    private void openNewSplitSegment() throws IOException {
        if (this.currentSplitSegmentIndex == 0) {
            this.outputStream.close();
            Files.move(this.zipFile, createNewSplitSegmentFile(1), StandardCopyOption.ATOMIC_MOVE);
        }
        Path pathCreateNewSplitSegmentFile = createNewSplitSegmentFile(null);
        this.outputStream.close();
        this.outputStream = Files.newOutputStream(pathCreateNewSplitSegmentFile, new OpenOption[0]);
        this.currentSplitSegmentBytesWritten = 0L;
        this.zipFile = pathCreateNewSplitSegmentFile;
        this.currentSplitSegmentIndex++;
    }

    private void writeZipSplitSignature() throws IOException {
        OutputStream outputStream = this.outputStream;
        byte[] bArr = ZipArchiveOutputStream.DD_SIG;
        outputStream.write(bArr);
        this.currentSplitSegmentBytesWritten += (long) bArr.length;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.finished) {
            return;
        }
        finish();
    }

    public long getCurrentSplitSegmentBytesWritten() {
        return this.currentSplitSegmentBytesWritten;
    }

    public int getCurrentSplitSegmentIndex() {
        return this.currentSplitSegmentIndex;
    }

    public void prepareToWriteUnsplittableContent(long j) throws IOException, IllegalArgumentException {
        long j2 = this.splitSize;
        if (j > j2) {
            throw new IllegalArgumentException("The unsplittable content size is bigger than the split segment size");
        }
        if (j2 - this.currentSplitSegmentBytesWritten < j) {
            openNewSplitSegment();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public ZipSplitOutputStream(Path path, long j) throws IOException, IllegalArgumentException {
        this.singleByte = new byte[1];
        if (j < 65536 || j > 4294967295L) {
            throw new IllegalArgumentException("Zip split segment size should between 64K and 4,294,967,295");
        }
        this.zipFile = path;
        this.splitSize = j;
        this.outputStream = Files.newOutputStream(path, new OpenOption[0]);
        writeZipSplitSignature();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i2 <= 0) {
            return;
        }
        long j = this.currentSplitSegmentBytesWritten;
        long j2 = this.splitSize;
        if (j >= j2) {
            openNewSplitSegment();
            write(bArr, i, i2);
            return;
        }
        long j3 = i2;
        if (j + j3 <= j2) {
            this.outputStream.write(bArr, i, i2);
            this.currentSplitSegmentBytesWritten += j3;
        } else {
            int i3 = ((int) j2) - ((int) j);
            write(bArr, i, i3);
            openNewSplitSegment();
            write(bArr, i + i3, i2 - i3);
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.singleByte;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }
}
