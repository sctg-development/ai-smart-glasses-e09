package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rm8 implements cha<xy0>, xy0 {
    public static final int m = 0;

    @dza
    public final tm8 a;

    @dza
    public final qm8 b;
    public final boolean c;

    @dza
    public final ti8 d;

    @dza
    public final xqb e;

    @dza
    public static final b f = new b(null);

    @dza
    public static final a C = new a();

    public static final class a implements xy0.a {
        public final boolean a;

        @Override // xy0.a
        public boolean getHasMoreContent() {
            return this.a;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class d implements xy0.a {
        public final /* synthetic */ gdd.h<qm8.a> b;
        public final /* synthetic */ int c;

        public d(gdd.h<qm8.a> hVar, int i) {
            this.b = hVar;
            this.c = i;
        }

        @Override // xy0.a
        public boolean getHasMoreContent() {
            return rm8.this.m4179hasMoreContentFR3nfPY(this.b.a, this.c);
        }
    }

    public rm8(@dza tm8 tm8Var, @dza qm8 qm8Var, boolean z, @dza ti8 ti8Var, @dza xqb xqbVar) {
        this.a = tm8Var;
        this.b = qm8Var;
        this.c = z;
        this.d = ti8Var;
        this.e = xqbVar;
    }

    /* JADX INFO: renamed from: addNextInterval-FR3nfPY, reason: not valid java name */
    private final qm8.a m4178addNextIntervalFR3nfPY(qm8.a aVar, int i) {
        int start = aVar.getStart();
        int end = aVar.getEnd();
        if (m4180isForward4vf7U8o(i)) {
            end++;
        } else {
            start--;
        }
        return this.b.addInterval(start, end);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hasMoreContent-FR3nfPY, reason: not valid java name */
    public final boolean m4179hasMoreContentFR3nfPY(qm8.a aVar, int i) {
        if (m4181isOppositeToOrientation4vf7U8o(i)) {
            return false;
        }
        if (m4180isForward4vf7U8o(i)) {
            if (aVar.getEnd() >= this.a.getItemCount() - 1) {
                return false;
            }
        } else if (aVar.getStart() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: isForward-4vf7U8o, reason: not valid java name */
    private final boolean m4180isForward4vf7U8o(int i) {
        xy0.b.a aVar = xy0.b.b;
        if (xy0.b.m5330equalsimpl0(i, aVar.m5336getBeforehoxUOeE())) {
            return false;
        }
        if (!xy0.b.m5330equalsimpl0(i, aVar.m5335getAfterhoxUOeE())) {
            if (xy0.b.m5330equalsimpl0(i, aVar.m5334getAbovehoxUOeE())) {
                return this.c;
            }
            if (xy0.b.m5330equalsimpl0(i, aVar.m5337getBelowhoxUOeE())) {
                if (this.c) {
                    return false;
                }
            } else if (xy0.b.m5330equalsimpl0(i, aVar.m5338getLefthoxUOeE())) {
                int i2 = c.a[this.d.ordinal()];
                if (i2 == 1) {
                    return this.c;
                }
                if (i2 != 2) {
                    throw new ixa();
                }
                if (this.c) {
                    return false;
                }
            } else {
                if (!xy0.b.m5330equalsimpl0(i, aVar.m5339getRighthoxUOeE())) {
                    sm8.unsupportedDirection();
                    throw new bg8();
                }
                int i3 = c.a[this.d.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        return this.c;
                    }
                    throw new ixa();
                }
                if (this.c) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: isOppositeToOrientation-4vf7U8o, reason: not valid java name */
    private final boolean m4181isOppositeToOrientation4vf7U8o(int i) {
        xy0.b.a aVar = xy0.b.b;
        if (!(xy0.b.m5330equalsimpl0(i, aVar.m5334getAbovehoxUOeE()) ? true : xy0.b.m5330equalsimpl0(i, aVar.m5337getBelowhoxUOeE()))) {
            if (!(xy0.b.m5330equalsimpl0(i, aVar.m5338getLefthoxUOeE()) ? true : xy0.b.m5330equalsimpl0(i, aVar.m5339getRighthoxUOeE()))) {
                if (!(xy0.b.m5330equalsimpl0(i, aVar.m5336getBeforehoxUOeE()) ? true : xy0.b.m5330equalsimpl0(i, aVar.m5335getAfterhoxUOeE()))) {
                    sm8.unsupportedDirection();
                    throw new bg8();
                }
            } else if (this.e == xqb.Vertical) {
                return true;
            }
        } else if (this.e == xqb.Horizontal) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cha
    @dza
    public vzc<xy0> getKey() {
        return yy0.getModifierLocalBeyondBoundsLayout();
    }

    @Override // defpackage.xy0
    @k1b
    /* JADX INFO: renamed from: layout-o7g1Pn8, reason: not valid java name */
    public <T> T mo4182layouto7g1Pn8(int i, @dza gm6<? super xy0.a, ? extends T> gm6Var) {
        if (this.a.getItemCount() <= 0 || !this.a.getHasVisibleItems()) {
            return gm6Var.invoke(C);
        }
        int lastPlacedIndex = m4180isForward4vf7U8o(i) ? this.a.getLastPlacedIndex() : this.a.getFirstPlacedIndex();
        gdd.h hVar = new gdd.h();
        hVar.a = (T) this.b.addInterval(lastPlacedIndex, lastPlacedIndex);
        T tInvoke = null;
        while (tInvoke == null && m4179hasMoreContentFR3nfPY((qm8.a) hVar.a, i)) {
            T t = (T) m4178addNextIntervalFR3nfPY((qm8.a) hVar.a, i);
            this.b.removeInterval((qm8.a) hVar.a);
            hVar.a = t;
            this.a.remeasure();
            tInvoke = gm6Var.invoke(new d(hVar, i));
        }
        this.b.removeInterval((qm8.a) hVar.a);
        this.a.remeasure();
        return tInvoke;
    }

    @Override // defpackage.cha
    @dza
    public xy0 getValue() {
        return this;
    }
}
