package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class j20 {
    public static final String b = "AppCompatDrawableManag";
    public static final boolean c = false;
    public static final PorterDuff.Mode d = PorterDuff.Mode.SRC_IN;
    public static j20 e;
    public dod a;

    public class a implements dod.f {
        public final int[] a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        public final int[] b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        public final int[] c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        public final int[] d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        public final int[] e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        public final int[] f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        private boolean arrayContains(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList createBorderlessButtonColorStateList(@kya Context context) {
            return createButtonColorStateList(context, 0);
        }

        private ColorStateList createButtonColorStateList(@kya Context context, @m92 int i) {
            int themeAttrColor = c8g.getThemeAttrColor(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{c8g.c, c8g.f, c8g.d, c8g.j}, new int[]{c8g.getDisabledThemeAttrColor(context, R.attr.colorButtonNormal), za2.compositeColors(themeAttrColor, i), za2.compositeColors(themeAttrColor, i), i});
        }

        private ColorStateList createColoredButtonColorStateList(@kya Context context) {
            return createButtonColorStateList(context, c8g.getThemeAttrColor(context, R.attr.colorAccent));
        }

        private ColorStateList createDefaultButtonColorStateList(@kya Context context) {
            return createButtonColorStateList(context, c8g.getThemeAttrColor(context, R.attr.colorButtonNormal));
        }

        private ColorStateList createSwitchThumbColorStateList(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList themeAttrColorStateList = c8g.getThemeAttrColorStateList(context, R.attr.colorSwitchThumbNormal);
            if (themeAttrColorStateList == null || !themeAttrColorStateList.isStateful()) {
                iArr[0] = c8g.c;
                iArr2[0] = c8g.getDisabledThemeAttrColor(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = c8g.g;
                iArr2[1] = c8g.getThemeAttrColor(context, R.attr.colorControlActivated);
                iArr[2] = c8g.j;
                iArr2[2] = c8g.getThemeAttrColor(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = c8g.c;
                iArr[0] = iArr3;
                iArr2[0] = themeAttrColorStateList.getColorForState(iArr3, 0);
                iArr[1] = c8g.g;
                iArr2[1] = c8g.getThemeAttrColor(context, R.attr.colorControlActivated);
                iArr[2] = c8g.j;
                iArr2[2] = themeAttrColorStateList.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable getRatingBarLayerDrawable(@kya dod dodVar, @kya Context context, @z54 int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawable = dodVar.getDrawable(context, R.drawable.abc_star_black_48dp);
            Drawable drawable2 = dodVar.getDrawable(context, R.drawable.abc_star_half_black_48dp);
            if ((drawable instanceof BitmapDrawable) && drawable.getIntrinsicWidth() == dimensionPixelSize && drawable.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawable;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawable.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawable2 instanceof BitmapDrawable) && drawable2.getIntrinsicWidth() == dimensionPixelSize && drawable2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawable2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawable2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        private void setPorterDuffColorFilter(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (ej4.canSafelyMutateDrawable(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j20.d;
            }
            drawable.setColorFilter(j20.getPorterDuffColorFilter(i, mode));
        }

        @Override // dod.f
        public Drawable createDrawableFor(@kya dod dodVar, @kya Context context, int i) {
            if (i == R.drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{dodVar.getDrawable(context, R.drawable.abc_cab_background_internal_bg), dodVar.getDrawable(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i == R.drawable.abc_ratingbar_material) {
                return getRatingBarLayerDrawable(dodVar, context, R.dimen.abc_star_big);
            }
            if (i == R.drawable.abc_ratingbar_indicator_material) {
                return getRatingBarLayerDrawable(dodVar, context, R.dimen.abc_star_medium);
            }
            if (i == R.drawable.abc_ratingbar_small_material) {
                return getRatingBarLayerDrawable(dodVar, context, R.dimen.abc_star_small);
            }
            return null;
        }

        @Override // dod.f
        public ColorStateList getTintListForDrawableRes(@kya Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                return r20.getColorStateList(context, R.color.abc_tint_edittext);
            }
            if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                return r20.getColorStateList(context, R.color.abc_tint_switch_track);
            }
            if (i == R.drawable.abc_switch_thumb_material) {
                return createSwitchThumbColorStateList(context);
            }
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return createDefaultButtonColorStateList(context);
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return createBorderlessButtonColorStateList(context);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return createColoredButtonColorStateList(context);
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return r20.getColorStateList(context, R.color.abc_tint_spinner);
            }
            if (arrayContains(this.b, i)) {
                return c8g.getThemeAttrColorStateList(context, R.attr.colorControlNormal);
            }
            if (arrayContains(this.e, i)) {
                return r20.getColorStateList(context, R.color.abc_tint_default);
            }
            if (arrayContains(this.f, i)) {
                return r20.getColorStateList(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return r20.getColorStateList(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // dod.f
        public PorterDuff.Mode getTintModeForDrawableRes(int i) {
            if (i == R.drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // dod.f
        public boolean tintDrawable(@kya Context context, int i, @kya Drawable drawable) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(android.R.id.background), c8g.getThemeAttrColor(context, R.attr.colorControlNormal), j20.d);
                setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), c8g.getThemeAttrColor(context, R.attr.colorControlNormal), j20.d);
                setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(android.R.id.progress), c8g.getThemeAttrColor(context, R.attr.colorControlActivated), j20.d);
                return true;
            }
            if (i != R.drawable.abc_ratingbar_material && i != R.drawable.abc_ratingbar_indicator_material && i != R.drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(android.R.id.background), c8g.getDisabledThemeAttrColor(context, R.attr.colorControlNormal), j20.d);
            setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), c8g.getThemeAttrColor(context, R.attr.colorControlActivated), j20.d);
            setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(android.R.id.progress), c8g.getThemeAttrColor(context, R.attr.colorControlActivated), j20.d);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0051  */
        /* JADX WARN: Code duplicated, block: B:24:0x0057  */
        /* JADX WARN: Code duplicated, block: B:27:0x0068  */
        /* JADX WARN: Code duplicated, block: B:29:0x006c A[RETURN] */
        @Override // dod.f
        public boolean tintDrawableUsingColorFilter(@kya Context context, int i, @kya Drawable drawable) {
            int i2;
            boolean z;
            int iRound;
            PorterDuff.Mode mode = j20.d;
            if (!arrayContains(this.a, i)) {
                if (arrayContains(this.c, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    if (arrayContains(this.d, i)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        z = true;
                        iRound = Math.round(40.8f);
                        i2 = 16842800;
                        mode = mode;
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        z = false;
                        iRound = -1;
                    }
                    mode = mode;
                    iRound = -1;
                    i2 = 16842801;
                    z = true;
                }
                if (z) {
                    return false;
                }
                if (ej4.canSafelyMutateDrawable(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(j20.getPorterDuffColorFilter(c8g.getThemeAttrColor(context, i2), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                return true;
            }
            i2 = R.attr.colorControlNormal;
            z = true;
            iRound = -1;
            if (z) {
                return false;
            }
            if (ej4.canSafelyMutateDrawable(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(j20.getPorterDuffColorFilter(c8g.getThemeAttrColor(context, i2), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }
    }

    public static void e(Drawable drawable, ddg ddgVar, int[] iArr) {
        dod.e(drawable, ddgVar, iArr);
    }

    public static synchronized j20 get() {
        try {
            if (e == null) {
                preload();
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i, PorterDuff.Mode mode) {
        return dod.getPorterDuffColorFilter(i, mode);
    }

    public static synchronized void preload() {
        if (e == null) {
            j20 j20Var = new j20();
            e = j20Var;
            j20Var.a = dod.get();
            e.a.setHooks(new a());
        }
    }

    public synchronized Drawable b(@kya Context context, @ui4 int i, boolean z) {
        return this.a.a(context, i, z);
    }

    public synchronized ColorStateList c(@kya Context context, @ui4 int i) {
        return this.a.b(context, i);
    }

    public synchronized Drawable d(@kya Context context, @kya lbh lbhVar, @ui4 int i) {
        return this.a.d(context, lbhVar, i);
    }

    public boolean f(@kya Context context, @ui4 int i, @kya Drawable drawable) {
        return this.a.f(context, i, drawable);
    }

    public synchronized Drawable getDrawable(@kya Context context, @ui4 int i) {
        return this.a.getDrawable(context, i);
    }

    public synchronized void onConfigurationChanged(@kya Context context) {
        this.a.onConfigurationChanged(context);
    }
}
