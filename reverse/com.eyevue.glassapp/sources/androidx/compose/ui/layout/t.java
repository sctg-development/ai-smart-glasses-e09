package androidx.compose.ui.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.gud;
import defpackage.gx6;
import defpackage.hu7;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.mfc;
import defpackage.oy9;
import defpackage.p9f;
import defpackage.ri8;
import defpackage.ti8;
import defpackage.tja;
import defpackage.u1h;
import defpackage.xu7;
import defpackage.y6d;
import defpackage.yu7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class t implements oy9 {
    public static final int f = 8;
    public int a;
    public int b;
    public long c = yu7.IntSize(0, 0);
    public long d = u.b;
    public long e = gu7.b.m2089getZeronOccac();

    private final void onMeasuredSizeChanged() {
        this.a = y6d.coerceIn(xu7.m5248getWidthimpl(this.c), ku2.m2964getMinWidthimpl(this.d), ku2.m2962getMaxWidthimpl(this.d));
        this.b = y6d.coerceIn(xu7.m5247getHeightimpl(this.c), ku2.m2963getMinHeightimpl(this.d), ku2.m2961getMaxHeightimpl(this.d));
        this.e = hu7.IntOffset((this.a - xu7.m5248getWidthimpl(this.c)) / 2, (this.b - xu7.m5247getHeightimpl(this.c)) / 2);
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    public abstract void d(long j, float f2, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var);

    public void e(long j, float f2, @dza gx6 gx6Var) {
        d(j, f2, null);
    }

    public final void f(long j) {
        if (xu7.m5246equalsimpl0(this.c, j)) {
            return;
        }
        this.c = j;
        onMeasuredSizeChanged();
    }

    public final void g(long j) {
        if (ku2.m2955equalsimpl0(this.d, j)) {
            return;
        }
        this.d = j;
        onMeasuredSizeChanged();
    }

    public final int getHeight() {
        return this.b;
    }

    @Override // defpackage.oy9
    public int getMeasuredHeight() {
        return xu7.m5247getHeightimpl(this.c);
    }

    @Override // defpackage.oy9
    public int getMeasuredWidth() {
        return xu7.m5248getWidthimpl(this.c);
    }

    public final int getWidth() {
        return this.a;
    }

    @p9f({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n1#1,594:1\n452#1,2:595\n486#1,3:597\n455#1,2:600\n486#1,3:602\n461#1:605\n452#1,2:606\n486#1,3:608\n455#1,2:611\n486#1,3:613\n461#1:616\n486#1,3:617\n486#1,3:620\n452#1,2:623\n486#1,3:625\n455#1,2:628\n486#1,3:630\n461#1:633\n452#1,2:634\n486#1,3:636\n455#1,2:639\n486#1,3:641\n461#1:644\n486#1,3:645\n486#1,3:648\n496#1,3:651\n496#1,3:654\n469#1,2:657\n496#1,3:659\n472#1,2:662\n496#1,3:664\n478#1:667\n469#1,2:668\n496#1,3:670\n472#1,2:673\n496#1,3:675\n478#1:678\n486#1,3:679\n486#1,3:682\n496#1,3:685\n496#1,3:688\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:595,2\n215#1:597,3\n215#1:600,2\n215#1:602,3\n215#1:605\n233#1:606,2\n233#1:608,3\n233#1:611,2\n233#1:613,3\n233#1:616\n247#1:617,3\n260#1:620,3\n284#1:623,2\n284#1:625,3\n284#1:628,2\n284#1:630,3\n284#1:633\n310#1:634,2\n310#1:636,3\n310#1:639,2\n310#1:641,3\n310#1:644\n332#1:645,3\n352#1:648,3\n374#1:651,3\n394#1:654,3\n420#1:657,2\n420#1:659,3\n420#1:662,2\n420#1:664,3\n420#1:667\n444#1:668,2\n444#1:670,3\n444#1:673,2\n444#1:675,3\n444#1:678\n453#1:679,3\n455#1:682,3\n470#1:685,3\n472#1:688,3\n*E\n"})
    @ddf(parameters = 0)
    @mfc
    public static abstract class a {
        public static final int b = 8;
        public boolean a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void handleMotionFrameOfReferencePlacement(t tVar) {
            if (tVar instanceof tja) {
                ((tja) tVar).setPlacedUnderMotionFrameOfReference(this.a);
            }
        }

        public static /* synthetic */ void place$default(a aVar, t tVar, int i, int i2, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            aVar.place(tVar, i, i2, f);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m684place70tqf50$default(a aVar, t tVar, long j, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            aVar.m690place70tqf50(tVar, j, f);
        }

        public static /* synthetic */ void placeRelative$default(a aVar, t tVar, int i, int i2, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            aVar.placeRelative(tVar, i, i2, f);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m685placeRelative70tqf50$default(a aVar, t tVar, long j, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            aVar.m695placeRelative70tqf50(tVar, j, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeRelativeWithLayer$default(a aVar, t tVar, int i, int i2, float f, gm6 gm6Var, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i3 & 8) != 0) {
                gm6Var = u.a;
            }
            aVar.placeRelativeWithLayer(tVar, i, i2, f2, (gm6<? super androidx.compose.ui.graphics.c, u1h>) gm6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m686placeRelativeWithLayeraW9wM$default(a aVar, t tVar, long j, float f, gm6 gm6Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i & 4) != 0) {
                gm6Var = u.a;
            }
            aVar.m696placeRelativeWithLayeraW9wM(tVar, j, f2, (gm6<? super androidx.compose.ui.graphics.c, u1h>) gm6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeWithLayer$default(a aVar, t tVar, int i, int i2, float f, gm6 gm6Var, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i3 & 4) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i3 & 8) != 0) {
                gm6Var = u.a;
            }
            aVar.placeWithLayer(tVar, i, i2, f2, (gm6<? super androidx.compose.ui.graphics.c, u1h>) gm6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m688placeWithLayeraW9wM$default(a aVar, t tVar, long j, float f, gm6 gm6Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            float f2 = f;
            if ((i & 4) != 0) {
                gm6Var = u.a;
            }
            aVar.m698placeWithLayeraW9wM(tVar, j, f2, (gm6<? super androidx.compose.ui.graphics.c, u1h>) gm6Var);
        }

        @dza
        public abstract ti8 a();

        public abstract int b();

        public float current(@dza gud gudVar, float f) {
            return f;
        }

        @k1b
        public ri8 getCoordinates() {
            return null;
        }

        public final void place(@dza t tVar, int i, int i2, float f) {
            long jIntOffset = hu7.IntOffset(i, i2);
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public final void m690place70tqf50(@dza t tVar, long j, float f) {
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, null);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m691placeApparentToRealOffsetaW9wM$ui_release(@dza t tVar, long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, gm6Var);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m693placeAutoMirroredaW9wM$ui_release(@dza t tVar, long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            if (a() == ti8.Ltr || b() == 0) {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, gm6Var);
            } else {
                long jIntOffset = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gm6Var);
            }
        }

        public final void placeRelative(@dza t tVar, int i, int i2, float f) {
            long jIntOffset = hu7.IntOffset(i, i2);
            if (a() == ti8.Ltr || b() == 0) {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, null);
            } else {
                long jIntOffset2 = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(jIntOffset), gu7.m2080getYimpl(jIntOffset));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset2, tVar.e), f, null);
            }
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m695placeRelative70tqf50(@dza t tVar, long j, float f) {
            if (a() == ti8.Ltr || b() == 0) {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, null);
            } else {
                long jIntOffset = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, null);
            }
        }

        public final void placeRelativeWithLayer(@dza t tVar, int i, int i2, float f, @dza gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            long jIntOffset = hu7.IntOffset(i, i2);
            if (a() == ti8.Ltr || b() == 0) {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gm6Var);
            } else {
                long jIntOffset2 = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(jIntOffset), gu7.m2080getYimpl(jIntOffset));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset2, tVar.e), f, gm6Var);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m696placeRelativeWithLayeraW9wM(@dza t tVar, long j, float f, @dza gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            if (a() == ti8.Ltr || b() == 0) {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, gm6Var);
            } else {
                long jIntOffset = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gm6Var);
            }
        }

        public final void placeWithLayer(@dza t tVar, int i, int i2, float f, @dza gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            long jIntOffset = hu7.IntOffset(i, i2);
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.d(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gm6Var);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m698placeWithLayeraW9wM(@dza t tVar, long j, float f, @dza gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.d(gu7.m2083plusqkQi6aY(j, tVar.e), f, gm6Var);
        }

        public final void withMotionFrameOfReferencePlacement(@dza gm6<? super a, u1h> gm6Var) {
            this.a = true;
            gm6Var.invoke(this);
            this.a = false;
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(a aVar, t tVar, int i, int i2, gx6 gx6Var, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i3 & 8) != 0) {
                f = 0.0f;
            }
            aVar.placeRelativeWithLayer(tVar, i, i2, gx6Var, f);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m687placeRelativeWithLayeraW9wM$default(a aVar, t tVar, long j, gx6 gx6Var, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            aVar.m697placeRelativeWithLayeraW9wM(tVar, j, gx6Var, f);
        }

        public static /* synthetic */ void placeWithLayer$default(a aVar, t tVar, int i, int i2, gx6 gx6Var, float f, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i3 & 8) != 0) {
                f = 0.0f;
            }
            aVar.placeWithLayer(tVar, i, i2, gx6Var, f);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m689placeWithLayeraW9wM$default(a aVar, t tVar, long j, gx6 gx6Var, float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            aVar.m699placeWithLayeraW9wM(tVar, j, gx6Var, f);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m692placeApparentToRealOffsetaW9wM$ui_release(@dza t tVar, long j, float f, @dza gx6 gx6Var) {
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.e(gu7.m2083plusqkQi6aY(j, tVar.e), f, gx6Var);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m699placeWithLayeraW9wM(@dza t tVar, long j, @dza gx6 gx6Var, float f) {
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.e(gu7.m2083plusqkQi6aY(j, tVar.e), f, gx6Var);
        }

        public final void placeWithLayer(@dza t tVar, int i, int i2, @dza gx6 gx6Var, float f) {
            long jIntOffset = hu7.IntOffset(i, i2);
            handleMotionFrameOfReferencePlacement(tVar);
            tVar.e(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gx6Var);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m694placeAutoMirroredaW9wM$ui_release(@dza t tVar, long j, float f, @dza gx6 gx6Var) {
            if (a() != ti8.Ltr && b() != 0) {
                long jIntOffset = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gx6Var);
            } else {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(j, tVar.e), f, gx6Var);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m697placeRelativeWithLayeraW9wM(@dza t tVar, long j, @dza gx6 gx6Var, float f) {
            if (a() != ti8.Ltr && b() != 0) {
                long jIntOffset = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gx6Var);
            } else {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(j, tVar.e), f, gx6Var);
            }
        }

        public final void placeRelativeWithLayer(@dza t tVar, int i, int i2, @dza gx6 gx6Var, float f) {
            long jIntOffset = hu7.IntOffset(i, i2);
            if (a() != ti8.Ltr && b() != 0) {
                long jIntOffset2 = hu7.IntOffset((b() - tVar.getWidth()) - gu7.m2079getXimpl(jIntOffset), gu7.m2080getYimpl(jIntOffset));
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(jIntOffset2, tVar.e), f, gx6Var);
            } else {
                handleMotionFrameOfReferencePlacement(tVar);
                tVar.e(gu7.m2083plusqkQi6aY(jIntOffset, tVar.e), f, gx6Var);
            }
        }
    }
}
