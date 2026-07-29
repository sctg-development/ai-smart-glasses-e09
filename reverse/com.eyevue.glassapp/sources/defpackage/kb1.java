package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class kb1 {
    public final int a;
    public final String b;
    public String c;

    @kya
    public final File d;

    @l1b
    public File e;
    public final qf4.a f;
    public final List<l41> g = new ArrayList();
    public final boolean h;
    public boolean i;

    public kb1(int i, @kya String str, @kya File file, @l1b String str2) {
        this.a = i;
        this.b = str;
        this.d = file;
        if (u8h.isEmpty(str2)) {
            this.f = new qf4.a();
            this.h = true;
        } else {
            this.f = new qf4.a(str2);
            this.h = false;
            this.e = new File(file, str2);
        }
    }

    public boolean a() {
        return this.h;
    }

    public void addBlock(l41 l41Var) {
        this.g.add(l41Var);
    }

    public kb1 copy() {
        kb1 kb1Var = new kb1(this.a, this.b, this.d, this.f.get(), this.h);
        kb1Var.i = this.i;
        Iterator<l41> it = this.g.iterator();
        while (it.hasNext()) {
            kb1Var.g.add(it.next().copy());
        }
        return kb1Var;
    }

    public kb1 copyWithReplaceId(int i) {
        kb1 kb1Var = new kb1(i, this.b, this.d, this.f.get(), this.h);
        kb1Var.i = this.i;
        Iterator<l41> it = this.g.iterator();
        while (it.hasNext()) {
            kb1Var.g.add(it.next().copy());
        }
        return kb1Var;
    }

    public kb1 copyWithReplaceIdAndUrl(int i, String str) {
        kb1 kb1Var = new kb1(i, str, this.d, this.f.get(), this.h);
        kb1Var.i = this.i;
        Iterator<l41> it = this.g.iterator();
        while (it.hasNext()) {
            kb1Var.g.add(it.next().copy());
        }
        return kb1Var;
    }

    public l41 getBlock(int i) {
        return this.g.get(i);
    }

    public int getBlockCount() {
        return this.g.size();
    }

    @l1b
    public String getEtag() {
        return this.c;
    }

    @l1b
    public File getFile() {
        String str = this.f.get();
        if (str == null) {
            return null;
        }
        if (this.e == null) {
            this.e = new File(this.d, str);
        }
        return this.e;
    }

    @l1b
    public String getFilename() {
        return this.f.get();
    }

    public qf4.a getFilenameHolder() {
        return this.f;
    }

    public int getId() {
        return this.a;
    }

    public long getTotalLength() {
        if (isChunked()) {
            return getTotalOffset();
        }
        Object[] array = this.g.toArray();
        long contentLength = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof l41) {
                    contentLength += ((l41) obj).getContentLength();
                }
            }
        }
        return contentLength;
    }

    public long getTotalOffset() {
        Object[] array = this.g.toArray();
        long currentOffset = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof l41) {
                    currentOffset += ((l41) obj).getCurrentOffset();
                }
            }
        }
        return currentOffset;
    }

    public String getUrl() {
        return this.b;
    }

    public boolean isChunked() {
        return this.i;
    }

    public boolean isLastBlock(int i) {
        return i == this.g.size() - 1;
    }

    public boolean isSameFrom(rf4 rf4Var) {
        if (!this.d.equals(rf4Var.getParentFile()) || !this.b.equals(rf4Var.getUrl())) {
            return false;
        }
        String filename = rf4Var.getFilename();
        if (filename != null && filename.equals(this.f.get())) {
            return true;
        }
        if (this.h && rf4Var.isFilenameFromResponse()) {
            return filename == null || filename.equals(this.f.get());
        }
        return false;
    }

    public boolean isSingleBlock() {
        return this.g.size() == 1;
    }

    public void resetBlockInfos() {
        this.g.clear();
    }

    public void resetInfo() {
        this.g.clear();
        this.c = null;
    }

    public void reuseBlocks(kb1 kb1Var) {
        this.g.clear();
        this.g.addAll(kb1Var.g);
    }

    public void setChunked(boolean z) {
        this.i = z;
    }

    public void setEtag(String str) {
        this.c = str;
    }

    public String toString() {
        return "id[" + this.a + "] url[" + this.b + "] etag[" + this.c + "] taskOnlyProvidedParentPath[" + this.h + "] parent path[" + this.d + "] filename[" + this.f.get() + "] block(s):" + this.g.toString();
    }

    public kb1(int i, @kya String str, @kya File file, @l1b String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.d = file;
        if (u8h.isEmpty(str2)) {
            this.f = new qf4.a();
        } else {
            this.f = new qf4.a(str2);
        }
        this.h = z;
    }
}
