package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nXmlVectorParser.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,724:1\n168#2:725\n168#2:726\n*S KotlinDebug\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n*L\n237#1:725\n238#1:726\n*E\n"})
public final class c0i {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 0;

    @dza
    public static final String h = "clip-path";

    @dza
    public static final String i = "group";

    @dza
    public static final String j = "path";

    public static /* synthetic */ int a(int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = smf.b.m4405getButtKaPHkGw();
        }
        return m971getStrokeLineCapCSYIeUk(i2, i3);
    }

    public static /* synthetic */ int b(int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = umf.b.m4679getMiterLxFBmk8();
        }
        return m972getStrokeLineJoinkLtJ_vA(i2, i3);
    }

    @dza
    public static final jj7.a createVectorImageBuilder(@dza zv zvVar, @dza Resources resources, @k1b Resources.Theme theme, @dza AttributeSet attributeSet) throws XmlPullParserException {
        long jM1620getUnspecified0d7_KjU;
        int iM4620getSrcIn0nO6VwU;
        ColorStateList namedColorStateList;
        aw awVar = aw.a;
        TypedArray typedArrayObtainAttributes = zvVar.obtainAttributes(resources, theme, attributeSet, awVar.getSTYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY());
        boolean namedBoolean = zvVar.getNamedBoolean(typedArrayObtainAttributes, "autoMirrored", awVar.getSTYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED(), false);
        float namedFloat = zvVar.getNamedFloat(typedArrayObtainAttributes, "viewportWidth", awVar.getSTYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH(), 0.0f);
        float namedFloat2 = zvVar.getNamedFloat(typedArrayObtainAttributes, "viewportHeight", awVar.getSTYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT(), 0.0f);
        if (namedFloat <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (namedFloat2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float dimension = zvVar.getDimension(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_WIDTH(), 0.0f);
        float dimension2 = zvVar.getDimension(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_HEIGHT(), 0.0f);
        if (typedArrayObtainAttributes.hasValue(awVar.getSTYLEABLE_VECTOR_DRAWABLE_TINT())) {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainAttributes.getValue(awVar.getSTYLEABLE_VECTOR_DRAWABLE_TINT(), typedValue);
            jM1620getUnspecified0d7_KjU = (typedValue.type == 2 || (namedColorStateList = zvVar.getNamedColorStateList(typedArrayObtainAttributes, theme, "tint", awVar.getSTYLEABLE_VECTOR_DRAWABLE_TINT())) == null) ? e92.b.m1620getUnspecified0d7_KjU() : p92.Color(namedColorStateList.getDefaultColor());
        } else {
            jM1620getUnspecified0d7_KjU = e92.b.m1620getUnspecified0d7_KjU();
        }
        long j2 = jM1620getUnspecified0d7_KjU;
        int i2 = zvVar.getInt(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_TINT_MODE(), -1);
        if (i2 == -1) {
            iM4620getSrcIn0nO6VwU = u31.b.m4620getSrcIn0nO6VwU();
        } else if (i2 == 3) {
            iM4620getSrcIn0nO6VwU = u31.b.m4622getSrcOver0nO6VwU();
        } else if (i2 == 5) {
            iM4620getSrcIn0nO6VwU = u31.b.m4620getSrcIn0nO6VwU();
        } else if (i2 != 9) {
            switch (i2) {
                case 14:
                    iM4620getSrcIn0nO6VwU = u31.b.m4611getModulate0nO6VwU();
                    break;
                case 15:
                    iM4620getSrcIn0nO6VwU = u31.b.m4616getScreen0nO6VwU();
                    break;
                case 16:
                    iM4620getSrcIn0nO6VwU = u31.b.m4614getPlus0nO6VwU();
                    break;
                default:
                    iM4620getSrcIn0nO6VwU = u31.b.m4620getSrcIn0nO6VwU();
                    break;
            }
        } else {
            iM4620getSrcIn0nO6VwU = u31.b.m4619getSrcAtop0nO6VwU();
        }
        int i3 = iM4620getSrcIn0nO6VwU;
        float fM5426constructorimpl = yf4.m5426constructorimpl(dimension / resources.getDisplayMetrics().density);
        float fM5426constructorimpl2 = yf4.m5426constructorimpl(dimension2 / resources.getDisplayMetrics().density);
        typedArrayObtainAttributes.recycle();
        return new jj7.a(null, fM5426constructorimpl, fM5426constructorimpl2, namedFloat, namedFloat2, j2, i3, namedBoolean, 1, null);
    }

    /* JADX INFO: renamed from: getStrokeLineCap-CSYIeUk, reason: not valid java name */
    private static final int m971getStrokeLineCapCSYIeUk(int i2, int i3) {
        if (i2 == 0) {
            return smf.b.m4405getButtKaPHkGw();
        }
        if (i2 != 1) {
            return i2 != 2 ? i3 : smf.b.m4407getSquareKaPHkGw();
        }
        return smf.b.m4406getRoundKaPHkGw();
    }

    /* JADX INFO: renamed from: getStrokeLineJoin-kLtJ_vA, reason: not valid java name */
    private static final int m972getStrokeLineJoinkLtJ_vA(int i2, int i3) {
        if (i2 == 0) {
            return umf.b.m4679getMiterLxFBmk8();
        }
        if (i2 != 1) {
            return i2 != 2 ? i3 : umf.b.m4678getBevelLxFBmk8();
        }
        return umf.b.m4680getRoundLxFBmk8();
    }

    public static final boolean isAtEnd(@dza XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() != 1) {
            return xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3;
        }
        return true;
    }

    private static final qc1 obtainBrushFromComplexColor(dj2 dj2Var) {
        if (!dj2Var.willDraw()) {
            return null;
        }
        Shader shader = dj2Var.getShader();
        return shader != null ? rc1.ShaderBrush(shader) : new p8f(p92.Color(dj2Var.getColor()), null);
    }

    public static final void parseClipPath(@dza zv zvVar, @dza Resources resources, @k1b Resources.Theme theme, @dza AttributeSet attributeSet, @dza jj7.a aVar) {
        aw awVar = aw.a;
        TypedArray typedArrayObtainAttributes = zvVar.obtainAttributes(resources, theme, attributeSet, awVar.getSTYLEABLE_VECTOR_DRAWABLE_CLIP_PATH());
        String string = zvVar.getString(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME());
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = zvVar.getString(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA());
        List emptyPath = string2 == null ? nbh.getEmptyPath() : y2c.pathStringToNodes$default(zvVar.c, string2, null, 2, null);
        typedArrayObtainAttributes.recycle();
        aVar.addGroup((254 & 1) != 0 ? "" : str, (254 & 2) != 0 ? 0.0f : 0.0f, (254 & 4) != 0 ? 0.0f : 0.0f, (254 & 8) != 0 ? 0.0f : 0.0f, (254 & 16) != 0 ? 1.0f : 0.0f, (254 & 32) == 0 ? 0.0f : 1.0f, (254 & 64) != 0 ? 0.0f : 0.0f, (254 & 128) == 0 ? 0.0f : 0.0f, (254 & 256) != 0 ? nbh.getEmptyPath() : emptyPath);
    }

    public static final int parseCurrentVectorNode(@dza zv zvVar, @dza Resources resources, @dza AttributeSet attributeSet, @k1b Resources.Theme theme, @dza jj7.a aVar, int i2) throws XmlPullParserException {
        int eventType = zvVar.getXmlParser().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !t08.areEqual("group", zvVar.getXmlParser().getName())) {
                return i2;
            }
            int i3 = i2 + 1;
            for (int i4 = 0; i4 < i3; i4++) {
                aVar.clearGroup();
            }
            return 0;
        }
        String name = zvVar.getXmlParser().getName();
        if (name == null) {
            return i2;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i2;
            }
            parseClipPath(zvVar, resources, theme, attributeSet, aVar);
            return i2 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i2;
            }
            parsePath(zvVar, resources, theme, attributeSet, aVar);
            return i2;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i2;
        }
        parseGroup(zvVar, resources, theme, attributeSet, aVar);
        return i2;
    }

    public static /* synthetic */ int parseCurrentVectorNode$default(zv zvVar, Resources resources, AttributeSet attributeSet, Resources.Theme theme, jj7.a aVar, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            theme = null;
        }
        return parseCurrentVectorNode(zvVar, resources, attributeSet, theme, aVar, i2);
    }

    public static final void parseGroup(@dza zv zvVar, @dza Resources resources, @k1b Resources.Theme theme, @dza AttributeSet attributeSet, @dza jj7.a aVar) {
        aw awVar = aw.a;
        TypedArray typedArrayObtainAttributes = zvVar.obtainAttributes(resources, theme, attributeSet, awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP());
        float namedFloat = zvVar.getNamedFloat(typedArrayObtainAttributes, ld8.i, awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION(), 0.0f);
        float f2 = zvVar.getFloat(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X(), 0.0f);
        float f3 = zvVar.getFloat(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y(), 0.0f);
        float namedFloat2 = zvVar.getNamedFloat(typedArrayObtainAttributes, "scaleX", awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X(), 1.0f);
        float namedFloat3 = zvVar.getNamedFloat(typedArrayObtainAttributes, "scaleY", awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y(), 1.0f);
        float namedFloat4 = zvVar.getNamedFloat(typedArrayObtainAttributes, "translateX", awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X(), 0.0f);
        float namedFloat5 = zvVar.getNamedFloat(typedArrayObtainAttributes, "translateY", awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y(), 0.0f);
        String string = zvVar.getString(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_GROUP_NAME());
        if (string == null) {
            string = "";
        }
        typedArrayObtainAttributes.recycle();
        aVar.addGroup(string, namedFloat, f2, f3, namedFloat2, namedFloat3, namedFloat4, namedFloat5, nbh.getEmptyPath());
    }

    public static final void parsePath(@dza zv zvVar, @dza Resources resources, @k1b Resources.Theme theme, @dza AttributeSet attributeSet, @dza jj7.a aVar) throws IllegalArgumentException {
        aw awVar = aw.a;
        TypedArray typedArrayObtainAttributes = zvVar.obtainAttributes(resources, theme, attributeSet, awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH());
        if (!pvg.hasAttribute(zvVar.getXmlParser(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String string = zvVar.getString(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_NAME());
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = zvVar.getString(typedArrayObtainAttributes, awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA());
        List<? extends r2c> emptyPath = string2 == null ? nbh.getEmptyPath() : y2c.pathStringToNodes$default(zvVar.c, string2, null, 2, null);
        dj2 namedComplexColor = zvVar.getNamedComplexColor(typedArrayObtainAttributes, theme, "fillColor", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR(), 0);
        float namedFloat = zvVar.getNamedFloat(typedArrayObtainAttributes, "fillAlpha", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA(), 1.0f);
        int iM971getStrokeLineCapCSYIeUk = m971getStrokeLineCapCSYIeUk(zvVar.getNamedInt(typedArrayObtainAttributes, "strokeLineCap", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP(), -1), smf.b.m4405getButtKaPHkGw());
        int iM972getStrokeLineJoinkLtJ_vA = m972getStrokeLineJoinkLtJ_vA(zvVar.getNamedInt(typedArrayObtainAttributes, "strokeLineJoin", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN(), -1), umf.b.m4678getBevelLxFBmk8());
        float namedFloat2 = zvVar.getNamedFloat(typedArrayObtainAttributes, "strokeMiterLimit", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT(), 1.0f);
        dj2 namedComplexColor2 = zvVar.getNamedComplexColor(typedArrayObtainAttributes, theme, "strokeColor", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR(), 0);
        float namedFloat3 = zvVar.getNamedFloat(typedArrayObtainAttributes, "strokeAlpha", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA(), 1.0f);
        float namedFloat4 = zvVar.getNamedFloat(typedArrayObtainAttributes, "strokeWidth", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH(), 1.0f);
        float namedFloat5 = zvVar.getNamedFloat(typedArrayObtainAttributes, "trimPathEnd", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END(), 1.0f);
        float namedFloat6 = zvVar.getNamedFloat(typedArrayObtainAttributes, "trimPathOffset", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET(), 0.0f);
        float namedFloat7 = zvVar.getNamedFloat(typedArrayObtainAttributes, "trimPathStart", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START(), 0.0f);
        int namedInt = zvVar.getNamedInt(typedArrayObtainAttributes, "fillType", awVar.getSTYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE(), g);
        typedArrayObtainAttributes.recycle();
        qc1 qc1VarObtainBrushFromComplexColor = obtainBrushFromComplexColor(namedComplexColor);
        qc1 qc1VarObtainBrushFromComplexColor2 = obtainBrushFromComplexColor(namedComplexColor2);
        c2c.a aVar2 = c2c.b;
        aVar.m2479addPathoIyEayM(emptyPath, namedInt == 0 ? aVar2.m981getNonZeroRgk1Os() : aVar2.m980getEvenOddRgk1Os(), str, qc1VarObtainBrushFromComplexColor, namedFloat, qc1VarObtainBrushFromComplexColor2, namedFloat3, namedFloat4, iM971getStrokeLineCapCSYIeUk, iM972getStrokeLineJoinkLtJ_vA, namedFloat2, namedFloat7, namedFloat5, namedFloat6);
    }

    @dza
    public static final XmlPullParser seekToStartTag(@dza XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
