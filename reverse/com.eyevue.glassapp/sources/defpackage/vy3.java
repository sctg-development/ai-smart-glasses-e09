package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class vy3 implements yfe<lu7> {

    @dza
    public final CharSequence a;
    public final int b;
    public final int c;

    @dza
    public final wm6<CharSequence, Integer, zvb<Integer, Integer>> d;

    public static final class a implements Iterator<lu7>, cc8 {
        public int a = -1;
        public int b;
        public int c;
        public lu7 d;
        public int e;

        public a() {
            int iCoerceIn = y6d.coerceIn(vy3.this.b, 0, vy3.this.a.length());
            this.b = iCoerceIn;
            this.c = iCoerceIn;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x0098  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        private final void calcNext() {
            zvb zvbVar;
            if (this.c < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            if (vy3.this.c > 0) {
                int i = this.e + 1;
                this.e = i;
                if (i >= vy3.this.c) {
                    this.d = new lu7(this.b, zlf.getLastIndex(vy3.this.a));
                    this.c = -1;
                } else if (this.c > vy3.this.a.length() && (zvbVar = (zvb) vy3.this.d.invoke(vy3.this.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = ((Number) zvbVar.component1()).intValue();
                    int iIntValue2 = ((Number) zvbVar.component2()).intValue();
                    this.d = y6d.until(this.b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.b = i2;
                    this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new lu7(this.b, zlf.getLastIndex(vy3.this.a));
                    this.c = -1;
                }
            } else if (this.c > vy3.this.a.length()) {
                this.d = new lu7(this.b, zlf.getLastIndex(vy3.this.a));
                this.c = -1;
            } else {
                int iIntValue3 = ((Number) zvbVar.component1()).intValue();
                int iIntValue4 = ((Number) zvbVar.component2()).intValue();
                this.d = y6d.until(this.b, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.b = i3;
                this.c = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.a = 1;
        }

        public final int getCounter() {
            return this.e;
        }

        public final int getCurrentStartIndex() {
            return this.b;
        }

        public final lu7 getNextItem() {
            return this.d;
        }

        public final int getNextSearchIndex() {
            return this.c;
        }

        public final int getNextState() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                calcNext();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCounter(int i) {
            this.e = i;
        }

        public final void setCurrentStartIndex(int i) {
            this.b = i;
        }

        public final void setNextItem(lu7 lu7Var) {
            this.d = lu7Var;
        }

        public final void setNextSearchIndex(int i) {
            this.c = i;
        }

        public final void setNextState(int i) {
            this.a = i;
        }

        @Override // java.util.Iterator
        public lu7 next() {
            if (this.a == -1) {
                calcNext();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            lu7 lu7Var = this.d;
            t08.checkNotNull(lu7Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return lu7Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vy3(@dza CharSequence charSequence, int i, int i2, @dza wm6<? super CharSequence, ? super Integer, zvb<Integer, Integer>> wm6Var) {
        t08.checkNotNullParameter(charSequence, "input");
        t08.checkNotNullParameter(wm6Var, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = wm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<lu7> iterator() {
        return new a();
    }
}
