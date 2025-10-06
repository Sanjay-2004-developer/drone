package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1718e;
import com.applovin.impl.sdk.p105e.C1728c;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: com.applovin.impl.sdk.e.b */
/* loaded from: classes.dex */
public class C1727b extends AbstractCallableC1722a {
    private final C1718e aHi;
    private final String aTo;
    private final List<String> aTp;
    private final a aTq;
    private StringBuffer aTr;
    private final Object aTs;
    private final ExecutorService aTt;
    private List<C1728c> aTu;
    private final AbstractC1694e aiL;

    /* renamed from: com.applovin.impl.sdk.e.b$a */
    public interface a {
        /* renamed from: d */
        void mo8827d(String str, boolean z);
    }

    public C1727b(String str, AbstractC1694e abstractC1694e, List<String> list, C1718e c1718e, ExecutorService executorService, C1760n c1760n, a aVar) {
        super("AsyncTaskCacheHTMLResources", c1760n);
        this.aTo = str;
        this.aiL = abstractC1694e;
        this.aTp = list;
        this.aHi = c1718e;
        this.aTt = executorService;
        this.aTq = aVar;
        this.aTr = new StringBuffer(str);
        this.aTs = new Object();
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: Kc, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        HashSet<C1728c> m8815Kd;
        if (this.aTn.get()) {
            return false;
        }
        if (TextUtils.isEmpty(this.aTo)) {
            m8822dp(this.aTo);
            return false;
        }
        if (!((Boolean) this.sdk.m9165a(C1709b.aLM)).booleanValue()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Resource caching is disabled, skipping cache...");
            }
            m8822dp(this.aTo);
            return false;
        }
        HashSet hashSet = new HashSet();
        HashSet<C1728c> m8816Ke = m8816Ke();
        if (m8816Ke != null) {
            hashSet.addAll(m8816Ke);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aPJ)).booleanValue() && (m8815Kd = m8815Kd()) != null) {
            hashSet.addAll(m8815Kd);
        }
        this.aTu = new ArrayList(hashSet);
        if (this.aTn.get()) {
            return false;
        }
        List<C1728c> list = this.aTu;
        if (list == null || list.isEmpty()) {
            m8822dp(this.aTo);
            return false;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Executing " + this.aTu.size() + " caching operations...");
        }
        this.aTt.invokeAll(this.aTu);
        synchronized (this.aTs) {
            m8822dp(this.aTr.toString());
        }
        return true;
    }

    /* renamed from: dp */
    private void m8822dp(String str) {
        a aVar;
        if (this.aTn.get() || (aVar = this.aTq) == null) {
            return;
        }
        aVar.mo8827d(str, false);
    }

    /* renamed from: Kd */
    private HashSet<C1728c> m8815Kd() {
        HashSet<C1728c> hashSet = new HashSet<>();
        for (final String str : StringUtils.getRegexMatches(StringUtils.match(this.aTo, (String) this.sdk.m9165a(C1709b.aPK)), 1)) {
            if (this.aTn.get()) {
                return null;
            }
            if (!StringUtils.isValidString(str)) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Skip caching of non-resource " + str);
                }
            } else {
                hashSet.add(new C1728c(str, this.aiL, Collections.emptyList(), false, this.aHi, this.sdk, new C1728c.a() { // from class: com.applovin.impl.sdk.e.b.1
                    @Override // com.applovin.impl.sdk.p105e.C1728c.a
                    /* renamed from: q */
                    public void mo8826q(Uri uri) {
                        if (uri != null) {
                            synchronized (C1727b.this.aTs) {
                                int indexOf = C1727b.this.aTr.indexOf(str);
                                C1727b.this.aTr.replace(indexOf, str.length() + indexOf, uri.toString());
                            }
                            C1727b.this.aiL.m8627k(uri);
                            C1727b.this.aHi.m8768JT();
                            return;
                        }
                        C1820x c1820x2 = C1727b.this.logger;
                        if (C1820x.m10022Fn()) {
                            C1727b.this.logger.m10033f(C1727b.this.tag, "Failed to cache JavaScript resource " + str);
                        }
                        if (C1727b.this.aTq != null) {
                            C1727b.this.aTq.mo8827d(C1727b.this.aTo, true);
                        }
                        C1727b.this.aHi.m8769JU();
                    }
                }));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0011, code lost:
    
        continue;
     */
    /* renamed from: Ke */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashSet<com.applovin.impl.sdk.p105e.C1728c> m8816Ke() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.p105e.C1727b.m8816Ke():java.util.HashSet");
    }

    /* renamed from: Kf */
    private Collection<Character> m8817Kf() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.sdk.m9165a(C1709b.aLL)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }
}
