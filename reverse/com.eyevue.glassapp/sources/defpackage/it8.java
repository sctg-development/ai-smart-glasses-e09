package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class it8 {
    public StringBuilder a = new StringBuilder();
    public boolean b;

    @vn1
    private boolean finishLine(boolean sawNewline) throws IOException {
        String str;
        if (this.b) {
            str = sawNewline ? "\r\n" : wg9.d;
        } else {
            str = sawNewline ? "\n" : "";
        }
        c(this.a.toString(), str);
        this.a = new StringBuilder();
        this.b = false;
        return sawNewline;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public void a(char[] cbuf, int off, int len) throws IOException {
        int i;
        if (!this.b || len <= 0) {
            i = off;
        } else {
            if (finishLine(cbuf[off] == '\n')) {
                i = off + 1;
            } else {
                i = off;
            }
        }
        int i2 = off + len;
        int i3 = i;
        while (i < i2) {
            char c = cbuf[i];
            if (c != '\n') {
                if (c == '\r') {
                    this.a.append(cbuf, i3, i - i3);
                    this.b = true;
                    int i4 = i + 1;
                    if (i4 < i2) {
                        if (finishLine(cbuf[i4] == '\n')) {
                            i = i4;
                        }
                    }
                }
                i++;
            } else {
                this.a.append(cbuf, i3, i - i3);
                finishLine(true);
            }
            i3 = i + 1;
            i++;
        }
        this.a.append(cbuf, i3, i2 - i3);
    }

    public void b() throws IOException {
        if (this.b || this.a.length() > 0) {
            finishLine(false);
        }
    }

    public abstract void c(String line, String end) throws IOException;
}
