package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface uea extends nca {
    String getDescription();

    ui1 getDescriptionBytes();

    String getDisplayName();

    ui1 getDisplayNameBytes();

    vg8 getLabels(int i);

    int getLabelsCount();

    List<vg8> getLabelsList();

    vh8 getLaunchStage();

    int getLaunchStageValue();

    tea.c getMetadata();

    tea.e getMetricKind();

    int getMetricKindValue();

    String getName();

    ui1 getNameBytes();

    String getType();

    ui1 getTypeBytes();

    String getUnit();

    ui1 getUnitBytes();

    tea.f getValueType();

    int getValueTypeValue();

    boolean hasMetadata();
}
