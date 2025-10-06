package com.bykv.p106vk.openvk.preload.geckox.statistic;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2065e;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2067g;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2068h;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2091a;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2100h;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: UpdateListeners.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.statistic.b */
/* loaded from: classes.dex */
public final class C2089b {
    /* renamed from: a */
    public static AbstractC2004a m11033a(final C2031b c2031b) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.1
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: c */
            public final <T> void mo10923c(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10923c(interfaceC2003b, abstractC2007d);
                try {
                    C2090c.m11037a(C2031b.this, C2088a.m11029a(abstractC2007d.f6533f));
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onEnd", "");
                    if ((abstractC2007d instanceof C2065e) && (abstractC2007d.f6530c instanceof Map)) {
                        JSONObject jSONObject = C2031b.this.f6614r;
                        String simpleName = abstractC2007d.getClass().getSimpleName();
                        Map map = (Map) abstractC2007d.f6530c;
                        Map map2 = map;
                        jSONObject.put(simpleName, map.get("cca47107bfcbdb211d88f3385aeede40"));
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onException", th.toString());
                    C2090c.m11037a(C2031b.this, C2088a.m11029a(abstractC2007d.f6533f));
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onChainException", th.toString());
                    C2090c.m11037a(C2031b.this, C2088a.m11029a(abstractC2007d.f6533f));
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* renamed from: a */
    public static AbstractC2004a m11032a(final Context context) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.4
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                Pair pair = (Pair) interfaceC2003b.mo10918b(C2067g.class);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) pair.second).getChannel());
                m11030a.f6762v = ((Uri) pair.first).toString();
                m11030a.f6756p = C2100h.m11067a(context);
                m11030a.f6764x = SystemClock.uptimeMillis();
                m11030a.f6758r = Long.valueOf(((UpdatePackage) pair.second).getFullPackage().getId());
                m11030a.f6743c = ((UpdatePackage) pair.second).getChannel();
                if (!TextUtils.isEmpty(((UpdatePackage) pair.second).getAccessKey())) {
                    m11030a.f6741a = ((UpdatePackage) pair.second).getAccessKey();
                }
                if (TextUtils.isEmpty(((UpdatePackage) pair.second).getGroupName())) {
                    return;
                }
                m11030a.f6742b = ((UpdatePackage) pair.second).getGroupName();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2067g.class)).second).getChannel());
                m11030a.f6736B = true;
                m11030a.f6765y = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                Pair pair = (Pair) interfaceC2003b.mo10918b(C2067g.class);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) pair.second).getChannel());
                String uri = ((Uri) pair.first).toString();
                m11030a.f6736B = false;
                m11030a.f6765y = SystemClock.uptimeMillis();
                m11030a.f6763w.add(new StatisticModel.PackageStatisticModel.DownloadFailRecords(uri, th.getMessage()));
            }
        };
    }

    /* renamed from: b */
    public static AbstractC2004a m11034b(final Context context) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.5
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                Pair pair = (Pair) interfaceC2003b.mo10918b(C2068h.class);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) pair.second).getChannel());
                m11030a.f6744d = ((Uri) pair.first).toString();
                m11030a.f6756p = C2100h.m11067a(context);
                m11030a.f6746f = SystemClock.uptimeMillis();
                m11030a.f6757q = Long.valueOf(((UpdatePackage) pair.second).getPatch().getId());
                m11030a.f6758r = Long.valueOf(((UpdatePackage) pair.second).getFullPackage().getId());
                m11030a.f6743c = ((UpdatePackage) pair.second).getChannel();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) ((Pair) interfaceC2003b.mo10918b(C2068h.class)).second).getChannel());
                m11030a.f6748h = true;
                m11030a.f6747g = SystemClock.uptimeMillis();
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                Pair pair = (Pair) interfaceC2003b.mo10918b(C2068h.class);
                C2091a m11030a = C2088a.m11029a(abstractC2007d.f6533f).m11030a(((UpdatePackage) pair.second).getChannel());
                String uri = ((Uri) pair.first).toString();
                m11030a.f6748h = false;
                m11030a.f6747g = SystemClock.uptimeMillis();
                m11030a.f6745e.add(new StatisticModel.PackageStatisticModel.DownloadFailRecords(uri, th.getMessage()));
            }
        };
    }
}
