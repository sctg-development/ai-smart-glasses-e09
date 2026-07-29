package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class th5 extends yo0 {
    public static final Set<FileDescriptor> m = sne.newConcurrentHashSet();
    public final FileDescriptor f;
    public final long g;
    public final long h;

    @l1b
    public Uri i;

    @l1b
    public FileInputStream j;
    public long k;
    public boolean l;

    public th5(FileDescriptor fileDescriptor, long j, long j2) {
        super(false);
        this.f = (FileDescriptor) r80.checkNotNull(fileDescriptor);
        this.g = j;
        this.h = j2;
    }

    private static void seekFileDescriptor(FileDescriptor fileDescriptor, long j) throws ng3 {
        try {
            Os.lseek(fileDescriptor, j, OsConstants.SEEK_SET);
        } catch (ErrnoException e) {
            throw new ng3(e, 2000);
        }
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws ng3 {
        this.i = null;
        m.remove(this.f);
        try {
            try {
                FileInputStream fileInputStream = this.j;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.j = null;
                if (this.l) {
                    this.l = false;
                    c();
                }
            } catch (IOException e) {
                throw new ng3(e, 2000);
            }
        } catch (Throwable th) {
            this.j = null;
            if (this.l) {
                this.l = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.i;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws ng3 {
        try {
            this.i = qg3Var.a;
            d(qg3Var);
            if (!m.add(this.f)) {
                throw new ng3(new IllegalStateException("Attempted to re-use an already in-use file descriptor"), -2);
            }
            long j = this.h;
            if (j != -1 && qg3Var.g > j) {
                throw new ng3(2008);
            }
            seekFileDescriptor(this.f, this.g + qg3Var.g);
            FileInputStream fileInputStream = new FileInputStream(this.f);
            this.j = fileInputStream;
            long j2 = this.h;
            if (j2 == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.k = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.k = jPosition;
                    if (jPosition < 0) {
                        throw new ng3(2008);
                    }
                }
            } else {
                long j3 = j2 - qg3Var.g;
                this.k = j3;
                if (j3 < 0) {
                    throw new ng3(2008);
                }
            }
            long jMin = qg3Var.h;
            if (jMin != -1) {
                long j4 = this.k;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.k = jMin;
            }
            this.l = true;
            e(qg3Var);
            long j5 = qg3Var.h;
            return j5 != -1 ? j5 : this.k;
        } catch (ng3 e) {
            throw e;
        } catch (IOException e2) {
            throw new ng3(e2, e2 instanceof FileNotFoundException ? hhc.q1 : 2000);
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws ng3 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.k;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            i2 = (int) Math.min(j, i2);
        }
        try {
            int i3 = ((FileInputStream) x8h.castNonNull(this.j)).read(bArr, i, i2);
            if (i3 == -1) {
                return -1;
            }
            long j2 = this.k;
            if (j2 != -1) {
                this.k = j2 - ((long) i3);
            }
            b(i3);
            return i3;
        } catch (IOException e) {
            throw new ng3(e, 2000);
        }
    }
}
