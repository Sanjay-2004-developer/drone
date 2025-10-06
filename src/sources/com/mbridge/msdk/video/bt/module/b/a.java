package com.mbridge.msdk.video.bt.module.b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.r;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.HashMap;

/* compiled from: DecoratorRewardVideoListener.java */
/* loaded from: classes4.dex */
public final class a implements InterVideoOutListener {

    /* renamed from: a, reason: collision with root package name */
    private g f16013a;

    /* renamed from: b, reason: collision with root package name */
    private String f16014b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f16015c;

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
    }

    public a(g gVar) {
        this.f16013a = gVar;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdShow(String str, MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onAdShow(mBridgeIds);
            try {
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                m.a().a("2000130", str, hashMap);
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(this.f16014b)) {
                return;
            }
            r.a().g(this.f16014b, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f16015c);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdClose(String str, MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onAdClose(mBridgeIds, rewardInfo);
            try {
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                m.a().a("2000152", str, hashMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onShowFail(String str, MBridgeIds mBridgeIds, String str2) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onShowFail(mBridgeIds, str2);
            if (!TextUtils.isEmpty(this.f16014b)) {
                r.a().b(this.f16014b, str2, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f16015c);
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("code", "");
                hashMap.put("reason", str2);
                hashMap.put("failingURL", "");
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                m.a().a("2000131", str, hashMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoAdClicked(boolean z, MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onVideoAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onVideoLoadFail(mBridgeIds, str);
            if (mBridgeIds != null) {
                try {
                    if (TextUtils.isEmpty(mBridgeIds.getUnitId())) {
                        return;
                    }
                    r.a().a(mBridgeIds.getUnitId(), str, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f16015c);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onVideoLoadSuccess(mBridgeIds);
            if (mBridgeIds != null) {
                try {
                    if (TextUtils.isEmpty(mBridgeIds.getUnitId())) {
                        return;
                    }
                    r.a().c(mBridgeIds.getUnitId(), CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f16015c);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onLoadSuccess(String str, MBridgeIds mBridgeIds) {
        g gVar = this.f16013a;
        if (gVar != null) {
            gVar.onLoadSuccess(mBridgeIds);
            try {
                if (TextUtils.isEmpty(str)) {
                    str = mBridgeIds.getLocalRequestId();
                }
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                m.a().a("2000127", str, hashMap);
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(this.f16014b)) {
                return;
            }
            r.a().b(this.f16014b, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f16015c);
        }
    }
}
