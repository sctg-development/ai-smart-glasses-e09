package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n*L\n1#1,349:1\n347#1:350\n347#1:351\n347#1:352\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/ConnectorKt\n*L\n336#1:350\n338#1:351\n340#1:352\n*E\n"})
public final class jt2 {

    @dza
    public static final soa<bt2> a;

    static {
        wa2 wa2Var = wa2.a;
        int id$ui_graphics_release = wa2Var.getSrgb().getId$ui_graphics_release();
        int id$ui_graphics_release2 = wa2Var.getSrgb().getId$ui_graphics_release();
        uhd.a aVar = uhd.b;
        oo3 oo3Var = null;
        a = fu7.mutableIntObjectMapOf(id$ui_graphics_release | (id$ui_graphics_release2 << 6) | (aVar.m4667getPerceptualuksYyKA() << 12), bt2.g.identity$ui_graphics_release(wa2Var.getSrgb()), wa2Var.getSrgb().getId$ui_graphics_release() | (wa2Var.getOklab().getId$ui_graphics_release() << 6) | (aVar.m4667getPerceptualuksYyKA() << 12), new bt2(wa2Var.getSrgb(), wa2Var.getOklab(), aVar.m4667getPerceptualuksYyKA(), oo3Var), wa2Var.getOklab().getId$ui_graphics_release() | (wa2Var.getSrgb().getId$ui_graphics_release() << 6) | (aVar.m4667getPerceptualuksYyKA() << 12), new bt2(wa2Var.getOklab(), wa2Var.getSrgb(), aVar.m4667getPerceptualuksYyKA(), oo3Var));
    }

    /* JADX INFO: renamed from: connectorKey-YBCOT_4, reason: not valid java name */
    public static final int m2491connectorKeyYBCOT_4(int i, int i2, int i3) {
        return i | (i2 << 6) | (i3 << 12);
    }

    @dza
    public static final soa<bt2> getConnectors() {
        return a;
    }
}
