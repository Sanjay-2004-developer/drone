package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.StringUtils;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7086q;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterfaceC7110e;
import com.ironsource.mediationsdk.sdk.InterfaceC7111f;
import com.ironsource.mediationsdk.sdk.InterfaceC7114i;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7301b;
import com.ironsource.services.InterfaceC7302c;
import com.ironsource.services.InterfaceC7303d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.q0 */
/* loaded from: classes3.dex */
class C7101q0 implements InterfaceC7110e, InterfaceC7111f {

    /* renamed from: a */
    private final String f16447a;

    /* renamed from: b */
    private InterfaceC7114i f16448b;

    /* renamed from: c */
    private InterfaceC7111f f16449c;

    /* renamed from: d */
    private IronSourceLoggerManager f16450d;

    /* renamed from: e */
    private AtomicBoolean f16451e;

    /* renamed from: f */
    private AtomicBoolean f16452f;

    /* renamed from: g */
    private C7152n f16453g;

    /* renamed from: h */
    private NetworkSettings f16454h;

    /* renamed from: i */
    private String f16455i;

    /* renamed from: j */
    private final InterfaceC7303d f16456j;

    /* renamed from: k */
    private final InterfaceC7303d.a f16457k;

    C7101q0() {
        this(C7304e.m23953e(), C7304e.m23952d());
    }

    C7101q0(InterfaceC7302c interfaceC7302c, InterfaceC7301b interfaceC7301b) {
        this.f16447a = getClass().getName();
        this.f16456j = interfaceC7302c.mo23948b();
        this.f16457k = interfaceC7301b.mo23947a();
        this.f16451e = new AtomicBoolean(true);
        this.f16452f = new AtomicBoolean(false);
        this.f16450d = IronSourceLoggerManager.getLogger();
    }

    /* renamed from: a */
    private AbstractAdapter m22254a(String str) {
        try {
            C7044g0 m21602o = C7044g0.m21602o();
            AbstractAdapter m21680p = m21602o.m21680p(str);
            if (m21680p == null) {
                Class<?> cls = Class.forName("com.ironsource.adapters." + StringUtils.toLowerCase(str) + "." + str + "Adapter");
                m21680p = (AbstractAdapter) cls.getMethod(IronSourceConstants.START_ADAPTER, String.class).invoke(cls, str);
                if (m21680p == null) {
                    return null;
                }
            }
            m21602o.m21626a(m21680p);
            return m21680p;
        } catch (Throwable th) {
            IronSourceLoggerManager ironSourceLoggerManager = this.f16450d;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, str + " initialization failed - please verify that required dependencies are in you build path.", 2);
            this.f16450d.logException(ironSourceTag, this.f16447a + ":startOfferwallAdapter", th);
            return null;
        }
    }

    /* renamed from: a */
    private String m22255a(C7152n c7152n) {
        return (c7152n == null || c7152n.m22708b() == null || c7152n.m22708b().getOfferwallConfigurations() == null || c7152n.m22708b().getOfferwallConfigurations().m22057b() == null) ? IronSourceConstants.SUPERSONIC_CONFIG_NAME : c7152n.m22708b().getOfferwallConfigurations().m22057b();
    }

    /* renamed from: a */
    private void m22256a(AbstractAdapter abstractAdapter) {
        try {
            Boolean m21675j = C7044g0.m21602o().m21675j();
            if (m21675j != null) {
                this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_API, "Offerwall | setConsent(consent:" + m21675j + ")", 1);
                abstractAdapter.setConsent(m21675j.booleanValue());
            }
        } catch (Exception e2) {
            this.f16450d.log(IronSourceLogger.IronSourceTag.INTERNAL, ":setCustomParams():" + e2.toString(), 3);
        }
    }

    /* renamed from: a */
    private synchronized void m22257a(IronSourceError ironSourceError) {
        AtomicBoolean atomicBoolean = this.f16452f;
        if (atomicBoolean != null) {
            atomicBoolean.set(false);
        }
        AtomicBoolean atomicBoolean2 = this.f16451e;
        if (atomicBoolean2 != null) {
            atomicBoolean2.set(true);
        }
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.mo22258a(false, ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: a */
    public void mo21639a(OfferwallListener offerwallListener) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: a */
    public synchronized void mo21643a(String str, String str2) {
        this.f16450d.log(IronSourceLogger.IronSourceTag.NATIVE, this.f16447a + ":initOfferwall(appKey: " + str + ", userId: " + str2 + ")", 1);
        C7152n m21677k = C7044g0.m21602o().m21677k();
        this.f16453g = m21677k;
        if (m21677k == null) {
            m22257a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", IronSourceConstants.OFFERWALL_AD_UNIT));
            return;
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            m22257a(ErrorBuilder.buildInitFailedError("Activity must be provided when initializing SDK", IronSourceConstants.OFFERWALL_AD_UNIT));
            return;
        }
        String m22255a = m22255a(this.f16453g);
        NetworkSettings m22082b = this.f16453g.m22714i().m22082b(m22255a);
        this.f16454h = m22082b;
        if (m22082b == null) {
            m22257a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", IronSourceConstants.OFFERWALL_AD_UNIT));
            return;
        }
        AbstractAdapter m22254a = m22254a(m22255a);
        if (m22254a == 0) {
            m22257a(ErrorBuilder.buildInitFailedError("Please check configurations for Offerwall adapters", IronSourceConstants.OFFERWALL_AD_UNIT));
            return;
        }
        m22256a(m22254a);
        InterfaceC7114i interfaceC7114i = (InterfaceC7114i) m22254a;
        this.f16448b = interfaceC7114i;
        interfaceC7114i.setInternalOfferwallListener(this);
        this.f16448b.initOfferwall(str, str2, this.f16454h.getRewardedVideoSettings());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7111f
    /* renamed from: a */
    public void mo22258a(boolean z, IronSourceError ironSourceError) {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallAvailable(isAvailable: " + z + ")", 1);
        if (!z) {
            m22257a(ironSourceError);
            return;
        }
        this.f16452f.set(true);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.onOfferwallAvailable(true);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: c */
    public void mo21659c() {
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    public void getOfferwallCredits() {
        InterfaceC7114i interfaceC7114i = this.f16448b;
        if (interfaceC7114i != null) {
            interfaceC7114i.getOfferwallCredits();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    public synchronized boolean isOfferwallAvailable() {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.f16452f;
        return atomicBoolean != null ? atomicBoolean.get() : false;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7115j
    /* renamed from: j */
    public void mo21676j(String str) {
        InterfaceC7114i interfaceC7114i;
        String str2 = "OWManager:showOfferwall(" + str + ")";
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.f16449c.onOfferwallShowFailed(ErrorBuilder.buildShowFailedError(IronSourceConstants.OFFERWALL_AD_UNIT, "Activity must be provided when initializing SDK"));
                return;
            }
            if (!IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getCurrentActiveActivity())) {
                this.f16449c.onOfferwallShowFailed(ErrorBuilder.buildNoInternetConnectionShowFailError(IronSourceConstants.OFFERWALL_AD_UNIT));
                return;
            }
            this.f16455i = str;
            C7086q m22054a = this.f16453g.m22708b().getOfferwallConfigurations().m22054a(str);
            if (m22054a == null) {
                IronSourceLoggerManager ironSourceLoggerManager = this.f16450d;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                ironSourceLoggerManager.log(ironSourceTag, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 3);
                m22054a = this.f16453g.m22708b().getOfferwallConfigurations().m22053a();
                if (m22054a == null) {
                    this.f16450d.log(ironSourceTag, "Default placement was not found, please make sure you are using the right placements.", 3);
                    return;
                }
            }
            this.f16450d.log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 1);
            AtomicBoolean atomicBoolean = this.f16452f;
            if (atomicBoolean == null || !atomicBoolean.get() || (interfaceC7114i = this.f16448b) == null) {
                return;
            }
            interfaceC7114i.showOfferwall(String.valueOf(m22054a.getCom.ironsource.sdk.constants.a.i java.lang.String()), this.f16454h.getRewardedVideoSettings());
        } catch (Exception e2) {
            this.f16450d.logException(IronSourceLogger.IronSourceTag.INTERNAL, str2, e2);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onGetOfferwallCreditsFailed(IronSourceError ironSourceError) {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onGetOfferwallCreditsFailed(" + ironSourceError + ")", 1);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.onGetOfferwallCreditsFailed(ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public boolean onOfferwallAdCredited(int i2, int i3, boolean z) {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallAdCredited()", 1);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            return interfaceC7111f.onOfferwallAdCredited(i2, i3, z);
        }
        return false;
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallAvailable(boolean z) {
        mo22258a(z, (IronSourceError) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallClosed() {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallClosed()", 1);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.onOfferwallClosed();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallOpened() {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallOpened()", 1);
        int mo23949a = this.f16456j.mo23949a(IronSource.AD_UNIT.OFFERWALL);
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            if (!TextUtils.isEmpty(this.f16455i)) {
                mediationAdditionalData.put("placement", this.f16455i);
            }
            mediationAdditionalData.put("sessionDepth", mo23949a);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(305, mediationAdditionalData));
        this.f16457k.mo23950b(IronSource.AD_UNIT.OFFERWALL);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.onOfferwallOpened();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallShowFailed(IronSourceError ironSourceError) {
        this.f16450d.log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "onOfferwallShowFailed(" + ironSourceError + ")", 1);
        InterfaceC7111f interfaceC7111f = this.f16449c;
        if (interfaceC7111f != null) {
            interfaceC7111f.onOfferwallShowFailed(ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7110e
    public void setInternalOfferwallListener(InterfaceC7111f interfaceC7111f) {
        this.f16449c = interfaceC7111f;
    }
}
