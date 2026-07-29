package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface wb7 extends nca {
    vb7 getAdditionalBindings(int i);

    int getAdditionalBindingsCount();

    List<vb7> getAdditionalBindingsList();

    String getBody();

    ui1 getBodyBytes();

    mc3 getCustom();

    String getDelete();

    ui1 getDeleteBytes();

    String getGet();

    ui1 getGetBytes();

    String getPatch();

    ui1 getPatchBytes();

    vb7.c getPatternCase();

    String getPost();

    ui1 getPostBytes();

    String getPut();

    ui1 getPutBytes();

    String getResponseBody();

    ui1 getResponseBodyBytes();

    String getSelector();

    ui1 getSelectorBytes();

    boolean hasCustom();

    boolean hasDelete();

    boolean hasGet();

    boolean hasPatch();

    boolean hasPost();

    boolean hasPut();
}
