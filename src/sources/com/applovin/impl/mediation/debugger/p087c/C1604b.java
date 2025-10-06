package com.applovin.impl.mediation.debugger.p087c;

import android.text.TextUtils;
import com.applovin.impl.mediation.debugger.C1588a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.impl.mediation.debugger.c.b */
/* loaded from: classes.dex */
public class C1604b extends AbstractRunnableC1729d {
    private final a apQ;

    /* renamed from: com.applovin.impl.mediation.debugger.c.b$a */
    public interface a {
        /* renamed from: a */
        void mo7750a(C1588a.b bVar);

        /* renamed from: bG */
        void mo7752bG(String str);
    }

    public C1604b(C1760n c1760n, a aVar) {
        super("TaskFetchDeveloperUri", c1760n);
        this.apQ = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String valueOf;
        if (this.sdk.m9112BV() != null) {
            valueOf = String.valueOf(this.sdk.m9111BU().m9513Ej().m9515En());
        } else {
            valueOf = String.valueOf(this.sdk.m9110BS().m9443Db().get("package_name"));
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Looking up developer URI for package name: " + valueOf);
        }
        this.sdk.m9106BO().m8932b(new AbstractC1748w<String>(C1777c.m9227D(this.sdk).mo9260cX("GET").mo9259cW("https://play.google.com/store/apps/details?id=" + valueOf).mo9258ad("").mo9255aS(false).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.mediation.debugger.c.b.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo7545d(String str, int i2) {
                if (TextUtils.isEmpty(str)) {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "No developer URI found - response is empty");
                    }
                    C1604b.this.apQ.mo7750a(C1588a.b.DEVELOPER_URI_NOT_FOUND);
                }
                Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").+?(?=\">)").matcher(str);
                if (matcher.find()) {
                    String group = matcher.group();
                    C1820x c1820x3 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(this.tag, "Found developer URI: " + group);
                    }
                    C1604b.this.apQ.mo7752bG(group);
                    return;
                }
                C1820x c1820x4 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to find developer URI from the Play Store listing metadata");
                }
                C1604b.this.apQ.mo7750a(C1588a.b.DEVELOPER_URI_NOT_FOUND);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, String str2) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch developer URI due to: " + str + ", and received error code: " + i2);
                }
                C1604b.this.apQ.mo7750a(C1588a.b.DEVELOPER_URI_NOT_FOUND);
            }
        });
    }
}
