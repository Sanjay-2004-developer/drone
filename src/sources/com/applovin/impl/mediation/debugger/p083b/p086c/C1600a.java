package com.applovin.impl.mediation.debugger.p083b.p086c;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.c.a */
/* loaded from: classes.dex */
public class C1600a {
    private final String aoS;
    private final boolean aoT;
    private final String name;

    C1600a(JSONObject jSONObject, C1760n c1760n) {
        this.name = JsonUtils.getString(jSONObject, "name", "");
        this.aoS = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.aoT = AbstractC1812u.m9886M(list);
        } else {
            this.aoT = AbstractC1812u.m9959dE(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: vj */
    public String m7819vj() {
        return this.aoS;
    }

    /* renamed from: vk */
    public boolean m7820vk() {
        return this.aoT;
    }

    /* renamed from: a */
    public static boolean m7818a(String str, String str2, String str3) {
        if (str == null) {
            return true;
        }
        if (str2 == null || AbstractC1812u.m9885M(str2, str) != 1) {
            return str3 == null || AbstractC1812u.m9885M(str3, str) != -1;
        }
        return false;
    }
}
