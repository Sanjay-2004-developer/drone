package com.iab.omid.library.amazon.adsession;

import android.view.View;
import com.iab.omid.library.amazon.internal.C6510a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.internal.C6514e;
import com.iab.omid.library.amazon.internal.C6517h;
import com.iab.omid.library.amazon.publisher.AdSessionStatePublisher;
import com.iab.omid.library.amazon.publisher.C6523a;
import com.iab.omid.library.amazon.publisher.C6524b;
import com.iab.omid.library.amazon.utils.C6531g;
import com.iab.omid.library.amazon.weakreference.C6545a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.adsession.a */
/* loaded from: classes3.dex */
public class C6502a extends AdSession {

    /* renamed from: l */
    private static final Pattern f13605l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f13606a;

    /* renamed from: b */
    private final AdSessionConfiguration f13607b;

    /* renamed from: d */
    private C6545a f13609d;

    /* renamed from: e */
    private AdSessionStatePublisher f13610e;

    /* renamed from: i */
    private boolean f13614i;

    /* renamed from: j */
    private boolean f13615j;

    /* renamed from: k */
    private PossibleObstructionListener f13616k;

    /* renamed from: c */
    private final List<C6514e> f13608c = new ArrayList();

    /* renamed from: f */
    private boolean f13611f = false;

    /* renamed from: g */
    private boolean f13612g = false;

    /* renamed from: h */
    private final String f13613h = UUID.randomUUID().toString();

    C6502a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f13607b = adSessionConfiguration;
        this.f13606a = adSessionContext;
        m18982d(null);
        this.f13610e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6523a(adSessionContext.getWebView()) : new C6524b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f13610e.mo19103i();
        C6512c.m19026c().m19028a(this);
        this.f13610e.m19084a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m18976a() {
        if (this.f13614i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m18977a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m18978a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f13605l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6514e m18979b(View view) {
        for (C6514e c6514e : this.f13608c) {
            if (c6514e.m19043c().get() == view) {
                return c6514e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m18980b() {
        if (this.f13615j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m18981c(View view) {
        Collection<C6502a> m19029b = C6512c.m19026c().m19029b();
        if (m19029b == null || m19029b.isEmpty()) {
            return;
        }
        for (C6502a c6502a : m19029b) {
            if (c6502a != this && c6502a.m18985c() == view) {
                c6502a.f13609d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m18982d(View view) {
        this.f13609d = new C6545a(view);
    }

    /* renamed from: a */
    public void m18983a(List<C6545a> list) {
        if (m18987e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6545a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f13616k.onPossibleObstructionsDetected(this.f13613h, arrayList);
        }
    }

    /* renamed from: a */
    void m18984a(JSONObject jSONObject) {
        m18980b();
        getAdSessionStatePublisher().m19093a(jSONObject);
        this.f13615j = true;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f13612g) {
            return;
        }
        m18977a(view);
        m18978a(str);
        if (m18979b(view) == null) {
            this.f13608c.add(new C6514e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m18985c() {
        return this.f13609d.get();
    }

    /* renamed from: d */
    public List<C6514e> m18986d() {
        return this.f13608c;
    }

    /* renamed from: e */
    public boolean m18987e() {
        return this.f13616k != null;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f13612g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6531g.m19143a(errorType, "Error type is null");
        C6531g.m19145a(str, "Message is null");
        getAdSessionStatePublisher().m19085a(errorType, str);
    }

    /* renamed from: f */
    public boolean m18988f() {
        return this.f13611f && !this.f13612g;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void finish() {
        if (this.f13612g) {
            return;
        }
        this.f13609d.clear();
        removeAllFriendlyObstructions();
        this.f13612g = true;
        getAdSessionStatePublisher().m19100f();
        C6512c.m19026c().m19030b(this);
        getAdSessionStatePublisher().mo19095b();
        this.f13610e = null;
        this.f13616k = null;
    }

    /* renamed from: g */
    public boolean m18989g() {
        return this.f13612g;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public String getAdSessionId() {
        return this.f13613h;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f13610e;
    }

    /* renamed from: h */
    public boolean m18990h() {
        return this.f13607b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m18991i() {
        return this.f13607b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m18992j() {
        return this.f13611f;
    }

    /* renamed from: k */
    void m18993k() {
        m18976a();
        getAdSessionStatePublisher().m19101g();
        this.f13614i = true;
    }

    /* renamed from: l */
    void m18994l() {
        m18980b();
        getAdSessionStatePublisher().m19102h();
        this.f13615j = true;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f13612g) {
            return;
        }
        C6531g.m19143a(view, "AdView is null");
        if (m18985c() == view) {
            return;
        }
        m18982d(view);
        getAdSessionStatePublisher().m19080a();
        m18981c(view);
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f13612g) {
            return;
        }
        this.f13608c.clear();
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f13612g) {
            return;
        }
        m18977a(view);
        C6514e m18979b = m18979b(view);
        if (m18979b != null) {
            this.f13608c.remove(m18979b);
        }
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f13616k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.amazon.adsession.AdSession
    public void start() {
        if (this.f13611f) {
            return;
        }
        this.f13611f = true;
        C6512c.m19026c().m19031c(this);
        this.f13610e.m19081a(C6517h.m19067c().m19069b());
        this.f13610e.m19092a(C6510a.m19017a().m19021b());
        this.f13610e.mo19086a(this, this.f13606a);
    }
}
