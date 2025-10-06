package com.bytedance.sdk.openadsdk.multipro.aidl.p274b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: FullScreenVideoListenerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.b.c */
/* loaded from: classes2.dex */
public class BinderC3133c extends IFullScreenVideoAdInteractionListener.Stub {

    /* renamed from: a */
    private InterfaceC2671b f12943a;

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    public BinderC3133c(InterfaceC2671b interfaceC2671b) {
        this.f12943a = interfaceC2671b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18064a() {
        this.f12943a = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.f12943a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3133c.this.f12943a != null) {
                    BinderC3133c.this.f12943a.mo14023a();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.f12943a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3133c.this.f12943a != null) {
                    BinderC3133c.this.f12943a.mo14024b();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.f12943a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3133c.this.f12943a != null) {
                    BinderC3133c.this.f12943a.mo14025c();
                }
                BinderC3133c.this.m18064a();
            }
        });
    }
}
