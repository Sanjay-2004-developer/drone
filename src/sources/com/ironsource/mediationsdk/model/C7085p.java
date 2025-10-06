package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.model.p */
/* loaded from: classes3.dex */
public class C7085p {

    /* renamed from: e */
    private static final int f16267e = 0;

    /* renamed from: f */
    private static final String f16268f = "adapterName";

    /* renamed from: a */
    private ArrayList<C7086q> f16269a = new ArrayList<>();

    /* renamed from: b */
    private C7086q f16270b;

    /* renamed from: c */
    private C7074e f16271c;

    /* renamed from: d */
    private JSONObject f16272d;

    public C7085p(C7074e c7074e) {
        this.f16271c = c7074e;
    }

    /* renamed from: a */
    public C7086q m22053a() {
        Iterator<C7086q> it = this.f16269a.iterator();
        while (it.hasNext()) {
            C7086q next = it.next();
            if (next.getIsDefault()) {
                return next;
            }
        }
        return this.f16270b;
    }

    /* renamed from: a */
    public C7086q m22054a(String str) {
        Iterator<C7086q> it = this.f16269a.iterator();
        while (it.hasNext()) {
            C7086q next = it.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m22055a(C7086q c7086q) {
        if (c7086q != null) {
            this.f16269a.add(c7086q);
            if (this.f16270b == null || c7086q.isPlacementId(0)) {
                this.f16270b = c7086q;
            }
        }
    }

    /* renamed from: a */
    public void m22056a(JSONObject jSONObject) {
        this.f16272d = jSONObject;
    }

    /* renamed from: b */
    public String m22057b() {
        JSONObject jSONObject = this.f16272d;
        return (jSONObject == null || TextUtils.isEmpty(jSONObject.optString(f16268f))) ? IronSourceConstants.SUPERSONIC_CONFIG_NAME : this.f16272d.optString(f16268f);
    }

    /* renamed from: c */
    public C7074e m22058c() {
        return this.f16271c;
    }
}
