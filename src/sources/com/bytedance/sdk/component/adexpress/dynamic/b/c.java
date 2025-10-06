package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicCreative.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f2656a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f2657b;

    public c(JSONObject jSONObject) {
        this.f2657b = jSONObject;
    }

    public Object a(String str) {
        if (this.f2656a.containsKey(str)) {
            return this.f2656a.get(str);
        }
        return null;
    }

    public boolean b(String str) {
        return this.f2656a.containsKey(str);
    }

    public void a() {
        Iterator<String> keys = this.f2657b.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = this.f2657b.opt(next);
            int i2 = 0;
            if (TextUtils.equals(IConstants.IMAGE, next)) {
                if (opt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) opt;
                        if (i2 < jSONArray.length()) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                            if (optJSONObject != null) {
                                Iterator<String> keys2 = optJSONObject.keys();
                                while (keys2.hasNext()) {
                                    String next2 = keys2.next();
                                    Object opt2 = optJSONObject.opt(next2);
                                    this.f2656a.put(next + "." + i2 + "." + next2, opt2);
                                }
                            }
                            i2++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (opt instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) opt);
                        Iterator<String> keys3 = jSONObject.keys();
                        while (keys3.hasNext()) {
                            String next3 = keys3.next();
                            Object opt3 = jSONObject.opt(next3);
                            if ((opt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i3 = 0; i3 < ((JSONArray) opt3).length(); i3++) {
                                    this.f2656a.put(next + "." + next3 + "." + i3, ((JSONArray) opt3).opt(i3));
                                }
                            } else {
                                this.f2656a.put(next + "." + next3, opt3);
                            }
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            } else if (!(opt instanceof JSONObject)) {
                this.f2656a.put(next, opt);
                if (opt instanceof String) {
                    this.f2656a.put(next, opt);
                }
            } else if (opt != null) {
                JSONObject jSONObject2 = (JSONObject) opt;
                Iterator<String> keys4 = jSONObject2.keys();
                while (keys4.hasNext()) {
                    String next4 = keys4.next();
                    Object opt4 = jSONObject2.opt(next4);
                    this.f2656a.put(next + "." + next4, opt4);
                }
            }
        }
    }
}
