package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.C2528l;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ISettingsDataRepository.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.d */
/* loaded from: classes2.dex */
public interface InterfaceC2993d {

    /* renamed from: a */
    public static final b<JSONObject> f11886a = new b<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.d.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONObject mo16823b(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e2) {
                C2528l.m13483c("ISettingsDataRepository", "", e2);
                return null;
            }
        }
    };

    /* renamed from: b */
    public static final b<Set<String>> f11887b = new b<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.d.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<String> mo16823b(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    hashSet.add(jSONArray.getString(i2));
                }
            } catch (Exception e2) {
                C2528l.m13483c("ISettingsDataRepository", "", e2);
            }
            return hashSet;
        }
    };

    /* compiled from: ISettingsDataRepository.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.d$a */
    public interface a {
        /* renamed from: a */
        a mo16825a(String str);

        /* renamed from: a */
        a mo16826a(String str, float f2);

        /* renamed from: a */
        a mo16827a(String str, int i2);

        /* renamed from: a */
        a mo16828a(String str, long j2);

        /* renamed from: a */
        a mo16829a(String str, String str2);

        /* renamed from: a */
        a mo16830a(String str, boolean z);

        /* renamed from: a */
        void mo16831a();
    }

    /* compiled from: ISettingsDataRepository.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.d$b */
    public interface b<T> {
        /* renamed from: b */
        T mo16823b(String str);
    }

    /* renamed from: a */
    void mo16821a(JSONObject jSONObject);
}
