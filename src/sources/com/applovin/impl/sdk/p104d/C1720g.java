package com.applovin.impl.sdk.p104d;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.d.g */
/* loaded from: classes.dex */
public class C1720g {
    private final Map<String, Long> aTm = new HashMap();
    private final C1760n sdk;

    public C1720g(C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.sdk = c1760n;
    }

    /* renamed from: a */
    public long m8783a(C1719f c1719f) {
        return m8784a(c1719f, 1L);
    }

    /* renamed from: a */
    long m8784a(C1719f c1719f, long j2) {
        long longValue;
        synchronized (this.aTm) {
            Long l2 = this.aTm.get(c1719f.getName());
            if (l2 == null) {
                l2 = 0L;
            }
            longValue = l2.longValue() + j2;
            this.aTm.put(c1719f.getName(), Long.valueOf(longValue));
        }
        m8777Ka();
        return longValue;
    }

    /* renamed from: b */
    public long m8785b(C1719f c1719f) {
        long longValue;
        synchronized (this.aTm) {
            Long l2 = this.aTm.get(c1719f.getName());
            if (l2 == null) {
                l2 = 0L;
            }
            longValue = l2.longValue();
        }
        return longValue;
    }

    /* renamed from: b */
    public void m8786b(C1719f c1719f, long j2) {
        synchronized (this.aTm) {
            this.aTm.put(c1719f.getName(), Long.valueOf(j2));
        }
        m8777Ka();
    }

    /* renamed from: JW */
    public void m8779JW() {
        synchronized (this.aTm) {
            this.aTm.clear();
        }
        m8777Ka();
    }

    /* renamed from: c */
    public void m8787c(C1719f c1719f) {
        synchronized (this.aTm) {
            this.aTm.remove(c1719f.getName());
        }
        m8777Ka();
    }

    /* renamed from: JX */
    public void m8780JX() {
        synchronized (this.aTm) {
            Iterator<C1719f> it = C1719f.m8774JV().iterator();
            while (it.hasNext()) {
                this.aTm.remove(it.next().getName());
            }
            m8777Ka();
        }
    }

    /* renamed from: JY */
    public JSONObject m8781JY() {
        JSONObject jSONObject;
        synchronized (this.aTm) {
            jSONObject = new JSONObject();
            for (Map.Entry<String, Long> entry : this.aTm.entrySet()) {
                JsonUtils.putLong(jSONObject, entry.getKey(), entry.getValue().longValue());
            }
        }
        return jSONObject;
    }

    /* renamed from: JZ */
    public void m8782JZ() {
        try {
            JSONObject jSONObject = new JSONObject((String) this.sdk.m9176b((C1711d<C1711d<String>>) C1711d.aRD, (C1711d<String>) JsonUtils.EMPTY_JSON));
            synchronized (this.aTm) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    try {
                        String next = keys.next();
                        this.aTm.put(next, Long.valueOf(jSONObject.getLong(next)));
                    } catch (JSONException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("GlobalStatsManager", "Unable to load stats", th);
            }
        }
    }

    /* renamed from: Ka */
    private void m8777Ka() {
        this.sdk.m9106BO().m8934h(new Runnable() { // from class: com.applovin.impl.sdk.d.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1720g.this.m8778Kb();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kb */
    public /* synthetic */ void m8778Kb() {
        try {
            this.sdk.m9169a((C1711d<C1711d<String>>) C1711d.aRD, (C1711d<String>) m8781JY().toString());
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("GlobalStatsManager", "Unable to save stats", th);
            }
        }
    }
}
