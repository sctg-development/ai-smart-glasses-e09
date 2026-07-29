package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class b1h {
    public static final int g = 8;
    public final int a;

    @k1b
    public a b;

    @k1b
    public a c;
    public int d;

    @k1b
    public Long e;
    public boolean f;

    public b1h() {
        this(0, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    private final void removeLastUndo() {
        a next;
        a next2 = this.b;
        if ((next2 != null ? next2.getNext() : null) == null) {
            return;
        }
        while (true) {
            if (next2 == null) {
                next = null;
            } else {
                a next3 = next2.getNext();
                if (next3 != null) {
                    next = next3.getNext();
                } else {
                    next = null;
                }
            }
            if (next == null) {
                break;
            } else {
                next2 = next2.getNext();
            }
        }
        if (next2 == null) {
            return;
        }
        next2.setNext(null);
    }

    public static /* synthetic */ void snapshotIfNeeded$default(b1h b1hVar, v3g v3gVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = d1h.timeNowMillis();
        }
        b1hVar.snapshotIfNeeded(v3gVar, j);
    }

    public final void forceNextSnapshot() {
        this.f = true;
    }

    public final int getMaxStoredCharacters() {
        return this.a;
    }

    public final void makeSnapshot(@dza v3g v3gVar) {
        v3g value;
        this.f = false;
        a aVar = this.b;
        if (t08.areEqual(v3gVar, aVar != null ? aVar.getValue() : null)) {
            return;
        }
        String text = v3gVar.getText();
        a aVar2 = this.b;
        if (t08.areEqual(text, (aVar2 == null || (value = aVar2.getValue()) == null) ? null : value.getText())) {
            a aVar3 = this.b;
            if (aVar3 == null) {
                return;
            }
            aVar3.setValue(v3gVar);
            return;
        }
        this.b = new a(this.b, v3gVar);
        this.c = null;
        int length = this.d + v3gVar.getText().length();
        this.d = length;
        if (length > this.a) {
            removeLastUndo();
        }
    }

    @k1b
    public final v3g redo() {
        a aVar = this.c;
        if (aVar == null) {
            return null;
        }
        this.c = aVar.getNext();
        this.b = new a(this.b, aVar.getValue());
        this.d += aVar.getValue().getText().length();
        return aVar.getValue();
    }

    public final void snapshotIfNeeded(@dza v3g v3gVar, long j) {
        if (!this.f) {
            Long l = this.e;
            if (j <= (l != null ? l.longValue() : 0L) + ((long) c1h.getSNAPSHOTS_INTERVAL_MILLIS())) {
                return;
            }
        }
        this.e = Long.valueOf(j);
        makeSnapshot(v3gVar);
    }

    @k1b
    public final v3g undo() {
        a next;
        a aVar = this.b;
        if (aVar == null || (next = aVar.getNext()) == null) {
            return null;
        }
        this.b = next;
        this.d -= aVar.getValue().getText().length();
        this.c = new a(this.c, aVar.getValue());
        return next.getValue();
    }

    public b1h(int i) {
        this.a = i;
    }

    public static final class a {

        @k1b
        public a a;

        @dza
        public v3g b;

        public a(@k1b a aVar, @dza v3g v3gVar) {
            this.a = aVar;
            this.b = v3gVar;
        }

        @k1b
        public final a getNext() {
            return this.a;
        }

        @dza
        public final v3g getValue() {
            return this.b;
        }

        public final void setNext(@k1b a aVar) {
            this.a = aVar;
        }

        public final void setValue(@dza v3g v3gVar) {
            this.b = v3gVar;
        }

        public /* synthetic */ a(a aVar, v3g v3gVar, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? null : aVar, v3gVar);
        }
    }

    public /* synthetic */ b1h(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 100000 : i);
    }
}
