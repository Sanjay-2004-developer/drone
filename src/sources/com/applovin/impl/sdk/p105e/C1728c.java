package com.applovin.impl.sdk.p105e;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p104d.C1718e;
import java.io.File;
import java.util.List;

/* renamed from: com.applovin.impl.sdk.e.c */
/* loaded from: classes.dex */
public class C1728c extends AbstractCallableC1722a {
    private final C1718e aHi;
    private final String aTA;
    private final boolean aTB;
    private final a aTC;
    private final List<String> aTp;
    private final AbstractC1694e aiL;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.e.c$a */
    public interface a {
        /* renamed from: q */
        void mo8826q(Uri uri);
    }

    public C1728c(String str, AbstractC1694e abstractC1694e, C1718e c1718e, C1760n c1760n, a aVar) {
        this(str, abstractC1694e, abstractC1694e.m8593Gx(), true, c1718e, c1760n, aVar);
    }

    public C1728c(String str, AbstractC1694e abstractC1694e, List<String> list, boolean z, C1718e c1718e, C1760n c1760n, a aVar) {
        super("AsyncTaskCacheResource", c1760n);
        this.aTA = str;
        this.aiL = abstractC1694e;
        this.aTp = list;
        this.aTB = z;
        this.aHi = c1718e;
        this.sdk = c1760n;
        this.aTC = aVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: Kc, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        if (this.aTn.get()) {
            return false;
        }
        String m9588a = this.sdk.m9140Cc().m9588a(m8804rQ(), this.aTA, this.aiL.getCachePrefix(), this.aTp, this.aTB, this.aHi);
        if (TextUtils.isEmpty(m9588a)) {
            m8828r(null);
            return false;
        }
        if (this.aTn.get()) {
            return false;
        }
        File m9586a = this.sdk.m9140Cc().m9586a(m9588a, m8804rQ());
        if (m9586a == null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Unable to retrieve File for cached filename = " + m9588a);
            }
            m8828r(null);
            return false;
        }
        if (this.aTn.get()) {
            return false;
        }
        Uri fromFile = Uri.fromFile(m9586a);
        if (fromFile == null) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Unable to extract Uri from file");
            }
            m8828r(null);
            return false;
        }
        if (this.aTn.get()) {
            return false;
        }
        m8828r(fromFile);
        return true;
    }

    /* renamed from: r */
    private void m8828r(Uri uri) {
        a aVar;
        if (this.aTn.get() || (aVar = this.aTC) == null) {
            return;
        }
        aVar.mo8826q(uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.aTA.equals(((C1728c) obj).aTA);
    }

    public int hashCode() {
        String str = this.aTA;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
