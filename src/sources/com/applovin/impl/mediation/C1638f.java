package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.mediation.f */
/* loaded from: classes.dex */
public class C1638f {
    private final Map<String, C1639g> ama = Collections.synchronizedMap(new HashMap(16));
    private final Object amb = new Object();
    private final Map<String, Class<? extends MaxAdapter>> amc = new HashMap();
    private final Set<String> amd = new HashSet();
    private final Object ame = new Object();
    private final Set<a> amf = new HashSet();
    private final C1820x mLogger;
    private final C1760n mSdk;

    public C1638f(C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.mSdk = c1760n;
        this.mLogger = c1760n.m9105BN();
    }

    /* renamed from: tX */
    public Collection<String> m8124tX() {
        Set unmodifiableSet;
        synchronized (this.amb) {
            HashSet hashSet = new HashSet(this.amc.size());
            Iterator<Class<? extends MaxAdapter>> it = this.amc.values().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getName());
            }
            unmodifiableSet = Collections.unmodifiableSet(hashSet);
        }
        return unmodifiableSet;
    }

    /* renamed from: tY */
    public Collection<String> m8125tY() {
        Set unmodifiableSet;
        synchronized (this.amb) {
            unmodifiableSet = Collections.unmodifiableSet(this.amd);
        }
        return unmodifiableSet;
    }

    /* renamed from: tZ */
    public Collection<JSONObject> m8126tZ() {
        ArrayList arrayList;
        synchronized (this.ame) {
            arrayList = new ArrayList(this.amf.size());
            Iterator<a> it = this.amf.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m8127ua());
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    C1639g m8123c(C1566f c1566f) {
        return m8121a(c1566f, false);
    }

    /* renamed from: a */
    C1639g m8121a(C1566f c1566f, boolean z) {
        Class<? extends MaxAdapter> m8120bB;
        C1639g c1639g;
        if (c1566f == null) {
            throw new IllegalArgumentException("No adapter spec specified");
        }
        String m7484yA = c1566f.m7484yA();
        String m7482vt = c1566f.m7482vt();
        if (TextUtils.isEmpty(m7484yA)) {
            if (C1820x.m10022Fn()) {
                this.mLogger.m10036i("MediationAdapterManager", "No adapter name provided for " + m7482vt + ", not loading the adapter ");
            }
            return null;
        }
        if (TextUtils.isEmpty(m7482vt)) {
            if (C1820x.m10022Fn()) {
                this.mLogger.m10036i("MediationAdapterManager", "Unable to find default className for '" + m7484yA + "'");
            }
            return null;
        }
        if (z && (c1639g = this.ama.get(m7482vt)) != null) {
            return c1639g;
        }
        synchronized (this.amb) {
            if (!this.amd.contains(m7482vt)) {
                if (this.amc.containsKey(m7482vt)) {
                    m8120bB = this.amc.get(m7482vt);
                } else {
                    m8120bB = m8120bB(m7482vt);
                    if (m8120bB == null) {
                        this.amd.add(m7482vt);
                        return null;
                    }
                }
                C1639g m8119a = m8119a(c1566f, m8120bB, z);
                if (m8119a != null) {
                    if (C1820x.m10022Fn()) {
                        this.mLogger.m10033f("MediationAdapterManager", "Loaded " + m7484yA);
                    }
                    this.amc.put(m7482vt, m8120bB);
                    if (z) {
                        this.ama.put(c1566f.m7482vt(), m8119a);
                    }
                    return m8119a;
                }
                if (C1820x.m10022Fn()) {
                    this.mLogger.m10036i("MediationAdapterManager", "Failed to load " + m7484yA);
                }
                this.amd.add(m7482vt);
                return null;
            }
            if (C1820x.m10022Fn()) {
                this.mLogger.m10033f("MediationAdapterManager", "Not attempting to load " + m7484yA + " due to prior errors");
            }
            return null;
        }
    }

    /* renamed from: a */
    public void m8122a(String str, String str2, AbstractC1561a abstractC1561a) {
        synchronized (this.ame) {
            this.mSdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.mSdk.m9105BN().m10036i("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
            }
            this.amf.add(new a(str, str2, abstractC1561a, this.mSdk));
        }
    }

    /* renamed from: a */
    private C1639g m8119a(C1566f c1566f, Class<? extends MaxAdapter> cls, boolean z) {
        try {
            return new C1639g(c1566f, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.mSdk.getWrappingSdk()), z, this.mSdk);
        } catch (Throwable th) {
            C1820x.m10027e("MediationAdapterManager", "Failed to load adapter: " + c1566f, th);
            return null;
        }
    }

    /* renamed from: bB */
    private Class<? extends MaxAdapter> m8120bB(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            C1820x.m10024H("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: com.applovin.impl.mediation.f$a */
    private static class a {
        private final String amg;
        private final JSONObject amh;
        private final String className;
        private final MaxAdFormat format;

        a(String str, String str2, AbstractC1561a abstractC1561a, C1760n c1760n) {
            this.className = str;
            this.amg = str2;
            JSONObject jSONObject = new JSONObject();
            this.amh = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (abstractC1561a != null) {
                this.format = abstractC1561a.getFormat();
                JsonUtils.putString(jSONObject, IjkMediaMeta.IJKM_KEY_FORMAT, abstractC1561a.getFormat().getLabel());
            } else {
                this.format = null;
            }
        }

        /* renamed from: ua */
        JSONObject m8127ua() {
            return this.amh;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.className.equals(aVar.className) || !this.amg.equals(aVar.amg)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.format;
            MaxAdFormat maxAdFormat2 = aVar.format;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int hashCode = ((this.className.hashCode() * 31) + this.amg.hashCode()) * 31;
            MaxAdFormat maxAdFormat = this.format;
            return hashCode + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.className + "', operationTag='" + this.amg + "', format=" + this.format + AbstractJsonLexerKt.END_OBJ;
        }
    }
}
