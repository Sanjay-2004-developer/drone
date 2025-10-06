package com.bytedance.sdk.openadsdk.tool;

import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MaterialMetaTools.java */
/* renamed from: com.bytedance.sdk.openadsdk.tool.a */
/* loaded from: classes2.dex */
public class C3156a {
    /* renamed from: a */
    public static String m18190a(List<FilterWord> list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            JSONObject m18192a = m18192a(it.next());
            if (m18192a != null) {
                jSONArray.put(m18192a);
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: a */
    public static List<FilterWord> m18191a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                FilterWord m18189a = m18189a(jSONArray.optJSONObject(i2));
                if (m18189a != null && m18189a.isValid()) {
                    arrayList.add(m18189a);
                }
            }
        } catch (JSONException e2) {
            C2528l.m13490e("MaterialMetaTools", e2.getMessage());
        }
        return arrayList;
    }

    /* renamed from: a */
    private static FilterWord m18189a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    FilterWord m18189a = m18189a(optJSONArray.optJSONObject(i2));
                    if (m18189a != null && m18189a.isValid()) {
                        filterWord.addOption(m18189a);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m18192a(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(m18192a(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
