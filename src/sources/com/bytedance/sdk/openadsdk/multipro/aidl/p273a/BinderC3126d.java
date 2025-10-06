package com.bytedance.sdk.openadsdk.multipro.aidl.p273a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DislikeClosedListenerManagerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a.d */
/* loaded from: classes2.dex */
public class BinderC3126d extends AbstractBinderC3123a {

    /* renamed from: a */
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> f12928a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static volatile BinderC3126d f12929b;

    /* renamed from: a */
    public static BinderC3126d m18052a() {
        if (f12929b == null) {
            synchronized (BinderC3126d.class) {
                if (f12929b == null) {
                    f12929b = new BinderC3126d();
                }
            }
        }
        return f12929b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerDisLikeClosedListener(String str, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iDislikeClosedListener);
        f12928a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterDisLikeClosedListener(String str) throws RemoteException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f12928a.remove(str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeDisLikeClosedCallback(String str, String str2) throws RemoteException {
        m18053a(str, str2);
    }

    /* renamed from: a */
    private synchronized void m18053a(String str, String str2) {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList;
        try {
            ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> concurrentHashMap = f12928a;
            if (concurrentHashMap != null && (remoteCallbackList = concurrentHashMap.get(str)) != null) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    try {
                        IDislikeClosedListener broadcastItem = remoteCallbackList.getBroadcastItem(i2);
                        if (broadcastItem != null && "onItemClickClosed".equals(str2)) {
                            broadcastItem.onItemClickClosed();
                        }
                    } catch (Throwable th) {
                        C2528l.m13483c("MultiProcess", "dislike '" + str2 + "'  throws Exception :", th);
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th2) {
            C2528l.m13483c("MultiProcess", "dislike '" + str2 + "'  throws Exception :", th2);
        }
    }
}
