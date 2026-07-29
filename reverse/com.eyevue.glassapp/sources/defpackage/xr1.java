package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nChangeTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeTracker.kt\nandroidx/compose/foundation/text/input/internal/ChangeTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1208#2:197\n1187#2,2:198\n1208#2:200\n1187#2,2:201\n460#3,7:203\n728#3,2:210\n467#3,4:212\n523#3:216\n728#3,2:217\n523#3:219\n523#3:221\n476#3,11:222\n728#3,2:233\n1#4:220\n*S KotlinDebug\n*F\n+ 1 ChangeTracker.kt\nandroidx/compose/foundation/text/input/internal/ChangeTracker\n*L\n34#1:197\n34#1:198,2\n35#1:200\n35#1:201,2\n38#1:203,7\n39#1:210,2\n38#1:212,4\n81#1:216\n110#1:217,2\n132#1:219\n135#1:221\n139#1:222,11\n186#1:233,2\n*E\n"})
public final class xr1 implements d2g.a {
    public static final int c = 8;

    @dza
    public pqa<a> a;

    @dza
    public pqa<a> b;

    public static final class a {
        public int a;
        public int b;
        public int c;
        public int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public static /* synthetic */ a copy$default(a aVar, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = aVar.a;
            }
            if ((i5 & 2) != 0) {
                i2 = aVar.b;
            }
            if ((i5 & 4) != 0) {
                i3 = aVar.c;
            }
            if ((i5 & 8) != 0) {
                i4 = aVar.d;
            }
            return aVar.copy(i, i2, i3, i4);
        }

        public final int component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        public final int component3() {
            return this.c;
        }

        public final int component4() {
            return this.d;
        }

        @dza
        public final a copy(int i, int i2, int i3, int i4) {
            return new a(i, i2, i3, i4);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public final int getOriginalEnd() {
            return this.d;
        }

        public final int getOriginalStart() {
            return this.c;
        }

        public final int getPreEnd() {
            return this.b;
        }

        public final int getPreStart() {
            return this.a;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d);
        }

        public final void setOriginalEnd(int i) {
            this.d = i;
        }

        public final void setOriginalStart(int i) {
            this.c = i;
        }

        public final void setPreEnd(int i) {
            this.b = i;
        }

        public final void setPreStart(int i) {
            this.a = i;
        }

        @dza
        public String toString() {
            return "Change(preStart=" + this.a + ", preEnd=" + this.b + ", originalStart=" + this.c + ", originalEnd=" + this.d + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xr1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void appendNewChange(a aVar, int i, int i2, int i3) {
        int preEnd;
        if (this.b.isEmpty()) {
            preEnd = 0;
        } else {
            a aVarLast = this.b.last();
            preEnd = aVarLast.getPreEnd() - aVarLast.getOriginalEnd();
        }
        if (aVar == null) {
            int i4 = i - preEnd;
            aVar = new a(i, i2 + i3, i4, (i2 - i) + i4);
        } else {
            if (aVar.getPreStart() > i) {
                aVar.setPreStart(i);
                aVar.setOriginalStart(i);
            }
            if (i2 > aVar.getPreEnd()) {
                int preEnd2 = aVar.getPreEnd() - aVar.getOriginalEnd();
                aVar.setPreEnd(i2);
                aVar.setOriginalEnd(i2 - preEnd2);
            }
            aVar.setPreEnd(aVar.getPreEnd() + i3);
        }
        this.b.add(aVar);
    }

    public final void clearChanges() {
        this.a.clear();
    }

    @Override // d2g.a
    public int getChangeCount() {
        return this.a.getSize();
    }

    @Override // d2g.a
    /* JADX INFO: renamed from: getOriginalRange--jx7JFs */
    public long mo1211getOriginalRangejx7JFs(int i) {
        a aVar = this.a.getContent()[i];
        return f6g.TextRange(aVar.getOriginalStart(), aVar.getOriginalEnd());
    }

    @Override // d2g.a
    /* JADX INFO: renamed from: getRange--jx7JFs */
    public long mo1212getRangejx7JFs(int i) {
        a aVar = this.a.getContent()[i];
        return f6g.TextRange(aVar.getPreStart(), aVar.getPreEnd());
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChangeList(changes=[");
        pqa<a> pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size > 0) {
            a[] content = pqaVar.getContent();
            int i = 0;
            do {
                a aVar = content[i];
                sb.append('(' + aVar.getOriginalStart() + g2.g + aVar.getOriginalEnd() + ")->(" + aVar.getPreStart() + g2.g + aVar.getPreEnd() + ')');
                if (i < getChangeCount() - 1) {
                    sb.append(", ");
                }
                i++;
            } while (i < size);
        }
        sb.append("])");
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void trackChange(int i, int i2, int i3) {
        int preEnd;
        if (i == i2 && i3 == 0) {
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i4 = i3 - (iMax - iMin);
        a aVar = null;
        boolean z = false;
        for (int i5 = 0; i5 < this.a.getSize(); i5++) {
            a aVar2 = this.a.getContent()[i5];
            int preStart = aVar2.getPreStart();
            if ((iMin > preStart || preStart > iMax) && (iMin > (preEnd = aVar2.getPreEnd()) || preEnd > iMax)) {
                if (aVar2.getPreStart() > iMax && !z) {
                    appendNewChange(aVar, iMin, iMax, i4);
                    z = true;
                }
                if (z) {
                    aVar2.setPreStart(aVar2.getPreStart() + i4);
                    aVar2.setPreEnd(aVar2.getPreEnd() + i4);
                }
                this.b.add(aVar2);
            } else if (aVar == null) {
                aVar = aVar2;
            } else {
                aVar.setPreEnd(aVar2.getPreEnd());
                aVar.setOriginalEnd(aVar2.getOriginalEnd());
            }
        }
        if (!z) {
            appendNewChange(aVar, iMin, iMax, i4);
        }
        pqa<a> pqaVar = this.a;
        this.a = this.b;
        this.b = pqaVar;
        pqaVar.clear();
    }

    public xr1(@k1b xr1 xr1Var) {
        pqa<a> pqaVar;
        int size;
        int i = 0;
        this.a = new pqa<>(new a[16], 0);
        this.b = new pqa<>(new a[16], 0);
        if (xr1Var == null || (pqaVar = xr1Var.a) == null || (size = pqaVar.getSize()) <= 0) {
            return;
        }
        a[] content = pqaVar.getContent();
        do {
            a aVar = content[i];
            this.a.add(new a(aVar.getPreStart(), aVar.getPreEnd(), aVar.getOriginalStart(), aVar.getOriginalEnd()));
            i++;
        } while (i < size);
    }

    public /* synthetic */ xr1(xr1 xr1Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : xr1Var);
    }
}
