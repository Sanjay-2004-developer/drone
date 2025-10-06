package com.mbridge.msdk.newinterstitial.p381a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7702r;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.HashMap;

/* compiled from: DecoratorInterstitialListener.java */
/* renamed from: com.mbridge.msdk.newinterstitial.a.a */
/* loaded from: classes3.dex */
public final class C7930a implements InterVideoOutListener {

    /* renamed from: a */
    private NewInterstitialListener f22134a;

    /* renamed from: b */
    private String f22135b;

    /* renamed from: c */
    private boolean f22136c;

    public C7930a(NewInterstitialListener newInterstitialListener) {
        this.f22134a = newInterstitialListener;
    }

    public C7930a(NewInterstitialListener newInterstitialListener, String str, boolean z) {
        this.f22134a = newInterstitialListener;
        this.f22135b = str;
        this.f22136c = z;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdShow(String str, MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onAdShow(mBridgeIds);
            if (TextUtils.isEmpty(this.f22135b)) {
                return;
            }
            C7702r.m26155a().m26170g(this.f22135b, "niv", this.f22136c);
            try {
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000130", str, hashMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdClose(String str, MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onAdClose(mBridgeIds, rewardInfo);
            try {
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000152", str, hashMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onShowFail(String str, MBridgeIds mBridgeIds, String str2) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onShowFail(mBridgeIds, str2);
            if (!TextUtils.isEmpty(this.f22135b)) {
                C7702r.m26155a().m26164b(this.f22135b, str2, "niv", this.f22136c);
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("code", "");
                hashMap.put("reason", str2);
                hashMap.put("failingURL", "");
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000131", str, hashMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoAdClicked(boolean z, MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onAdCloseWithNIReward(mBridgeIds, rewardInfo);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onResourceLoadFail(mBridgeIds, str);
            if (TextUtils.isEmpty(this.f22135b)) {
                return;
            }
            C7702r.m26155a().m26162a(this.f22135b, str, "niv", this.f22136c);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onResourceLoadSuccess(mBridgeIds);
            if (TextUtils.isEmpty(this.f22135b)) {
                return;
            }
            C7702r.m26155a().m26166c(this.f22135b, "niv", this.f22136c);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onLoadSuccess(String str, MBridgeIds mBridgeIds) {
        NewInterstitialListener newInterstitialListener = this.f22134a;
        if (newInterstitialListener != null) {
            newInterstitialListener.onLoadCampaignSuccess(mBridgeIds);
            if (TextUtils.isEmpty(this.f22135b)) {
                return;
            }
            C7702r.m26155a().m26165b(this.f22135b, "niv", this.f22136c);
            try {
                String localRequestId = TextUtils.isEmpty(str) ? mBridgeIds.getLocalRequestId() : str;
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000127", localRequestId, hashMap);
            } catch (Exception unused) {
            }
        }
    }
}
