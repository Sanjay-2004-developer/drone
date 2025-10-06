package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;

/* compiled from: PAGRewardedAdWrapper.java */
/* loaded from: classes2.dex */
public class i implements com.bytedance.sdk.openadsdk.apiImpl.d.a {

    /* renamed from: a, reason: collision with root package name */
    private final PAGRewardedAdInteractionListener f5575a;

    /* renamed from: b, reason: collision with root package name */
    private final PAGRewardedAdInteractionCallback f5576b;

    public i(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.f5575a = pAGRewardedAdInteractionListener;
        this.f5576b = null;
    }

    public i(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.f5576b = pAGRewardedAdInteractionCallback;
        this.f5575a = null;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.d.a
    public void a() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f5575a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdShowed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f5576b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.d.a
    public void b() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f5575a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f5576b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.d.a
    public void c() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f5575a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdDismissed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f5576b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.d.a
    public void a(boolean z, int i2, String str, int i3, String str2) {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.f5575a;
        if (pAGRewardedAdInteractionListener != null) {
            if (z) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i2, str));
                return;
            } else {
                pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i3, str2);
                return;
            }
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f5576b;
        if (pAGRewardedAdInteractionCallback != null) {
            if (z) {
                pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i2, str));
            } else {
                pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i3, str2));
            }
        }
    }
}
