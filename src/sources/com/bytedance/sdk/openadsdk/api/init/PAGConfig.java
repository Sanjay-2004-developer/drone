package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bytedance.sdk.component.p206f.p210d.C2497c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.core.C3008v;
import com.bytedance.sdk.openadsdk.utils.C3164ac;

/* loaded from: classes2.dex */
public final class PAGConfig implements InitConfig {

    /* renamed from: l */
    private static String f9244l;

    /* renamed from: a */
    private String f9245a;

    /* renamed from: b */
    private boolean f9246b;

    /* renamed from: c */
    private int f9247c;

    /* renamed from: d */
    private int f9248d = -1;

    /* renamed from: e */
    private int f9249e = -1;

    /* renamed from: f */
    private int f9250f = -1;

    /* renamed from: g */
    private int f9251g = 0;

    /* renamed from: h */
    private boolean f9252h;

    /* renamed from: i */
    private boolean f9253i;

    /* renamed from: j */
    private String f9254j;

    /* renamed from: k */
    private String f9255k;

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.f9255k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13974a(String str) {
        this.f9255k = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.f9245a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13980b(String str) {
        this.f9245a = str;
    }

    public boolean getDebugLog() {
        return this.f9246b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13975a(boolean z) {
        this.f9246b = z;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.f9247c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13970a(int i2) {
        this.f9247c = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13976b(int i2) {
        if (i2 < -1 || i2 > 1) {
            i2 = -1;
        }
        this.f9248d = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCoppa() {
        return this.f9248d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13982c(int i2) {
        if (i2 < -1 || i2 > 1) {
            i2 = -1;
        }
        this.f9249e = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.f9249e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m13988d(int i2) {
        if (i2 < -1 || i2 > 1) {
            i2 = -1;
        }
        this.f9250f = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCcpa() {
        return this.f9250f;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.f9251g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13990e(int i2) {
        this.f9251g = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return this.f9252h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13981b(boolean z) {
        this.f9252h = z;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.f9253i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13987c(boolean z) {
        this.f9253i = z;
        C1924c.m10527a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13986c(String str) {
        this.f9254j = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        if (TextUtils.isEmpty(this.f9254j)) {
            return f9244l;
        }
        return this.f9254j;
    }

    public static void setChildDirected(int i2) {
        if (C3164ac.m18321i("setCoppa")) {
            if (i2 < -1 || i2 > 1) {
                i2 = -1;
            }
            C3008v.m17001a().mo16989b(i2);
        }
    }

    public static int getChildDirected() {
        if (C3164ac.m18321i("getCoppa")) {
            return C3008v.m17001a().mo16988b();
        }
        return -1;
    }

    public static void setGDPRConsent(int i2) {
        C3164ac.m18321i("setGdpr");
        if (i2 < -1 || i2 > 1) {
            i2 = -1;
        }
        C3008v.m17001a().mo16992c(i2);
    }

    public static int getGDPRConsent() {
        if (!C3164ac.m18321i("getGdpr")) {
            return -1;
        }
        int mo16991c = C3008v.m17001a().mo16991c();
        if (mo16991c == 1) {
            return 0;
        }
        if (mo16991c == 0) {
            return 1;
        }
        return mo16991c;
    }

    public static void setDoNotSell(int i2) {
        if (C3164ac.m18321i("setCCPA")) {
            if (i2 < -1 || i2 > 1) {
                i2 = -1;
            }
            C3008v.m17001a().mo16994d(i2);
        }
    }

    public static int getDoNotSell() {
        if (C3164ac.m18321i("getCCPA")) {
            return C3008v.m17001a().mo16998f();
        }
        return -1;
    }

    public static void debugLog(boolean z) {
        if (C3008v.m17001a() != null) {
            if (z) {
                C3008v.m17001a().mo16996e(1);
                C3008v.m17001a().mo16983a();
                C1935c.m10687a();
            } else {
                C3008v.m17001a().mo16996e(0);
                C2497c.m13340a(C2497c.a.OFF);
                C2528l.m13480c();
                C1935c.m10693b();
            }
        }
    }

    public static void setAppIconId(int i2) {
        if (C3008v.m17001a() != null) {
            C3008v.m17001a().mo16999f(i2);
        }
    }

    public static void setUserData(String str) {
        if (C3008v.m17001a() != null) {
            C3008v.m17001a().mo16990b(str);
        }
    }

    public static void setPackageName(String str) {
        f9244l = str;
    }

    public static class Builder {

        /* renamed from: a */
        private String f9256a;

        /* renamed from: b */
        private boolean f9257b;

        /* renamed from: c */
        private int f9258c;

        /* renamed from: d */
        private int f9259d = -1;

        /* renamed from: e */
        private int f9260e = -1;

        /* renamed from: f */
        private int f9261f = -1;

        /* renamed from: g */
        private int f9262g = 0;

        /* renamed from: h */
        private boolean f9263h = true;

        /* renamed from: i */
        private boolean f9264i = false;

        /* renamed from: j */
        private String[] f9265j;

        /* renamed from: k */
        private String f9266k;

        /* renamed from: l */
        private String f9267l;

        public Builder setUserData(String str) {
            this.f9267l = str;
            return this;
        }

        public Builder appId(String str) {
            this.f9256a = str;
            return this;
        }

        public Builder debugLog(boolean z) {
            this.f9257b = z;
            return this;
        }

        public Builder appIcon(int i2) {
            this.f9258c = i2;
            return this;
        }

        public Builder setChildDirected(int i2) {
            this.f9259d = i2;
            return this;
        }

        public Builder setGDPRConsent(int i2) {
            this.f9260e = i2;
            return this;
        }

        public Builder setDoNotSell(int i2) {
            this.f9261f = i2;
            return this;
        }

        public Builder titleBarTheme(int i2) {
            this.f9262g = i2;
            return this;
        }

        public Builder useTextureView(boolean z) {
            this.f9263h = z;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.f9264i = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.f9265j = strArr;
            return this;
        }

        public Builder setPackageName(String str) {
            this.f9266k = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.m13980b(this.f9256a);
            pAGConfig.m13976b(this.f9259d);
            pAGConfig.m13970a(this.f9258c);
            pAGConfig.m13990e(this.f9262g);
            pAGConfig.m13981b(this.f9263h);
            pAGConfig.m13987c(this.f9264i);
            pAGConfig.m13982c(this.f9260e);
            pAGConfig.m13988d(this.f9261f);
            pAGConfig.m13975a(this.f9257b);
            pAGConfig.m13986c(this.f9266k);
            pAGConfig.m13974a(this.f9267l);
            return pAGConfig;
        }
    }
}
