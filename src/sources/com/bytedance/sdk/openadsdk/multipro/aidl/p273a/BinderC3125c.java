package com.bytedance.sdk.openadsdk.multipro.aidl.p273a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;

/* compiled from: CommonPermissionListenerManagerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a.c */
/* loaded from: classes2.dex */
public class BinderC3125c extends AbstractBinderC3123a {

    /* renamed from: a */
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> f12926a = new HashMap<>();

    /* renamed from: b */
    private static volatile BinderC3125c f12927b;

    /* renamed from: a */
    public static BinderC3125c m18051a() {
        if (f12927b == null) {
            synchronized (BinderC3125c.class) {
                if (f12927b == null) {
                    f12927b = new BinderC3125c();
                }
            }
        }
        return f12927b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener == null) {
            return;
        }
        C2528l.m13477b("MultiProcess", "CommonPermissionListenerManagerImpl registerPermissionListener");
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonPermissionListener);
        f12926a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        C2528l.m13477b("MultiProcess", "00000 CommonPermissionListenerManagerImpl broadcastDialogListener: 00000" + str + ", " + str2);
        RemoteCallbackList<ICommonPermissionListener> remove = f12926a.remove(str);
        if (remove == null) {
            return;
        }
        int beginBroadcast = remove.beginBroadcast();
        for (int i2 = 0; i2 < beginBroadcast; i2++) {
            ICommonPermissionListener broadcastItem = remove.getBroadcastItem(i2);
            if (broadcastItem != null) {
                C2528l.m13477b("MultiProcess", "CommonPermissionListenerManagerImpl broadcastDialogListener: " + str + ", " + str2);
                if (str2 == null) {
                    broadcastItem.onGranted();
                } else {
                    broadcastItem.onDenied(str2);
                }
            }
        }
        remove.finishBroadcast();
        remove.kill();
    }
}
