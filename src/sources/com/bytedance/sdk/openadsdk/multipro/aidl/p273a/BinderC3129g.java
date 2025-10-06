package com.bytedance.sdk.openadsdk.multipro.aidl.p273a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RewardAdVideoListenerManagerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a.g */
/* loaded from: classes2.dex */
public class BinderC3129g extends AbstractBinderC3123a {

    /* renamed from: a */
    private static final Map<String, RemoteCallbackList<IRewardAdInteractionListener>> f12933a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private static volatile BinderC3129g f12934b;

    /* renamed from: a */
    public static BinderC3129g m18057a() {
        if (f12934b == null) {
            synchronized (BinderC3129g.class) {
                if (f12934b == null) {
                    f12934b = new BinderC3129g();
                }
            }
        }
        return f12934b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iRewardAdInteractionListener);
        f12933a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeRewardVideoCallback(String str, String str2, boolean z, int i2, String str3, int i3, String str4) throws RemoteException {
        m18058a(str, str2, z, i2, str3, i3, str4);
    }

    /* renamed from: a */
    private synchronized void m18058a(String str, String str2, boolean z, int i2, String str3, int i3, String str4) {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IRewardAdInteractionListener>> map = f12933a;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = map.remove(str);
                } else {
                    remoteCallbackList = map.get(str);
                }
                RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList2 = remoteCallbackList;
                if (remoteCallbackList2 != null) {
                    int beginBroadcast = remoteCallbackList2.beginBroadcast();
                    for (int i4 = 0; i4 < beginBroadcast; i4++) {
                        try {
                            IRewardAdInteractionListener broadcastItem = remoteCallbackList2.getBroadcastItem(i4);
                            if (broadcastItem != null) {
                                if ("onAdShow".equals(str2)) {
                                    broadcastItem.onAdShow();
                                } else if ("onAdClose".equals(str2)) {
                                    broadcastItem.onAdClose();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    broadcastItem.onAdVideoBarClick();
                                } else if ("onRewardVerify".equals(str2)) {
                                    broadcastItem.onRewardVerify(z, i2, str3, i3, str4);
                                } else if ("recycleRes".equals(str2)) {
                                    broadcastItem.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            C2528l.m13483c("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                        }
                    }
                    remoteCallbackList2.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList2.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            C2528l.m13483c("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
        }
    }
}
