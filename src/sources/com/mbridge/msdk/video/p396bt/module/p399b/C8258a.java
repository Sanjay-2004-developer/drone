package com.mbridge.msdk.video.p396bt.module.p399b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7702r;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.HashMap;

/* compiled from: DecoratorRewardVideoListener.java */
/* renamed from: com.mbridge.msdk.video.bt.module.b.a */
/* loaded from: classes4.dex */
public final class C8258a implements InterVideoOutListener {

    /* renamed from: a */
    private InterfaceC8264g f23335a;

    /* renamed from: b */
    private String f23336b;

    /* renamed from: c */
    private boolean f23337c;

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
    }

    public C8258a(InterfaceC8264g interfaceC8264g) {
        this.f23335a = interfaceC8264g;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdShow(String str, MBridgeIds mBridgeIds) {
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onAdShow(mBridgeIds);
            try {
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000130", str, hashMap);
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(this.f23336b)) {
                return;
            }
            C7702r.m26155a().m26170g(this.f23336b, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f23337c);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdClose(String str, MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onAdClose(mBridgeIds, rewardInfo);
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
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onShowFail(mBridgeIds, str2);
            if (!TextUtils.isEmpty(this.f23336b)) {
                C7702r.m26155a().m26164b(this.f23336b, str2, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f23337c);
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
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onVideoAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onVideoLoadFail(mBridgeIds, str);
            if (mBridgeIds != null) {
                try {
                    if (TextUtils.isEmpty(mBridgeIds.getUnitId())) {
                        return;
                    }
                    C7702r.m26155a().m26162a(mBridgeIds.getUnitId(), str, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f23337c);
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
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onVideoLoadSuccess(mBridgeIds);
            if (mBridgeIds != null) {
                try {
                    if (TextUtils.isEmpty(mBridgeIds.getUnitId())) {
                        return;
                    }
                    C7702r.m26155a().m26166c(mBridgeIds.getUnitId(), CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f23337c);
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
        InterfaceC8264g interfaceC8264g = this.f23335a;
        if (interfaceC8264g != null) {
            interfaceC8264g.onLoadSuccess(mBridgeIds);
            try {
                if (TextUtils.isEmpty(str)) {
                    str = mBridgeIds.getLocalRequestId();
                }
                HashMap hashMap = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, mBridgeIds.getUnitId());
                }
                C7697m.m26065a().m26090a("2000127", str, hashMap);
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(this.f23336b)) {
                return;
            }
            C7702r.m26155a().m26165b(this.f23336b, CampaignEx.JSON_KEY_REWARD_TEMPLATE, this.f23337c);
        }
    }
}
