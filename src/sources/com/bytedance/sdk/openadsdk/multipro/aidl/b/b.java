package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.aa;

/* compiled from: DislikeClosedListenerImpl.java */
/* loaded from: classes2.dex */
public class b extends IDislikeClosedListener.Stub {

    /* renamed from: a, reason: collision with root package name */
    private final a.InterfaceC0138a f7572a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7573b;

    public b(String str, a.InterfaceC0138a interfaceC0138a) {
        this.f7573b = str;
        this.f7572a = interfaceC0138a;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f7572a != null) {
                    b.this.f7572a.a();
                    TTDislikeListView.a(6, b.this.f7573b);
                }
            }
        });
    }
}
