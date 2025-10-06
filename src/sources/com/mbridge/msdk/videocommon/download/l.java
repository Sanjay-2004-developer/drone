package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RewardVideoRefactorManager.java */
/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private AtomicBoolean f16962a;

    /* renamed from: b, reason: collision with root package name */
    private AtomicBoolean f16963b;

    private l() {
    }

    public static l a() {
        return a.f16964a;
    }

    public final boolean a(int i2) {
        if (MBridgeConstans.DEBUG) {
            aa.b("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i2 + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
        }
        if (i2 != 94 && i2 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f16962a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f16962a = new AtomicBoolean(ac.a().a("r_v_r_f_l", false));
        } catch (Exception e2) {
            this.f16962a = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f16962a.get();
    }

    public final boolean b(int i2) {
        if (MBridgeConstans.DEBUG) {
            aa.b("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i2 + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
        }
        if (i2 != 94 && i2 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f16963b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f16963b = new AtomicBoolean(ac.a().a("r_v_r_f_c_r", false));
        } catch (Exception e2) {
            this.f16963b = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f16963b.get();
    }

    public final int a(String str, int i2) {
        try {
            return ac.a().a(str, i2);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardVideoRefactorManager", "getRewardVideoCampaignRequestTimeout error: " + e2.getMessage());
            }
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardVideoRefactorManager.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final l f16964a = new l();
    }
}
