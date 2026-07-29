package com.watchfun.translatewebsocket.strategy;

import android.content.Context;
import com.watchfun.translatewebsocket.BaseNewWebSocketManager;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface WebSocketManagerStrategy {
    BaseNewWebSocketManager getInstance();

    default long getLastPingTimestamp() {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy == null) {
            return 0L;
        }
        return webSocketManagerStrategy.getLastPingTimestamp();
    }

    default long getLastPongTimestamp() {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy == null) {
            return 0L;
        }
        return webSocketManagerStrategy.getLastPongTimestamp();
    }

    default int getMissedPongCount() {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy == null) {
            return 0;
        }
        return webSocketManagerStrategy.getMissedPongCount();
    }

    default BaseNewWebSocketManager.NetworkState getNetworkState() {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        return webSocketManagerStrategy == null ? BaseNewWebSocketManager.NetworkState.CONNECTING : webSocketManagerStrategy.getNetworkState();
    }

    void getOpen();

    boolean isAsring();

    void release();

    void sendInitCommand(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i);

    default void sendInitCommand(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        sendInitCommand(str, str2, str4, str5, str6, str7, str8, i);
    }

    void setAsrDataListener(BaseNewWebSocketManager.AsrDataListener asrDataListener);

    default void setInputFormat(String str) {
    }

    default void setInputGain(float f) {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.setInputGain(f);
        }
    }

    default void setOnNetworkStateListener(BaseNewWebSocketManager.OnNetworkStateListener onNetworkStateListener) {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.setOnNetworkStateListener(onNetworkStateListener);
        }
    }

    default void setSampleRate(int i) {
        BaseNewWebSocketManager webSocketManagerStrategy = getInstance();
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.setSampleRate(i);
        }
    }

    void startAsr(String str, String str2, long j);

    void startAsrSocket(Context context, String str, String str2, String str3, String str4, Map<String, String> map);

    void stopAsr();

    void unRegisterAsrDataListener();
}
