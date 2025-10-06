package com.bytedance.sdk.openadsdk.multipro.aidl.p274b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: AppOpenAdListenerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.b.a */
/* loaded from: classes2.dex */
public class BinderC3131a extends IAppOpenAdInteractionListener.Stub {

    /* renamed from: a */
    private InterfaceC2673b f12935a;

    public BinderC3131a(InterfaceC2673b interfaceC2673b) {
        this.f12935a = interfaceC2673b;
    }

    /* renamed from: a */
    private void m18060a() {
        this.f12935a = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        m18060a();
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.f12935a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3131a.this.f12935a != null) {
                    BinderC3131a.this.f12935a.mo14028a();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.f12935a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3131a.this.f12935a != null) {
                    BinderC3131a.this.f12935a.mo14029b();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.f12935a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3131a.this.f12935a != null) {
                    BinderC3131a.this.f12935a.mo14030c();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.f12935a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3131a.this.f12935a != null) {
                    BinderC3131a.this.f12935a.mo14031d();
                }
            }
        });
    }
}
