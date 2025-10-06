package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import com.iab.omid.library.mmadbridge.internal.C6748a;
import com.iab.omid.library.mmadbridge.internal.C6750c;
import com.iab.omid.library.mmadbridge.internal.C6752e;
import com.iab.omid.library.mmadbridge.internal.C6755h;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.C6761a;
import com.iab.omid.library.mmadbridge.publisher.C6762b;
import com.iab.omid.library.mmadbridge.utils.C6769g;
import com.iab.omid.library.mmadbridge.weakreference.C6783a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.adsession.a */
/* loaded from: classes3.dex */
public class C6740a extends AdSession {

    /* renamed from: l */
    private static final Pattern f14289l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f14290a;

    /* renamed from: b */
    private final AdSessionConfiguration f14291b;

    /* renamed from: d */
    private C6783a f14293d;

    /* renamed from: e */
    private AdSessionStatePublisher f14294e;

    /* renamed from: i */
    private boolean f14298i;

    /* renamed from: j */
    private boolean f14299j;

    /* renamed from: k */
    private PossibleObstructionListener f14300k;

    /* renamed from: c */
    private final List<C6752e> f14292c = new ArrayList();

    /* renamed from: f */
    private boolean f14295f = false;

    /* renamed from: g */
    private boolean f14296g = false;

    /* renamed from: h */
    private final String f14297h = UUID.randomUUID().toString();

    C6740a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f14291b = adSessionConfiguration;
        this.f14290a = adSessionContext;
        m20035d(null);
        this.f14294e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6761a(adSessionContext.getWebView()) : new C6762b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f14294e.mo20156i();
        C6750c.m20079c().m20081a(this);
        this.f14294e.m20137a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m20029a() {
        if (this.f14298i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m20030a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m20031a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f14289l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6752e m20032b(View view) {
        for (C6752e c6752e : this.f14292c) {
            if (c6752e.m20096c().get() == view) {
                return c6752e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m20033b() {
        if (this.f14299j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m20034c(View view) {
        Collection<C6740a> m20082b = C6750c.m20079c().m20082b();
        if (m20082b == null || m20082b.isEmpty()) {
            return;
        }
        for (C6740a c6740a : m20082b) {
            if (c6740a != this && c6740a.m20038c() == view) {
                c6740a.f14293d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m20035d(View view) {
        this.f14293d = new C6783a(view);
    }

    /* renamed from: a */
    public void m20036a(List<C6783a> list) {
        if (m20040e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6783a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f14300k.onPossibleObstructionsDetected(this.f14297h, arrayList);
        }
    }

    /* renamed from: a */
    void m20037a(JSONObject jSONObject) {
        m20033b();
        getAdSessionStatePublisher().m20146a(jSONObject);
        this.f14299j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f14296g) {
            return;
        }
        m20030a(view);
        m20031a(str);
        if (m20032b(view) == null) {
            this.f14292c.add(new C6752e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m20038c() {
        return this.f14293d.get();
    }

    /* renamed from: d */
    public List<C6752e> m20039d() {
        return this.f14292c;
    }

    /* renamed from: e */
    public boolean m20040e() {
        return this.f14300k != null;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f14296g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6769g.m20196a(errorType, "Error type is null");
        C6769g.m20198a(str, "Message is null");
        getAdSessionStatePublisher().m20138a(errorType, str);
    }

    /* renamed from: f */
    public boolean m20041f() {
        return this.f14295f && !this.f14296g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void finish() {
        if (this.f14296g) {
            return;
        }
        this.f14293d.clear();
        removeAllFriendlyObstructions();
        this.f14296g = true;
        getAdSessionStatePublisher().m20153f();
        C6750c.m20079c().m20083b(this);
        getAdSessionStatePublisher().mo20148b();
        this.f14294e = null;
        this.f14300k = null;
    }

    /* renamed from: g */
    public boolean m20042g() {
        return this.f14296g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public String getAdSessionId() {
        return this.f14297h;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f14294e;
    }

    /* renamed from: h */
    public boolean m20043h() {
        return this.f14291b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m20044i() {
        return this.f14291b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m20045j() {
        return this.f14295f;
    }

    /* renamed from: k */
    void m20046k() {
        m20029a();
        getAdSessionStatePublisher().m20154g();
        this.f14298i = true;
    }

    /* renamed from: l */
    void m20047l() {
        m20033b();
        getAdSessionStatePublisher().m20155h();
        this.f14299j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f14296g) {
            return;
        }
        C6769g.m20196a(view, "AdView is null");
        if (m20038c() == view) {
            return;
        }
        m20035d(view);
        getAdSessionStatePublisher().m20133a();
        m20034c(view);
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f14296g) {
            return;
        }
        this.f14292c.clear();
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f14296g) {
            return;
        }
        m20030a(view);
        C6752e m20032b = m20032b(view);
        if (m20032b != null) {
            this.f14292c.remove(m20032b);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f14300k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void start() {
        if (this.f14295f) {
            return;
        }
        this.f14295f = true;
        C6750c.m20079c().m20084c(this);
        this.f14294e.m20134a(C6755h.m20120c().m20122b());
        this.f14294e.m20145a(C6748a.m20070a().m20074b());
        this.f14294e.mo20139a(this, this.f14290a);
    }
}
