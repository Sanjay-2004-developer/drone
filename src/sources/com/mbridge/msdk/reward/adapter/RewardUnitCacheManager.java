package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class RewardUnitCacheManager implements NoProGuard {
    private static final String TAG = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, C8521c> rewardUnitSettings;

    private RewardUnitCacheManager() {
        this.rewardUnitSettings = new ConcurrentHashMap<>();
    }

    public static RewardUnitCacheManager getInstance() {
        return C8095a.f22175a;
    }

    public final void add(String str, String str2, C8521c c8521c) {
        try {
            String str3 = str + "_" + str2;
            if (c8521c != null && this.rewardUnitSettings.containsKey(str3)) {
                this.rewardUnitSettings.remove(str3);
            }
            this.rewardUnitSettings.put(str3, c8521c);
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, e2.getMessage());
        }
    }

    public final C8521c get(String str, String str2) {
        try {
            try {
                return this.rewardUnitSettings.remove(str + "_" + str2);
            } catch (Exception e2) {
                C7712aa.m26198d(TAG, e2.getMessage());
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: com.mbridge.msdk.reward.adapter.RewardUnitCacheManager$a */
    private static final class C8095a {

        /* renamed from: a */
        private static final RewardUnitCacheManager f22175a = new RewardUnitCacheManager();
    }
}
