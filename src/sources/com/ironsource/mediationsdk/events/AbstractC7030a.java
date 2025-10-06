package com.ironsource.mediationsdk.events;

import android.text.TextUtils;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.events.a */
/* loaded from: classes3.dex */
abstract class AbstractC7030a {

    /* renamed from: a */
    private final String f15660a = "eventId";

    /* renamed from: b */
    private final String f15661b = "timestamp";

    /* renamed from: c */
    private final String f15662c = "InterstitialEvents";

    /* renamed from: d */
    private final String f15663d = "events";

    /* renamed from: e */
    private final String f15664e = "events";

    /* renamed from: f */
    JSONObject f15665f;

    /* renamed from: g */
    int f15666g;

    /* renamed from: h */
    private String f15667h;

    AbstractC7030a() {
    }

    /* renamed from: a */
    private String m21402a(int i2) {
        return i2 != 2 ? "events" : "InterstitialEvents";
    }

    /* renamed from: a */
    protected abstract String mo21403a();

    /* renamed from: a */
    public abstract String mo21404a(ArrayList<C6924b> arrayList, JSONObject jSONObject);

    /* renamed from: a */
    String m21405a(JSONArray jSONArray) {
        try {
            if (this.f15665f != null) {
                JSONObject jSONObject = new JSONObject(this.f15665f.toString());
                jSONObject.put("timestamp", IronSourceUtils.getTimestamp());
                jSONObject.put(m21402a(this.f15666g), jSONArray);
                return jSONObject.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: a */
    JSONObject m21406a(C6924b c6924b) {
        try {
            JSONObject jSONObject = !TextUtils.isEmpty(c6924b.m20688a()) ? new JSONObject(c6924b.m20688a()) : new JSONObject();
            jSONObject.put("eventId", c6924b.m20692c());
            jSONObject.put("timestamp", c6924b.m20693d());
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    void m21407a(String str) {
        this.f15667h = str;
    }

    /* renamed from: b */
    String m21408b() {
        return TextUtils.isEmpty(this.f15667h) ? mo21403a() : this.f15667h;
    }

    /* renamed from: c */
    public abstract String mo21409c();
}
