package com.applovin.impl.sdk.p101ad;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.ad.c */
/* loaded from: classes.dex */
public class C1692c {

    /* renamed from: do */
    private final String f5611do;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.ad.c$a */
    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");

        private final String mTag;

        a(String str) {
            this.mTag = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mTag;
        }
    }

    public C1692c(String str, C1760n c1760n) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f5611do = str;
        this.sdk = c1760n;
    }

    /* renamed from: mQ */
    public String m8523mQ() {
        return this.f5611do;
    }

    /* renamed from: FP */
    public a m8520FP() {
        if (m8519d(C1709b.aLA) != null) {
            return a.REGULAR;
        }
        if (m8519d(C1709b.aLB) != null) {
            return a.AD_RESPONSE_JSON;
        }
        return a.UNSPECIFIED;
    }

    /* renamed from: FQ */
    public String m8521FQ() {
        String m8519d = m8519d(C1709b.aLA);
        if (!TextUtils.isEmpty(m8519d)) {
            return m8519d;
        }
        String m8519d2 = m8519d(C1709b.aLB);
        if (TextUtils.isEmpty(m8519d2)) {
            return null;
        }
        return m8519d2;
    }

    /* renamed from: FR */
    public JSONObject m8522FR() {
        if (m8520FP() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f5611do.substring(m8521FQ().length()), 0), C7963C.UTF8_NAME));
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e2) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10032c("AdToken", "Unable to decode token '" + this.f5611do + "' into JSON", e2);
                }
                this.sdk.m9156Cs().m9562d("AdToken", "decodeFullAdResponseStr", e2);
                return null;
            }
        } catch (UnsupportedEncodingException e3) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("AdToken", "Unable to process ad response from token '" + this.f5611do + "'", e3);
            }
            this.sdk.m9156Cs().m9562d("AdToken", "decodeFullAdResponse", e3);
            return null;
        }
    }

    /* renamed from: d */
    private String m8519d(C1709b<String> c1709b) {
        for (String str : this.sdk.m9178b(c1709b)) {
            if (this.f5611do.startsWith(str)) {
                return str;
            }
        }
        return null;
    }

    public String toString() {
        return "AdToken{id=" + StringUtils.prefixToIndex(32, this.f5611do) + ", type=" + m8520FP() + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1692c)) {
            return false;
        }
        String str = this.f5611do;
        String str2 = ((C1692c) obj).f5611do;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f5611do;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
