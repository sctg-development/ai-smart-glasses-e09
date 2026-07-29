package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public abstract class u0 extends u1 {
    public static final long b = 0;
    public final d57[] a;

    public class a implements o57 {
        public final /* synthetic */ o57[] a;
        public final /* synthetic */ u0 b;

        public a(final u0 this$0, final o57[] val$hashers) {
            this.a = val$hashers;
            this.b = this$0;
        }

        @Override // defpackage.o57
        public b57 hash() {
            return this.b.a(this.a);
        }

        @Override // defpackage.o57
        public <T> o57 putObject(@ozb T instance, jo6<? super T> funnel) {
            for (o57 o57Var : this.a) {
                o57Var.putObject(instance, funnel);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putBoolean(boolean b) {
            for (o57 o57Var : this.a) {
                o57Var.putBoolean(b);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putByte(byte b) {
            for (o57 o57Var : this.a) {
                o57Var.putByte(b);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putChar(char c) {
            for (o57 o57Var : this.a) {
                o57Var.putChar(c);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putDouble(double d) {
            for (o57 o57Var : this.a) {
                o57Var.putDouble(d);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putFloat(float f) {
            for (o57 o57Var : this.a) {
                o57Var.putFloat(f);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putInt(int i) {
            for (o57 o57Var : this.a) {
                o57Var.putInt(i);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putLong(long l) {
            for (o57 o57Var : this.a) {
                o57Var.putLong(l);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putShort(short s) {
            for (o57 o57Var : this.a) {
                o57Var.putShort(s);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putString(CharSequence chars, Charset charset) {
            for (o57 o57Var : this.a) {
                o57Var.putString(chars, charset);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putUnencodedChars(CharSequence chars) {
            for (o57 o57Var : this.a) {
                o57Var.putUnencodedChars(chars);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putBytes(byte[] bytes) {
            for (o57 o57Var : this.a) {
                o57Var.putBytes(bytes);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putBytes(byte[] bytes, int off, int len) {
            for (o57 o57Var : this.a) {
                o57Var.putBytes(bytes, off, len);
            }
            return this;
        }

        @Override // defpackage.o57, defpackage.utc
        public o57 putBytes(ByteBuffer bytes) {
            int iPosition = bytes.position();
            for (o57 o57Var : this.a) {
                t58.d(bytes, iPosition);
                o57Var.putBytes(bytes);
            }
            return this;
        }
    }

    public u0(d57... functions) {
        for (d57 d57Var : functions) {
            bqc.checkNotNull(d57Var);
        }
        this.a = functions;
    }

    private o57 fromHashers(o57[] hashers) {
        return new a(this, hashers);
    }

    public abstract b57 a(o57[] hashers);

    @Override // defpackage.d57
    public o57 newHasher() {
        int length = this.a.length;
        o57[] o57VarArr = new o57[length];
        for (int i = 0; i < length; i++) {
            o57VarArr[i] = this.a[i].newHasher();
        }
        return fromHashers(o57VarArr);
    }

    @Override // defpackage.u1, defpackage.d57
    public o57 newHasher(int expectedInputSize) {
        bqc.checkArgument(expectedInputSize >= 0);
        int length = this.a.length;
        o57[] o57VarArr = new o57[length];
        for (int i = 0; i < length; i++) {
            o57VarArr[i] = this.a[i].newHasher(expectedInputSize);
        }
        return fromHashers(o57VarArr);
    }
}
