package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.sdk.s */
/* loaded from: classes.dex */
public class C1788s {
    private final Map<String, Object> aEQ;
    private final long aER;

    /* renamed from: do */
    private final String f5634do = UUID.randomUUID().toString();
    private final String name;

    public C1788s(String str, Map<String, String> map, Map<String, Object> map2) {
        this.name = str;
        HashMap hashMap = new HashMap();
        this.aEQ = hashMap;
        hashMap.putAll(map);
        hashMap.put("applovin_sdk_super_properties", map2);
        this.aER = System.currentTimeMillis();
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: EU */
    public Map<String, Object> m9565EU() {
        return this.aEQ;
    }

    /* renamed from: EV */
    public long m9566EV() {
        return this.aER;
    }

    /* renamed from: mQ */
    public String m9567mQ() {
        return this.f5634do;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1788s c1788s = (C1788s) obj;
        if (this.aER != c1788s.aER) {
            return false;
        }
        String str = this.name;
        if (str == null ? c1788s.name != null : !str.equals(c1788s.name)) {
            return false;
        }
        Map<String, Object> map = this.aEQ;
        if (map == null ? c1788s.aEQ != null : !map.equals(c1788s.aEQ)) {
            return false;
        }
        String str2 = this.f5634do;
        String str3 = c1788s.f5634do;
        if (str2 != null) {
            if (str2.equals(str3)) {
                return true;
            }
        } else if (str3 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, Object> map = this.aEQ;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        long j2 = this.aER;
        int i2 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.f5634do;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Event{name='" + this.name + "', id='" + this.f5634do + "', creationTimestampMillis=" + this.aER + ", parameters=" + this.aEQ + AbstractJsonLexerKt.END_OBJ;
    }
}
