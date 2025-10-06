package com.iab.omid.library.adcolony.adsession;

import android.view.View;
import com.iab.omid.library.adcolony.p288b.C6467a;
import com.iab.omid.library.adcolony.p288b.C6469c;
import com.iab.omid.library.adcolony.p288b.C6472f;
import com.iab.omid.library.adcolony.p290d.C6482e;
import com.iab.omid.library.adcolony.p291e.C6484a;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import com.iab.omid.library.adcolony.publisher.C6487a;
import com.iab.omid.library.adcolony.publisher.C6488b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.adsession.a */
/* loaded from: classes3.dex */
public class C6465a extends AdSession {

    /* renamed from: a */
    private static final Pattern f13493a = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: b */
    private final AdSessionContext f13494b;

    /* renamed from: c */
    private final AdSessionConfiguration f13495c;

    /* renamed from: e */
    private C6484a f13497e;

    /* renamed from: f */
    private AdSessionStatePublisher f13498f;

    /* renamed from: j */
    private boolean f13502j;

    /* renamed from: k */
    private boolean f13503k;

    /* renamed from: l */
    private PossibleObstructionListener f13504l;

    /* renamed from: d */
    private final List<C6469c> f13496d = new ArrayList();

    /* renamed from: g */
    private boolean f13499g = false;

    /* renamed from: h */
    private boolean f13500h = false;

    /* renamed from: i */
    private final String f13501i = UUID.randomUUID().toString();

    C6465a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f13495c = adSessionConfiguration;
        this.f13494b = adSessionContext;
        m18773c(null);
        this.f13498f = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6487a(adSessionContext.getWebView()) : new C6488b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f13498f.mo18898a();
        C6467a.m18795a().m18796a(this);
        this.f13498f.m18902a(adSessionConfiguration);
    }

    /* renamed from: a */
    private C6469c m18770a(View view) {
        for (C6469c c6469c : this.f13496d) {
            if (c6469c.m18811a().get() == view) {
                return c6469c;
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m18771a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f13493a.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private static void m18772b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: c */
    private void m18773c(View view) {
        this.f13497e = new C6484a(view);
    }

    /* renamed from: d */
    private void m18774d(View view) {
        Collection<C6465a> m18797b = C6467a.m18795a().m18797b();
        if (m18797b == null || m18797b.isEmpty()) {
            return;
        }
        for (C6465a c6465a : m18797b) {
            if (c6465a != this && c6465a.m18783e() == view) {
                c6465a.f13497e.clear();
            }
        }
    }

    /* renamed from: k */
    private void m18775k() {
        if (this.f13502j) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: l */
    private void m18776l() {
        if (this.f13503k) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: a */
    public List<C6469c> m18777a() {
        return this.f13496d;
    }

    /* renamed from: a */
    public void m18778a(List<C6484a> list) {
        if (m18780b()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6484a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f13504l.onPossibleObstructionsDetected(this.f13501i, arrayList);
        }
    }

    /* renamed from: a */
    void m18779a(JSONObject jSONObject) {
        m18776l();
        getAdSessionStatePublisher().m18910a(jSONObject);
        this.f13503k = true;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f13500h) {
            return;
        }
        m18772b(view);
        m18771a(str);
        if (m18770a(view) == null) {
            this.f13496d.add(new C6469c(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: b */
    public boolean m18780b() {
        return this.f13504l != null;
    }

    /* renamed from: c */
    void m18781c() {
        m18775k();
        getAdSessionStatePublisher().m18918g();
        this.f13502j = true;
    }

    /* renamed from: d */
    void m18782d() {
        m18776l();
        getAdSessionStatePublisher().m18919h();
        this.f13503k = true;
    }

    /* renamed from: e */
    public View m18783e() {
        return this.f13497e.get();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f13500h) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6482e.m18883a(errorType, "Error type is null");
        C6482e.m18885a(str, "Message is null");
        getAdSessionStatePublisher().m18903a(errorType, str);
    }

    /* renamed from: f */
    public boolean m18784f() {
        return this.f13499g && !this.f13500h;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void finish() {
        if (this.f13500h) {
            return;
        }
        this.f13497e.clear();
        removeAllFriendlyObstructions();
        this.f13500h = true;
        getAdSessionStatePublisher().m18917f();
        C6467a.m18795a().m18800c(this);
        getAdSessionStatePublisher().mo18912b();
        this.f13498f = null;
        this.f13504l = null;
    }

    /* renamed from: g */
    public boolean m18785g() {
        return this.f13499g;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public String getAdSessionId() {
        return this.f13501i;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f13498f;
    }

    /* renamed from: h */
    public boolean m18786h() {
        return this.f13500h;
    }

    /* renamed from: i */
    public boolean m18787i() {
        return this.f13495c.isNativeImpressionOwner();
    }

    /* renamed from: j */
    public boolean m18788j() {
        return this.f13495c.isNativeMediaEventsOwner();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f13500h) {
            return;
        }
        C6482e.m18883a(view, "AdView is null");
        if (m18783e() == view) {
            return;
        }
        m18773c(view);
        getAdSessionStatePublisher().m18920i();
        m18774d(view);
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f13500h) {
            return;
        }
        this.f13496d.clear();
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f13500h) {
            return;
        }
        m18772b(view);
        C6469c m18770a = m18770a(view);
        if (m18770a != null) {
            this.f13496d.remove(m18770a);
        }
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f13504l = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.adcolony.adsession.AdSession
    public void start() {
        if (this.f13499g) {
            return;
        }
        this.f13499g = true;
        C6467a.m18795a().m18798b(this);
        this.f13498f.m18899a(C6472f.m18835a().m18840d());
        this.f13498f.mo18904a(this, this.f13494b);
    }
}
