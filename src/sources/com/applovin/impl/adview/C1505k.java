package com.applovin.impl.adview;

import android.os.Handler;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.adview.k */
/* loaded from: classes.dex */
public final class C1505k {
    private final Set<b> ahH = new HashSet();
    private final AtomicInteger ahI = new AtomicInteger();

    /* renamed from: jS */
    private final Handler f5583jS;
    private final C1820x logger;

    /* renamed from: com.applovin.impl.adview.k$a */
    public interface a {
        /* renamed from: rB */
        void mo6852rB();

        /* renamed from: rC */
        boolean mo6853rC();
    }

    public C1505k(Handler handler, C1760n c1760n) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f5583jS = handler;
        this.logger = c1760n.m9105BN();
    }

    public void start() {
        HashSet<b> hashSet = new HashSet(this.ahH);
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int incrementAndGet = this.ahI.incrementAndGet();
        for (b bVar : hashSet) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("CountdownManager", "Starting countdown: " + bVar.getIdentifier() + " for generation " + incrementAndGet + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            m7023a(bVar, incrementAndGet);
        }
    }

    /* renamed from: rA */
    public void m7027rA() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("CountdownManager", "Removing all countdowns...");
        }
        m7025W();
        this.ahH.clear();
    }

    /* renamed from: W */
    public void m7025W() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("CountdownManager", "Stopping countdowns...");
        }
        this.ahI.incrementAndGet();
        this.f5583jS.removeCallbacksAndMessages(null);
    }

    /* renamed from: a */
    public void m7026a(String str, long j2, a aVar) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("Invalid step specified.");
        }
        if (this.f5583jS == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("CountdownManager", "Adding countdown: " + str);
        }
        this.ahH.add(new b(str, j2, aVar));
    }

    /* renamed from: a */
    private void m7023a(final b bVar, final int i2) {
        this.f5583jS.postDelayed(new Runnable() { // from class: com.applovin.impl.adview.k$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1505k.this.m7024b(bVar, i2);
            }
        }, bVar.m7031rD());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7024b(b bVar, int i2) {
        a m7032rE = bVar.m7032rE();
        if (m7032rE.mo6853rC()) {
            if (this.ahI.get() == i2) {
                try {
                    m7032rE.mo6852rB();
                    m7023a(bVar, i2);
                    return;
                } catch (Throwable th) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("CountdownManager", "Encountered error on countdown step for: " + bVar.getIdentifier(), th);
                    }
                    m7027rA();
                    return;
                }
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("CountdownManager", "Killing duplicate countdown from previous generation: " + bVar.getIdentifier());
                return;
            }
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("CountdownManager", "Ending countdown for " + bVar.getIdentifier());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.adview.k$b */
    static class b {
        private final String ahJ;
        private final a ahK;
        private final long ahL;

        private b(String str, long j2, a aVar) {
            this.ahJ = str;
            this.ahL = j2;
            this.ahK = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getIdentifier() {
            return this.ahJ;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: rD */
        public long m7031rD() {
            return this.ahL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: rE */
        public a m7032rE() {
            return this.ahK;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            String str = this.ahJ;
            String str2 = ((b) obj).ahJ;
            return str != null ? str.equalsIgnoreCase(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.ahJ;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CountdownProxy{identifier='" + this.ahJ + "', countdownStepMillis=" + this.ahL + AbstractJsonLexerKt.END_OBJ;
        }
    }
}
