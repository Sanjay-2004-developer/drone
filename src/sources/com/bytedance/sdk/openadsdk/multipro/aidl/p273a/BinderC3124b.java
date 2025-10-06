package com.bytedance.sdk.openadsdk.multipro.aidl.p273a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AppOpenAdListenerManagerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a.b */
/* loaded from: classes2.dex */
public class BinderC3124b extends AbstractBinderC3123a {

    /* renamed from: a */
    private static final Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> f12924a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private static volatile BinderC3124b f12925b;

    /* renamed from: a */
    public static BinderC3124b m18049a() {
        if (f12925b == null) {
            synchronized (BinderC3124b.class) {
                if (f12925b == null) {
                    f12925b = new BinderC3124b();
                }
            }
        }
        return f12925b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerAppOpenAdListener(String str, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iAppOpenAdInteractionListener);
        f12924a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppOpenAdCallback(String str, String str2) throws RemoteException {
        m18050a(str, str2);
    }

    /* renamed from: a */
    private synchronized void m18050a(String str, String str2) {
        RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> map = f12924a;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = map.remove(str);
                } else {
                    remoteCallbackList = map.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i2 = 0; i2 < beginBroadcast; i2++) {
                        try {
                            IAppOpenAdInteractionListener broadcastItem = remoteCallbackList.getBroadcastItem(i2);
                            if (broadcastItem != null) {
                                if ("onAdShow".equals(str2)) {
                                    broadcastItem.onAdShow();
                                } else if (C7123b.f16626f.equals(str2)) {
                                    broadcastItem.onAdClicked();
                                } else if ("onAdSkip".equals(str2)) {
                                    broadcastItem.onAdSkip();
                                } else if ("onAdTimeOver".equals(str2)) {
                                    broadcastItem.onAdTimeOver();
                                } else if ("recycleRes".equals(str2)) {
                                    broadcastItem.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            C2528l.m13483c("MultiProcess", "appOpenAd2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            C2528l.m13483c("MultiProcess", "appOpenAd1 method " + str2 + " throws Exception :", th2);
        }
    }
}
