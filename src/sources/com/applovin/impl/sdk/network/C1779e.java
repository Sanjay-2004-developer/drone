package com.applovin.impl.sdk.network;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1779e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.applovin.impl.sdk.network.e */
/* loaded from: classes.dex */
public class C1779e {
    private final PriorityBlockingQueue<b> aHR = new PriorityBlockingQueue<>();
    private final C1760n sdk;

    public C1779e(C1760n c1760n) {
        this.sdk = c1760n;
    }

    public void start() {
        for (int i2 = 0; i2 < ((Integer) this.sdk.m9165a(C1709b.aKB)).intValue(); i2++) {
            new a(this.aHR, i2, this.sdk).start();
        }
    }

    /* renamed from: a */
    public void m9270a(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.aHR.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.sdk.network.e$a */
    static class a extends Thread {
        private final BlockingQueue<b> aHS;
        private final C1760n sdk;

        private a(BlockingQueue<b> blockingQueue, int i2, C1760n c1760n) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (c1760n == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.aHS = blockingQueue;
            this.sdk = c1760n;
            setPriority(((Integer) c1760n.m9165a(C1709b.aQK)).intValue());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    m9271Ih();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        /* renamed from: Ih */
        private void m9271Ih() throws InterruptedException {
            m9273b(this.aHS.take());
        }

        /* renamed from: b */
        private void m9273b(final b bVar) {
            HttpURLConnection httpURLConnection;
            InputStream inputStream;
            long elapsedRealtime;
            InputStream inputStream2;
            byte[] bArr;
            byte[] bArr2;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            int i2 = 0;
            byte[] bArr3 = null;
            try {
                httpURLConnection = m9274c(bVar);
                try {
                    if (bVar.aHV != null && bVar.aHV.length > 0) {
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setFixedLengthStreamingMode(bVar.aHV.length);
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        outputStream.write(bVar.aHV);
                        outputStream.close();
                    }
                    elapsedRealtime2 = SystemClock.elapsedRealtime();
                    i2 = httpURLConnection.getResponseCode();
                    long elapsedRealtime3 = SystemClock.elapsedRealtime();
                    if (i2 > 0) {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            bArr2 = C1800i.m9684a(inputStream, this.sdk);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                elapsedRealtime = SystemClock.elapsedRealtime();
                                this.sdk.m9105BN();
                                if (C1820x.m10022Fn()) {
                                    this.sdk.m9105BN().m10031b("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                }
                                if (httpURLConnection != null) {
                                    try {
                                        inputStream2 = httpURLConnection.getErrorStream();
                                    } catch (Throwable unused) {
                                        inputStream2 = null;
                                    }
                                    try {
                                        bArr = C1800i.m9684a(inputStream2, this.sdk);
                                    } catch (Throwable unused2) {
                                        bArr = null;
                                        AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                                        AbstractC1812u.m9917a((Closeable) inputStream2, this.sdk);
                                        AbstractC1812u.m9923a(httpURLConnection, this.sdk);
                                        final c m9310Ip = c.m9299Io().m9314gI(i2).m9311L(bArr3).m9312M(bArr).m9313bR(elapsedRealtime - elapsedRealtime2).m9315o(th).m9310Ip();
                                        bVar.aHX.execute(new Runnable() { // from class: com.applovin.impl.sdk.network.e$a$$ExternalSyntheticLambda0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1779e.a.m9272a(C1779e.b.this, m9310Ip);
                                            }
                                        });
                                    }
                                } else {
                                    inputStream2 = null;
                                    bArr = null;
                                }
                                AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                                AbstractC1812u.m9917a((Closeable) inputStream2, this.sdk);
                                AbstractC1812u.m9923a(httpURLConnection, this.sdk);
                                final c m9310Ip2 = c.m9299Io().m9314gI(i2).m9311L(bArr3).m9312M(bArr).m9313bR(elapsedRealtime - elapsedRealtime2).m9315o(th).m9310Ip();
                                bVar.aHX.execute(new Runnable() { // from class: com.applovin.impl.sdk.network.e$a$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1779e.a.m9272a(C1779e.b.this, m9310Ip2);
                                    }
                                });
                            } catch (Throwable th2) {
                                AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                                AbstractC1812u.m9917a((Closeable) null, this.sdk);
                                AbstractC1812u.m9923a(httpURLConnection, this.sdk);
                                throw th2;
                            }
                        }
                    } else {
                        inputStream = null;
                        bArr2 = null;
                    }
                    AbstractC1812u.m9917a((Closeable) inputStream, this.sdk);
                    AbstractC1812u.m9917a((Closeable) null, this.sdk);
                    AbstractC1812u.m9923a(httpURLConnection, this.sdk);
                    bArr = null;
                    bArr3 = bArr2;
                    elapsedRealtime = elapsedRealtime3;
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStream = null;
            }
            final c m9310Ip22 = c.m9299Io().m9314gI(i2).m9311L(bArr3).m9312M(bArr).m9313bR(elapsedRealtime - elapsedRealtime2).m9315o(th).m9310Ip();
            bVar.aHX.execute(new Runnable() { // from class: com.applovin.impl.sdk.network.e$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1779e.a.m9272a(C1779e.b.this, m9310Ip22);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m9272a(b bVar, c cVar) {
            bVar.aHW.accept(cVar);
        }

        /* renamed from: c */
        private HttpURLConnection m9274c(b bVar) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(bVar.aHr).openConnection();
            httpURLConnection.setRequestMethod(bVar.aHs);
            httpURLConnection.setConnectTimeout(bVar.aHI);
            httpURLConnection.setReadTimeout(bVar.aHI);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!bVar.aHU.isEmpty()) {
                for (Map.Entry entry : bVar.aHU.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    /* renamed from: com.applovin.impl.sdk.network.e$b */
    public static class b implements Comparable<b> {
        private static final AtomicInteger aHT = new AtomicInteger();
        private final int aHI;
        private final Map<String, String> aHU;
        private final byte[] aHV;
        private final Consumer<c> aHW;
        private final Executor aHX;
        private final int aHY;
        private final String aHr;
        private final String aHs;

        private b(a aVar) {
            this.aHr = aVar.aHr;
            this.aHs = aVar.aHs;
            this.aHU = aVar.aHU != null ? aVar.aHU : Collections.emptyMap();
            this.aHV = aVar.aHV;
            this.aHI = aVar.aHI;
            this.aHW = aVar.aHW;
            this.aHX = aVar.aHX;
            this.aHY = aHT.incrementAndGet();
        }

        @Override // java.lang.Comparable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return this.aHY - bVar.aHY;
        }

        /* renamed from: com.applovin.impl.sdk.network.e$b$a */
        public static class a {
            private int aHI;
            private Map<String, String> aHU = new HashMap();
            private byte[] aHV;
            private Consumer<c> aHW;
            private Executor aHX;
            private String aHr;
            private String aHs;

            /* renamed from: cZ */
            public a m9295cZ(String str) {
                this.aHr = str;
                return this;
            }

            /* renamed from: da */
            public a m9296da(String str) {
                this.aHs = str;
                return this;
            }

            /* renamed from: m */
            public a m9298m(Map<String, String> map) {
                if (map == null) {
                    map = new HashMap<>();
                }
                this.aHU = map;
                return this;
            }

            /* renamed from: I */
            public a m9290I(String str, String str2) {
                this.aHU.put(str, str2);
                return this;
            }

            /* renamed from: K */
            public a m9292K(byte[] bArr) {
                this.aHV = bArr;
                return this;
            }

            /* renamed from: gH */
            public a m9297gH(int i2) {
                this.aHI = i2;
                return this;
            }

            /* renamed from: a */
            public a m9293a(Consumer<c> consumer) {
                this.aHW = consumer;
                return this;
            }

            /* renamed from: a */
            public a m9294a(Executor executor) {
                this.aHX = executor;
                return this;
            }

            /* renamed from: Ii */
            public b m9291Ii() {
                return new b(this);
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.network.e$c */
    public static class c {
        private final byte[] aHZ;
        private final byte[] aIa;
        private final long aIb;
        private final Throwable aIc;
        private final int aaC;

        private c(a aVar) {
            this.aaC = aVar.aaC;
            this.aHZ = aVar.aHZ;
            this.aIa = aVar.aIa;
            this.aIb = aVar.aIb;
            this.aIc = aVar.aIc;
        }

        /* renamed from: Ij */
        public int m9300Ij() throws Throwable {
            Throwable th = this.aIc;
            if (th != null) {
                throw th;
            }
            return this.aaC;
        }

        /* renamed from: Ik */
        public int m9301Ik() {
            return this.aaC;
        }

        /* renamed from: Il */
        public byte[] m9302Il() throws Throwable {
            Throwable th = this.aIc;
            if (th != null) {
                throw th;
            }
            return this.aHZ;
        }

        /* renamed from: Im */
        public byte[] m9303Im() {
            return this.aIa;
        }

        /* renamed from: In */
        public long m9304In() {
            return this.aIb;
        }

        /* renamed from: Io */
        public static a m9299Io() {
            return new a();
        }

        /* renamed from: com.applovin.impl.sdk.network.e$c$a */
        public static class a {
            private byte[] aHZ;
            private byte[] aIa;
            private long aIb;
            private Throwable aIc;
            private int aaC;

            /* renamed from: gI */
            public a m9314gI(int i2) {
                this.aaC = i2;
                return this;
            }

            /* renamed from: L */
            public a m9311L(byte[] bArr) {
                this.aHZ = bArr;
                return this;
            }

            /* renamed from: M */
            public a m9312M(byte[] bArr) {
                this.aIa = bArr;
                return this;
            }

            /* renamed from: o */
            public a m9315o(Throwable th) {
                this.aIc = th;
                return this;
            }

            /* renamed from: bR */
            public a m9313bR(long j2) {
                this.aIb = j2;
                return this;
            }

            /* renamed from: Ip */
            public c m9310Ip() {
                return new c(this);
            }
        }
    }
}
