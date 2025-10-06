package com.applovin.impl.sdk.p105e;

import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.y */
/* loaded from: classes.dex */
public abstract class AbstractC1750y extends AbstractC1723aa {
    /* renamed from: y */
    protected abstract void mo7744y(JSONObject jSONObject);

    /* renamed from: yh */
    protected abstract C1706c mo7745yh();

    /* renamed from: zM */
    protected abstract void mo7747zM();

    protected AbstractC1750y(String str, C1760n c1760n) {
        super(str, c1760n);
    }

    @Override // java.lang.Runnable
    public void run() {
        C1706c mo7745yh = mo7745yh();
        if (mo7745yh != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Reporting pending reward: " + mo7745yh + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            m8807a(m8959c(mo7745yh), new C1776b.d<JSONObject>() { // from class: com.applovin.impl.sdk.e.y.1
                @Override // com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7545d(JSONObject jSONObject, int i2) {
                    AbstractC1750y.this.mo7744y(jSONObject);
                }

                @Override // com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7542a(int i2, String str, JSONObject jSONObject) {
                    AbstractC1750y.this.mo7742gu(i2);
                }
            });
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Pending reward not found");
        }
        mo7747zM();
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: KN */
    protected int mo8805KN() {
        return ((Integer) this.sdk.m9165a(C1709b.aMg)).intValue();
    }

    /* renamed from: c */
    private JSONObject m8959c(C1706c c1706c) {
        JSONObject KO = m8806KO();
        JsonUtils.putString(KO, "result", c1706c.m8697JC());
        Map<String, String> m8696JB = c1706c.m8696JB();
        if (m8696JB != null) {
            JsonUtils.putJSONObject(KO, "params", new JSONObject(m8696JB));
        }
        return KO;
    }
}
