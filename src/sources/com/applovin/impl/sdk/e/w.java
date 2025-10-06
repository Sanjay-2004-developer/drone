package com.applovin.impl.sdk.e;

import android.text.TextUtils;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class w<T> extends d implements b.d<T> {
    private final com.applovin.impl.sdk.network.c<T> aHl;
    protected b.a aHv;
    private q.b aUY;
    private com.applovin.impl.sdk.c.b<String> aUZ;
    private com.applovin.impl.sdk.c.b<String> aVa;
    private final b.d<T> apS;

    public abstract void a(int i2, String str, T t);

    public abstract void d(T t, int i2);

    public w(com.applovin.impl.sdk.network.c<T> cVar, com.applovin.impl.sdk.n nVar) {
        this(cVar, nVar, false);
    }

    public w(com.applovin.impl.sdk.network.c<T> cVar, final com.applovin.impl.sdk.n nVar, boolean z) {
        super("TaskRepeatRequest", nVar, z);
        this.aUY = q.b.BACKGROUND;
        this.aUZ = null;
        this.aVa = null;
        if (cVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        dq(cVar.zL());
        this.aHl = cVar;
        this.aHv = new b.a();
        this.apS = new b.d<T>() { // from class: com.applovin.impl.sdk.e.w.1
            @Override // com.applovin.impl.sdk.network.b.d
            public void d(T t, int i2) {
                w.this.aHl.gD(0);
                w.this.d(t, i2);
            }

            @Override // com.applovin.impl.sdk.network.b.d
            public void a(int i2, String str, T t) {
                long millis;
                boolean z2 = false;
                boolean z3 = i2 < 200 || i2 >= 500;
                boolean z4 = i2 == 429;
                if (((i2 != -1009) || w.this.aHl.Ib()) && (z3 || z4 || w.this.aHl.Ia())) {
                    String HT = w.this.aHl.HT();
                    if (w.this.aHl.HV() <= 0) {
                        if (HT != null && HT.equals(w.this.aHl.zL())) {
                            w wVar = w.this;
                            wVar.g(wVar.aVa);
                        } else {
                            w wVar2 = w.this;
                            wVar2.g(wVar2.aUZ);
                        }
                        w.this.a(i2, str, t);
                        return;
                    }
                    com.applovin.impl.sdk.x xVar = w.this.logger;
                    if (com.applovin.impl.sdk.x.Fn()) {
                        w.this.logger.h(w.this.tag, "Unable to send request due to server failure (code " + i2 + "). " + w.this.aHl.HV() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(w.this.aHl.HY()) + " seconds...");
                    }
                    int HV = w.this.aHl.HV() - 1;
                    w.this.aHl.gD(HV);
                    if ((((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aKI)).booleanValue() && w.this.aHl.zL().endsWith("4.0/ad")) || HV == 0) {
                        w wVar3 = w.this;
                        wVar3.g(wVar3.aUZ);
                        if (StringUtils.isValidString(HT) && HT.length() >= 4) {
                            com.applovin.impl.sdk.x xVar2 = w.this.logger;
                            if (com.applovin.impl.sdk.x.Fn()) {
                                w.this.logger.g(w.this.tag, "Switching to backup endpoint " + HT);
                            }
                            w.this.aHl.cU(HT);
                            z2 = true;
                        }
                    }
                    if (((Boolean) nVar.a(com.applovin.impl.sdk.c.b.aNZ)).booleanValue() && z2) {
                        millis = 0;
                    } else {
                        millis = w.this.aHl.HZ() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, w.this.aHl.HW())) : w.this.aHl.HY();
                    }
                    q BO = nVar.BO();
                    w wVar4 = w.this;
                    BO.a(wVar4, wVar4.aUY, millis);
                    return;
                }
                w.this.a(i2, str, t);
            }
        };
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.network.b BQ = getSdk().BQ();
        if (getSdk().Bp() || getSdk().isEnabled()) {
            if (StringUtils.isValidString(this.aHl.zL()) && this.aHl.zL().length() >= 4) {
                if (TextUtils.isEmpty(this.aHl.HQ())) {
                    this.aHl.cV(this.aHl.vS() != null ? "POST" : "GET");
                }
                BQ.a(this.aHl, this.aHv, this.apS);
                return;
            } else {
                com.applovin.impl.sdk.x xVar = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.i(this.tag, "Task has an invalid or null request endpoint.");
                }
                a(AppLovinErrorCodes.INVALID_URL, null, null);
                return;
            }
        }
        com.applovin.impl.sdk.x.H("AppLovinSdk", "AppLovin SDK is disabled");
        a(-22, null, null);
    }

    public void a(q.b bVar) {
        this.aUY = bVar;
    }

    public void e(com.applovin.impl.sdk.c.b<String> bVar) {
        this.aUZ = bVar;
    }

    public void f(com.applovin.impl.sdk.c.b<String> bVar) {
        this.aVa = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <ST> void g(com.applovin.impl.sdk.c.b<ST> bVar) {
        if (bVar != null) {
            getSdk().BP().a((com.applovin.impl.sdk.c.b<?>) bVar, (Object) bVar.JD());
        }
    }
}
