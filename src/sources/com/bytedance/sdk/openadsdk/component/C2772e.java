package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGAppOpenAdWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.e */
/* loaded from: classes2.dex */
public class C2772e implements InterfaceC2673b {

    /* renamed from: a */
    private final PAGAppOpenAdInteractionListener f9986a;

    /* renamed from: b */
    private final AtomicBoolean f9987b = new AtomicBoolean(false);

    public C2772e(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.f9986a = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b
    /* renamed from: a */
    public void mo14028a() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.f9986a;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b
    /* renamed from: b */
    public void mo14029b() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.f9986a;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b
    /* renamed from: c */
    public void mo14030c() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.f9986a;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b
    /* renamed from: d */
    public void mo14031d() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.f9987b.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.f9986a) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }
}
