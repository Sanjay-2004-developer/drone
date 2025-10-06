package com.bytedance.sdk.openadsdk.multipro.aidl.p274b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: RewardVideoListenerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.b.d */
/* loaded from: classes2.dex */
public class BinderC3134d extends IRewardAdInteractionListener.Stub {

    /* renamed from: a */
    private InterfaceC2674a f12947a;

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    public BinderC3134d(InterfaceC2674a interfaceC2674a) {
        this.f12947a = interfaceC2674a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18067a() {
        this.f12947a = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.f12947a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3134d.this.f12947a != null) {
                    BinderC3134d.this.f12947a.mo14032a();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.f12947a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3134d.this.f12947a != null) {
                    BinderC3134d.this.f12947a.mo14034b();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.f12947a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3134d.this.f12947a != null) {
                    BinderC3134d.this.f12947a.mo14035c();
                }
                BinderC3134d.this.m18067a();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z, final int i2, final String str, final int i3, final String str2) throws RemoteException {
        if (this.f12947a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC3134d.this.f12947a != null) {
                    BinderC3134d.this.f12947a.mo14033a(z, i2, str, i3, str2);
                }
            }
        });
    }
}
