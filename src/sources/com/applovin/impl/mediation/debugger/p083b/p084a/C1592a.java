package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.a */
/* loaded from: classes.dex */
public class C1592a implements Comparable<C1592a> {
    private final C1593b aop;
    private final List<C1593b> aoq;

    /* renamed from: do */
    private final String f5596do;
    private final MaxAdFormat format;
    private final String name;

    public C1592a(JSONObject jSONObject, Map<String, C1601b> map, C1760n c1760n) {
        this.f5596do = JsonUtils.getString(jSONObject, "name", "");
        this.name = JsonUtils.getString(jSONObject, "display_name", "");
        this.format = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, IjkMediaMeta.IJKM_KEY_FORMAT, null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "waterfalls", new JSONArray());
        this.aoq = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                this.aoq.add(new C1593b(jSONObject2, map, this.format, c1760n));
            }
        }
        this.aop = this.aoq.isEmpty() ? null : this.aoq.get(0);
    }

    /* renamed from: mQ */
    public String m7782mQ() {
        return this.f5596do;
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: tG */
    public String m7783tG() {
        MaxAdFormat maxAdFormat = this.format;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    public MaxAdFormat getFormat() {
        return this.format;
    }

    /* renamed from: uG */
    public C1593b m7784uG() {
        return this.aop;
    }

    /* renamed from: uH */
    public List<C1593b> m7785uH() {
        return this.aoq;
    }

    /* renamed from: uI */
    public String m7786uI() {
        return "\n---------- " + this.name + " ----------\nIdentifier - " + this.f5596do + "\nFormat     - " + m7783tG();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1592a c1592a) {
        return this.name.compareToIgnoreCase(c1592a.name);
    }
}
