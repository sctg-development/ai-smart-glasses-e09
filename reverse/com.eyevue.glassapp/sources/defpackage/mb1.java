package defpackage;

import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class mb1 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final rf4 e;
    public final kb1 f;
    public final long g;

    public mb1(@kya rf4 rf4Var, @kya kb1 kb1Var, long j) {
        this.e = rf4Var;
        this.f = kb1Var;
        this.g = j;
    }

    public void check() {
        this.b = isFileExistToResume();
        this.c = isInfoRightToResume();
        boolean zIsOutputStreamSupportResume = isOutputStreamSupportResume();
        this.d = zIsOutputStreamSupportResume;
        this.a = (this.c && this.b && zIsOutputStreamSupportResume) ? false : true;
    }

    @kya
    public spd getCauseOrThrow() {
        if (!this.c) {
            return spd.INFO_DIRTY;
        }
        if (!this.b) {
            return spd.FILE_NOT_EXIST;
        }
        if (!this.d) {
            return spd.OUTPUT_STREAM_NOT_SUPPORT;
        }
        throw new IllegalStateException("No cause find with dirty: " + this.a);
    }

    public boolean isDirty() {
        return this.a;
    }

    public boolean isFileExistToResume() {
        Uri uri = this.e.getUri();
        if (u8h.isUriContentScheme(uri)) {
            return u8h.getSizeFromContentUri(uri) > 0;
        }
        File file = this.e.getFile();
        return file != null && file.exists();
    }

    public boolean isInfoRightToResume() {
        int blockCount = this.f.getBlockCount();
        if (blockCount <= 0 || this.f.isChunked() || this.f.getFile() == null) {
            return false;
        }
        if (!this.f.getFile().equals(this.e.getFile()) || this.f.getFile().length() > this.f.getTotalLength()) {
            return false;
        }
        if (this.g > 0 && this.f.getTotalLength() != this.g) {
            return false;
        }
        for (int i = 0; i < blockCount; i++) {
            if (this.f.getBlock(i).getContentLength() <= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isOutputStreamSupportResume() {
        if (ajb.with().outputStreamFactory().supportSeek()) {
            return true;
        }
        return this.f.getBlockCount() == 1 && !ajb.with().processFileStrategy().isPreAllocateLength(this.e);
    }

    public String toString() {
        return "fileExist[" + this.b + "] infoRight[" + this.c + "] outputStreamSupport[" + this.d + "] " + super.toString();
    }
}
