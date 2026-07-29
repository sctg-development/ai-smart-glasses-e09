package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wm4 extends cad {
    public static final int e = 8;

    @dza
    public final iad c;

    @dza
    public final had d = new a();

    public static final class a implements had {
        public int a;

        public a() {
        }

        @Override // defpackage.had
        public void onDragEnd() {
            wm4.this.getReceiveContentNode().getReceiveContentListener().onDragEnd();
            this.a = 0;
        }

        @Override // defpackage.had
        public void onDragEnter() {
            int i = this.a + 1;
            this.a = i;
            if (i == 1) {
                wm4.this.getReceiveContentNode().getReceiveContentListener().onDragEnter();
            }
            had parentReceiveContentListener = wm4.this.getParentReceiveContentListener();
            if (parentReceiveContentListener != null) {
                parentReceiveContentListener.onDragEnter();
            }
        }

        @Override // defpackage.had
        public void onDragExit() {
            int i = this.a;
            int iCoerceAtLeast = y6d.coerceAtLeast(i - 1, 0);
            this.a = iCoerceAtLeast;
            if (iCoerceAtLeast == 0 && i > 0) {
                wm4.this.getReceiveContentNode().getReceiveContentListener().onDragExit();
            }
            had parentReceiveContentListener = wm4.this.getParentReceiveContentListener();
            if (parentReceiveContentListener != null) {
                parentReceiveContentListener.onDragExit();
            }
        }

        @Override // defpackage.had
        public void onDragStart() {
            this.a = 0;
            wm4.this.getReceiveContentNode().getReceiveContentListener().onDragStart();
        }

        @Override // defpackage.had
        @k1b
        public bng onReceive(@dza bng bngVar) {
            bng bngVarOnReceive = wm4.this.getReceiveContentNode().getReceiveContentListener().onReceive(bngVar);
            if (bngVarOnReceive == null) {
                return null;
            }
            had parentReceiveContentListener = wm4.this.getParentReceiveContentListener();
            return parentReceiveContentListener == null ? bngVarOnReceive : parentReceiveContentListener.onReceive(bngVarOnReceive);
        }
    }

    public wm4(@dza iad iadVar) {
        this.c = iadVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final had getParentReceiveContentListener() {
        cad receiveContentConfiguration = ead.getReceiveContentConfiguration(this.c);
        if (receiveContentConfiguration != null) {
            return receiveContentConfiguration.getReceiveContentListener();
        }
        return null;
    }

    @Override // defpackage.cad
    @dza
    public had getReceiveContentListener() {
        return this.d;
    }

    @dza
    public final iad getReceiveContentNode() {
        return this.c;
    }
}
