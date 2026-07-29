package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class he0 {
    public final qk7<ie0> a;
    public final List<ie0> b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public ie0.a d;
    public ie0.a e;
    public boolean f;

    public he0(qk7<ie0> qk7Var) {
        this.a = qk7Var;
        ie0.a aVar = ie0.a.e;
        this.d = aVar;
        this.e = aVar;
        this.f = false;
    }

    private int getFinalOutputBufferIndex() {
        return this.c.length - 1;
    }

    private void processData(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= getFinalOutputBufferIndex(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ie0 ie0Var = this.b.get(i);
                    if (!ie0Var.isEnded()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : ie0.a;
                        long jRemaining = byteBuffer2.remaining();
                        ie0Var.queueInput(byteBuffer2);
                        this.c[i] = ie0Var.getOutput();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < getFinalOutputBufferIndex()) {
                        this.b.get(i + 1).queueEndOfStream();
                    }
                }
            }
        }
    }

    @vn1
    public ie0.a configure(ie0.a aVar) throws ie0.b {
        if (aVar.equals(ie0.a.e)) {
            throw new ie0.b(aVar);
        }
        for (int i = 0; i < this.a.size(); i++) {
            ie0 ie0Var = this.a.get(i);
            ie0.a aVarConfigure = ie0Var.configure(aVar);
            if (ie0Var.isActive()) {
                r80.checkState(!aVarConfigure.equals(ie0.a.e));
                aVar = aVarConfigure;
            }
        }
        this.e = aVar;
        return aVar;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he0)) {
            return false;
        }
        he0 he0Var = (he0) obj;
        if (this.a.size() != he0Var.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i) != he0Var.a.get(i)) {
                return false;
            }
        }
        return true;
    }

    public void flush() {
        this.b.clear();
        this.d = this.e;
        this.f = false;
        for (int i = 0; i < this.a.size(); i++) {
            ie0 ie0Var = this.a.get(i);
            ie0Var.flush();
            if (ie0Var.isActive()) {
                this.b.add(ie0Var);
            }
        }
        this.c = new ByteBuffer[this.b.size()];
        for (int i2 = 0; i2 <= getFinalOutputBufferIndex(); i2++) {
            this.c[i2] = this.b.get(i2).getOutput();
        }
    }

    public ByteBuffer getOutput() {
        if (!isOperational()) {
            return ie0.a;
        }
        ByteBuffer byteBuffer = this.c[getFinalOutputBufferIndex()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        processData(ie0.a);
        return this.c[getFinalOutputBufferIndex()];
    }

    public ie0.a getOutputAudioFormat() {
        return this.d;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isEnded() {
        return this.f && this.b.get(getFinalOutputBufferIndex()).isEnded() && !this.c[getFinalOutputBufferIndex()].hasRemaining();
    }

    public boolean isOperational() {
        return !this.b.isEmpty();
    }

    public void queueEndOfStream() {
        if (!isOperational() || this.f) {
            return;
        }
        this.f = true;
        this.b.get(0).queueEndOfStream();
    }

    public void queueInput(ByteBuffer byteBuffer) {
        if (!isOperational() || this.f) {
            return;
        }
        processData(byteBuffer);
    }

    public void reset() {
        for (int i = 0; i < this.a.size(); i++) {
            ie0 ie0Var = this.a.get(i);
            ie0Var.flush();
            ie0Var.reset();
        }
        this.c = new ByteBuffer[0];
        ie0.a aVar = ie0.a.e;
        this.d = aVar;
        this.e = aVar;
        this.f = false;
    }
}
