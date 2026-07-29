package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.ihg;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.lgg;
import defpackage.nrf;
import defpackage.o1a;
import defpackage.q49;
import defpackage.qgg;
import defpackage.qk7;
import defpackage.r80;
import defpackage.sjd;
import defpackage.tu4;
import defpackage.vod;
import defpackage.x8h;
import defpackage.xgg;
import defpackage.yhc;
import defpackage.zgg;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class PlayerControlView extends FrameLayout {
    public static final int A2 = 100;
    public static final String B2 = "PlayerControlView";
    public static final int C2 = 1000;
    public static final float[] D2;
    public static final int E2 = 0;
    public static final int F2 = 1;
    public static final int x2 = 5000;
    public static final int y2 = 0;
    public static final int z2 = 200;

    @l1b
    public final TextView A1;

    @l1b
    public final TextView B1;

    @l1b
    public final Method C;

    @l1b
    public final androidx.media3.ui.g C1;
    public final StringBuilder D1;
    public final Formatter E1;

    @l1b
    public final Method F;
    public final gcg.b F1;
    public final gcg.d G1;
    public final CopyOnWriteArrayList<m> H;
    public final Runnable H1;
    public final Drawable I1;
    public final Drawable J1;
    public final Drawable K1;
    public final RecyclerView L;
    public final Drawable L1;
    public final h M;
    public final Drawable M1;
    public final e N;
    public final String N1;
    public final String O1;
    public final String P1;
    public final j Q;
    public final Drawable Q1;
    public final Drawable R1;
    public final float S1;
    public final float T1;
    public final String U1;
    public final String V1;
    public final Drawable W1;
    public final Drawable X1;
    public final String Y1;
    public final String Z1;
    public final androidx.media3.ui.d a;
    public final Drawable a2;
    public final Resources b;
    public final Drawable b2;
    public final c c;
    public final String c2;

    @l1b
    public final Class<?> d;
    public final String d2;

    @l1b
    public final Method e;

    @l1b
    public yhc e2;

    @l1b
    public final Method f;

    @l1b
    public f f2;
    public final b g1;

    @l1b
    public d g2;
    public final qgg h1;
    public boolean h2;
    public final PopupWindow i1;
    public boolean i2;
    public final int j1;
    public boolean j2;

    @l1b
    public final ImageView k1;
    public boolean k2;

    @l1b
    public final ImageView l1;
    public boolean l2;

    @l1b
    public final Class<?> m;

    @l1b
    public final ImageView m1;
    public boolean m2;

    @l1b
    public final View n1;
    public int n2;

    @l1b
    public final View o1;
    public boolean o2;

    @l1b
    public final TextView p1;
    public int p2;

    @l1b
    public final TextView q1;
    public int q2;

    @l1b
    public final ImageView r1;
    public long[] r2;

    @l1b
    public final ImageView s1;
    public boolean[] s2;

    @l1b
    public final ImageView t1;
    public long[] t2;

    @l1b
    public final ImageView u1;
    public boolean[] u2;

    @l1b
    public final ImageView v1;
    public long v2;

    @l1b
    public final ImageView w1;
    public boolean w2;

    @l1b
    public final View x1;

    @l1b
    public final View y1;

    @l1b
    public final View z1;

    public final class b extends l {
        private b() {
            super();
        }

        private boolean hasSelectionOverride(zgg zggVar) {
            for (int i = 0; i < this.a.size(); i++) {
                if (zggVar.D.containsKey(this.a.get(i).a.getMediaTrackGroup())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (PlayerControlView.this.e2 == null || !PlayerControlView.this.e2.isCommandAvailable(29)) {
                return;
            }
            ((yhc) x8h.castNonNull(PlayerControlView.this.e2)).setTrackSelectionParameters(PlayerControlView.this.e2.getTrackSelectionParameters().buildUpon().clearOverridesOfType(1).setTrackTypeDisabled(1, false).build());
            PlayerControlView.this.M.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_auto));
            PlayerControlView.this.i1.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void init(List<k> list) {
            this.a = list;
            zgg trackSelectionParameters = ((yhc) r80.checkNotNull(PlayerControlView.this.e2)).getTrackSelectionParameters();
            if (list.isEmpty()) {
                PlayerControlView.this.M.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_none));
                return;
            }
            if (!hasSelectionOverride(trackSelectionParameters)) {
                PlayerControlView.this.M.setSubTextAtPosition(1, PlayerControlView.this.getResources().getString(R.string.exo_track_selection_auto));
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                k kVar = list.get(i);
                if (kVar.isSelected()) {
                    PlayerControlView.this.M.setSubTextAtPosition(1, kVar.c);
                    return;
                }
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            iVar.a.setText(R.string.exo_track_selection_auto);
            iVar.b.setVisibility(hasSelectionOverride(((yhc) r80.checkNotNull(PlayerControlView.this.e2)).getTrackSelectionParameters()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: cic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void onTrackSelection(String str) {
            PlayerControlView.this.M.setSubTextAtPosition(1, str);
        }
    }

    public final class c implements yhc.g, androidx.media3.ui.g.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yhc yhcVar = PlayerControlView.this.e2;
            if (yhcVar == null) {
                return;
            }
            PlayerControlView.this.a.resetHideCallbacks();
            if (PlayerControlView.this.l1 == view) {
                if (yhcVar.isCommandAvailable(9)) {
                    yhcVar.seekToNext();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.k1 == view) {
                if (yhcVar.isCommandAvailable(7)) {
                    yhcVar.seekToPrevious();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.n1 == view) {
                if (yhcVar.getPlaybackState() == 4 || !yhcVar.isCommandAvailable(12)) {
                    return;
                }
                yhcVar.seekForward();
                return;
            }
            if (PlayerControlView.this.o1 == view) {
                if (yhcVar.isCommandAvailable(11)) {
                    yhcVar.seekBack();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.m1 == view) {
                x8h.handlePlayPauseButtonAction(yhcVar, PlayerControlView.this.k2);
                return;
            }
            if (PlayerControlView.this.r1 == view) {
                if (yhcVar.isCommandAvailable(15)) {
                    yhcVar.setRepeatMode(sjd.getNextRepeatMode(yhcVar.getRepeatMode(), PlayerControlView.this.q2));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.s1 == view) {
                if (yhcVar.isCommandAvailable(14)) {
                    yhcVar.setShuffleModeEnabled(!yhcVar.getShuffleModeEnabled());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.x1 == view) {
                PlayerControlView.this.a.removeHideCallbacks();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.displaySettingsWindow(playerControlView.M, PlayerControlView.this.x1);
                return;
            }
            if (PlayerControlView.this.y1 == view) {
                PlayerControlView.this.a.removeHideCallbacks();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.displaySettingsWindow(playerControlView2.N, PlayerControlView.this.y1);
            } else if (PlayerControlView.this.z1 == view) {
                PlayerControlView.this.a.removeHideCallbacks();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.displaySettingsWindow(playerControlView3.g1, PlayerControlView.this.z1);
            } else if (PlayerControlView.this.u1 == view) {
                PlayerControlView.this.a.removeHideCallbacks();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.displaySettingsWindow(playerControlView4.Q, PlayerControlView.this.u1);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.w2) {
                PlayerControlView.this.a.resetHideCallbacks();
            }
        }

        @Override // yhc.g
        public void onEvents(yhc yhcVar, yhc.f fVar) {
            if (fVar.containsAny(4, 5, 13)) {
                PlayerControlView.this.updatePlayPauseButton();
            }
            if (fVar.containsAny(4, 5, 7, 13)) {
                PlayerControlView.this.updateProgress();
            }
            if (fVar.containsAny(8, 13)) {
                PlayerControlView.this.updateRepeatModeButton();
            }
            if (fVar.containsAny(9, 13)) {
                PlayerControlView.this.updateShuffleButton();
            }
            if (fVar.containsAny(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.updateNavigation();
            }
            if (fVar.containsAny(11, 0, 13)) {
                PlayerControlView.this.updateTimeline();
            }
            if (fVar.containsAny(12, 13)) {
                PlayerControlView.this.updatePlaybackSpeedList();
            }
            if (fVar.containsAny(2, 13)) {
                PlayerControlView.this.updateTrackLists();
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubMove(androidx.media3.ui.g gVar, long j) {
            if (PlayerControlView.this.B1 != null) {
                PlayerControlView.this.B1.setText(x8h.getStringForTime(PlayerControlView.this.D1, PlayerControlView.this.E1, j));
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.isScrubbingModeEnabled(playerControlView.e2)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.seekToTimeBarPosition(playerControlView2.e2, j);
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubStart(androidx.media3.ui.g gVar, long j) {
            PlayerControlView.this.m2 = true;
            if (PlayerControlView.this.B1 != null) {
                PlayerControlView.this.B1.setText(x8h.getStringForTime(PlayerControlView.this.D1, PlayerControlView.this.E1, j));
            }
            PlayerControlView.this.a.removeHideCallbacks();
            if (PlayerControlView.this.e2 == null || !PlayerControlView.this.o2) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.isExoPlayer(playerControlView.e2)) {
                try {
                    ((Method) r80.checkNotNull(PlayerControlView.this.e)).invoke(PlayerControlView.this.e2, Boolean.TRUE);
                    return;
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
            PlayerControlView playerControlView2 = PlayerControlView.this;
            if (playerControlView2.isCompositionPlayer(playerControlView2.e2)) {
                try {
                    ((Method) r80.checkNotNull(PlayerControlView.this.C)).invoke(PlayerControlView.this.e2, Boolean.TRUE);
                } catch (IllegalAccessException | InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            } else {
                q49.w(PlayerControlView.B2, "Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=" + ((yhc) r80.checkNotNull(PlayerControlView.this.e2)).getClass());
            }
        }

        @Override // androidx.media3.ui.g.a
        public void onScrubStop(androidx.media3.ui.g gVar, long j, boolean z) {
            PlayerControlView.this.m2 = false;
            if (PlayerControlView.this.e2 != null) {
                if (!z) {
                    PlayerControlView playerControlView = PlayerControlView.this;
                    playerControlView.seekToTimeBarPosition(playerControlView.e2, j);
                }
                PlayerControlView playerControlView2 = PlayerControlView.this;
                if (playerControlView2.isExoPlayer(playerControlView2.e2)) {
                    try {
                        ((Method) r80.checkNotNull(PlayerControlView.this.e)).invoke(PlayerControlView.this.e2, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    PlayerControlView playerControlView3 = PlayerControlView.this;
                    if (playerControlView3.isCompositionPlayer(playerControlView3.e2)) {
                        try {
                            ((Method) r80.checkNotNull(PlayerControlView.this.C)).invoke(PlayerControlView.this.e2, Boolean.FALSE);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                }
            }
            PlayerControlView.this.a.resetHideCallbacks();
        }
    }

    @Deprecated
    public interface d {
        void onFullScreenModeChanged(boolean z);
    }

    public final class e extends RecyclerView.Adapter<i> {
        public final String[] a;
        public final float[] b;
        public int c;

        public e(String[] strArr, float[] fArr) {
            this.a = strArr;
            this.b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
            if (i != this.c) {
                PlayerControlView.this.setPlaybackSpeed(this.b[i]);
            }
            PlayerControlView.this.i1.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.length;
        }

        public String getSelectedText() {
            return this.a[this.c];
        }

        public void updateSelectedIndex(float f) {
            int i = 0;
            float f2 = Float.MAX_VALUE;
            int i2 = 0;
            while (true) {
                float[] fArr = this.b;
                if (i >= fArr.length) {
                    this.c = i2;
                    return;
                }
                float fAbs = Math.abs(f - fArr[i]);
                if (fAbs < f2) {
                    i2 = i;
                    f2 = fAbs;
                }
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, final int i) {
            String[] strArr = this.a;
            if (i < strArr.length) {
                iVar.a.setText(strArr[i]);
            }
            if (i == this.c) {
                iVar.itemView.setSelected(true);
                iVar.b.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.b.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: dic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(i, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    public interface f {
        void onProgressUpdate(long j, long j2);
    }

    public final class g extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final ImageView c;

        public g(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.exo_main_text);
            this.b = (TextView) view.findViewById(R.id.exo_sub_text);
            this.c = (ImageView) view.findViewById(R.id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: eic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$new$0(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            PlayerControlView.this.onSettingViewClicked(getBindingAdapterPosition());
        }
    }

    public class h extends RecyclerView.Adapter<g> {
        public final String[] a;
        public final String[] b;
        public final Drawable[] c;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.a = strArr;
            this.b = new String[strArr.length];
            this.c = drawableArr;
        }

        private boolean shouldShowSetting(int i) {
            if (PlayerControlView.this.e2 == null) {
                return false;
            }
            if (i == 0) {
                return PlayerControlView.this.e2.isCommandAvailable(13);
            }
            if (i != 1) {
                return true;
            }
            return PlayerControlView.this.e2.isCommandAvailable(30) && PlayerControlView.this.e2.isCommandAvailable(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        public boolean hasSettingsToShow() {
            return shouldShowSetting(1) || shouldShowSetting(0);
        }

        public void setSubTextAtPosition(int i, String str) {
            this.b[i] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(g gVar, int i) {
            if (shouldShowSetting(i)) {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
            }
            gVar.a.setText(this.a[i]);
            if (this.b[i] == null) {
                gVar.b.setVisibility(8);
            } else {
                gVar.b.setText(this.b[i]);
            }
            if (this.c[i] == null) {
                gVar.c.setVisibility(8);
            } else {
                gVar.c.setImageDrawable(this.c[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public g onCreateViewHolder(ViewGroup viewGroup, int i) {
            return PlayerControlView.this.new g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
        }
    }

    public static class i extends RecyclerView.ViewHolder {
        public final TextView a;
        public final View b;

        public i(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.exo_text);
            this.b = view.findViewById(R.id.exo_check);
        }
    }

    public final class j extends l {
        private j() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (PlayerControlView.this.e2 == null || !PlayerControlView.this.e2.isCommandAvailable(29)) {
                return;
            }
            PlayerControlView.this.e2.setTrackSelectionParameters(PlayerControlView.this.e2.getTrackSelectionParameters().buildUpon().clearOverridesOfType(3).setIgnoredTextSelectionFlags(-3).setPreferredTextLanguage(null).setPreferredTextRoleFlags(0).build());
            PlayerControlView.this.i1.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void init(List<k> list) {
            boolean z = false;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).isSelected()) {
                    z = true;
                    break;
                }
            }
            if (PlayerControlView.this.u1 != null) {
                ImageView imageView = PlayerControlView.this.u1;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z ? playerControlView.W1 : playerControlView.X1);
                PlayerControlView.this.u1.setContentDescription(z ? PlayerControlView.this.Y1 : PlayerControlView.this.Z1);
            }
            this.a = list;
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            boolean z;
            iVar.a.setText(R.string.exo_track_selection_none);
            int i = 0;
            while (true) {
                if (i >= this.a.size()) {
                    z = true;
                    break;
                } else {
                    if (this.a.get(i).isSelected()) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            iVar.b.setVisibility(z ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: fic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void onTrackSelection(String str) {
        }

        @Override // androidx.media3.ui.PlayerControlView.l, androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i) {
            super.onBindViewHolder(iVar, i);
            if (i > 0) {
                iVar.b.setVisibility(this.a.get(i + (-1)).isSelected() ? 0 : 4);
            }
        }
    }

    public static final class k {
        public final ihg.a a;
        public final int b;
        public final String c;

        public k(ihg ihgVar, int i, int i2, String str) {
            this.a = ihgVar.getGroups().get(i);
            this.b = i2;
            this.c = str;
        }

        public boolean isSelected() {
            return this.a.isTrackSelected(this.b);
        }
    }

    public abstract class l extends RecyclerView.Adapter<i> {
        public List<k> a = new ArrayList();

        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(yhc yhcVar, lgg lggVar, k kVar, View view) {
            if (yhcVar.isCommandAvailable(29)) {
                yhcVar.setTrackSelectionParameters(yhcVar.getTrackSelectionParameters().buildUpon().setOverrideForType(new xgg(lggVar, qk7.of(Integer.valueOf(kVar.b)))).setTrackTypeDisabled(kVar.a.getType(), false).build());
                onTrackSelection(kVar.c);
                PlayerControlView.this.i1.dismiss();
            }
        }

        public void clear() {
            this.a = Collections.emptyList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.a.isEmpty()) {
                return 0;
            }
            return this.a.size() + 1;
        }

        public abstract void init(List<k> list);

        public abstract void onBindViewHolderAtZeroPosition(i iVar);

        public abstract void onTrackSelection(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i) {
            final yhc yhcVar = PlayerControlView.this.e2;
            if (yhcVar == null) {
                return;
            }
            if (i == 0) {
                onBindViewHolderAtZeroPosition(iVar);
                return;
            }
            final k kVar = this.a.get(i - 1);
            final lgg mediaTrackGroup = kVar.a.getMediaTrackGroup();
            boolean z = yhcVar.getTrackSelectionParameters().D.get(mediaTrackGroup) != null && kVar.isSelected();
            iVar.a.setText(kVar.c);
            iVar.b.setVisibility(z ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: gic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(yhcVar, mediaTrackGroup, kVar, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    @Deprecated
    public interface m {
        void onVisibilityChange(int i);
    }

    static {
        o1a.registerModule("media3.ui");
        D2 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    private static boolean canShowMultiWindowTimeBar(yhc yhcVar, gcg.d dVar) {
        gcg currentTimeline;
        int windowCount;
        if (!yhcVar.isCommandAvailable(17) || (windowCount = (currentTimeline = yhcVar.getCurrentTimeline()).getWindowCount()) <= 1 || windowCount > 100) {
            return false;
        }
        for (int i2 = 0; i2 < windowCount; i2++) {
            if (currentTimeline.getWindow(i2, dVar).m == ij1.b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displaySettingsWindow(RecyclerView.Adapter<?> adapter, View view) {
        this.L.setAdapter(adapter);
        updateSettingsWindowSize();
        this.w2 = false;
        this.i1.dismiss();
        this.w2 = true;
        this.i1.showAsDropDown(view, (getWidth() - this.i1.getWidth()) - this.j1, (-this.i1.getHeight()) - this.j1);
    }

    private qk7<k> gatherSupportedTrackInfosOfType(ihg ihgVar, int i2) {
        qk7.a aVar = new qk7.a();
        qk7<ihg.a> groups = ihgVar.getGroups();
        for (int i3 = 0; i3 < groups.size(); i3++) {
            ihg.a aVar2 = groups.get(i3);
            if (aVar2.getType() == i2) {
                for (int i4 = 0; i4 < aVar2.a; i4++) {
                    if (aVar2.isTrackSupported(i4)) {
                        androidx.media3.common.a trackFormat = aVar2.getTrackFormat(i4);
                        if ((trackFormat.e & 2) == 0) {
                            aVar.add(new k(ihgVar, i3, i4, this.h1.getTrackName(trackFormat)));
                        }
                    }
                }
            }
        }
        return aVar.build();
    }

    private void initTrackSelectionAdapter() {
        this.Q.clear();
        this.g1.clear();
        yhc yhcVar = this.e2;
        if (yhcVar != null && yhcVar.isCommandAvailable(30) && this.e2.isCommandAvailable(29)) {
            ihg currentTracks = this.e2.getCurrentTracks();
            this.g1.init(gatherSupportedTrackInfosOfType(currentTracks, 1));
            if (this.a.getShowButton(this.u1)) {
                this.Q.init(gatherSupportedTrackInfosOfType(currentTracks, 3));
            } else {
                this.Q.init(qk7.of());
            }
        }
    }

    private static void initializeFullscreenButton(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tu4(expression = {"#1"}, result = true)
    public boolean isCompositionPlayer(@l1b yhc yhcVar) {
        Class<?> cls;
        return (yhcVar == null || (cls = this.m) == null || !cls.isAssignableFrom(yhcVar.getClass())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tu4(expression = {"#1"}, result = true)
    public boolean isExoPlayer(@l1b yhc yhcVar) {
        Class<?> cls;
        return (yhcVar == null || (cls = this.d) == null || !cls.isAssignableFrom(yhcVar.getClass())) ? false : true;
    }

    @nrf({"InlinedApi"})
    private static boolean isHandledMediaKey(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 79 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tu4(expression = {"#1"}, result = true)
    public boolean isScrubbingModeEnabled(@l1b yhc yhcVar) {
        try {
            if (!isExoPlayer(yhcVar) || !((Boolean) r80.checkNotNull(((Method) r80.checkNotNull(this.f)).invoke(yhcVar, null))).booleanValue()) {
                if (!isCompositionPlayer(yhcVar) || !((Boolean) r80.checkNotNull(((Method) r80.checkNotNull(this.F)).invoke(yhcVar, null))).booleanValue()) {
                    return false;
                }
            }
            return true;
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFullscreenButtonClicked(View view) {
        updateIsFullscreen(!this.h2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i5 - i3;
        int i11 = i9 - i7;
        if (!(i4 - i2 == i8 - i6 && i10 == i11) && this.i1.isShowing()) {
            updateSettingsWindowSize();
            this.i1.update(view, (getWidth() - this.i1.getWidth()) - this.j1, (-this.i1.getHeight()) - this.j1, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSettingViewClicked(int i2) {
        if (i2 == 0) {
            displaySettingsWindow(this.N, (View) r80.checkNotNull(this.x1));
        } else if (i2 == 1) {
            displaySettingsWindow(this.g1, (View) r80.checkNotNull(this.x1));
        } else {
            this.i1.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToTimeBarPosition(yhc yhcVar, long j2) {
        if (this.l2) {
            if (yhcVar.isCommandAvailable(17) && yhcVar.isCommandAvailable(10)) {
                gcg currentTimeline = yhcVar.getCurrentTimeline();
                int windowCount = currentTimeline.getWindowCount();
                int i2 = 0;
                while (true) {
                    long durationMs = currentTimeline.getWindow(i2, this.G1).getDurationMs();
                    if (j2 < durationMs) {
                        break;
                    }
                    if (i2 == windowCount - 1) {
                        j2 = durationMs;
                        break;
                    } else {
                        j2 -= durationMs;
                        i2++;
                    }
                }
                yhcVar.seekTo(i2, j2);
            }
        } else if (yhcVar.isCommandAvailable(5)) {
            yhcVar.seekTo(j2);
        }
        updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f2) {
        yhc yhcVar = this.e2;
        if (yhcVar == null || !yhcVar.isCommandAvailable(13)) {
            return;
        }
        yhc yhcVar2 = this.e2;
        yhcVar2.setPlaybackParameters(yhcVar2.getPlaybackParameters().withSpeed(f2));
    }

    private void updateButton(boolean z, @l1b View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.S1 : this.T1);
    }

    private void updateFastForwardButton() {
        yhc yhcVar = this.e2;
        int seekForwardIncrement = (int) ((yhcVar != null ? yhcVar.getSeekForwardIncrement() : 15000L) / 1000);
        TextView textView = this.p1;
        if (textView != null) {
            textView.setText(String.valueOf(seekForwardIncrement));
        }
        View view = this.n1;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, seekForwardIncrement, Integer.valueOf(seekForwardIncrement)));
        }
    }

    private void updateFullscreenButtonForState(@l1b ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.a2);
            imageView.setContentDescription(this.c2);
        } else {
            imageView.setImageDrawable(this.b2);
            imageView.setContentDescription(this.d2);
        }
    }

    private static void updateFullscreenButtonVisibility(@l1b View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNavigation() {
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (isVisible() && this.i2) {
            yhc yhcVar = this.e2;
            if (yhcVar != null) {
                zIsCommandAvailable = (this.j2 && canShowMultiWindowTimeBar(yhcVar, this.G1)) ? yhcVar.isCommandAvailable(10) : yhcVar.isCommandAvailable(5);
                zIsCommandAvailable3 = yhcVar.isCommandAvailable(7);
                zIsCommandAvailable4 = yhcVar.isCommandAvailable(11);
                zIsCommandAvailable5 = yhcVar.isCommandAvailable(12);
                zIsCommandAvailable2 = yhcVar.isCommandAvailable(9);
            } else {
                zIsCommandAvailable = false;
                zIsCommandAvailable2 = false;
                zIsCommandAvailable3 = false;
                zIsCommandAvailable4 = false;
                zIsCommandAvailable5 = false;
            }
            if (zIsCommandAvailable4) {
                updateRewindButton();
            }
            if (zIsCommandAvailable5) {
                updateFastForwardButton();
            }
            updateButton(zIsCommandAvailable3, this.k1);
            updateButton(zIsCommandAvailable4, this.o1);
            updateButton(zIsCommandAvailable5, this.n1);
            updateButton(zIsCommandAvailable2, this.l1);
            androidx.media3.ui.g gVar = this.C1;
            if (gVar != null) {
                gVar.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        if (isVisible() && this.i2 && this.m1 != null) {
            boolean zShouldShowPlayButton = x8h.shouldShowPlayButton(this.e2, this.k2);
            Drawable drawable = zShouldShowPlayButton ? this.I1 : this.J1;
            int i2 = zShouldShowPlayButton ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            this.m1.setImageDrawable(drawable);
            this.m1.setContentDescription(this.b.getString(i2));
            updateButton(x8h.shouldEnablePlayPauseButton(this.e2), this.m1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackSpeedList() {
        yhc yhcVar = this.e2;
        if (yhcVar == null) {
            return;
        }
        this.N.updateSelectedIndex(yhcVar.getPlaybackParameters().a);
        this.M.setSubTextAtPosition(0, this.N.getSelectedText());
        updateSettingsButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress() {
        long contentPosition;
        long contentBufferedPosition;
        if (isVisible() && this.i2) {
            yhc yhcVar = this.e2;
            if (yhcVar == null || !yhcVar.isCommandAvailable(16)) {
                contentPosition = 0;
                contentBufferedPosition = 0;
            } else {
                contentPosition = this.v2 + yhcVar.getContentPosition();
                contentBufferedPosition = this.v2 + yhcVar.getContentBufferedPosition();
            }
            TextView textView = this.B1;
            if (textView != null && !this.m2) {
                textView.setText(x8h.getStringForTime(this.D1, this.E1, contentPosition));
            }
            androidx.media3.ui.g gVar = this.C1;
            if (gVar != null) {
                gVar.setPosition(contentPosition);
                this.C1.setBufferedPosition(isScrubbingModeEnabled(yhcVar) ? contentPosition : contentBufferedPosition);
            }
            f fVar = this.f2;
            if (fVar != null) {
                fVar.onProgressUpdate(contentPosition, contentBufferedPosition);
            }
            removeCallbacks(this.H1);
            int playbackState = yhcVar == null ? 1 : yhcVar.getPlaybackState();
            if (yhcVar == null || !yhcVar.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.H1, 1000L);
                return;
            }
            androidx.media3.ui.g gVar2 = this.C1;
            long jMin = Math.min(gVar2 != null ? gVar2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f2 = yhcVar.getPlaybackParameters().a;
            postDelayed(this.H1, x8h.constrainValue(f2 > 0.0f ? (long) (jMin / f2) : 1000L, this.p2, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRepeatModeButton() {
        ImageView imageView;
        if (isVisible() && this.i2 && (imageView = this.r1) != null) {
            if (this.q2 == 0) {
                updateButton(false, imageView);
                return;
            }
            yhc yhcVar = this.e2;
            if (yhcVar == null || !yhcVar.isCommandAvailable(15)) {
                updateButton(false, this.r1);
                this.r1.setImageDrawable(this.K1);
                this.r1.setContentDescription(this.N1);
                return;
            }
            updateButton(true, this.r1);
            int repeatMode = yhcVar.getRepeatMode();
            if (repeatMode == 0) {
                this.r1.setImageDrawable(this.K1);
                this.r1.setContentDescription(this.N1);
            } else if (repeatMode == 1) {
                this.r1.setImageDrawable(this.L1);
                this.r1.setContentDescription(this.O1);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.r1.setImageDrawable(this.M1);
                this.r1.setContentDescription(this.P1);
            }
        }
    }

    private void updateRewindButton() {
        yhc yhcVar = this.e2;
        int seekBackIncrement = (int) ((yhcVar != null ? yhcVar.getSeekBackIncrement() : 5000L) / 1000);
        TextView textView = this.q1;
        if (textView != null) {
            textView.setText(String.valueOf(seekBackIncrement));
        }
        View view = this.o1;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, seekBackIncrement, Integer.valueOf(seekBackIncrement)));
        }
    }

    private void updateSettingsButton() {
        updateButton(this.M.hasSettingsToShow(), this.x1);
    }

    private void updateSettingsWindowSize() {
        this.L.measure(0, 0);
        this.i1.setWidth(Math.min(this.L.getMeasuredWidth(), getWidth() - (this.j1 * 2)));
        this.i1.setHeight(Math.min(getHeight() - (this.j1 * 2), this.L.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShuffleButton() {
        ImageView imageView;
        if (isVisible() && this.i2 && (imageView = this.s1) != null) {
            yhc yhcVar = this.e2;
            if (!this.a.getShowButton(imageView)) {
                updateButton(false, this.s1);
                return;
            }
            if (yhcVar == null || !yhcVar.isCommandAvailable(14)) {
                updateButton(false, this.s1);
                this.s1.setImageDrawable(this.R1);
                this.s1.setContentDescription(this.V1);
            } else {
                updateButton(true, this.s1);
                this.s1.setImageDrawable(yhcVar.getShuffleModeEnabled() ? this.Q1 : this.R1);
                this.s1.setContentDescription(yhcVar.getShuffleModeEnabled() ? this.U1 : this.V1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd A[SYNTHETIC] */
    public void updateTimeline() {
        long jMsToUs;
        int i2;
        gcg.d dVar;
        long positionInWindowUs;
        long[] jArr;
        int length;
        yhc yhcVar = this.e2;
        if (yhcVar == null) {
            return;
        }
        boolean z = true;
        this.l2 = this.j2 && canShowMultiWindowTimeBar(yhcVar, this.G1);
        this.v2 = 0L;
        gcg currentTimeline = yhcVar.isCommandAvailable(17) ? yhcVar.getCurrentTimeline() : gcg.a;
        if (currentTimeline.isEmpty()) {
            if (yhcVar.isCommandAvailable(16)) {
                long contentDuration = yhcVar.getContentDuration();
                if (contentDuration != ij1.b) {
                    jMsToUs = x8h.msToUs(contentDuration);
                } else {
                    jMsToUs = 0;
                }
            } else {
                jMsToUs = 0;
            }
            i2 = 0;
        } else {
            int currentMediaItemIndex = yhcVar.getCurrentMediaItemIndex();
            boolean z3 = this.l2;
            int i3 = z3 ? 0 : currentMediaItemIndex;
            int windowCount = z3 ? currentTimeline.getWindowCount() - 1 : currentMediaItemIndex;
            long j2 = 0;
            i2 = 0;
            while (i3 <= windowCount) {
                if (i3 == currentMediaItemIndex) {
                    this.v2 = x8h.usToMs(j2);
                }
                currentTimeline.getWindow(i3, this.G1);
                gcg.d dVar2 = this.G1;
                if (dVar2.m == ij1.b) {
                    r80.checkState(this.l2 ^ z);
                    break;
                }
                int i4 = dVar2.n;
                while (true) {
                    dVar = this.G1;
                    if (i4 <= dVar.o) {
                        currentTimeline.getPeriod(i4, this.F1);
                        int adGroupCount = this.F1.getAdGroupCount();
                        for (int removedAdGroupCount = this.F1.getRemovedAdGroupCount(); removedAdGroupCount < adGroupCount; removedAdGroupCount++) {
                            long adGroupTimeUs = this.F1.getAdGroupTimeUs(removedAdGroupCount);
                            if (adGroupTimeUs == Long.MIN_VALUE) {
                                long j3 = this.F1.d;
                                if (j3 != ij1.b) {
                                    adGroupTimeUs = j3;
                                    positionInWindowUs = adGroupTimeUs + this.F1.getPositionInWindowUs();
                                    if (positionInWindowUs >= 0) {
                                        jArr = this.r2;
                                        if (i2 == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.r2 = Arrays.copyOf(jArr, length);
                                            this.s2 = Arrays.copyOf(this.s2, length);
                                        }
                                        this.r2[i2] = x8h.usToMs(j2 + positionInWindowUs);
                                        this.s2[i2] = this.F1.hasPlayedAdGroup(removedAdGroupCount);
                                        i2++;
                                    }
                                }
                            } else {
                                positionInWindowUs = adGroupTimeUs + this.F1.getPositionInWindowUs();
                                if (positionInWindowUs >= 0) {
                                    jArr = this.r2;
                                    if (i2 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.r2 = Arrays.copyOf(jArr, length);
                                        this.s2 = Arrays.copyOf(this.s2, length);
                                    }
                                    this.r2[i2] = x8h.usToMs(j2 + positionInWindowUs);
                                    this.s2[i2] = this.F1.hasPlayedAdGroup(removedAdGroupCount);
                                    i2++;
                                }
                            }
                        }
                        i4++;
                    }
                }
                j2 += dVar.m;
                i3++;
                z = true;
            }
            jMsToUs = j2;
        }
        long jUsToMs = x8h.usToMs(jMsToUs);
        TextView textView = this.A1;
        if (textView != null) {
            textView.setText(x8h.getStringForTime(this.D1, this.E1, jUsToMs));
        }
        androidx.media3.ui.g gVar = this.C1;
        if (gVar != null) {
            gVar.setDuration(jUsToMs);
            int length2 = this.t2.length;
            int i5 = i2 + length2;
            long[] jArr2 = this.r2;
            if (i5 > jArr2.length) {
                this.r2 = Arrays.copyOf(jArr2, i5);
                this.s2 = Arrays.copyOf(this.s2, i5);
            }
            System.arraycopy(this.t2, 0, this.r2, i2, length2);
            System.arraycopy(this.u2, 0, this.s2, i2, length2);
            this.C1.setAdGroupTimesMs(this.r2, this.s2, i5);
        }
        updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrackLists() {
        initTrackSelectionAdapter();
        updateButton(this.Q.getItemCount() > 0, this.u1);
        updateSettingsButton();
    }

    public void Y() {
        Iterator<m> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().onVisibilityChange(getVisibility());
        }
    }

    public void Z() {
        ImageView imageView = this.m1;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void a0() {
        updatePlayPauseButton();
        updateNavigation();
        updateRepeatModeButton();
        updateShuffleButton();
        updateTrackLists();
        updatePlaybackSpeedList();
        updateTimeline();
    }

    @Deprecated
    public void addVisibilityListener(m mVar) {
        r80.checkNotNull(mVar);
        this.H.add(mVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        yhc yhcVar = this.e2;
        if (yhcVar == null || !isHandledMediaKey(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (yhcVar.getPlaybackState() == 4 || !yhcVar.isCommandAvailable(12)) {
                return true;
            }
            yhcVar.seekForward();
            return true;
        }
        if (keyCode == 89 && yhcVar.isCommandAvailable(11)) {
            yhcVar.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            x8h.handlePlayPauseButtonAction(yhcVar, this.k2);
            return true;
        }
        if (keyCode == 87) {
            if (!yhcVar.isCommandAvailable(9)) {
                return true;
            }
            yhcVar.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            if (!yhcVar.isCommandAvailable(7)) {
                return true;
            }
            yhcVar.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            x8h.handlePlayButtonAction(yhcVar);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        x8h.handlePauseButtonAction(yhcVar);
        return true;
    }

    @l1b
    public yhc getPlayer() {
        return this.e2;
    }

    public int getRepeatToggleModes() {
        return this.q2;
    }

    public boolean getShowShuffleButton() {
        return this.a.getShowButton(this.s1);
    }

    public boolean getShowSubtitleButton() {
        return this.a.getShowButton(this.u1);
    }

    public int getShowTimeoutMs() {
        return this.n2;
    }

    public boolean getShowVrButton() {
        return this.a.getShowButton(this.t1);
    }

    public void hide() {
        this.a.hide();
    }

    public void hideImmediately() {
        this.a.hideImmediately();
    }

    public boolean isAnimationEnabled() {
        return this.a.isAnimationEnabled();
    }

    public boolean isFullyVisible() {
        return this.a.isFullyVisible();
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.onAttachedToWindow();
        this.i2 = true;
        if (isFullyVisible()) {
            this.a.resetHideCallbacks();
        }
        a0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.onDetachedFromWindow();
        this.i2 = false;
        removeCallbacks(this.H1);
        this.a.removeHideCallbacks();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.a.onLayout(z, i2, i3, i4, i5);
    }

    @Deprecated
    public void removeVisibilityListener(m mVar) {
        this.H.remove(mVar);
    }

    public void setAnimationEnabled(boolean z) {
        this.a.setAnimationEnabled(z);
    }

    public void setExtraAdGroupMarkers(@l1b long[] jArr, @l1b boolean[] zArr) {
        if (jArr == null) {
            this.t2 = new long[0];
            this.u2 = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) r80.checkNotNull(zArr);
            r80.checkArgument(jArr.length == zArr2.length);
            this.t2 = jArr;
            this.u2 = zArr2;
        }
        updateTimeline();
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@l1b d dVar) {
        this.g2 = dVar;
        updateFullscreenButtonVisibility(this.v1, dVar != null);
        updateFullscreenButtonVisibility(this.w1, dVar != null);
    }

    public void setPlayer(@l1b yhc yhcVar) {
        r80.checkState(Looper.myLooper() == Looper.getMainLooper());
        r80.checkArgument(yhcVar == null || yhcVar.getApplicationLooper() == Looper.getMainLooper());
        yhc yhcVar2 = this.e2;
        if (yhcVar2 == yhcVar) {
            return;
        }
        if (yhcVar2 != null) {
            yhcVar2.removeListener(this.c);
        }
        this.e2 = yhcVar;
        if (yhcVar != null) {
            yhcVar.addListener(this.c);
        }
        a0();
    }

    public void setProgressUpdateListener(@l1b f fVar) {
        this.f2 = fVar;
    }

    public void setRepeatToggleModes(int i2) {
        this.q2 = i2;
        yhc yhcVar = this.e2;
        if (yhcVar != null && yhcVar.isCommandAvailable(15)) {
            int repeatMode = this.e2.getRepeatMode();
            if (i2 == 0 && repeatMode != 0) {
                this.e2.setRepeatMode(0);
            } else if (i2 == 1 && repeatMode == 2) {
                this.e2.setRepeatMode(1);
            } else if (i2 == 2 && repeatMode == 1) {
                this.e2.setRepeatMode(2);
            }
        }
        this.a.setShowButton(this.r1, i2 != 0);
        updateRepeatModeButton();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.setShowButton(this.n1, z);
        updateNavigation();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.j2 = z;
        updateTimeline();
    }

    public void setShowNextButton(boolean z) {
        this.a.setShowButton(this.l1, z);
        updateNavigation();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.k2 = z;
        updatePlayPauseButton();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.setShowButton(this.k1, z);
        updateNavigation();
    }

    public void setShowRewindButton(boolean z) {
        this.a.setShowButton(this.o1, z);
        updateNavigation();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.setShowButton(this.s1, z);
        updateShuffleButton();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.setShowButton(this.u1, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.n2 = i2;
        if (isFullyVisible()) {
            this.a.resetHideCallbacks();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.setShowButton(this.t1, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.p2 = x8h.constrainValue(i2, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.o2 = z;
    }

    public void setVrButtonListener(@l1b View.OnClickListener onClickListener) {
        ImageView imageView = this.t1;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            updateButton(onClickListener != null, this.t1);
        }
    }

    public void show() {
        this.a.show();
    }

    public void updateIsFullscreen(boolean z) {
        if (this.h2 == z) {
            return;
        }
        this.h2 = z;
        updateFullscreenButtonForState(this.v1, z);
        updateFullscreenButtonForState(this.w1, z);
        d dVar = this.g2;
        if (dVar != null) {
            dVar.onFullScreenModeChanged(z);
        }
    }

    public PlayerControlView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int getRepeatToggleModes(TypedArray typedArray, int i2) {
        return typedArray.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, i2);
    }

    public PlayerControlView(Context context, @l1b AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:101:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:40:0x028e  */
    /* JADX WARN: Code duplicated, block: B:43:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x02df  */
    /* JADX WARN: Code duplicated, block: B:52:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x030b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0358  */
    /* JADX WARN: Code duplicated, block: B:58:0x036f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0386  */
    /* JADX WARN: Code duplicated, block: B:64:0x0399  */
    /* JADX WARN: Code duplicated, block: B:67:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x03db  */
    /* JADX WARN: Code duplicated, block: B:71:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:73:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0401  */
    /* JADX WARN: Code duplicated, block: B:80:0x0418  */
    /* JADX WARN: Code duplicated, block: B:81:0x0427  */
    /* JADX WARN: Code duplicated, block: B:83:0x042a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0432  */
    /* JADX WARN: Code duplicated, block: B:87:0x043a  */
    /* JADX WARN: Code duplicated, block: B:90:0x044b  */
    /* JADX WARN: Code duplicated, block: B:93:0x045c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0483  */
    /* JADX WARN: Code duplicated, block: B:97:0x048f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    public PlayerControlView(Context context, @l1b AttributeSet attributeSet, int i2, @l1b AttributeSet attributeSet2) throws Throwable {
        final PlayerControlView playerControlView;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i17;
        int i18;
        int i19;
        String str;
        Method method;
        Method method2;
        Method method3;
        androidx.media3.ui.g gVar;
        Method method4;
        Class<?> cls;
        Method method5;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        androidx.media3.ui.g gVar2;
        View viewFindViewById4;
        final PlayerControlView playerControlView2;
        androidx.media3.ui.g gVar3;
        Resources resources;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        Typeface font;
        ImageView imageView5;
        TextView textView;
        boolean z10;
        View view;
        ImageView imageView6;
        TextView textView2;
        View view2;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        boolean z11;
        super(context, attributeSet, i2);
        int i20 = R.layout.exo_player_control_view;
        int i21 = R.drawable.exo_styled_controls_play;
        int i22 = R.drawable.exo_styled_controls_pause;
        int i23 = R.drawable.exo_styled_controls_next;
        int i24 = R.drawable.exo_styled_controls_simple_fastforward;
        int i25 = R.drawable.exo_styled_controls_previous;
        int i26 = R.drawable.exo_styled_controls_simple_rewind;
        int i27 = R.drawable.exo_styled_controls_fullscreen_exit;
        int i28 = R.drawable.exo_styled_controls_fullscreen_enter;
        int i29 = R.drawable.exo_styled_controls_repeat_off;
        int i30 = R.drawable.exo_styled_controls_repeat_one;
        int i31 = R.drawable.exo_styled_controls_repeat_all;
        String str2 = "isScrubbingModeEnabled";
        int i32 = R.drawable.exo_styled_controls_shuffle_on;
        int i33 = R.drawable.exo_styled_controls_shuffle_off;
        int i34 = R.drawable.exo_styled_controls_subtitle_on;
        int i35 = R.drawable.exo_styled_controls_subtitle_off;
        int i36 = R.drawable.exo_styled_controls_vr;
        this.k2 = true;
        this.n2 = 5000;
        this.q2 = 0;
        this.p2 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.PlayerControlView, i2, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_controller_layout_id, i20);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_play_icon, i21);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_pause_icon, i22);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_next_icon, i23);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fastforward_icon, i24);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_previous_icon, i25);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_rewind_icon, i26);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fullscreen_exit_icon, i27);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_fullscreen_enter_icon, i28);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_off_icon, i29);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_one_icon, i30);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_repeat_all_icon, i31);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_shuffle_on_icon, i32);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_shuffle_off_icon, i33);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_subtitle_on_icon, i34);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_subtitle_off_icon, i35);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_vr_icon, i36);
                playerControlView = this;
                try {
                    playerControlView.n2 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_show_timeout, playerControlView.n2);
                    playerControlView.q2 = getRepeatToggleModes(typedArrayObtainStyledAttributes, playerControlView.q2);
                    boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_rewind_button, true);
                    boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_fastforward_button, true);
                    boolean z14 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_previous_button, true);
                    boolean z15 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_next_button, true);
                    boolean z16 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, false);
                    boolean z17 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_subtitle_button, false);
                    boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_vr_button, false);
                    playerControlView.o2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_time_bar_scrubbing_enabled, false);
                    playerControlView.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerControlView_time_bar_min_update_interval, playerControlView.p2));
                    boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_animation_enabled, true);
                    typedArrayObtainStyledAttributes.recycle();
                    i5 = resourceId;
                    i6 = resourceId3;
                    i7 = resourceId4;
                    i8 = resourceId5;
                    i9 = resourceId6;
                    i10 = resourceId7;
                    i11 = resourceId8;
                    i12 = resourceId9;
                    i13 = resourceId10;
                    i14 = resourceId11;
                    i3 = resourceId2;
                    i17 = resourceId17;
                    z3 = z12;
                    z4 = z13;
                    z5 = z14;
                    z6 = z15;
                    z7 = z16;
                    z8 = z17;
                    z9 = z18;
                    i18 = resourceId13;
                    z = z19;
                    i15 = resourceId14;
                    i16 = resourceId16;
                    i19 = resourceId12;
                    i4 = resourceId15;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            playerControlView = this;
            i3 = i21;
            i4 = i34;
            i5 = i20;
            i6 = i22;
            i7 = i23;
            i8 = i24;
            i9 = i25;
            i10 = i26;
            i11 = i27;
            i12 = i28;
            i13 = i29;
            i14 = i30;
            i15 = i33;
            i16 = i35;
            z = true;
            z3 = true;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = false;
            z8 = false;
            z9 = false;
            i17 = i36;
            i18 = i32;
            i19 = i31;
        }
        LayoutInflater.from(context).inflate(i5, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        playerControlView.c = new c();
        playerControlView.H = new CopyOnWriteArrayList<>();
        playerControlView.F1 = new gcg.b();
        playerControlView.G1 = new gcg.d();
        StringBuilder sb = new StringBuilder();
        playerControlView.D1 = sb;
        int i37 = i15;
        playerControlView.E1 = new Formatter(sb, Locale.getDefault());
        playerControlView.r2 = new long[0];
        playerControlView.s2 = new boolean[0];
        playerControlView.t2 = new long[0];
        playerControlView.u2 = new boolean[0];
        playerControlView.H1 = new Runnable() { // from class: zhc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateProgress();
            }
        };
        try {
            str = "setScrubbingModeEnabled";
            try {
                method = ExoPlayer.class.getMethod(str, Boolean.TYPE);
                str2 = str2;
                try {
                    method2 = method;
                    method3 = ExoPlayer.class.getMethod(str2, null);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    method2 = method;
                    method3 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method = null;
                method2 = method;
                method3 = null;
                playerControlView.d = ExoPlayer.class;
                playerControlView.e = method2;
                playerControlView.f = method3;
                cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
                try {
                    method4 = cls.getMethod(str, Boolean.TYPE);
                    gVar = null;
                    method5 = cls.getMethod(str2, null);
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    gVar = null;
                    method4 = null;
                }
                playerControlView.m = cls;
                playerControlView.C = method4;
                playerControlView.F = method5;
                playerControlView.A1 = (TextView) playerControlView.findViewById(R.id.exo_duration);
                playerControlView.B1 = (TextView) playerControlView.findViewById(R.id.exo_position);
                imageView = (ImageView) playerControlView.findViewById(R.id.exo_subtitle);
                playerControlView.u1 = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(playerControlView.c);
                }
                ImageView imageView10 = (ImageView) playerControlView.findViewById(R.id.exo_fullscreen);
                playerControlView.v1 = imageView10;
                initializeFullscreenButton(imageView10, new View.OnClickListener() { // from class: aic
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.a.onFullscreenButtonClicked(view3);
                    }
                });
                ImageView imageView11 = (ImageView) playerControlView.findViewById(R.id.exo_minimal_fullscreen);
                playerControlView.w1 = imageView11;
                initializeFullscreenButton(imageView11, new View.OnClickListener() { // from class: aic
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.a.onFullscreenButtonClicked(view3);
                    }
                });
                viewFindViewById = playerControlView.findViewById(R.id.exo_settings);
                playerControlView.x1 = viewFindViewById;
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(playerControlView.c);
                }
                viewFindViewById2 = playerControlView.findViewById(R.id.exo_playback_speed);
                playerControlView.y1 = viewFindViewById2;
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(playerControlView.c);
                }
                viewFindViewById3 = playerControlView.findViewById(R.id.exo_audio_track);
                playerControlView.z1 = viewFindViewById3;
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(playerControlView.c);
                }
                gVar2 = (androidx.media3.ui.g) playerControlView.findViewById(R.id.exo_progress);
                viewFindViewById4 = playerControlView.findViewById(R.id.exo_progress_placeholder);
                if (gVar2 != null) {
                    playerControlView.C1 = gVar2;
                    playerControlView2 = playerControlView;
                } else if (viewFindViewById4 != null) {
                    DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
                    defaultTimeBar.setId(R.id.exo_progress);
                    defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
                    ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                    int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                    viewGroup.removeView(viewFindViewById4);
                    viewGroup.addView(defaultTimeBar, iIndexOfChild);
                    playerControlView2 = this;
                    playerControlView2.C1 = defaultTimeBar;
                } else {
                    playerControlView2 = playerControlView;
                    playerControlView2.C1 = gVar;
                }
                gVar3 = playerControlView2.C1;
                if (gVar3 != null) {
                    gVar3.addListener(playerControlView2.c);
                }
                resources = context.getResources();
                playerControlView2.b = resources;
                imageView2 = (ImageView) playerControlView2.findViewById(R.id.exo_play_pause);
                playerControlView2.m1 = imageView2;
                if (imageView2 != null) {
                    imageView2.setOnClickListener(playerControlView2.c);
                }
                imageView3 = (ImageView) playerControlView2.findViewById(R.id.exo_prev);
                playerControlView2.k1 = imageView3;
                if (imageView3 != null) {
                    imageView3.setImageDrawable(x8h.getDrawable(context, resources, i9));
                    imageView3.setOnClickListener(playerControlView2.c);
                }
                imageView4 = (ImageView) playerControlView2.findViewById(R.id.exo_next);
                playerControlView2.l1 = imageView4;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(x8h.getDrawable(context, resources, i7));
                    imageView4.setOnClickListener(playerControlView2.c);
                }
                font = vod.getFont(context, R.font.roboto_medium_numbers);
                imageView5 = (ImageView) playerControlView2.findViewById(R.id.exo_rew);
                textView = (TextView) playerControlView2.findViewById(R.id.exo_rew_with_amount);
                if (imageView5 != null) {
                    z10 = z6;
                    imageView5.setImageDrawable(x8h.getDrawable(context, resources, i10));
                    playerControlView2.o1 = imageView5;
                    playerControlView2.q1 = null;
                } else {
                    z10 = z6;
                    if (textView != null) {
                        textView.setTypeface(font);
                        playerControlView2.q1 = textView;
                        playerControlView2.o1 = textView;
                    } else {
                        playerControlView2.q1 = null;
                        playerControlView2.o1 = null;
                    }
                }
                view = playerControlView2.o1;
                if (view != null) {
                    view.setOnClickListener(playerControlView2.c);
                }
                imageView6 = (ImageView) playerControlView2.findViewById(R.id.exo_ffwd);
                textView2 = (TextView) playerControlView2.findViewById(R.id.exo_ffwd_with_amount);
                if (imageView6 != null) {
                    imageView6.setImageDrawable(x8h.getDrawable(context, resources, i8));
                    playerControlView2.n1 = imageView6;
                    playerControlView2.p1 = null;
                } else if (textView2 != null) {
                    textView2.setTypeface(font);
                    playerControlView2.p1 = textView2;
                    playerControlView2.n1 = textView2;
                } else {
                    playerControlView2.p1 = null;
                    playerControlView2.n1 = null;
                }
                view2 = playerControlView2.n1;
                if (view2 != null) {
                    view2.setOnClickListener(playerControlView2.c);
                }
                imageView7 = (ImageView) playerControlView2.findViewById(R.id.exo_repeat_toggle);
                playerControlView2.r1 = imageView7;
                if (imageView7 != null) {
                    imageView7.setOnClickListener(playerControlView2.c);
                }
                imageView8 = (ImageView) playerControlView2.findViewById(R.id.exo_shuffle);
                playerControlView2.s1 = imageView8;
                if (imageView8 != null) {
                    imageView8.setOnClickListener(playerControlView2.c);
                }
                playerControlView2.S1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                playerControlView2.T1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                imageView9 = (ImageView) playerControlView2.findViewById(R.id.exo_vr);
                playerControlView2.t1 = imageView9;
                if (imageView9 != null) {
                    imageView9.setImageDrawable(x8h.getDrawable(context, resources, i17));
                    playerControlView2.updateButton(false, imageView9);
                }
                androidx.media3.ui.d dVar = new androidx.media3.ui.d(playerControlView2);
                playerControlView2.a = dVar;
                dVar.setAnimationEnabled(z);
                h hVar = playerControlView2.new h(new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{x8h.getDrawable(context, resources, R.drawable.exo_styled_controls_speed), x8h.getDrawable(context, resources, R.drawable.exo_styled_controls_audiotrack)});
                playerControlView2.M = hVar;
                playerControlView2.j1 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                playerControlView2.L = recyclerView;
                recyclerView.setAdapter(hVar);
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                playerControlView2.i1 = popupWindow;
                popupWindow.setOnDismissListener(playerControlView2.c);
                playerControlView2.w2 = true;
                playerControlView2.h1 = new androidx.media3.ui.c(getResources());
                playerControlView2.W1 = x8h.getDrawable(context, resources, i4);
                playerControlView2.X1 = x8h.getDrawable(context, resources, i16);
                playerControlView2.Y1 = resources.getString(R.string.exo_controls_cc_enabled_description);
                playerControlView2.Z1 = resources.getString(R.string.exo_controls_cc_disabled_description);
                playerControlView2.Q = new j();
                playerControlView2.g1 = new b();
                playerControlView2.N = playerControlView2.new e(resources.getStringArray(R.array.exo_controls_playback_speeds), D2);
                playerControlView2.I1 = x8h.getDrawable(context, resources, i3);
                playerControlView2.J1 = x8h.getDrawable(context, resources, i6);
                playerControlView2.a2 = x8h.getDrawable(context, resources, i11);
                playerControlView2.b2 = x8h.getDrawable(context, resources, i12);
                playerControlView2.K1 = x8h.getDrawable(context, resources, i13);
                playerControlView2.L1 = x8h.getDrawable(context, resources, i14);
                playerControlView2.M1 = x8h.getDrawable(context, resources, i19);
                playerControlView2.Q1 = x8h.getDrawable(context, resources, i18);
                playerControlView2.R1 = x8h.getDrawable(context, resources, i37);
                playerControlView2.c2 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                playerControlView2.d2 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                playerControlView2.N1 = resources.getString(R.string.exo_controls_repeat_off_description);
                playerControlView2.O1 = resources.getString(R.string.exo_controls_repeat_one_description);
                playerControlView2.P1 = resources.getString(R.string.exo_controls_repeat_all_description);
                playerControlView2.U1 = resources.getString(R.string.exo_controls_shuffle_on_description);
                playerControlView2.V1 = resources.getString(R.string.exo_controls_shuffle_off_description);
                dVar.setShowButton((ViewGroup) playerControlView2.findViewById(R.id.exo_bottom_bar), true);
                dVar.setShowButton(playerControlView2.n1, z4);
                dVar.setShowButton(playerControlView2.o1, z3);
                dVar.setShowButton(imageView3, z5);
                dVar.setShowButton(imageView4, z10);
                dVar.setShowButton(imageView8, z7);
                dVar.setShowButton(imageView, z8);
                dVar.setShowButton(imageView9, z9);
                if (playerControlView2.q2 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                dVar.setShowButton(imageView7, z11);
                playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: bic
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i38, int i39, int i40, int i41, int i42, int i43, int i44, int i45) {
                        this.a.onLayoutChange(view3, i38, i39, i40, i41, i42, i43, i44, i45);
                    }
                });
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused4) {
            str = "setScrubbingModeEnabled";
        }
        playerControlView.d = ExoPlayer.class;
        playerControlView.e = method2;
        playerControlView.f = method3;
        try {
            cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
            method4 = cls.getMethod(str, Boolean.TYPE);
            gVar = null;
            try {
                method5 = cls.getMethod(str2, null);
            } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                method5 = gVar;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused6) {
            gVar = null;
            method4 = null;
            cls = null;
        }
        playerControlView.m = cls;
        playerControlView.C = method4;
        playerControlView.F = method5;
        playerControlView.A1 = (TextView) playerControlView.findViewById(R.id.exo_duration);
        playerControlView.B1 = (TextView) playerControlView.findViewById(R.id.exo_position);
        imageView = (ImageView) playerControlView.findViewById(R.id.exo_subtitle);
        playerControlView.u1 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(playerControlView.c);
        }
        ImageView imageView12 = (ImageView) playerControlView.findViewById(R.id.exo_fullscreen);
        playerControlView.v1 = imageView12;
        initializeFullscreenButton(imageView12, new View.OnClickListener() { // from class: aic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.onFullscreenButtonClicked(view3);
            }
        });
        ImageView imageView13 = (ImageView) playerControlView.findViewById(R.id.exo_minimal_fullscreen);
        playerControlView.w1 = imageView13;
        initializeFullscreenButton(imageView13, new View.OnClickListener() { // from class: aic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.onFullscreenButtonClicked(view3);
            }
        });
        viewFindViewById = playerControlView.findViewById(R.id.exo_settings);
        playerControlView.x1 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(playerControlView.c);
        }
        viewFindViewById2 = playerControlView.findViewById(R.id.exo_playback_speed);
        playerControlView.y1 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(playerControlView.c);
        }
        viewFindViewById3 = playerControlView.findViewById(R.id.exo_audio_track);
        playerControlView.z1 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(playerControlView.c);
        }
        gVar2 = (androidx.media3.ui.g) playerControlView.findViewById(R.id.exo_progress);
        viewFindViewById4 = playerControlView.findViewById(R.id.exo_progress_placeholder);
        if (gVar2 != null) {
            playerControlView.C1 = gVar2;
            playerControlView2 = playerControlView;
        } else if (viewFindViewById4 != null) {
            DefaultTimeBar defaultTimeBar2 = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar2.setId(R.id.exo_progress);
            defaultTimeBar2.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
            viewGroup2.removeView(viewFindViewById4);
            viewGroup2.addView(defaultTimeBar2, iIndexOfChild2);
            playerControlView2 = this;
            playerControlView2.C1 = defaultTimeBar2;
        } else {
            playerControlView2 = playerControlView;
            playerControlView2.C1 = gVar;
        }
        gVar3 = playerControlView2.C1;
        if (gVar3 != null) {
            gVar3.addListener(playerControlView2.c);
        }
        resources = context.getResources();
        playerControlView2.b = resources;
        imageView2 = (ImageView) playerControlView2.findViewById(R.id.exo_play_pause);
        playerControlView2.m1 = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(playerControlView2.c);
        }
        imageView3 = (ImageView) playerControlView2.findViewById(R.id.exo_prev);
        playerControlView2.k1 = imageView3;
        if (imageView3 != null) {
            imageView3.setImageDrawable(x8h.getDrawable(context, resources, i9));
            imageView3.setOnClickListener(playerControlView2.c);
        }
        imageView4 = (ImageView) playerControlView2.findViewById(R.id.exo_next);
        playerControlView2.l1 = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(x8h.getDrawable(context, resources, i7));
            imageView4.setOnClickListener(playerControlView2.c);
        }
        font = vod.getFont(context, R.font.roboto_medium_numbers);
        imageView5 = (ImageView) playerControlView2.findViewById(R.id.exo_rew);
        textView = (TextView) playerControlView2.findViewById(R.id.exo_rew_with_amount);
        if (imageView5 != null) {
            z10 = z6;
            imageView5.setImageDrawable(x8h.getDrawable(context, resources, i10));
            playerControlView2.o1 = imageView5;
            playerControlView2.q1 = null;
        } else {
            z10 = z6;
            if (textView != null) {
                textView.setTypeface(font);
                playerControlView2.q1 = textView;
                playerControlView2.o1 = textView;
            } else {
                playerControlView2.q1 = null;
                playerControlView2.o1 = null;
            }
        }
        view = playerControlView2.o1;
        if (view != null) {
            view.setOnClickListener(playerControlView2.c);
        }
        imageView6 = (ImageView) playerControlView2.findViewById(R.id.exo_ffwd);
        textView2 = (TextView) playerControlView2.findViewById(R.id.exo_ffwd_with_amount);
        if (imageView6 != null) {
            imageView6.setImageDrawable(x8h.getDrawable(context, resources, i8));
            playerControlView2.n1 = imageView6;
            playerControlView2.p1 = null;
        } else if (textView2 != null) {
            textView2.setTypeface(font);
            playerControlView2.p1 = textView2;
            playerControlView2.n1 = textView2;
        } else {
            playerControlView2.p1 = null;
            playerControlView2.n1 = null;
        }
        view2 = playerControlView2.n1;
        if (view2 != null) {
            view2.setOnClickListener(playerControlView2.c);
        }
        imageView7 = (ImageView) playerControlView2.findViewById(R.id.exo_repeat_toggle);
        playerControlView2.r1 = imageView7;
        if (imageView7 != null) {
            imageView7.setOnClickListener(playerControlView2.c);
        }
        imageView8 = (ImageView) playerControlView2.findViewById(R.id.exo_shuffle);
        playerControlView2.s1 = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(playerControlView2.c);
        }
        playerControlView2.S1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        playerControlView2.T1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView9 = (ImageView) playerControlView2.findViewById(R.id.exo_vr);
        playerControlView2.t1 = imageView9;
        if (imageView9 != null) {
            imageView9.setImageDrawable(x8h.getDrawable(context, resources, i17));
            playerControlView2.updateButton(false, imageView9);
        }
        androidx.media3.ui.d dVar2 = new androidx.media3.ui.d(playerControlView2);
        playerControlView2.a = dVar2;
        dVar2.setAnimationEnabled(z);
        h hVar2 = playerControlView2.new h(new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{x8h.getDrawable(context, resources, R.drawable.exo_styled_controls_speed), x8h.getDrawable(context, resources, R.drawable.exo_styled_controls_audiotrack)});
        playerControlView2.M = hVar2;
        playerControlView2.j1 = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        playerControlView2.L = recyclerView2;
        recyclerView2.setAdapter(hVar2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        playerControlView2.i1 = popupWindow2;
        popupWindow2.setOnDismissListener(playerControlView2.c);
        playerControlView2.w2 = true;
        playerControlView2.h1 = new androidx.media3.ui.c(getResources());
        playerControlView2.W1 = x8h.getDrawable(context, resources, i4);
        playerControlView2.X1 = x8h.getDrawable(context, resources, i16);
        playerControlView2.Y1 = resources.getString(R.string.exo_controls_cc_enabled_description);
        playerControlView2.Z1 = resources.getString(R.string.exo_controls_cc_disabled_description);
        playerControlView2.Q = new j();
        playerControlView2.g1 = new b();
        playerControlView2.N = playerControlView2.new e(resources.getStringArray(R.array.exo_controls_playback_speeds), D2);
        playerControlView2.I1 = x8h.getDrawable(context, resources, i3);
        playerControlView2.J1 = x8h.getDrawable(context, resources, i6);
        playerControlView2.a2 = x8h.getDrawable(context, resources, i11);
        playerControlView2.b2 = x8h.getDrawable(context, resources, i12);
        playerControlView2.K1 = x8h.getDrawable(context, resources, i13);
        playerControlView2.L1 = x8h.getDrawable(context, resources, i14);
        playerControlView2.M1 = x8h.getDrawable(context, resources, i19);
        playerControlView2.Q1 = x8h.getDrawable(context, resources, i18);
        playerControlView2.R1 = x8h.getDrawable(context, resources, i37);
        playerControlView2.c2 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        playerControlView2.d2 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        playerControlView2.N1 = resources.getString(R.string.exo_controls_repeat_off_description);
        playerControlView2.O1 = resources.getString(R.string.exo_controls_repeat_one_description);
        playerControlView2.P1 = resources.getString(R.string.exo_controls_repeat_all_description);
        playerControlView2.U1 = resources.getString(R.string.exo_controls_shuffle_on_description);
        playerControlView2.V1 = resources.getString(R.string.exo_controls_shuffle_off_description);
        dVar2.setShowButton((ViewGroup) playerControlView2.findViewById(R.id.exo_bottom_bar), true);
        dVar2.setShowButton(playerControlView2.n1, z4);
        dVar2.setShowButton(playerControlView2.o1, z3);
        dVar2.setShowButton(imageView3, z5);
        dVar2.setShowButton(imageView4, z10);
        dVar2.setShowButton(imageView8, z7);
        dVar2.setShowButton(imageView, z8);
        dVar2.setShowButton(imageView9, z9);
        if (playerControlView2.q2 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        dVar2.setShowButton(imageView7, z11);
        playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: bic
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i38, int i39, int i40, int i41, int i42, int i43, int i44, int i45) {
                this.a.onLayoutChange(view3, i38, i39, i40, i41, i42, i43, i44, i45);
            }
        });
    }
}
