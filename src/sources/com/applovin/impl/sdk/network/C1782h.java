package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.h */
/* loaded from: classes.dex */
public class C1782h {
    private String aHC;
    private Map<String, String> aHD;
    private C1807p.a aHO;
    private String aIo;
    private String aIp;
    private Map<String, Object> aIq;
    private boolean aIr;
    private boolean aIs;
    private boolean aIt;
    private boolean aIu;
    private String aIv;
    private int aIw;
    private String ajW;
    private Map<String, String> awy;

    /* renamed from: IE */
    public boolean m9345IE() {
        return this.aIt;
    }

    C1782h(JSONObject jSONObject, C1760n c1760n) throws Exception {
        Map<String, String> hashMap;
        Map<String, String> hashMap2;
        Map<String, Object> hashMap3;
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, "httpMethod", "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i2 = jSONObject.getInt("attemptNumber");
        if (JsonUtils.valueExists(jSONObject, "parameters")) {
            hashMap = Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("parameters")));
        } else {
            hashMap = new HashMap<>();
        }
        if (JsonUtils.valueExists(jSONObject, "httpHeaders")) {
            hashMap2 = Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders")));
        } else {
            hashMap2 = new HashMap<>();
        }
        if (JsonUtils.valueExists(jSONObject, "requestBody")) {
            hashMap3 = Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody")));
        } else {
            hashMap3 = new HashMap<>();
        }
        this.ajW = string;
        this.aHC = string3;
        this.aIv = string2;
        this.aIo = string4;
        this.aIp = string5;
        this.aHD = hashMap;
        this.awy = hashMap2;
        this.aIq = hashMap3;
        this.aHO = C1807p.a.m9843gW(jSONObject.optInt("encodingType", C1807p.a.DEFAULT.getValue()));
        this.aIr = jSONObject.optBoolean("isEncodingEnabled", false);
        this.aIs = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.aIt = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.aIu = jSONObject.optBoolean("shouldFireInWebView", false);
        this.aIw = i2;
    }

    private C1782h(a aVar) {
        this.ajW = UUID.randomUUID().toString();
        this.aHC = aVar.aHC;
        this.aIo = aVar.aIo;
        this.aIp = aVar.aIp;
        this.aHD = aVar.aHD;
        this.awy = aVar.awy;
        this.aIq = aVar.aIq;
        this.aHO = aVar.aHO;
        this.aIr = aVar.aIr;
        this.aIs = aVar.aIs;
        this.aIt = aVar.aIt;
        this.aIu = aVar.aIu;
        this.aIv = aVar.aIv;
        this.aIw = 0;
    }

    /* renamed from: HQ */
    String m9339HQ() {
        return this.aHC;
    }

    /* renamed from: Iu */
    String m9349Iu() {
        return this.aIo;
    }

    /* renamed from: Iv */
    String m9350Iv() {
        return this.aIp;
    }

    /* renamed from: HR */
    Map<String, String> m9340HR() {
        return this.aHD;
    }

    /* renamed from: HS */
    Map<String, String> m9341HS() {
        return this.awy;
    }

    /* renamed from: Iw */
    Map<String, Object> m9351Iw() {
        return this.aIq;
    }

    /* renamed from: Id */
    C1807p.a m9347Id() {
        return this.aHO;
    }

    /* renamed from: Ic */
    boolean m9346Ic() {
        return this.aIr;
    }

    /* renamed from: If */
    boolean m9348If() {
        return this.aIs;
    }

    /* renamed from: Ix */
    boolean m9352Ix() {
        return this.aIu;
    }

    /* renamed from: Iy */
    String m9353Iy() {
        return this.aIv;
    }

    /* renamed from: Iz */
    int m9354Iz() {
        return this.aIw;
    }

    /* renamed from: IA */
    void m9342IA() {
        this.aIw++;
    }

    /* renamed from: IB */
    void m9343IB() {
        Map<String, String> map = CollectionUtils.map(this.aHD);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.aHD = map;
    }

    /* renamed from: IC */
    JSONObject m9344IC() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.ajW);
        jSONObject.put("communicatorRequestId", this.aIv);
        jSONObject.put("httpMethod", this.aHC);
        jSONObject.put("targetUrl", this.aIo);
        jSONObject.put("backupUrl", this.aIp);
        jSONObject.put("encodingType", this.aHO);
        jSONObject.put("isEncodingEnabled", this.aIr);
        jSONObject.put("gzipBodyEncoding", this.aIs);
        jSONObject.put("isAllowedPreInitEvent", this.aIt);
        jSONObject.put("attemptNumber", this.aIw);
        if (this.aHD != null) {
            jSONObject.put("parameters", new JSONObject(this.aHD));
        }
        if (this.awy != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.awy));
        }
        if (this.aIq != null) {
            jSONObject.put("requestBody", new JSONObject(this.aIq));
        }
        return jSONObject;
    }

    public String toString() {
        return "PostbackRequest{uniqueId='" + this.ajW + "', communicatorRequestId='" + this.aIv + "', httpMethod='" + this.aHC + "', targetUrl='" + this.aIo + "', backupUrl='" + this.aIp + "', attemptNumber=" + this.aIw + ", isEncodingEnabled=" + this.aIr + ", isGzipBodyEncoding=" + this.aIs + ", isAllowedPreInitEvent=" + this.aIt + ", shouldFireInWebView=" + this.aIu + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.ajW.equals(((C1782h) obj).ajW);
    }

    public int hashCode() {
        return this.ajW.hashCode();
    }

    /* renamed from: ID */
    public static a m9338ID() {
        return new a();
    }

    /* renamed from: com.applovin.impl.sdk.network.h$a */
    public static class a {
        private String aHC;
        private Map<String, String> aHD;
        private C1807p.a aHO;
        private String aIo;
        private String aIp;
        private Map<String, Object> aIq;
        private boolean aIr;
        private boolean aIs;
        private boolean aIt;
        private boolean aIu;
        private String aIv;
        private Map<String, String> awy;

        /* renamed from: db */
        public a m9373db(String str) {
            this.aIv = str;
            return this;
        }

        /* renamed from: dc */
        public a m9374dc(String str) {
            this.aHC = str;
            return this;
        }

        /* renamed from: dd */
        public a m9375dd(String str) {
            this.aIo = str;
            return this;
        }

        /* renamed from: de */
        public a m9376de(String str) {
            this.aIp = str;
            return this;
        }

        /* renamed from: n */
        public a m9377n(Map<String, String> map) {
            this.aHD = map;
            return this;
        }

        /* renamed from: o */
        public a m9378o(Map<String, String> map) {
            this.awy = map;
            return this;
        }

        /* renamed from: p */
        public a m9379p(Map<String, Object> map) {
            this.aIq = map;
            return this;
        }

        /* renamed from: b */
        public a m9372b(C1807p.a aVar) {
            this.aHO = aVar;
            return this;
        }

        /* renamed from: aV */
        public a m9368aV(boolean z) {
            this.aIr = z;
            return this;
        }

        /* renamed from: aW */
        public a m9369aW(boolean z) {
            this.aIs = z;
            return this;
        }

        /* renamed from: aX */
        public a m9370aX(boolean z) {
            this.aIt = z;
            return this;
        }

        /* renamed from: aY */
        public a m9371aY(boolean z) {
            this.aIu = z;
            return this;
        }

        /* renamed from: IF */
        public C1782h m9367IF() {
            return new C1782h(this);
        }
    }
}
