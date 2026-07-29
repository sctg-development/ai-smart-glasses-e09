package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,589:1\n588#1:596\n33#2,6:590\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n*L\n441#1:596\n211#1:590,6\n*E\n"})
public final class z2c {

    @dza
    public static final float[] a = new float[0];

    private static final void arcToBezier(w1c w1cVar, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        double d10 = d3;
        double d11 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d9 * d11) / 3.141592653589793d));
        double dCos = Math.cos(d7);
        double dSin = Math.sin(d7);
        double dCos2 = Math.cos(d8);
        double dSin2 = Math.sin(d8);
        double d12 = -d10;
        double d13 = d12 * dCos;
        double d14 = d4 * dSin;
        double d15 = (d13 * dSin2) - (d14 * dCos2);
        double d16 = d12 * dSin;
        double d17 = d4 * dCos;
        double d18 = (dSin2 * d16) + (dCos2 * d17);
        double d19 = d9 / ((double) iCeil);
        double d20 = d5;
        double d21 = d18;
        double d22 = d15;
        int i = 0;
        double d23 = d6;
        double d24 = d8;
        while (i < iCeil) {
            double d25 = d24 + d19;
            double dSin3 = Math.sin(d25);
            double dCos3 = Math.cos(d25);
            int i2 = iCeil;
            double d26 = (d + ((d10 * dCos) * dCos3)) - (d14 * dSin3);
            double d27 = d2 + (d10 * dSin * dCos3) + (d17 * dSin3);
            double d28 = (d13 * dSin3) - (d14 * dCos3);
            double d29 = (dSin3 * d16) + (dCos3 * d17);
            double d30 = d25 - d24;
            double dTan = Math.tan(d30 / ((double) 2));
            double dSin4 = (Math.sin(d30) * (Math.sqrt(d11 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            w1cVar.cubicTo((float) (d20 + (d22 * dSin4)), (float) (d23 + (d21 * dSin4)), (float) (d26 - (dSin4 * d28)), (float) (d27 - (dSin4 * d29)), (float) d26, (float) d27);
            i++;
            d19 = d19;
            dSin = dSin;
            d20 = d26;
            d16 = d16;
            d24 = d25;
            d21 = d29;
            d11 = d11;
            d22 = d28;
            dCos = dCos;
            iCeil = i2;
            d23 = d27;
            d10 = d3;
        }
    }

    private static final void drawArc(w1c w1cVar, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = (d7 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        double d11 = ((d * dCos) + (d2 * dSin)) / d5;
        double d12 = (((-d) * dSin) + (d2 * dCos)) / d6;
        double d13 = ((d3 * dCos) + (d4 * dSin)) / d5;
        double d14 = (((-d3) * dSin) + (d4 * dCos)) / d6;
        double d15 = d11 - d13;
        double d16 = d12 - d14;
        double d17 = 2;
        double d18 = (d11 + d13) / d17;
        double d19 = (d12 + d14) / d17;
        double d20 = (d15 * d15) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            drawArc(w1cVar, d, d2, d3, d4, d5 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d15 * dSqrt2;
        double d23 = dSqrt2 * d16;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d12 - d9, d11 - d8);
        double dAtan3 = Math.atan2(d14 - d9, d13 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d5;
        double d25 = d9 * d6;
        arcToBezier(w1cVar, (d24 * dCos) - (d25 * dSin), (d24 * dSin) + (d25 * dCos), d5, d6, d, d2, d10, dAtan2, dAtan3);
    }

    @dza
    public static final float[] getEmptyArray() {
        return a;
    }

    @dza
    public static final w1c toPath(@dza List<? extends r2c> list, @dza w1c w1cVar) {
        float f;
        float f2;
        float x1;
        float dy1;
        float dy;
        float x2;
        float y2;
        float dy2;
        float f3;
        float f4;
        float y1;
        float x3;
        float y3;
        float f5;
        float f6;
        List<? extends r2c> list2 = list;
        w1c w1cVar2 = w1cVar;
        int iMo781getFillTypeRgk1Os = w1cVar.mo781getFillTypeRgk1Os();
        w1cVar.rewind();
        w1cVar2.mo783setFillTypeoQ8Xj4U(iMo781getFillTypeRgk1Os);
        r2c r2cVar = list.isEmpty() ? r2c.b.c : list2.get(0);
        int size = list.size();
        float f7 = 0.0f;
        int i = 0;
        float x4 = 0.0f;
        float arcStartY = 0.0f;
        float arcStartX = 0.0f;
        float y = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        while (i < size) {
            r2c r2cVar2 = list2.get(i);
            if (r2cVar2 instanceof r2c.b) {
                w1cVar.close();
                r2cVar2 = r2cVar2;
                f7 = f7;
                i = i;
                size = size;
                x4 = f8;
                arcStartX = x4;
                arcStartY = f9;
                y = arcStartY;
            } else {
                if (r2cVar2 instanceof r2c.n) {
                    r2c.n nVar = (r2c.n) r2cVar2;
                    arcStartX += nVar.getDx();
                    y += nVar.getDy();
                    w1cVar2.relativeMoveTo(nVar.getDx(), nVar.getDy());
                    f8 = arcStartX;
                } else if (r2cVar2 instanceof r2c.f) {
                    r2c.f fVar = (r2c.f) r2cVar2;
                    float x = fVar.getX();
                    float y4 = fVar.getY();
                    w1cVar2.moveTo(fVar.getX(), fVar.getY());
                    arcStartX = x;
                    f8 = arcStartX;
                    y = y4;
                } else {
                    if (r2cVar2 instanceof r2c.m) {
                        r2c.m mVar = (r2c.m) r2cVar2;
                        w1cVar2.relativeLineTo(mVar.getDx(), mVar.getDy());
                        arcStartX += mVar.getDx();
                        dy2 = mVar.getDy();
                    } else {
                        if (r2cVar2 instanceof r2c.e) {
                            r2c.e eVar = (r2c.e) r2cVar2;
                            w1cVar2.lineTo(eVar.getX(), eVar.getY());
                            x2 = eVar.getX();
                            y2 = eVar.getY();
                        } else {
                            if (r2cVar2 instanceof r2c.l) {
                                r2c.l lVar = (r2c.l) r2cVar2;
                                w1cVar2.relativeLineTo(lVar.getDx(), f7);
                                arcStartX += lVar.getDx();
                            } else if (r2cVar2 instanceof r2c.d) {
                                r2c.d dVar = (r2c.d) r2cVar2;
                                w1cVar2.lineTo(dVar.getX(), y);
                                arcStartX = dVar.getX();
                            } else if (r2cVar2 instanceof r2c.r) {
                                r2c.r rVar = (r2c.r) r2cVar2;
                                w1cVar2.relativeLineTo(f7, rVar.getDy());
                                dy2 = rVar.getDy();
                            } else if (r2cVar2 instanceof r2c.s) {
                                r2c.s sVar = (r2c.s) r2cVar2;
                                w1cVar2.lineTo(arcStartX, sVar.getY());
                                y = sVar.getY();
                            } else {
                                if (r2cVar2 instanceof r2c.k) {
                                    r2c.k kVar = (r2c.k) r2cVar2;
                                    w1cVar.relativeCubicTo(kVar.getDx1(), kVar.getDy1(), kVar.getDx2(), kVar.getDy2(), kVar.getDx3(), kVar.getDy3());
                                    x1 = kVar.getDx2() + arcStartX;
                                    dy1 = kVar.getDy2() + y;
                                    arcStartX += kVar.getDx3();
                                    dy = kVar.getDy3();
                                } else {
                                    if (r2cVar2 instanceof r2c.c) {
                                        r2c.c cVar = (r2c.c) r2cVar2;
                                        w1cVar.cubicTo(cVar.getX1(), cVar.getY1(), cVar.getX2(), cVar.getY2(), cVar.getX3(), cVar.getY3());
                                        x1 = cVar.getX2();
                                        y1 = cVar.getY2();
                                        x3 = cVar.getX3();
                                        y3 = cVar.getY3();
                                    } else if (r2cVar2 instanceof r2c.p) {
                                        if (r2cVar.isCurve()) {
                                            f6 = y - arcStartY;
                                            f5 = arcStartX - x4;
                                        } else {
                                            f5 = f7;
                                            f6 = f5;
                                        }
                                        r2c.p pVar = (r2c.p) r2cVar2;
                                        w1cVar.relativeCubicTo(f5, f6, pVar.getDx1(), pVar.getDy1(), pVar.getDx2(), pVar.getDy2());
                                        x1 = pVar.getDx1() + arcStartX;
                                        dy1 = pVar.getDy1() + y;
                                        arcStartX += pVar.getDx2();
                                        dy = pVar.getDy2();
                                    } else if (r2cVar2 instanceof r2c.h) {
                                        if (r2cVar.isCurve()) {
                                            float f10 = 2;
                                            f4 = (f10 * y) - arcStartY;
                                            f3 = (arcStartX * f10) - x4;
                                        } else {
                                            f3 = arcStartX;
                                            f4 = y;
                                        }
                                        r2c.h hVar = (r2c.h) r2cVar2;
                                        w1cVar.cubicTo(f3, f4, hVar.getX1(), hVar.getY1(), hVar.getX2(), hVar.getY2());
                                        x1 = hVar.getX1();
                                        y1 = hVar.getY1();
                                        x3 = hVar.getX2();
                                        y3 = hVar.getY2();
                                    } else if (r2cVar2 instanceof r2c.o) {
                                        r2c.o oVar = (r2c.o) r2cVar2;
                                        w1cVar2.relativeQuadraticTo(oVar.getDx1(), oVar.getDy1(), oVar.getDx2(), oVar.getDy2());
                                        x4 = oVar.getDx1() + arcStartX;
                                        arcStartY = oVar.getDy1() + y;
                                        arcStartX += oVar.getDx2();
                                        dy2 = oVar.getDy2();
                                    } else if (r2cVar2 instanceof r2c.g) {
                                        r2c.g gVar = (r2c.g) r2cVar2;
                                        w1cVar2.quadraticTo(gVar.getX1(), gVar.getY1(), gVar.getX2(), gVar.getY2());
                                        x4 = gVar.getX1();
                                        arcStartY = gVar.getY1();
                                        x2 = gVar.getX2();
                                        y2 = gVar.getY2();
                                    } else if (r2cVar2 instanceof r2c.q) {
                                        if (r2cVar.isQuad()) {
                                            f = arcStartX - x4;
                                            f2 = y - arcStartY;
                                        } else {
                                            f = f7;
                                            f2 = f;
                                        }
                                        r2c.q qVar = (r2c.q) r2cVar2;
                                        w1cVar2.relativeQuadraticTo(f, f2, qVar.getDx(), qVar.getDy());
                                        x1 = f + arcStartX;
                                        dy1 = f2 + y;
                                        arcStartX += qVar.getDx();
                                        dy = qVar.getDy();
                                    } else if (r2cVar2 instanceof r2c.i) {
                                        if (r2cVar.isQuad()) {
                                            float f11 = 2;
                                            arcStartX = (arcStartX * f11) - x4;
                                            y = (f11 * y) - arcStartY;
                                        }
                                        r2c.i iVar = (r2c.i) r2cVar2;
                                        w1cVar2.quadraticTo(arcStartX, y, iVar.getX(), iVar.getY());
                                        float x5 = iVar.getX();
                                        arcStartY = y;
                                        r2cVar2 = r2cVar2;
                                        f7 = f7;
                                        i = i;
                                        size = size;
                                        y = iVar.getY();
                                        float f12 = arcStartX;
                                        arcStartX = x5;
                                        x4 = f12;
                                    } else if (r2cVar2 instanceof r2c.j) {
                                        r2c.j jVar = (r2c.j) r2cVar2;
                                        float arcStartDx = jVar.getArcStartDx() + arcStartX;
                                        float arcStartDy = jVar.getArcStartDy() + y;
                                        r2cVar2 = r2cVar2;
                                        i = i;
                                        f7 = 0.0f;
                                        size = size;
                                        drawArc(w1cVar, arcStartX, y, arcStartDx, arcStartDy, jVar.getHorizontalEllipseRadius(), jVar.getVerticalEllipseRadius(), jVar.getTheta(), jVar.isMoreThanHalf(), jVar.isPositiveArc());
                                        arcStartY = arcStartDy;
                                        y = arcStartY;
                                        x4 = arcStartDx;
                                        arcStartX = x4;
                                    } else {
                                        r2cVar2 = r2cVar2;
                                        f7 = f7;
                                        i = i;
                                        size = size;
                                        if (r2cVar2 instanceof r2c.a) {
                                            r2c.a aVar = (r2c.a) r2cVar2;
                                            drawArc(w1cVar, arcStartX, y, aVar.getArcStartX(), aVar.getArcStartY(), aVar.getHorizontalEllipseRadius(), aVar.getVerticalEllipseRadius(), aVar.getTheta(), aVar.isMoreThanHalf(), aVar.isPositiveArc());
                                            arcStartX = aVar.getArcStartX();
                                            arcStartY = aVar.getArcStartY();
                                            y = arcStartY;
                                            x4 = arcStartX;
                                        }
                                    }
                                    arcStartX = x3;
                                    y = y3;
                                    arcStartY = y1;
                                    x4 = x1;
                                }
                                y += dy;
                                arcStartY = dy1;
                                x4 = x1;
                            }
                            r2cVar2 = r2cVar2;
                            f7 = f7;
                            i = i;
                            size = size;
                        }
                        y = y2;
                        arcStartX = x2;
                        r2cVar2 = r2cVar2;
                        f7 = f7;
                        i = i;
                        size = size;
                    }
                    y += dy2;
                    r2cVar2 = r2cVar2;
                    f7 = f7;
                    i = i;
                    size = size;
                }
                f9 = y;
                r2cVar2 = r2cVar2;
                f7 = f7;
                i = i;
                size = size;
            }
            i++;
            w1cVar2 = w1cVar;
            r2cVar = r2cVar2;
            f7 = f7;
            size = size;
            list2 = list;
        }
        return w1cVar;
    }

    public static /* synthetic */ w1c toPath$default(List list, w1c w1cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            w1cVar = hu.Path();
        }
        return toPath(list, w1cVar);
    }

    private static final double toRadians(double d) {
        return (d / ((double) 180)) * 3.141592653589793d;
    }
}
