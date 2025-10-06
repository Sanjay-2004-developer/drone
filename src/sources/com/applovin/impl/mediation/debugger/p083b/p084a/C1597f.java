package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.f */
/* loaded from: classes.dex */
public class C1597f {
    private final String aoD;
    private final String aoE;
    private final String aoF;
    private final String aoG;
    private final List<String> aoH;
    private final List<String> aoI;

    /* renamed from: uV */
    public String m7803uV() {
        return this.aoD;
    }

    /* renamed from: uW */
    public String m7804uW() {
        return this.aoE;
    }

    /* renamed from: uX */
    public String m7805uX() {
        return this.aoF;
    }

    /* renamed from: uY */
    public String m7806uY() {
        return this.aoG;
    }

    /* renamed from: uZ */
    public List<String> m7807uZ() {
        return this.aoH;
    }

    public List<String> getKeywords() {
        return this.aoI;
    }

    public C1597f(JSONObject jSONObject) {
        this.aoD = JsonUtils.getString(jSONObject, "user_type", "all");
        this.aoE = JsonUtils.getString(jSONObject, "device_type", "all");
        this.aoF = JsonUtils.getString(jSONObject, "min_age", null);
        this.aoG = JsonUtils.getString(jSONObject, "max_age", null);
        this.aoH = JsonUtils.getList(jSONObject, "gender", null);
        this.aoI = JsonUtils.getList(jSONObject, "keywords", null);
    }
}
