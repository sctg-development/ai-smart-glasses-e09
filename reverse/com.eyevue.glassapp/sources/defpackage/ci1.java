package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ci1 implements com.bumptech.glide.load.data.a<ByteBuffer> {
    public final ByteBuffer a;

    public static class a implements com.bumptech.glide.load.data.a.InterfaceC0232a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public Class<ByteBuffer> getDataClass() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public com.bumptech.glide.load.data.a<ByteBuffer> build(ByteBuffer byteBuffer) {
            return new ci1(byteBuffer);
        }
    }

    public ci1(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.a
    public void cleanup() {
    }

    @Override // com.bumptech.glide.load.data.a
    @kya
    public ByteBuffer rewindAndGet() {
        this.a.position(0);
        return this.a;
    }
}
