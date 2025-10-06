package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.videocommon.download.C8528g;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DownLoadH5SourceListener.java */
/* renamed from: com.mbridge.msdk.videocommon.download.b */
/* loaded from: classes4.dex */
public final class C8523b implements C8528g.c {

    /* renamed from: a */
    private static String f24478a = "DownLoadH5SourceListener";

    /* renamed from: b */
    private ConcurrentMap<String, C8523b> f24479b;

    /* renamed from: c */
    private C8532k f24480c;

    /* renamed from: d */
    private CopyOnWriteArrayList<C8528g.d> f24481d;

    /* renamed from: e */
    private String f24482e;

    @Override // com.mbridge.msdk.videocommon.download.C8528g.c
    /* renamed from: a */
    public final void mo28915a() {
    }

    public C8523b(ConcurrentMap<String, C8523b> concurrentMap, C8532k c8532k, C8528g.d dVar, String str) {
        CopyOnWriteArrayList<C8528g.d> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f24481d = copyOnWriteArrayList;
        this.f24479b = concurrentMap;
        this.f24480c = c8532k;
        copyOnWriteArrayList.add(dVar);
        this.f24482e = str;
    }

    /* renamed from: a */
    public final void m28916a(C8528g.d dVar) {
        this.f24481d.add(dVar);
    }

    @Override // com.mbridge.msdk.videocommon.download.C8528g.c
    /* renamed from: a */
    public final void mo28918a(String str, byte[] bArr, String str2) {
        ConcurrentMap<String, C8523b> concurrentMap;
        String str3;
        String str4 = "";
        try {
            concurrentMap = this.f24479b;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            try {
                str4 = e2.getMessage();
            } catch (Throwable th) {
                C7712aa.m26196b(f24478a, th.getMessage(), th);
            }
        }
        if (concurrentMap == null) {
            Iterator<C8528g.d> it = this.f24481d.iterator();
            while (it.hasNext()) {
                C8528g.d next = it.next();
                if (next != null) {
                    next.mo24033a(str2, "mResDownloadingMap  is null");
                    this.f24481d.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(str2)) {
            this.f24479b.remove(str2);
        }
        if (bArr == null || bArr.length <= 0) {
            str3 = "response data is error";
        } else {
            String m28960a = this.f24480c.m28960a(str2, bArr);
            if (TextUtils.isEmpty(m28960a)) {
                Iterator<C8528g.d> it2 = this.f24481d.iterator();
                while (it2.hasNext()) {
                    C8528g.d next2 = it2.next();
                    if (next2 != null) {
                        next2.mo24034a(str2, "", false);
                        this.f24481d.remove(next2);
                    }
                }
                return;
            }
            str3 = "data save failed:" + m28960a;
        }
        str4 = str3;
        Iterator<C8528g.d> it3 = this.f24481d.iterator();
        while (it3.hasNext()) {
            C8528g.d next3 = it3.next();
            if (next3 != null) {
                next3.mo24033a(str2, str4);
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.download.C8528g.c
    /* renamed from: a */
    public final void mo28917a(String str) {
        ConcurrentMap<String, C8523b> concurrentMap;
        try {
            concurrentMap = this.f24479b;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            try {
                str = e2.getMessage();
            } catch (Throwable th) {
                C7712aa.m26196b(f24478a, th.getMessage(), th);
            }
        }
        if (concurrentMap == null) {
            Iterator<C8528g.d> it = this.f24481d.iterator();
            while (it.hasNext()) {
                C8528g.d next = it.next();
                if (next != null) {
                    next.mo24033a(this.f24482e, "mResDownloadingMap  is null");
                    this.f24481d.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.f24482e)) {
            this.f24479b.remove(this.f24482e);
        }
        Iterator<C8528g.d> it2 = this.f24481d.iterator();
        while (it2.hasNext()) {
            C8528g.d next2 = it2.next();
            if (next2 != null) {
                next2.mo24033a(this.f24482e, str);
                this.f24481d.remove(next2);
            }
        }
    }
}
