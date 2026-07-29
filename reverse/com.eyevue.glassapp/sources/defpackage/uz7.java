package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class uz7 extends IOException {
    public static final uz7 a = new a();

    public static class a extends uz7 {
        public a() {
            super(null);
        }

        @Override // java.lang.Throwable
        public void printStackTrace() {
            throw new IllegalAccessError("Stack is ignored for signal");
        }
    }

    public /* synthetic */ uz7(a aVar) {
        this();
    }

    private uz7() {
        super("Interrupted");
    }
}
