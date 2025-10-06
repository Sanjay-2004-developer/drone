package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.videocommon.download.g;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DownLoadH5SourceListener.java */
/* loaded from: classes4.dex */
public final class b implements g.c {

    /* renamed from: a, reason: collision with root package name */
    private static String f16914a = "DownLoadH5SourceListener";

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentMap<String, b> f16915b;

    /* renamed from: c, reason: collision with root package name */
    private k f16916c;

    /* renamed from: d, reason: collision with root package name */
    private CopyOnWriteArrayList<g.d> f16917d;

    /* renamed from: e, reason: collision with root package name */
    private String f16918e;

    @Override // com.mbridge.msdk.videocommon.download.g.c
    public final void a() {
    }

    public b(ConcurrentMap<String, b> concurrentMap, k kVar, g.d dVar, String str) {
        CopyOnWriteArrayList<g.d> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f16917d = copyOnWriteArrayList;
        this.f16915b = concurrentMap;
        this.f16916c = kVar;
        copyOnWriteArrayList.add(dVar);
        this.f16918e = str;
    }

    public final void a(g.d dVar) {
        this.f16917d.add(dVar);
    }

    @Override // com.mbridge.msdk.videocommon.download.g.c
    public final void a(String str, byte[] bArr, String str2) {
        ConcurrentMap<String, b> concurrentMap;
        String str3;
        String str4 = "";
        try {
            concurrentMap = this.f16915b;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            try {
                str4 = e2.getMessage();
            } catch (Throwable th) {
                aa.b(f16914a, th.getMessage(), th);
            }
        }
        if (concurrentMap == null) {
            Iterator<g.d> it = this.f16917d.iterator();
            while (it.hasNext()) {
                g.d next = it.next();
                if (next != null) {
                    next.a(str2, "mResDownloadingMap  is null");
                    this.f16917d.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(str2)) {
            this.f16915b.remove(str2);
        }
        if (bArr == null || bArr.length <= 0) {
            str3 = "response data is error";
        } else {
            String a2 = this.f16916c.a(str2, bArr);
            if (TextUtils.isEmpty(a2)) {
                Iterator<g.d> it2 = this.f16917d.iterator();
                while (it2.hasNext()) {
                    g.d next2 = it2.next();
                    if (next2 != null) {
                        next2.a(str2, "", false);
                        this.f16917d.remove(next2);
                    }
                }
                return;
            }
            str3 = "data save failed:" + a2;
        }
        str4 = str3;
        Iterator<g.d> it3 = this.f16917d.iterator();
        while (it3.hasNext()) {
            g.d next3 = it3.next();
            if (next3 != null) {
                next3.a(str2, str4);
            }
        }
    }

    @Override // com.mbridge.msdk.videocommon.download.g.c
    public final void a(String str) {
        ConcurrentMap<String, b> concurrentMap;
        try {
            concurrentMap = this.f16915b;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            try {
                str = e2.getMessage();
            } catch (Throwable th) {
                aa.b(f16914a, th.getMessage(), th);
            }
        }
        if (concurrentMap == null) {
            Iterator<g.d> it = this.f16917d.iterator();
            while (it.hasNext()) {
                g.d next = it.next();
                if (next != null) {
                    next.a(this.f16918e, "mResDownloadingMap  is null");
                    this.f16917d.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.f16918e)) {
            this.f16915b.remove(this.f16918e);
        }
        Iterator<g.d> it2 = this.f16917d.iterator();
        while (it2.hasNext()) {
            g.d next2 = it2.next();
            if (next2 != null) {
                next2.a(this.f16918e, str);
                this.f16917d.remove(next2);
            }
        }
    }
}
