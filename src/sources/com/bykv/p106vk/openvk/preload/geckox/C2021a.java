package com.bykv.p106vk.openvk.preload.geckox;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2064d;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2065e;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2067g;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2068h;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p146a.C2044a;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p146a.C2045b;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p146a.C2046c;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p147b.C2047a;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p147b.C2048b;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p147b.C2049c;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p147b.C2050d;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p147b.C2051e;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a.C2053a;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a.C2054b;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a.C2056d;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b.C2057a;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b.C2058b;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b.C2059c;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b.C2060d;
import com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p150b.C2062f;
import com.bykv.p106vk.openvk.preload.geckox.p151e.C2071b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.C2089b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2091a;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: GeckoClient.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.a */
/* loaded from: classes.dex */
public final class C2021a {

    /* renamed from: c */
    C2031b f6565c;

    /* renamed from: d */
    File f6566d;

    /* renamed from: e */
    private final List<String> f6567e = new ArrayList();

    /* renamed from: a */
    C2071b f6563a = new C2071b();

    /* renamed from: b */
    Queue<String> f6564b = new LinkedBlockingQueue();

    C2021a(C2031b c2031b) {
        this.f6565c = c2031b;
        File file = c2031b.f6612p;
        this.f6566d = file;
        file.mkdirs();
        C2031b c2031b2 = this.f6565c;
        m10946a(C2065e.class, C2089b.m11033a(c2031b2));
        m10946a(C2064d.class, C2089b.m11033a(c2031b2));
        m10946a(C2049c.class, C2089b.m11034b(c2031b2.f6597a));
        m10946a(C2048b.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.6
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel()).f6749i = true;
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6749i = false;
                m11030a.f6752l = SystemClock.uptimeMillis();
                m11030a.f6759s = th.getMessage();
            }
        });
        m10946a(C2050d.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.7
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = true;
                m11030a.f6753m = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = false;
                m11030a.f6753m = SystemClock.uptimeMillis();
                m11030a.f6760t = th.getMessage();
            }
        });
        m10946a(C2047a.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.8
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = true;
                m11030a.f6754n = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = false;
                m11030a.f6754n = SystemClock.uptimeMillis();
                m11030a.f6760t = th.getMessage();
            }
        });
        m10946a(C2051e.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.11
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6751k = true;
                m11030a.f6755o = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6751k = false;
                m11030a.f6761u = th.getMessage();
                m11030a.f6755o = SystemClock.uptimeMillis();
            }
        });
        m10946a(C2045b.class, C2089b.m11032a(c2031b2.f6597a));
        m10946a(C2044a.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.9
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6737C = true;
                m11030a.f6766z = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6737C = false;
                m11030a.f6766z = SystemClock.uptimeMillis();
                m11030a.f6739E = th.getMessage();
            }
        });
        m10946a(C2046c.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.10
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6738D = true;
                m11030a.f6735A = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6738D = false;
                m11030a.f6735A = SystemClock.uptimeMillis();
                m11030a.f6740F = th.getMessage();
            }
        });
        m10946a(C2059c.class, C2089b.m11034b(c2031b2.f6597a));
        m10946a(C2058b.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.6
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel()).f6749i = true;
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6749i = false;
                m11030a.f6752l = SystemClock.uptimeMillis();
                m11030a.f6759s = th.getMessage();
            }
        });
        m10946a(C2060d.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.7
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = true;
                m11030a.f6753m = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = false;
                m11030a.f6753m = SystemClock.uptimeMillis();
                m11030a.f6760t = th.getMessage();
            }
        });
        m10946a(C2057a.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.8
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = true;
                m11030a.f6754n = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6750j = false;
                m11030a.f6754n = SystemClock.uptimeMillis();
                m11030a.f6760t = th.getMessage();
            }
        });
        m10946a(C2062f.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.3
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6751k = false;
                m11030a.f6755o = SystemClock.uptimeMillis();
                m11030a.f6761u = th.getMessage();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6751k = false;
                m11030a.f6755o = SystemClock.uptimeMillis();
                m11030a.f6740F = th.getMessage();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: c */
            public final <T> void mo10923c(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10923c(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6751k = true;
                m11030a.f6755o = SystemClock.uptimeMillis();
            }
        });
        m10946a(C2054b.class, C2089b.m11032a(c2031b2.f6597a));
        m10946a(C2053a.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.9
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6737C = true;
                m11030a.f6766z = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6737C = false;
                m11030a.f6766z = SystemClock.uptimeMillis();
                m11030a.f6739E = th.getMessage();
            }
        });
        m10946a(C2056d.class, new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.2
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6738D = false;
                m11030a.f6735A = SystemClock.uptimeMillis();
                m11030a.f6740F = th.getMessage();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6738D = false;
                m11030a.f6735A = SystemClock.uptimeMillis();
                m11030a.f6740F = th.getMessage();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: c */
            public final <T> void mo10923c(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10923c(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6738D = true;
                m11030a.f6735A = SystemClock.uptimeMillis();
            }
        });
    }

    /* renamed from: a */
    final boolean m10948a(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map.isEmpty()) {
            return true;
        }
        List<String> list = this.f6565c.f6603g;
        for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
            Iterator<String> it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), entry.getKey())) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    final boolean m10947a() {
        List<String> list = this.f6565c.f6604h;
        List<String> list2 = this.f6565c.f6603g;
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return false;
        }
        for (String str : list2) {
            Iterator<String> it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next())) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private void m10946a(Class<? extends AbstractC2007d<?, ?>> cls, AbstractC2004a abstractC2004a) {
        this.f6563a.m11000a(cls, abstractC2004a);
    }
}
