package androidx.media3.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.h;
import defpackage.f4h;
import defpackage.ihg;
import defpackage.l1b;
import defpackage.lgg;
import defpackage.qgg;
import defpackage.qk7;
import defpackage.qnf;
import defpackage.uk7;
import defpackage.xgg;
import defpackage.yhc;
import defpackage.zgg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class h {
    public final Context a;
    public final CharSequence b;
    public final List<ihg.a> c;
    public final a d;

    @qnf
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;

    @l1b
    public qgg i;
    public boolean j;
    public uk7<lgg, xgg> k;

    @l1b
    public Comparator<androidx.media3.common.a> l;

    public interface a {
        void onTracksSelected(boolean z, Map<lgg, xgg> map);
    }

    public h(Context context, CharSequence charSequence, List<ihg.a> list, a aVar) {
        this.a = context;
        this.b = charSequence;
        this.c = qk7.copyOf((Collection) list);
        this.d = aVar;
        this.k = uk7.of();
    }

    @l1b
    private Dialog buildForAndroidX() {
        try {
            Class cls = Integer.TYPE;
            Object objNewInstance = androidx.appcompat.app.d.a.class.getConstructor(Context.class, cls).newInstance(this.a, Integer.valueOf(this.e));
            View viewInflate = LayoutInflater.from((Context) androidx.appcompat.app.d.a.class.getMethod("getContext", null).invoke(objNewInstance, null)).inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
            DialogInterface.OnClickListener upDialogView = setUpDialogView(viewInflate);
            androidx.appcompat.app.d.a.class.getMethod("setTitle", CharSequence.class).invoke(objNewInstance, this.b);
            androidx.appcompat.app.d.a.class.getMethod("setView", View.class).invoke(objNewInstance, viewInflate);
            androidx.appcompat.app.d.a.class.getMethod("setPositiveButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(android.R.string.ok), upDialogView);
            androidx.appcompat.app.d.a.class.getMethod("setNegativeButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(android.R.string.cancel), null);
            return (Dialog) androidx.appcompat.app.d.a.class.getMethod("create", null).invoke(objNewInstance, null);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private Dialog buildForPlatform() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a, this.e);
        View viewInflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
        return builder.setTitle(this.b).setView(viewInflate).setPositiveButton(android.R.string.ok, setUpDialogView(viewInflate)).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(yhc yhcVar, int i, boolean z, Map map) {
        if (yhcVar.isCommandAvailable(29)) {
            zgg.c cVarBuildUpon = yhcVar.getTrackSelectionParameters().buildUpon();
            cVarBuildUpon.setTrackTypeDisabled(i, z);
            cVarBuildUpon.clearOverridesOfType(i);
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                cVarBuildUpon.addOverride((xgg) it.next());
            }
            yhcVar.setTrackSelectionParameters(cVarBuildUpon.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpDialogView$1(TrackSelectionView trackSelectionView, DialogInterface dialogInterface, int i) {
        this.d.onTracksSelected(trackSelectionView.getIsDisabled(), trackSelectionView.getOverrides());
    }

    private DialogInterface.OnClickListener setUpDialogView(View view) {
        final TrackSelectionView trackSelectionView = (TrackSelectionView) view.findViewById(R.id.exo_track_selection_view);
        trackSelectionView.setAllowMultipleOverrides(this.g);
        trackSelectionView.setAllowAdaptiveSelections(this.f);
        trackSelectionView.setShowDisableOption(this.h);
        qgg qggVar = this.i;
        if (qggVar != null) {
            trackSelectionView.setTrackNameProvider(qggVar);
        }
        trackSelectionView.init(this.c, this.j, this.k, this.l, null);
        return new DialogInterface.OnClickListener() { // from class: vgg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$setUpDialogView$1(trackSelectionView, dialogInterface, i);
            }
        };
    }

    public Dialog build() {
        Dialog dialogBuildForAndroidX = buildForAndroidX();
        return dialogBuildForAndroidX == null ? buildForPlatform() : dialogBuildForAndroidX;
    }

    public h setAllowAdaptiveSelections(boolean z) {
        this.f = z;
        return this;
    }

    public h setAllowMultipleOverrides(boolean z) {
        this.g = z;
        return this;
    }

    public h setIsDisabled(boolean z) {
        this.j = z;
        return this;
    }

    public h setOverride(@l1b xgg xggVar) {
        return setOverrides(xggVar == null ? Collections.emptyMap() : uk7.of(xggVar.a, xggVar));
    }

    public h setOverrides(Map<lgg, xgg> map) {
        this.k = uk7.copyOf((Map) map);
        return this;
    }

    public h setShowDisableOption(boolean z) {
        this.h = z;
        return this;
    }

    public h setTheme(@qnf int i) {
        this.e = i;
        return this;
    }

    public void setTrackFormatComparator(@l1b Comparator<androidx.media3.common.a> comparator) {
        this.l = comparator;
    }

    public h setTrackNameProvider(@l1b qgg qggVar) {
        this.i = qggVar;
        return this;
    }

    public h(Context context, CharSequence charSequence, final yhc yhcVar, final int i) {
        this.a = context;
        this.b = charSequence;
        qk7<ihg.a> groups = (yhcVar.isCommandAvailable(30) ? yhcVar.getCurrentTracks() : ihg.b).getGroups();
        this.c = new ArrayList();
        for (int i2 = 0; i2 < groups.size(); i2++) {
            ihg.a aVar = groups.get(i2);
            if (aVar.getType() == i) {
                this.c.add(aVar);
            }
        }
        this.k = yhcVar.getTrackSelectionParameters().D;
        this.d = new a() { // from class: wgg
            @Override // androidx.media3.ui.h.a
            public final void onTracksSelected(boolean z, Map map) {
                h.lambda$new$0(yhcVar, i, z, map);
            }
        };
    }
}
