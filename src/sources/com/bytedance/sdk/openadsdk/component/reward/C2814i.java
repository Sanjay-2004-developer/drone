package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a;

/* compiled from: PAGRewardedAdWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.i */
/* loaded from: classes2.dex */
public class C2814i implements InterfaceC2674a {

    /* renamed from: a */
    private final PAGRewardedAdInteractionListener f10506a;

    /* renamed from: b */
    private final PAGRewardedAdInteractionCallback f10507b;

    public C2814i(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.f10506a = pAGRewardedAdInteractionListener;
        this.f10507b = null;
    }

    public C2814i(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.f10507b = pAGRewardedAdInteractionCallback;
        this.f10506a = null;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a
    /* renamed from: a */
    public void mo14032a() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f10506a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdShowed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f10507b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a
    /* renamed from: b */
    public void mo14034b() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f10506a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f10507b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a
    /* renamed from: c */
    public void mo14035c() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f10506a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdDismissed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f10507b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a
    /* renamed from: a */
    public void mo14033a(boolean z, int i2, String str, int i3, String str2) {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f10506a;
        if (pAGRewardedAdInteractionListener != null) {
            if (z) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i2, str));
                return;
            } else {
                pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i3, str2);
                return;
            }
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f10507b;
        if (pAGRewardedAdInteractionCallback != null) {
            if (z) {
                pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i2, str));
            } else {
                pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i3, str2));
            }
        }
    }
}
