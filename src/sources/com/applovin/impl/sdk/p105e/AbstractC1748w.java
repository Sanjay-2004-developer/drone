package com.applovin.impl.sdk.p105e;

import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.e.w */
/* loaded from: classes.dex */
public abstract class AbstractC1748w<T> extends AbstractRunnableC1729d implements C1776b.d<T> {
    private final C1777c<T> aHl;
    protected C1776b.a aHv;
    private C1742q.b aUY;
    private C1709b<String> aUZ;
    private C1709b<String> aVa;
    private final C1776b.d<T> apS;

    /* renamed from: a */
    public abstract void mo7542a(int i2, String str, T t);

    /* renamed from: d */
    public abstract void mo7545d(T t, int i2);

    public AbstractC1748w(C1777c<T> c1777c, C1760n c1760n) {
        this(c1777c, c1760n, false);
    }

    public AbstractC1748w(C1777c<T> c1777c, final C1760n c1760n, boolean z) {
        super("TaskRepeatRequest", c1760n, z);
        this.aUY = C1742q.b.BACKGROUND;
        this.aUZ = null;
        this.aVa = null;
        if (c1777c == null) {
            throw new IllegalArgumentException("No request specified");
        }
        m8833dq(c1777c.m9248zL());
        this.aHl = c1777c;
        this.aHv = new C1776b.a();
        this.apS = new C1776b.d<T>() { // from class: com.applovin.impl.sdk.e.w.1
            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: d */
            public void mo7545d(T t, int i2) {
                AbstractC1748w.this.aHl.m9246gD(0);
                AbstractC1748w.this.mo7545d(t, i2);
            }

            @Override // com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a */
            public void mo7542a(int i2, String str, T t) {
                long millis;
                boolean z2 = false;
                boolean z3 = i2 < 200 || i2 >= 500;
                boolean z4 = i2 == 429;
                if (((i2 != -1009) || AbstractC1748w.this.aHl.m9239Ib()) && (z3 || z4 || AbstractC1748w.this.aHl.m9238Ia())) {
                    String m9231HT = AbstractC1748w.this.aHl.m9231HT();
                    if (AbstractC1748w.this.aHl.m9233HV() <= 0) {
                        if (m9231HT != null && m9231HT.equals(AbstractC1748w.this.aHl.m9248zL())) {
                            AbstractC1748w abstractC1748w = AbstractC1748w.this;
                            abstractC1748w.m8955g(abstractC1748w.aVa);
                        } else {
                            AbstractC1748w abstractC1748w2 = AbstractC1748w.this;
                            abstractC1748w2.m8955g(abstractC1748w2.aUZ);
                        }
                        AbstractC1748w.this.mo7542a(i2, str, t);
                        return;
                    }
                    C1820x c1820x = AbstractC1748w.this.logger;
                    if (C1820x.m10022Fn()) {
                        AbstractC1748w.this.logger.m10035h(AbstractC1748w.this.tag, "Unable to send request due to server failure (code " + i2 + "). " + AbstractC1748w.this.aHl.m9233HV() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(AbstractC1748w.this.aHl.m9236HY()) + " seconds...");
                    }
                    int m9233HV = AbstractC1748w.this.aHl.m9233HV() - 1;
                    AbstractC1748w.this.aHl.m9246gD(m9233HV);
                    if ((((Boolean) c1760n.m9165a(C1709b.aKI)).booleanValue() && AbstractC1748w.this.aHl.m9248zL().endsWith("4.0/ad")) || m9233HV == 0) {
                        AbstractC1748w abstractC1748w3 = AbstractC1748w.this;
                        abstractC1748w3.m8955g(abstractC1748w3.aUZ);
                        if (StringUtils.isValidString(m9231HT) && m9231HT.length() >= 4) {
                            C1820x c1820x2 = AbstractC1748w.this.logger;
                            if (C1820x.m10022Fn()) {
                                AbstractC1748w.this.logger.m10034g(AbstractC1748w.this.tag, "Switching to backup endpoint " + m9231HT);
                            }
                            AbstractC1748w.this.aHl.m9244cU(m9231HT);
                            z2 = true;
                        }
                    }
                    if (((Boolean) c1760n.m9165a(C1709b.aNZ)).booleanValue() && z2) {
                        millis = 0;
                    } else {
                        millis = AbstractC1748w.this.aHl.m9237HZ() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, AbstractC1748w.this.aHl.m9234HW())) : AbstractC1748w.this.aHl.m9236HY();
                    }
                    C1742q m9106BO = c1760n.m9106BO();
                    AbstractC1748w abstractC1748w4 = AbstractC1748w.this;
                    m9106BO.m8930a(abstractC1748w4, abstractC1748w4.aUY, millis);
                    return;
                }
                AbstractC1748w.this.mo7542a(i2, str, t);
            }
        };
    }

    @Override // java.lang.Runnable
    public void run() {
        C1776b m9108BQ = getSdk().m9108BQ();
        if (getSdk().m9119Bp() || getSdk().isEnabled()) {
            if (StringUtils.isValidString(this.aHl.m9248zL()) && this.aHl.m9248zL().length() >= 4) {
                if (TextUtils.isEmpty(this.aHl.m9228HQ())) {
                    this.aHl.m9245cV(this.aHl.m9247vS() != null ? "POST" : "GET");
                }
                m9108BQ.m9216a(this.aHl, this.aHv, this.apS);
                return;
            } else {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Task has an invalid or null request endpoint.");
                }
                mo7542a(AppLovinErrorCodes.INVALID_URL, null, null);
                return;
            }
        }
        C1820x.m10024H("AppLovinSdk", "AppLovin SDK is disabled");
        mo7542a(-22, null, null);
    }

    /* renamed from: a */
    public void m8956a(C1742q.b bVar) {
        this.aUY = bVar;
    }

    /* renamed from: e */
    public void m8957e(C1709b<String> c1709b) {
        this.aUZ = c1709b;
    }

    /* renamed from: f */
    public void m8958f(C1709b<String> c1709b) {
        this.aVa = c1709b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public <ST> void m8955g(C1709b<ST> c1709b) {
        if (c1709b != null) {
            getSdk().m9107BP().m8716a((C1709b<?>) c1709b, (Object) c1709b.m8706JD());
        }
    }
}
