package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.C6656a;
import com.iab.omid.library.bytedance2.internal.C6658c;
import com.iab.omid.library.bytedance2.internal.C6660e;
import com.iab.omid.library.bytedance2.internal.C6663h;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.C6669a;
import com.iab.omid.library.bytedance2.publisher.C6670b;
import com.iab.omid.library.bytedance2.utils.C6677g;
import com.iab.omid.library.bytedance2.weakreference.C6691a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.adsession.a */
/* loaded from: classes3.dex */
public class C6648a extends AdSession {

    /* renamed from: l */
    private static final Pattern f14038l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* renamed from: a */
    private final AdSessionContext f14039a;

    /* renamed from: b */
    private final AdSessionConfiguration f14040b;

    /* renamed from: d */
    private C6691a f14042d;

    /* renamed from: e */
    private AdSessionStatePublisher f14043e;

    /* renamed from: i */
    private boolean f14047i;

    /* renamed from: j */
    private boolean f14048j;

    /* renamed from: k */
    private PossibleObstructionListener f14049k;

    /* renamed from: c */
    private final List<C6660e> f14041c = new ArrayList();

    /* renamed from: f */
    private boolean f14044f = false;

    /* renamed from: g */
    private boolean f14045g = false;

    /* renamed from: h */
    private final String f14046h = UUID.randomUUID().toString();

    C6648a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f14040b = adSessionConfiguration;
        this.f14039a = adSessionContext;
        m19565d(null);
        this.f14043e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new C6669a(adSessionContext.getWebView()) : new C6670b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f14043e.mo19686i();
        C6658c.m19609c().m19611a(this);
        this.f14043e.m19667a(adSessionConfiguration);
    }

    /* renamed from: a */
    private void m19559a() {
        if (this.f14047i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    /* renamed from: a */
    private static void m19560a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    /* renamed from: a */
    private void m19561a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f14038l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    /* renamed from: b */
    private C6660e m19562b(View view) {
        for (C6660e c6660e : this.f14041c) {
            if (c6660e.m19626c().get() == view) {
                return c6660e;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m19563b() {
        if (this.f14048j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* renamed from: c */
    private void m19564c(View view) {
        Collection<C6648a> m19612b = C6658c.m19609c().m19612b();
        if (m19612b == null || m19612b.isEmpty()) {
            return;
        }
        for (C6648a c6648a : m19612b) {
            if (c6648a != this && c6648a.m19568c() == view) {
                c6648a.f14042d.clear();
            }
        }
    }

    /* renamed from: d */
    private void m19565d(View view) {
        this.f14042d = new C6691a(view);
    }

    /* renamed from: a */
    public void m19566a(List<C6691a> list) {
        if (m19570e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C6691a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f14049k.onPossibleObstructionsDetected(this.f14046h, arrayList);
        }
    }

    /* renamed from: a */
    void m19567a(JSONObject jSONObject) {
        m19563b();
        getAdSessionStatePublisher().m19676a(jSONObject);
        this.f14048j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f14045g) {
            return;
        }
        m19560a(view);
        m19561a(str);
        if (m19562b(view) == null) {
            this.f14041c.add(new C6660e(view, friendlyObstructionPurpose, str));
        }
    }

    /* renamed from: c */
    public View m19568c() {
        return this.f14042d.get();
    }

    /* renamed from: d */
    public List<C6660e> m19569d() {
        return this.f14041c;
    }

    /* renamed from: e */
    public boolean m19570e() {
        return this.f14049k != null;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f14045g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6677g.m19726a(errorType, "Error type is null");
        C6677g.m19728a(str, "Message is null");
        getAdSessionStatePublisher().m19668a(errorType, str);
    }

    /* renamed from: f */
    public boolean m19571f() {
        return this.f14044f && !this.f14045g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void finish() {
        if (this.f14045g) {
            return;
        }
        this.f14042d.clear();
        removeAllFriendlyObstructions();
        this.f14045g = true;
        getAdSessionStatePublisher().m19683f();
        C6658c.m19609c().m19613b(this);
        getAdSessionStatePublisher().mo19678b();
        this.f14043e = null;
        this.f14049k = null;
    }

    /* renamed from: g */
    public boolean m19572g() {
        return this.f14045g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public String getAdSessionId() {
        return this.f14046h;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f14043e;
    }

    /* renamed from: h */
    public boolean m19573h() {
        return this.f14040b.isNativeImpressionOwner();
    }

    /* renamed from: i */
    public boolean m19574i() {
        return this.f14040b.isNativeMediaEventsOwner();
    }

    /* renamed from: j */
    public boolean m19575j() {
        return this.f14044f;
    }

    /* renamed from: k */
    void m19576k() {
        m19559a();
        getAdSessionStatePublisher().m19684g();
        this.f14047i = true;
    }

    /* renamed from: l */
    void m19577l() {
        m19563b();
        getAdSessionStatePublisher().m19685h();
        this.f14048j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f14045g) {
            return;
        }
        C6677g.m19726a(view, "AdView is null");
        if (m19568c() == view) {
            return;
        }
        m19565d(view);
        getAdSessionStatePublisher().m19663a();
        m19564c(view);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f14045g) {
            return;
        }
        this.f14041c.clear();
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f14045g) {
            return;
        }
        m19560a(view);
        C6660e m19562b = m19562b(view);
        if (m19562b != null) {
            this.f14041c.remove(m19562b);
        }
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f14049k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void start() {
        if (this.f14044f) {
            return;
        }
        this.f14044f = true;
        C6658c.m19609c().m19614c(this);
        this.f14043e.m19664a(C6663h.m19650c().m19652b());
        this.f14043e.m19675a(C6656a.m19600a().m19604b());
        this.f14043e.mo19669a(this, this.f14039a);
    }
}
