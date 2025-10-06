package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final int OVREGION_TYPE_CN = 2;
    public static final int OVREGION_TYPE_SG = 0;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* renamed from: a */
    private String f24640a;

    /* renamed from: b */
    private final int f24641b;

    /* renamed from: c */
    private final int f24642c;

    /* renamed from: d */
    private final int f24643d;

    /* renamed from: e */
    private Map f24644e;

    /* renamed from: f */
    private String f24645f;

    /* renamed from: g */
    private String f24646g;

    public class Builder {

        /* renamed from: a */
        private String f24647a;

        /* renamed from: b */
        private int f24648b = -1;

        /* renamed from: c */
        private int f24649c = 0;

        /* renamed from: d */
        private int f24650d;

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.f24647a)) {
                return null;
            }
            int i2 = this.f24648b;
            if (i2 != 2 && i2 != 1 && i2 != 0) {
                return null;
            }
            int i3 = this.f24649c;
            if (i3 == 0 || i3 == 1) {
                return new PglSSConfig(this.f24647a, i2, i3, this.f24650d);
            }
            return null;
        }

        public Builder setAdsdkVersionCode(int i2) {
            this.f24650d = i2;
            return this;
        }

        public Builder setAppId(String str) {
            this.f24647a = str;
            return this;
        }

        public Builder setCollectMode(int i2) {
            this.f24649c = i2;
            return this;
        }

        public Builder setOVRegionType(int i2) {
            this.f24648b = i2;
            return this;
        }
    }

    private PglSSConfig(String str, int i2, int i3, int i4) {
        this.f24640a = str;
        this.f24641b = i2;
        this.f24642c = i3;
        this.f24643d = i4;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getAdSdkVersionCode() {
        return this.f24643d;
    }

    public String getAppId() {
        return this.f24640a;
    }

    public String getCnReportUrl() {
        return this.f24645f;
    }

    public String getCnTokenUrl() {
        return this.f24646g;
    }

    public int getCollectMode() {
        return this.f24642c;
    }

    public Map getCustomInfo() {
        return this.f24644e;
    }

    public int getOVRegionType() {
        return this.f24641b;
    }

    public void setCnReportUrl(String str) {
        this.f24645f = str;
    }

    public void setCnTokenUrl(String str) {
        this.f24646g = str;
    }

    public void setCustomInfo(Map map) {
        this.f24644e = map;
    }
}
