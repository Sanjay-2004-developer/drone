package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class b extends com.applovin.impl.sdk.e.a {
    private final com.applovin.impl.sdk.d.e aHi;
    private final String aTo;
    private final List<String> aTp;
    private final a aTq;
    private StringBuffer aTr;
    private final Object aTs;
    private final ExecutorService aTt;
    private List<c> aTu;
    private final com.applovin.impl.sdk.ad.e aiL;

    public interface a {
        void d(String str, boolean z);
    }

    public b(String str, com.applovin.impl.sdk.ad.e eVar, List<String> list, com.applovin.impl.sdk.d.e eVar2, ExecutorService executorService, com.applovin.impl.sdk.n nVar, a aVar) {
        super("AsyncTaskCacheHTMLResources", nVar);
        this.aTo = str;
        this.aiL = eVar;
        this.aTp = list;
        this.aHi = eVar2;
        this.aTt = executorService;
        this.aTq = aVar;
        this.aTr = new StringBuffer(str);
        this.aTs = new Object();
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: Kc, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        HashSet<c> Kd;
        if (this.aTn.get()) {
            return false;
        }
        if (TextUtils.isEmpty(this.aTo)) {
            dp(this.aTo);
            return false;
        }
        if (!((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aLM)).booleanValue()) {
            com.applovin.impl.sdk.x xVar = this.logger;
            if (com.applovin.impl.sdk.x.Fn()) {
                this.logger.f(this.tag, "Resource caching is disabled, skipping cache...");
            }
            dp(this.aTo);
            return false;
        }
        HashSet hashSet = new HashSet();
        HashSet<c> Ke = Ke();
        if (Ke != null) {
            hashSet.addAll(Ke);
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aPJ)).booleanValue() && (Kd = Kd()) != null) {
            hashSet.addAll(Kd);
        }
        this.aTu = new ArrayList(hashSet);
        if (this.aTn.get()) {
            return false;
        }
        List<c> list = this.aTu;
        if (list == null || list.isEmpty()) {
            dp(this.aTo);
            return false;
        }
        com.applovin.impl.sdk.x xVar2 = this.logger;
        if (com.applovin.impl.sdk.x.Fn()) {
            this.logger.f(this.tag, "Executing " + this.aTu.size() + " caching operations...");
        }
        this.aTt.invokeAll(this.aTu);
        synchronized (this.aTs) {
            dp(this.aTr.toString());
        }
        return true;
    }

    private void dp(String str) {
        a aVar;
        if (this.aTn.get() || (aVar = this.aTq) == null) {
            return;
        }
        aVar.d(str, false);
    }

    private HashSet<c> Kd() {
        HashSet<c> hashSet = new HashSet<>();
        for (final String str : StringUtils.getRegexMatches(StringUtils.match(this.aTo, (String) this.sdk.a(com.applovin.impl.sdk.c.b.aPK)), 1)) {
            if (this.aTn.get()) {
                return null;
            }
            if (!StringUtils.isValidString(str)) {
                com.applovin.impl.sdk.x xVar = this.logger;
                if (com.applovin.impl.sdk.x.Fn()) {
                    this.logger.f(this.tag, "Skip caching of non-resource " + str);
                }
            } else {
                hashSet.add(new c(str, this.aiL, Collections.emptyList(), false, this.aHi, this.sdk, new c.a() { // from class: com.applovin.impl.sdk.e.b.1
                    @Override // com.applovin.impl.sdk.e.c.a
                    public void q(Uri uri) {
                        if (uri != null) {
                            synchronized (b.this.aTs) {
                                int indexOf = b.this.aTr.indexOf(str);
                                b.this.aTr.replace(indexOf, str.length() + indexOf, uri.toString());
                            }
                            b.this.aiL.k(uri);
                            b.this.aHi.JT();
                            return;
                        }
                        com.applovin.impl.sdk.x xVar2 = b.this.logger;
                        if (com.applovin.impl.sdk.x.Fn()) {
                            b.this.logger.f(b.this.tag, "Failed to cache JavaScript resource " + str);
                        }
                        if (b.this.aTq != null) {
                            b.this.aTq.d(b.this.aTo, true);
                        }
                        b.this.aHi.JU();
                    }
                }));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashSet<com.applovin.impl.sdk.e.c> Ke() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.e.b.Ke():java.util.HashSet");
    }

    private Collection<Character> Kf() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.sdk.a(com.applovin.impl.sdk.c.b.aLL)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }
}
