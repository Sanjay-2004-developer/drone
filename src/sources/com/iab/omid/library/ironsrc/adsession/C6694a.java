package com.iab.omid.library.ironsrc.adsession;

import android.view.View;
import com.iab.omid.library.ironsrc.internal.C6702a;
import com.iab.omid.library.ironsrc.internal.C6704c;
import com.iab.omid.library.ironsrc.internal.C6706e;
import com.iab.omid.library.ironsrc.internal.C6709h;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import com.iab.omid.library.ironsrc.publisher.C6715a;
import com.iab.omid.library.ironsrc.publisher.C6716b;
import com.iab.omid.library.ironsrc.utils.C6723g;
import com.iab.omid.library.ironsrc.weakreference.C6737a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.adsession.a */
/* loaded from: classes3.dex */
public class C6694a extends AdSession {

    /* renamed from: l */
    private static final Pattern f14164l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f14165a;

    /* renamed from: b */
    private final AdSessionConfiguration f14166b;

    /* renamed from: d */
    private C6737a f14168d;

    /* renamed from: e */
    private AdSessionStatePublisher f14169e;

    /* renamed from: i */
    private boolean f14173i;

    /* renamed from: j */
    private boolean f14174j;

    /* renamed from: k */
    private PossibleObstructionListener f14175k;

    /* renamed from: c */
    private final List<C6706e> f14167c = new ArrayList();

    /* renamed from: f */
    private boolean f14170f = false;

    /* renamed from: g */
    private boolean f14171g = false;

    /* renamed from: h */
    private final String f14172h = UUID.randomUUID().toString();

    C6694a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f14166b = adSessionConfiguration;
        this.f14165a = adSessionContext;
        m19800d(null);
        this.f14169e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6715a(adSessionContext.getWebView()) : new C6716b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f14169e.mo19921i();
        C6704c.m19844c().m19846a(this);
        this.f14169e.m19902a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m19794a() {
        if (this.f14173i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m19795a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m19796a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f14164l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6706e m19797b(View view) {
        for (C6706e c6706e : this.f14167c) {
            if (c6706e.m19861c().get() == view) {
                return c6706e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m19798b() {
        if (this.f14174j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m19799c(View view) {
        Collection<C6694a> m19847b = C6704c.m19844c().m19847b();
        if (m19847b == null || m19847b.isEmpty()) {
            return;
        }
        for (C6694a c6694a : m19847b) {
            if (c6694a != this && c6694a.m19803c() == view) {
                c6694a.f14168d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m19800d(View view) {
        this.f14168d = new C6737a(view);
    }

    /* renamed from: a */
    public void m19801a(List<C6737a> list) {
        if (m19805e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6737a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f14175k.onPossibleObstructionsDetected(this.f14172h, arrayList);
        }
    }

    /* renamed from: a */
    void m19802a(JSONObject jSONObject) {
        m19798b();
        getAdSessionStatePublisher().m19911a(jSONObject);
        this.f14174j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f14171g) {
            return;
        }
        m19795a(view);
        m19796a(str);
        if (m19797b(view) == null) {
            this.f14167c.add(new C6706e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m19803c() {
        return this.f14168d.get();
    }

    /* renamed from: d */
    public List<C6706e> m19804d() {
        return this.f14167c;
    }

    /* renamed from: e */
    public boolean m19805e() {
        return this.f14175k != null;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f14171g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6723g.m19961a(errorType, "Error type is null");
        C6723g.m19963a(str, "Message is null");
        getAdSessionStatePublisher().m19903a(errorType, str);
    }

    /* renamed from: f */
    public boolean m19806f() {
        return this.f14170f && !this.f14171g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void finish() {
        if (this.f14171g) {
            return;
        }
        this.f14168d.clear();
        removeAllFriendlyObstructions();
        this.f14171g = true;
        getAdSessionStatePublisher().m19918f();
        C6704c.m19844c().m19848b(this);
        getAdSessionStatePublisher().mo19913b();
        this.f14169e = null;
        this.f14175k = null;
    }

    /* renamed from: g */
    public boolean m19807g() {
        return this.f14171g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public String getAdSessionId() {
        return this.f14172h;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f14169e;
    }

    /* renamed from: h */
    public boolean m19808h() {
        return this.f14166b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m19809i() {
        return this.f14166b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m19810j() {
        return this.f14170f;
    }

    /* renamed from: k */
    void m19811k() {
        m19794a();
        getAdSessionStatePublisher().m19919g();
        this.f14173i = true;
    }

    /* renamed from: l */
    void m19812l() {
        m19798b();
        getAdSessionStatePublisher().m19920h();
        this.f14174j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f14171g) {
            return;
        }
        C6723g.m19961a(view, "AdView is null");
        if (m19803c() == view) {
            return;
        }
        m19800d(view);
        getAdSessionStatePublisher().m19898a();
        m19799c(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f14171g) {
            return;
        }
        this.f14167c.clear();
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f14171g) {
            return;
        }
        m19795a(view);
        C6706e m19797b = m19797b(view);
        if (m19797b != null) {
            this.f14167c.remove(m19797b);
        }
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f14175k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void start() {
        if (this.f14170f) {
            return;
        }
        this.f14170f = true;
        C6704c.m19844c().m19849c(this);
        this.f14169e.m19899a(C6709h.m19885c().m19887b());
        this.f14169e.m19910a(C6702a.m19835a().m19839b());
        this.f14169e.mo19904a(this, this.f14165a);
    }
}
