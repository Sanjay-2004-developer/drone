package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.C8608y;
import com.pgl.ssdk.ces.C8581a;
import com.pgl.ssdk.ces.C8582b;
import com.pgl.ssdk.ces.C8585e;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class PglSSManager {

    /* renamed from: c */
    private static volatile PglSSManager f24651c;

    /* renamed from: a */
    private final C8585e f24652a;

    /* renamed from: b */
    private volatile int f24653b = 0;

    private PglSSManager(Context context, PglSSConfig pglSSConfig) {
        this.f24652a = C8585e.m29039a(context, pglSSConfig.getAppId(), pglSSConfig.getOVRegionType(), pglSSConfig.getCollectMode(), pglSSConfig.getAdSdkVersionCode());
    }

    public static PglSSManager getInstance() {
        return f24651c;
    }

    public static PglSSManager init(Context context, PglSSConfig pglSSConfig, String str, String str2, String str3, String str4) {
        if (context == null && pglSSConfig == null) {
            return null;
        }
        if (f24651c == null) {
            synchronized (PglSSManager.class) {
                if (f24651c == null) {
                    PglSSManager pglSSManager = new PglSSManager(context, pglSSConfig);
                    if (pglSSManager.f24652a != null) {
                        f24651c = pglSSManager;
                        f24651c.f24652a.m29047a(str, str3, str2, str4);
                    }
                }
            }
        }
        return f24651c;
    }

    public Map getFeatureHash(String str, byte[] bArr) {
        C8585e c8585e = this.f24652a;
        c8585e.getClass();
        HashMap hashMap = new HashMap();
        String str2 = (String) C8581a.meta(224, c8585e.f24632b, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("X-Armors", str2);
        }
        return hashMap;
    }

    public String getToken() {
        this.f24652a.getClass();
        return C8608y.m29099b();
    }

    public void reportNow(String str) {
        if (this.f24653b % 5 == 0) {
            this.f24652a.m29046a(str);
        }
        this.f24653b++;
    }

    public void setCnReportUrl(String str, boolean z) {
        C8585e c8585e = this.f24652a;
        c8585e.getClass();
        if (str != null && !str.equals(C8582b.f24623a) && z) {
            c8585e.m29046a("updateUrl");
        }
        C8582b.f24623a = str;
    }

    public void setCnTokenUrl(String str, boolean z) {
        this.f24652a.getClass();
        if (str != null && !str.equals(C8582b.f24624b) && z) {
            C8608y.m29100c();
        }
        C8582b.f24624b = str;
    }

    public void setCustomInfo(HashMap hashMap) {
        this.f24652a.m29048a(hashMap);
    }

    public void setDeviceId(String str) {
        this.f24652a.m29049b(str);
    }

    public void setGaid(String str) {
        this.f24652a.m29050c(str);
    }

    public void setOaid(String str) {
        this.f24652a.m29051d(str);
    }
}
