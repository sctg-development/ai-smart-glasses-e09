package com.iflytek.aikit.core;

import defpackage.al;
import defpackage.ik;
import defpackage.o2i;
import defpackage.pt2;
import defpackage.q1i;
import defpackage.rg3;
import defpackage.u2i;
import defpackage.zj;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public int a;

    /* JADX INFO: renamed from: com.iflytek.aikit.core.a$a, reason: collision with other inner class name */
    public static class C0267a extends d<C0267a> implements b {
        @Override // com.iflytek.aikit.core.a.b
        public C0267a audio(String str, String str2) {
            return str2 == null ? this : audio(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a audioFile(String str, String str2) {
            return audioFile(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a begin() {
            return status(al.BEGIN);
        }

        @Override // com.iflytek.aikit.core.a.b
        public a build() {
            return new a(this.a);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a clear() {
            super.clean();
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a cont() {
            return status(al.CONTINUE);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a customText(String str, String str2, int i) {
            if (str2 == null) {
                return this;
            }
            this.b++;
            return customTextFile(str, str2.getBytes(), i);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a customTextFile(String str, byte[] bArr, int i) {
            this.b++;
            g(str, bArr, o2i.FILE, u2i.TEXT.getValue(), i);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a dataStatus(rg3 rg3Var) {
            this.c = rg3Var.next();
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a desc(String str, C0267a c0267a) {
            if (c0267a == null) {
                return this;
            }
            this.b++;
            AiHelper.getInst().newDesc(this.a, str, c0267a.a);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a end() {
            return status(al.END);
        }

        @Override // defpackage.zj
        public void finalize() {
            try {
                super.finalize();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            AiHelper.getInst().f(this.a);
        }

        @Override // com.iflytek.aikit.core.a.b
        public c header() {
            AiHelper.getInst().header(this.a);
            return new c(this);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a image(String str, String str2) {
            return str2 == null ? this : image(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a imageFile(String str, String str2) {
            return imageFile(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a once() {
            return status(al.ONCE);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, double d) {
            return (C0267a) super.param(str, d);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a paramFalse(String str) {
            return (C0267a) super.paramFalse(str);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a paramFile(String str, String str2) {
            return (C0267a) super.paramFile(str, str2);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a paramTrue(String str) {
            return (C0267a) super.paramTrue(str);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a payload(ik ikVar) {
            ikVar.syncDesc(this.a);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public e service(String str) {
            if (str == null) {
                throw new InvalidParameterException();
            }
            AiHelper.getInst().service(this.a, str);
            return new e(this);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a status(al alVar) {
            this.c = alVar;
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a text(String str, String str2) {
            return str2 == null ? this : text(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a textFile(String str, String str2) {
            return textFile(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a video(String str, String str2) {
            return str2 == null ? this : video(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a videoFile(String str, String str2) {
            return videoFile(str, str2.getBytes());
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a audio(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                return this;
            }
            this.b++;
            b(str, byteBuffer, u2i.AUDIO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a audioFile(String str, ByteBuffer byteBuffer) {
            this.b++;
            a(str, byteBuffer, o2i.FILE, u2i.AUDIO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a image(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                return this;
            }
            this.b++;
            b(str, byteBuffer, u2i.IMAGE);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a imageFile(String str, ByteBuffer byteBuffer) {
            this.b++;
            a(str, byteBuffer, o2i.FILE, u2i.IMAGE);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, int i) {
            return (C0267a) super.param(str, i);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a paramFile(String str, byte[] bArr) {
            return (C0267a) super.paramFile(str, bArr);
        }

        public e service(String str, C0267a c0267a) {
            if (str == null) {
                throw new InvalidParameterException();
            }
            AiHelper.getInst().serviceParam(this.a, str, c0267a.a);
            return new e(this);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a text(String str, String str2, String str3) {
            if (str2 == null) {
                return this;
            }
            byte[] bytes = new byte[0];
            try {
                bytes = str2.getBytes(str3);
            } catch (UnsupportedEncodingException e) {
                q1i.b("AiRequest", "text:" + e.toString());
            }
            return text(str, bytes);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a textFile(String str, ByteBuffer byteBuffer) {
            this.b++;
            a(str, byteBuffer, o2i.FILE, u2i.TEXT);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a video(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                return this;
            }
            this.b++;
            b(str, byteBuffer, u2i.VIDEO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a videoFile(String str, ByteBuffer byteBuffer) {
            this.b++;
            a(str, byteBuffer, o2i.FILE, u2i.VIDEO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a audio(String str, byte[] bArr) {
            if (bArr == null) {
                return this;
            }
            this.b++;
            e(str, bArr, u2i.AUDIO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a audioFile(String str, byte[] bArr) {
            this.b++;
            d(str, bArr, o2i.FILE, u2i.AUDIO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a image(String str, byte[] bArr) {
            if (bArr == null) {
                return this;
            }
            this.b++;
            e(str, bArr, u2i.IMAGE);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a imageFile(String str, byte[] bArr) {
            this.b++;
            d(str, bArr, o2i.FILE, u2i.IMAGE);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, C0267a c0267a) {
            return (C0267a) super.param(str, c0267a);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a text(String str, ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                return this;
            }
            this.b++;
            b(str, byteBuffer, u2i.TEXT);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a textFile(String str, byte[] bArr) {
            this.b++;
            d(str, bArr, o2i.FILE, u2i.TEXT);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a video(String str, byte[] bArr) {
            if (bArr == null) {
                return this;
            }
            this.b++;
            e(str, bArr, u2i.VIDEO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a videoFile(String str, byte[] bArr) {
            this.b++;
            d(str, bArr, o2i.FILE, u2i.VIDEO);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, String str2) {
            return (C0267a) super.param(str, str2);
        }

        @Override // com.iflytek.aikit.core.a.b
        public C0267a text(String str, byte[] bArr) {
            if (bArr == null) {
                return this;
            }
            this.b++;
            e(str, bArr, u2i.TEXT);
            return this;
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, boolean z) {
            return (C0267a) super.param(str, z);
        }

        @Override // com.iflytek.aikit.core.a.d, com.iflytek.aikit.core.a.b
        public /* bridge */ /* synthetic */ C0267a param(String str, byte[] bArr) {
            return (C0267a) super.param(str, bArr);
        }
    }

    public interface b {
        C0267a audio(String str, String str2);

        C0267a audio(String str, ByteBuffer byteBuffer);

        C0267a audio(String str, byte[] bArr);

        C0267a audioFile(String str, String str2);

        C0267a audioFile(String str, ByteBuffer byteBuffer);

        C0267a audioFile(String str, byte[] bArr);

        C0267a begin();

        a build();

        C0267a clear();

        C0267a cont();

        C0267a customText(String str, String str2, int i);

        C0267a customTextFile(String str, byte[] bArr, int i);

        C0267a dataStatus(rg3 rg3Var);

        C0267a desc(String str, C0267a c0267a);

        C0267a end();

        c header();

        C0267a image(String str, String str2);

        C0267a image(String str, ByteBuffer byteBuffer);

        C0267a image(String str, byte[] bArr);

        C0267a imageFile(String str, String str2);

        C0267a imageFile(String str, ByteBuffer byteBuffer);

        C0267a imageFile(String str, byte[] bArr);

        C0267a once();

        C0267a param(String str, double d);

        C0267a param(String str, int i);

        C0267a param(String str, C0267a c0267a);

        C0267a param(String str, String str2);

        C0267a param(String str, boolean z);

        C0267a param(String str, byte[] bArr);

        C0267a paramFalse(String str);

        C0267a paramFile(String str, String str2);

        C0267a paramFile(String str, byte[] bArr);

        C0267a paramTrue(String str);

        C0267a payload(ik ikVar);

        e service(String str);

        C0267a status(al alVar);

        C0267a text(String str, String str2);

        C0267a text(String str, String str2, String str3);

        C0267a text(String str, ByteBuffer byteBuffer);

        C0267a text(String str, byte[] bArr);

        C0267a textFile(String str, String str2);

        C0267a textFile(String str, ByteBuffer byteBuffer);

        C0267a textFile(String str, byte[] bArr);

        String toString();

        C0267a video(String str, String str2);

        C0267a video(String str, ByteBuffer byteBuffer);

        C0267a video(String str, byte[] bArr);

        C0267a videoFile(String str, String str2);

        C0267a videoFile(String str, ByteBuffer byteBuffer);

        C0267a videoFile(String str, byte[] bArr);
    }

    public static class c extends d<c> {
        public final C0267a f;

        public c(C0267a c0267a) {
            this.f = c0267a;
            this.a = c0267a.a;
        }

        public C0267a end() {
            return this.f;
        }
    }

    public static abstract class d<T> extends zj {
        /* JADX WARN: Multi-variable type inference failed */
        private T response() {
            return this;
        }

        @Override // defpackage.zj
        public /* bridge */ /* synthetic */ void clean() {
            super.clean();
        }

        public T param(String str, double d) {
            this.b++;
            AiHelper.getInst().newDouble(this.a, str, d);
            return response();
        }

        public T paramFalse(String str) {
            return param(str, false);
        }

        public T paramFile(String str, String str2) {
            return str2 != null ? paramFile(str, str2.getBytes()) : response();
        }

        public T paramTrue(String str) {
            return param(str, true);
        }

        @Override // defpackage.zj
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        public T param(String str, int i) {
            this.b++;
            AiHelper.getInst().newInteger(this.a, str, i);
            return response();
        }

        public T paramFile(String str, byte[] bArr) {
            if (bArr != null) {
                this.b++;
                d(str, bArr, o2i.FILE, u2i.OTHER);
            }
            return response();
        }

        public T param(String str, C0267a c0267a) {
            if (c0267a != null) {
                this.b++;
                AiHelper.getInst().newBuilder(this.a, str, c0267a.a);
            }
            return response();
        }

        public T param(String str, String str2) {
            if (str2 != null) {
                c(str, str2.getBytes());
            }
            return response();
        }

        public T param(String str, boolean z) {
            this.b++;
            AiHelper.getInst().newBoolean(this.a, str, z);
            return response();
        }

        public T param(String str, byte[] bArr) {
            if (bArr != null) {
                this.b++;
                c(str, bArr);
            }
            return response();
        }
    }

    public static class e extends d<e> {
        public final C0267a f;

        public e(C0267a c0267a) {
            this.f = c0267a;
            this.a = c0267a.a;
        }

        public e ctrl(ik ikVar) {
            ikVar.syncCtrl(this.a);
            return this;
        }

        public C0267a end() {
            return this.f;
        }
    }

    public enum f implements pt2 {
        STRING(0),
        INT(1),
        DOUBLE(2),
        BOOL(3),
        UNKNOWN(-1);

        public final int a;

        f(int i) {
            this.a = i;
        }

        public static f valueOf(int i) {
            if (i == 0) {
                return STRING;
            }
            if (i == 1) {
                return INT;
            }
            if (i == 2) {
                return DOUBLE;
            }
            if (i == 3) {
                return BOOL;
            }
            if (i == -1) {
                return UNKNOWN;
            }
            throw new IllegalArgumentException("type not supported");
        }

        @Override // defpackage.pt2
        public int getValue() {
            return this.a;
        }
    }

    public a() {
    }

    public static C0267a builder() {
        return new C0267a();
    }

    public a buildAiRequest() {
        return this;
    }

    public int getHandle() {
        return this.a;
    }

    public a(int i) {
        this.a = i;
    }
}
