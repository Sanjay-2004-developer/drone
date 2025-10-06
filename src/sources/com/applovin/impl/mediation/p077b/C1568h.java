package com.applovin.impl.mediation.p077b;

import com.applovin.impl.sdk.C1760n;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.h */
/* loaded from: classes.dex */
public class C1568h extends C1566f {
    public C1568h(Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        super(map, jSONObject, jSONObject2, c1760n);
    }

    /* renamed from: yK */
    public boolean m7499yK() {
        return m7473b("only_collect_signal_when_initialized", (Boolean) false).booleanValue();
    }

    /* renamed from: yL */
    public boolean m7500yL() {
        return m7473b("use_cached_adapter", (Boolean) true).booleanValue();
    }

    @Override // com.applovin.impl.mediation.p077b.C1566f
    public String toString() {
        return "SignalProviderSpec{adObject=" + m7491yz() + AbstractJsonLexerKt.END_OBJ;
    }
}
