package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ecd implements u4a {
    public i5c a = null;

    public static class a implements m2i {
        public final /* synthetic */ j5c.a a;

        public a(j5c.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.m2i
        public void onBuffer(byte[] bArr, int i, int i2) {
            this.a.onRecordBuffer(bArr, i, i2);
        }

        @Override // defpackage.m2i
        public void onDecibel(int i) {
            this.a.onDecibel(i);
        }

        @Override // defpackage.m2i
        public void onError(cbf cbfVar) {
            this.a.onError((dbf) cbfVar);
        }

        @Override // defpackage.m2i
        public void onRelease() {
            this.a.onRecordReleased();
        }

        @Override // defpackage.m2i
        public void onStart(boolean z) {
            this.a.onRecordStarted(z);
        }
    }

    public static class b {
        public int a = 1;
        public int b = 16000;
        public short c = 1;
        public int d = 2;
        public int e = 0;
        public mj3 f;
    }

    public static class c {
        public static ecd a = new ecd();

        private c() {
        }
    }

    public static class d extends b {

        public static class a extends b {
            public d build() {
                return new d(this, null);
            }

            public a channel(short s) {
                this.c = s;
                return this;
            }

            public a format(int i) {
                this.d = i;
                return this;
            }

            public a listener(mj3 mj3Var) {
                this.f = mj3Var;
                return this;
            }

            public a rate(int i) {
                this.b = i;
                return this;
            }

            public a size(int i) {
                this.e = i;
                return this;
            }

            public a source(int i) {
                this.a = i;
                return this;
            }
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
        }

        public static a builder() {
            return new a();
        }

        public short getChannel() {
            return this.c;
        }

        public int getFormat() {
            return this.d;
        }

        public mj3 getListener() {
            return this.f;
        }

        public int getRate() {
            return this.b;
        }

        public int getSize() {
            return this.e;
        }

        public int getSource() {
            return this.a;
        }

        public /* synthetic */ d(a aVar, a aVar2) {
            this(aVar);
        }
    }

    public static d genFrom(i5c.d dVar) {
        return d.builder().source(dVar.getAudioSource()).rate(dVar.getRate()).channel(dVar.getChannel()).format(dVar.getAudioFormat()).size(dVar.getBufferSize()).listener(dVar.getDecibelListener()).build();
    }

    public static ecd getInst() {
        return c.a;
    }

    private void release() {
        i5c i5cVar = this.a;
        if (i5cVar != null) {
            i5cVar.stopRecord(true);
            this.a.releaseRecord();
            this.a = null;
        }
    }

    public void init(d dVar, m2i m2iVar) {
        if (this.a == null) {
            this.a = new i5c(dVar, m2iVar);
        }
    }

    public void stop() {
        release();
    }

    public static m2i genFrom(j5c.a aVar) {
        return new a(aVar);
    }
}
