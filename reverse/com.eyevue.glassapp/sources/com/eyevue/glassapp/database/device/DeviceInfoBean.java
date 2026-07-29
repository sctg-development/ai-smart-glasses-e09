package com.eyevue.glassapp.database.device;

import defpackage.ev4;
import defpackage.fb2;
import defpackage.jtc;
import defpackage.kya;
import defpackage.u33;
import defpackage.ue7;

/* JADX INFO: loaded from: classes4.dex */
@ev4(tableName = "DeviceList")
public class DeviceInfoBean {

    @kya
    @jtc
    private String mac;
    private String name;
    private String projectCompatibleSdk;
    private String projectFunctionType;

    @fb2(name = "projectInfoJson")
    private String projectInfoJson;

    @fb2(defaultValue = "-1")
    private int realtimeProvider;
    private String speechProvider;

    @fb2(defaultValue = u33.l)
    private boolean supportLimitChinaModel;
    private String translationProvider;
    private String ttsProvider;
    private long updateTime;

    @ue7
    public DeviceInfoBean(String name, String mac, String projectFunctionType, String projectCompatibleSdk) {
        this(name, mac, projectFunctionType, projectCompatibleSdk, null, null, null, -1, false, null);
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public String getProjectCompatibleSdk() {
        return this.projectCompatibleSdk;
    }

    public String getProjectFunctionType() {
        return this.projectFunctionType;
    }

    public String getProjectInfoJson() {
        return this.projectInfoJson;
    }

    public int getRealtimeProvider() {
        return this.realtimeProvider;
    }

    public String getSpeechProvider() {
        return this.speechProvider;
    }

    public String getTranslationProvider() {
        return this.translationProvider;
    }

    public String getTtsProvider() {
        return this.ttsProvider;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isSupportLimitChinaModel() {
        return this.supportLimitChinaModel;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProjectCompatibleSdk(String projectCompatibleSdk) {
        this.projectCompatibleSdk = projectCompatibleSdk;
    }

    public void setProjectFunctionType(String projectFunctionType) {
        this.projectFunctionType = projectFunctionType;
    }

    public void setProjectInfoJson(String projectInfoJson) {
        this.projectInfoJson = projectInfoJson;
    }

    public void setRealtimeProvider(int realtimeProvider) {
        this.realtimeProvider = realtimeProvider;
    }

    public void setSpeechProvider(String speechProvider) {
        this.speechProvider = speechProvider;
    }

    public void setSupportLimitChinaModel(boolean supportLimitChinaModel) {
        this.supportLimitChinaModel = supportLimitChinaModel;
    }

    public void setTranslationProvider(String translationProvider) {
        this.translationProvider = translationProvider;
    }

    public void setTtsProvider(String ttsProvider) {
        this.ttsProvider = ttsProvider;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @ue7
    public DeviceInfoBean(String name, String mac, String projectFunctionType, String projectCompatibleSdk, String speechProvider, String translationProvider, String ttsProvider, int realtimeProvider, boolean supportLimitChinaModel) {
        this(name, mac, projectFunctionType, projectCompatibleSdk, speechProvider, translationProvider, ttsProvider, realtimeProvider, supportLimitChinaModel, null);
    }

    public DeviceInfoBean(String name, String mac, String projectFunctionType, String projectCompatibleSdk, String speechProvider, String translationProvider, String ttsProvider, int realtimeProvider, boolean supportLimitChinaModel, String projectInfoJson) {
        this.name = name;
        this.mac = mac;
        this.projectFunctionType = projectFunctionType;
        this.projectCompatibleSdk = projectCompatibleSdk;
        this.speechProvider = speechProvider;
        this.translationProvider = translationProvider;
        this.ttsProvider = ttsProvider;
        this.realtimeProvider = realtimeProvider;
        this.supportLimitChinaModel = supportLimitChinaModel;
        this.projectInfoJson = projectInfoJson;
        this.updateTime = System.currentTimeMillis();
    }
}
