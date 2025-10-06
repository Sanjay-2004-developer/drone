package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.z0 */
/* loaded from: classes3.dex */
public class C7165z0 extends AbstractC6941a<RewardedVideoAdListener> implements RewardedVideoSmashListener {
    public C7165z0(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.REWARDED_VIDEO, null);
    }

    /* renamed from: a */
    private boolean m22839a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 1057;
    }

    @Override // com.ironsource.mediationsdk.AbstractC6941a
    /* renamed from: a */
    protected void mo20778a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer num = adData.getInt("instanceType");
        if (num == null || num.intValue() != 1) {
            this.f15045a.loadRewardedVideoForBidding(jSONObject, jSONObject2, adData.getServerData(), this);
        } else {
            this.f15045a.loadRewardedVideo(jSONObject, jSONObject2, this);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC6941a
    /* renamed from: b */
    protected IronSource.AD_UNIT mo20779b() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    /* renamed from: b */
    protected boolean m22840b(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 1058;
    }

    @Override // com.ironsource.mediationsdk.AbstractC6941a
    /* renamed from: b */
    protected boolean mo20780b(JSONObject jSONObject) {
        return this.f15045a.isRewardedVideoAvailable(jSONObject);
    }

    @Override // com.ironsource.mediationsdk.AbstractC6941a
    /* renamed from: c */
    protected void mo20781c(JSONObject jSONObject) {
        this.f15045a.showRewardedVideo(jSONObject, this);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdClicked();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdClosed();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdEnded();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdOpened();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdRewarded();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m20776a("error = " + ironSourceError));
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdShowFailed(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdStarted();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdVisible();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
        IronLog.INTERNAL.verbose(m20776a("available = " + z));
        if (this.f15046b.get() != null) {
            if (z) {
                ((RewardedVideoAdListener) this.f15046b.get()).onAdLoadSuccess();
            } else {
                ((RewardedVideoAdListener) this.f15046b.get()).onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, "");
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m20776a("error = " + ironSourceError));
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdLoadFailed(m22840b(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : m22839a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose(m20775a());
        if (this.f15046b.get() != null) {
            ((RewardedVideoAdListener) this.f15046b.get()).onAdLoadSuccess();
        }
    }
}
