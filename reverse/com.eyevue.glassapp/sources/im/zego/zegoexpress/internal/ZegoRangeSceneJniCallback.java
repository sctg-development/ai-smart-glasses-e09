package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoRangeScene;
import im.zego.zegoexpress.callback.IZegoRangeSceneBindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneCreateItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneDestroyItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneGetUserCountCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneGetUserListInViewCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneItemEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneJoinTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneLeaveTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneLoginSceneCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneLogoutSceneCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneSendCustomCommandCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneStreamEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneTeamEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneUnbindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemCommandCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemStatusCallback;
import im.zego.zegoexpress.constants.ZegoDeviceState;
import im.zego.zegoexpress.constants.ZegoSceneState;
import im.zego.zegoexpress.constants.ZegoStreamState;
import im.zego.zegoexpress.constants.ZegoTeamState;
import im.zego.zegoexpress.constants.ZegoUpdateType;
import im.zego.zegoexpress.entity.ZegoPosition;
import im.zego.zegoexpress.entity.ZegoSceneConfig;
import im.zego.zegoexpress.entity.ZegoUser;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneJniCallback {
    public static void onBindItem(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().bindItemCallbackHashMap != null) {
                IZegoRangeSceneBindItemCallback iZegoRangeSceneBindItemCallback = entry.getValue().bindItemCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().bindItemCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneBindItemCallback == null) {
                    return;
                }
                iZegoRangeSceneBindItemCallback.onBindItemCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onCreateItem(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().createItemCallbackHashMap != null) {
                IZegoRangeSceneCreateItemCallback iZegoRangeSceneCreateItemCallback = entry.getValue().createItemCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().createItemCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneCreateItemCallback == null) {
                    return;
                }
                iZegoRangeSceneCreateItemCallback.onCreateItemCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onCustomCommandUpdate(final int rangeSceneHandle, final byte[] command) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onCustomCommandUpdate(entry.getKey(), command);
                return;
            }
        }
    }

    public static void onDestroyItem(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().destroyItemCallbackHashMap != null) {
                IZegoRangeSceneDestroyItemCallback iZegoRangeSceneDestroyItemCallback = entry.getValue().destroyItemCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().destroyItemCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneDestroyItemCallback == null) {
                    return;
                }
                iZegoRangeSceneDestroyItemCallback.onDestroyItemCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onEnterView(final int rangeSceneHandle, final ZegoUser user, final ZegoPosition position) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onEnterView(entry.getKey(), user, position);
                return;
            }
        }
    }

    public static void onGetUserCountCallback(final int rangeSceneHandle, final int seq, final int errorCode, final int count) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().getUserCountCallbackHashMap != null) {
                IZegoRangeSceneGetUserCountCallback iZegoRangeSceneGetUserCountCallback = entry.getValue().getUserCountCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().getUserCountCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneGetUserCountCallback == null) {
                    return;
                }
                iZegoRangeSceneGetUserCountCallback.onGetUserCountCallback(errorCode, count);
                return;
            }
        }
    }

    public static void onGetUserListInViewCallback(final int rangeSceneHandle, final int seq, final int errorCode, final String[] userList) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().getUserListInViewCallbackHashMap != null) {
                IZegoRangeSceneGetUserListInViewCallback iZegoRangeSceneGetUserListInViewCallback = entry.getValue().getUserListInViewCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().getUserListInViewCallbackHashMap.remove(Integer.valueOf(seq));
                ArrayList<String> arrayList = new ArrayList<>();
                if (userList != null) {
                    for (String str : userList) {
                        arrayList.add(str);
                    }
                }
                if (iZegoRangeSceneGetUserListInViewCallback == null) {
                    return;
                }
                iZegoRangeSceneGetUserListInViewCallback.onGetUserListInViewCallback(errorCode, arrayList);
                return;
            }
        }
    }

    public static void onItemBindUpdate(final int rangeSceneHandle, final long itemID, final String userID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemBindUpdate(entry.getKey(), itemID, userID);
                return;
            }
        }
    }

    public static void onItemCommandUpdate(final int rangeSceneHandle, final long itemID, final ZegoPosition position, final int channel, final byte[] command) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemCommandUpdate(entry.getKey(), itemID, position, channel, command);
                return;
            }
        }
    }

    public static void onItemEnterView(final int rangeSceneHandle, final long itemID, final int capacity, final ZegoPosition position, final String[] userList) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (userList != null) {
            for (String str : userList) {
                arrayList.add(str);
            }
        }
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemEnterView(entry.getKey(), itemID, capacity, position, arrayList);
                return;
            }
        }
    }

    public static void onItemLeaveView(final int rangeSceneHandle, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemLeaveView(entry.getKey(), itemID);
                return;
            }
        }
    }

    public static void onItemStatusUpdate(final int rangeSceneHandle, final long itemID, final ZegoPosition position, final int channel, final byte[] status) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemStatusUpdate(entry.getKey(), itemID, position, channel, status);
                return;
            }
        }
    }

    public static void onItemUnbindUpdate(final int rangeSceneHandle, final long itemID, final String[] userList) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (userList != null) {
            for (String str : userList) {
                arrayList.add(str);
            }
        }
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneItemEventHandler iZegoRangeSceneItemEventHandler = entry.getValue().rangeSceneItemEventHandler;
                if (iZegoRangeSceneItemEventHandler == null) {
                    return;
                }
                iZegoRangeSceneItemEventHandler.onItemUnbindUpdate(entry.getKey(), itemID, arrayList);
                return;
            }
        }
    }

    public static void onJoinTeamCallback(final int rangeSceneHandle, final int seq, final int errorCode, final int teamID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().joinTeamCallbackHashMap != null) {
                IZegoRangeSceneJoinTeamCallback iZegoRangeSceneJoinTeamCallback = entry.getValue().joinTeamCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().joinTeamCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneJoinTeamCallback == null) {
                    return;
                }
                iZegoRangeSceneJoinTeamCallback.onJoinTeamCallback(errorCode, teamID);
                return;
            }
        }
    }

    public static void onLeaveTeamCallback(final int rangeSceneHandle, final int seq, final int errorCode, final int teamID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().leaveTeamCallbackHashMap != null) {
                IZegoRangeSceneLeaveTeamCallback iZegoRangeSceneLeaveTeamCallback = entry.getValue().leaveTeamCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().leaveTeamCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneLeaveTeamCallback == null) {
                    return;
                }
                iZegoRangeSceneLeaveTeamCallback.onLeaveTeamCallback(errorCode, teamID);
                return;
            }
        }
    }

    public static void onLeaveView(final int rangeSceneHandle, final String userID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onLeaveView(entry.getKey(), userID);
                return;
            }
        }
    }

    public static void onLoginSceneCallback(final int rangeSceneHandle, final int seq, final int errorCode, final ZegoSceneConfig config) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().loginSceneCallbackHashMap != null) {
                IZegoRangeSceneLoginSceneCallback iZegoRangeSceneLoginSceneCallback = entry.getValue().loginSceneCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().loginSceneCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneLoginSceneCallback == null) {
                    return;
                }
                iZegoRangeSceneLoginSceneCallback.onLoginSceneCallback(errorCode, config);
                return;
            }
        }
    }

    public static void onLogoutSceneCallback(final int rangeSceneHandle, final int seq, final int errorCode) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().logoutSceneCallbackHashMap != null) {
                IZegoRangeSceneLogoutSceneCallback iZegoRangeSceneLogoutSceneCallback = entry.getValue().logoutSceneCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().logoutSceneCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneLogoutSceneCallback == null) {
                    return;
                }
                iZegoRangeSceneLogoutSceneCallback.onLogoutSceneCallback(errorCode);
                return;
            }
        }
    }

    public static void onSceneStateUpdate(final int rangeSceneHandle, final int state, final int errorCode) {
        ZegoSceneState zegoSceneState = ZegoSceneState.values()[state];
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onSceneStateUpdate(entry.getKey(), zegoSceneState, errorCode);
                return;
            }
        }
    }

    public static void onSceneTokenWillExpire(final int rangeSceneHandle, final int remainTimeInSecond) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onSceneTokenWillExpire(entry.getKey(), remainTimeInSecond);
                return;
            }
        }
    }

    public static void onSendCustomCommand(final int rangeSceneHandle, final int seq, final int errorCode) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().sendCustomCommandCallbackHashMap != null) {
                IZegoRangeSceneSendCustomCommandCallback iZegoRangeSceneSendCustomCommandCallback = entry.getValue().sendCustomCommandCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().sendCustomCommandCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneSendCustomCommandCallback == null) {
                    return;
                }
                iZegoRangeSceneSendCustomCommandCallback.onSendCustomCommandCallback(errorCode);
                return;
            }
        }
    }

    public static void onTeamMemberUpdate(final int rangeSceneHandle, final int teamID, final int updateType, final ZegoUser[] userList) {
        ArrayList<ZegoUser> arrayList = new ArrayList<>();
        if (userList != null) {
            for (ZegoUser zegoUser : userList) {
                arrayList.add(zegoUser);
            }
        }
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneTeamEventHandler iZegoRangeSceneTeamEventHandler = entry.getValue().rangeSceneTeamEventHandler;
                if (iZegoRangeSceneTeamEventHandler != null) {
                    iZegoRangeSceneTeamEventHandler.onTeamMemberUpdate(entry.getKey(), teamID, ZegoUpdateType.values()[updateType], arrayList);
                    return;
                }
                return;
            }
        }
    }

    public static void onTeamStateUpdate(final int rangeSceneHandle, final int teamID, final int state, final int errorCode) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneTeamEventHandler iZegoRangeSceneTeamEventHandler = entry.getValue().rangeSceneTeamEventHandler;
                if (iZegoRangeSceneTeamEventHandler != null) {
                    iZegoRangeSceneTeamEventHandler.onTeamStateUpdate(entry.getKey(), teamID, ZegoTeamState.values()[state], errorCode);
                    return;
                }
                return;
            }
        }
    }

    public static void onUnbindItem(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().unbindItemCallbackHashMap != null) {
                IZegoRangeSceneUnbindItemCallback iZegoRangeSceneUnbindItemCallback = entry.getValue().unbindItemCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().unbindItemCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneUnbindItemCallback == null) {
                    return;
                }
                iZegoRangeSceneUnbindItemCallback.onUnbindItemCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onUpdateItemCommand(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().updateItemCommandCallbackHashMap != null) {
                IZegoRangeSceneUpdateItemCommandCallback iZegoRangeSceneUpdateItemCommandCallback = entry.getValue().updateItemCommandCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().updateItemCommandCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneUpdateItemCommandCallback == null) {
                    return;
                }
                iZegoRangeSceneUpdateItemCommandCallback.onUpdateItemCommandCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onUpdateItemStatus(final int rangeSceneHandle, final int seq, final int errorCode, final long itemID) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle && entry.getValue().updateItemStatusCallbackHashMap != null) {
                IZegoRangeSceneUpdateItemStatusCallback iZegoRangeSceneUpdateItemStatusCallback = entry.getValue().updateItemStatusCallbackHashMap.get(Integer.valueOf(seq));
                entry.getValue().updateItemStatusCallbackHashMap.remove(Integer.valueOf(seq));
                if (iZegoRangeSceneUpdateItemStatusCallback == null) {
                    return;
                }
                iZegoRangeSceneUpdateItemStatusCallback.onUpdateItemStatusCallback(errorCode, itemID);
                return;
            }
        }
    }

    public static void onUserCameraUpdate(final int rangeSceneHandle, final String userID, final int state) {
        ZegoDeviceState zegoDeviceState = ZegoDeviceState.values()[state];
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneStreamEventHandler iZegoRangeSceneStreamEventHandler = entry.getValue().rangeSceneStreamEventHandler;
                if (iZegoRangeSceneStreamEventHandler == null) {
                    return;
                }
                iZegoRangeSceneStreamEventHandler.onUserCameraUpdate(entry.getKey(), userID, zegoDeviceState);
                return;
            }
        }
    }

    public static void onUserCommandUpdate(final int rangeSceneHandle, final String userID, final ZegoPosition position, final int channel, final byte[] command) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onUserCommandUpdate(entry.getKey(), userID, position, channel, command);
                return;
            }
        }
    }

    public static void onUserMicUpdate(final int rangeSceneHandle, final String userID, final int state) {
        ZegoDeviceState zegoDeviceState = ZegoDeviceState.values()[state];
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneStreamEventHandler iZegoRangeSceneStreamEventHandler = entry.getValue().rangeSceneStreamEventHandler;
                if (iZegoRangeSceneStreamEventHandler == null) {
                    return;
                }
                iZegoRangeSceneStreamEventHandler.onUserMicUpdate(entry.getKey(), userID, zegoDeviceState);
                return;
            }
        }
    }

    public static void onUserSpeakerUpdate(final int rangeSceneHandle, final String userID, final int state) {
        ZegoDeviceState zegoDeviceState = ZegoDeviceState.values()[state];
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneStreamEventHandler iZegoRangeSceneStreamEventHandler = entry.getValue().rangeSceneStreamEventHandler;
                if (iZegoRangeSceneStreamEventHandler == null) {
                    return;
                }
                iZegoRangeSceneStreamEventHandler.onUserSpeakerUpdate(entry.getKey(), userID, zegoDeviceState);
                return;
            }
        }
    }

    public static void onUserStatusUpdate(final int rangeSceneHandle, final String userID, final ZegoPosition position, final int channel, final byte[] status) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneEventHandler iZegoRangeSceneEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeSceneEventHandler == null) {
                    return;
                }
                iZegoRangeSceneEventHandler.onUserStatusUpdate(entry.getKey(), userID, position, channel, status);
                return;
            }
        }
    }

    public static void onUserStreamStateUpdate(final int rangeSceneHandle, final String userID, final String streamID, final int state) {
        ZegoStreamState zegoStreamState = ZegoStreamState.values()[state];
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == rangeSceneHandle) {
                IZegoRangeSceneStreamEventHandler iZegoRangeSceneStreamEventHandler = entry.getValue().rangeSceneStreamEventHandler;
                if (iZegoRangeSceneStreamEventHandler == null) {
                    return;
                }
                iZegoRangeSceneStreamEventHandler.onUserStreamStateUpdate(entry.getKey(), userID, streamID, zegoStreamState);
                return;
            }
        }
    }
}
