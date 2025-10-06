package com.applovin.impl.sdk.p105e;

import android.content.Context;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.e.d */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1729d implements Runnable {

    /* renamed from: E */
    private final Context f5617E;
    private String aTD;
    private boolean aTE;
    protected final C1820x logger;
    protected final C1760n sdk;
    protected final String tag;

    public C1760n getSdk() {
        return this.sdk;
    }

    /* renamed from: Kg */
    public String m8830Kg() {
        return this.tag;
    }

    /* renamed from: rQ */
    public Context m8835rQ() {
        return this.f5617E;
    }

    /* renamed from: dq */
    public void m8833dq(String str) {
        this.aTD = str;
    }

    /* renamed from: Kh */
    public boolean m8831Kh() {
        return this.aTE;
    }

    /* renamed from: bf */
    public void m8832bf(boolean z) {
        this.aTE = z;
    }

    public AbstractRunnableC1729d(String str, C1760n c1760n) {
        this(str, c1760n, false, null);
    }

    public AbstractRunnableC1729d(String str, C1760n c1760n, boolean z) {
        this(str, c1760n, z, null);
    }

    public AbstractRunnableC1729d(String str, C1760n c1760n, String str2) {
        this(str, c1760n, false, str2);
    }

    public AbstractRunnableC1729d(String str, C1760n c1760n, boolean z, String str2) {
        this.tag = str;
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.f5617E = C1760n.getApplicationContext();
        this.aTE = z;
        this.aTD = str2;
    }

    /* renamed from: q */
    public void m8834q(Throwable th) {
        Map<String, String> map = CollectionUtils.map("source", this.tag);
        map.put("top_main_method", th.toString());
        map.put("details", StringUtils.emptyIfNull(this.aTD));
        this.sdk.m9156Cs().m9559a(C1787r.a.TASK_EXCEPTION, map);
    }
}
