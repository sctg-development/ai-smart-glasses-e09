package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ContextThemeWrapper;
import com.google.android.material.R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j47 {
    public static final String a = "j47";

    private j47() {
    }

    @smd(api = 30)
    private static void addHarmonizedColorAttributesToReplacementMap(@kya Map<Integer, Integer> map, @kya TypedArray typedArray, @l1b TypedArray typedArray2, @m92 int i) {
        if (typedArray2 == null) {
            typedArray2 = typedArray;
        }
        for (int i2 = 0; i2 < typedArray.getIndexCount(); i2++) {
            int resourceId = typedArray2.getResourceId(i2, 0);
            if (resourceId != 0 && typedArray.hasValue(i2) && bpd.b(typedArray.getType(i2))) {
                map.put(Integer.valueOf(resourceId), Integer.valueOf(ej9.harmonize(typedArray.getColor(i2, 0), i)));
            }
        }
    }

    @kya
    public static void applyToContextIfAvailable(@kya Context context, @kya k47 k47Var) {
        if (isHarmonizedColorAvailable()) {
            Map<Integer, Integer> mapCreateHarmonizedColorReplacementMap = createHarmonizedColorReplacementMap(context, k47Var);
            int iA = k47Var.a(0);
            if (!bpd.a(context, mapCreateHarmonizedColorReplacementMap) || iA == 0) {
                return;
            }
            z7g.a(context, iA);
        }
    }

    @smd(api = 30)
    private static Map<Integer, Integer> createHarmonizedColorReplacementMap(Context context, k47 k47Var) {
        HashMap map = new HashMap();
        int color = ej9.getColor(context, k47Var.getColorAttributeToHarmonizeWith(), a);
        for (int i : k47Var.getColorResourceIds()) {
            map.put(Integer.valueOf(i), Integer.valueOf(ej9.harmonize(gx2.getColor(context, i), color)));
        }
        i47 colorAttributes = k47Var.getColorAttributes();
        if (colorAttributes != null) {
            int[] attributes = colorAttributes.getAttributes();
            if (attributes.length > 0) {
                int themeOverlay = colorAttributes.getThemeOverlay();
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributes);
                TypedArray typedArrayObtainStyledAttributes2 = themeOverlay != 0 ? new ContextThemeWrapper(context, themeOverlay).obtainStyledAttributes(attributes) : null;
                addHarmonizedColorAttributesToReplacementMap(map, typedArrayObtainStyledAttributes, typedArrayObtainStyledAttributes2, color);
                typedArrayObtainStyledAttributes.recycle();
                if (typedArrayObtainStyledAttributes2 != null) {
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return map;
    }

    @ow1(api = 30)
    public static boolean isHarmonizedColorAvailable() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @kya
    public static Context wrapContextIfAvailable(@kya Context context, @kya k47 k47Var) {
        if (!isHarmonizedColorAvailable()) {
            return context;
        }
        Map<Integer, Integer> mapCreateHarmonizedColorReplacementMap = createHarmonizedColorReplacementMap(context, k47Var);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, k47Var.a(R.style.ThemeOverlay_Material3_HarmonizedColors_Empty));
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return bpd.a(contextThemeWrapper, mapCreateHarmonizedColorReplacementMap) ? contextThemeWrapper : context;
    }
}
