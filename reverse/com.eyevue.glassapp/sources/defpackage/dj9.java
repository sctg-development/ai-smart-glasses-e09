package defpackage;

import com.google.android.material.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class dj9 {
    public static final Map<Integer, pm4> a;

    static {
        HashMap map = new HashMap();
        map.put(Integer.valueOf(R.color.material_personalized_color_primary), hp9.u);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_primary), hp9.w);
        map.put(Integer.valueOf(R.color.material_personalized_color_primary_inverse), hp9.v);
        map.put(Integer.valueOf(R.color.material_personalized_color_primary_container), hp9.s);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_primary_container), hp9.t);
        map.put(Integer.valueOf(R.color.material_personalized_color_secondary), hp9.z);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_secondary), hp9.A);
        map.put(Integer.valueOf(R.color.material_personalized_color_secondary_container), hp9.x);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_secondary_container), hp9.y);
        map.put(Integer.valueOf(R.color.material_personalized_color_tertiary), hp9.D);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_tertiary), hp9.E);
        map.put(Integer.valueOf(R.color.material_personalized_color_tertiary_container), hp9.B);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_tertiary_container), hp9.C);
        map.put(Integer.valueOf(R.color.material_personalized_color_background), hp9.b);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_background), hp9.c);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface), hp9.d);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface), hp9.m);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_variant), hp9.o);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface_variant), hp9.p);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_inverse), hp9.e);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface_inverse), hp9.n);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_bright), hp9.f);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_dim), hp9.g);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container), hp9.j);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_low), hp9.i);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_high), hp9.k);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_lowest), hp9.h);
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_highest), hp9.l);
        map.put(Integer.valueOf(R.color.material_personalized_color_outline), hp9.q);
        map.put(Integer.valueOf(R.color.material_personalized_color_outline_variant), hp9.r);
        map.put(Integer.valueOf(R.color.material_personalized_color_error), hp9.H);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_error), hp9.I);
        map.put(Integer.valueOf(R.color.material_personalized_color_error_container), hp9.F);
        map.put(Integer.valueOf(R.color.material_personalized_color_on_error_container), hp9.G);
        map.put(Integer.valueOf(R.color.material_personalized_color_control_activated), hp9.V);
        map.put(Integer.valueOf(R.color.material_personalized_color_control_normal), hp9.W);
        map.put(Integer.valueOf(R.color.material_personalized_color_control_highlight), hp9.X);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_primary_inverse), hp9.Y);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_secondary_and_tertiary_inverse), hp9.Z);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_secondary_and_tertiary_inverse_disabled), hp9.b0);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_primary_inverse_disable_only), hp9.a0);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_hint_foreground_inverse), hp9.c0);
        a = Collections.unmodifiableMap(map);
    }

    private dj9() {
    }

    @kya
    public static Map<Integer, Integer> createColorResourcesIdsToColorValues(@kya xm4 xm4Var) {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, pm4> entry : a.entrySet()) {
            map.put(entry.getKey(), Integer.valueOf(entry.getValue().getArgb(xm4Var)));
        }
        return Collections.unmodifiableMap(map);
    }
}
