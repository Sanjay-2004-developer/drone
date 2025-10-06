package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RewardVideoRefactorManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.l */
/* loaded from: classes4.dex */
public final class C8533l {

    /* renamed from: a */
    private AtomicBoolean f24526a;

    /* renamed from: b */
    private AtomicBoolean f24527b;

    private C8533l() {
    }

    /* renamed from: a */
    public static C8533l m28961a() {
        return a.f24528a;
    }

    /* renamed from: a */
    public final boolean m28963a(int i2) {
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26195b("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i2 + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
        }
        if (i2 != 94 && i2 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f24526a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f24526a = new AtomicBoolean(C7714ac.m26204a().m26215a("r_v_r_f_l", false));
        } catch (Exception e2) {
            this.f24526a = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f24526a.get();
    }

    /* renamed from: b */
    public final boolean m28964b(int i2) {
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26195b("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i2 + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
        }
        if (i2 != 94 && i2 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f24527b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f24527b = new AtomicBoolean(C7714ac.m26204a().m26215a("r_v_r_f_c_r", false));
        } catch (Exception e2) {
            this.f24527b = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f24527b.get();
    }

    /* renamed from: a */
    public final int m28962a(String str, int i2) {
        try {
            return C7714ac.m26204a().m26213a(str, i2);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoRefactorManager", "getRewardVideoCampaignRequestTimeout error: " + e2.getMessage());
            }
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardVideoRefactorManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.l$a */
    static final class a {

        /* renamed from: a */
        private static final C8533l f24528a = new C8533l();
    }
}
