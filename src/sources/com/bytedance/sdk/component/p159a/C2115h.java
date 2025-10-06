package com.bytedance.sdk.component.p159a;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DataConverterActual.java */
/* renamed from: com.bytedance.sdk.component.a.h */
/* loaded from: classes2.dex */
class C2115h {

    /* renamed from: a */
    private InterfaceC2119l f6834a;

    /* renamed from: a */
    static C2115h m11119a(InterfaceC2119l interfaceC2119l) {
        return new C2115h(interfaceC2119l);
    }

    private C2115h(InterfaceC2119l interfaceC2119l) {
        this.f6834a = interfaceC2119l;
    }

    /* renamed from: a */
    <T> T m11121a(String str, Type type) throws JSONException {
        m11120a(str);
        if (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) new JSONObject(str);
        }
        return (T) this.f6834a.mo11144a(str, type);
    }

    /* renamed from: a */
    <T> String m11122a(T t) {
        String obj;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            obj = t.toString();
        } else {
            obj = this.f6834a.mo11145a(t);
        }
        m11120a(obj);
        return obj;
    }

    /* renamed from: a */
    private static void m11120a(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        C2116i.m11123a(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n " + str));
    }
}
