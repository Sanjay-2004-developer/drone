package com.bykv.vk.openvk.component.video.a.a.a;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: MediaCacheDirImpl.java */
/* loaded from: classes.dex */
public class a implements com.bykv.vk.openvk.component.video.api.a.b {

    /* renamed from: a, reason: collision with root package name */
    private String f1384a = "video_reward_full";

    /* renamed from: b, reason: collision with root package name */
    private String f1385b = "video_brand";

    /* renamed from: c, reason: collision with root package name */
    private String f1386c = "video_splash";

    /* renamed from: d, reason: collision with root package name */
    private String f1387d = "video_default";

    /* renamed from: e, reason: collision with root package name */
    private String f1388e = null;

    /* renamed from: f, reason: collision with root package name */
    private String f1389f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f1390g = null;

    /* renamed from: h, reason: collision with root package name */
    private String f1391h = null;

    /* renamed from: i, reason: collision with root package name */
    private String f1392i = null;

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public void a(String str) {
        this.f1388e = str;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public String c() {
        if (this.f1392i == null) {
            this.f1392i = this.f1388e + File.separator + this.f1387d;
            File file = new File(this.f1392i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f1392i;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public String a() {
        if (this.f1389f == null) {
            this.f1389f = this.f1388e + File.separator + this.f1384a;
            File file = new File(this.f1389f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f1389f;
    }

    public String e() {
        if (this.f1390g == null) {
            this.f1390g = this.f1388e + File.separator + this.f1385b;
            File file = new File(this.f1390g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f1390g;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public String b() {
        if (this.f1391h == null) {
            this.f1391h = this.f1388e + File.separator + this.f1386c;
            File file = new File(this.f1391h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f1391h;
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public synchronized void d() {
        com.bykv.vk.openvk.component.video.api.f.c.b("Exec clear video cache ");
        com.bykv.vk.openvk.component.video.api.f.c.b(this.f1388e);
        List<com.bykv.vk.openvk.component.video.api.a.a> f2 = f();
        if (Build.VERSION.SDK_INT >= 23) {
            Set<String> set = null;
            for (com.bykv.vk.openvk.component.video.api.a.a aVar : f2) {
                File[] a2 = aVar.a();
                if (a2 != null && a2.length >= aVar.b()) {
                    if (set == null) {
                        set = g();
                    }
                    int b2 = aVar.b() - 2;
                    if (b2 < 0) {
                        b2 = 0;
                    }
                    a(aVar.a(), b2, set);
                }
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (TextUtils.isEmpty(cVar.b()) || TextUtils.isEmpty(cVar.n())) {
            return false;
        }
        return new File(cVar.b(), cVar.n()).exists();
    }

    @Override // com.bykv.vk.openvk.component.video.api.a.b
    public long b(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (TextUtils.isEmpty(cVar.b()) || TextUtils.isEmpty(cVar.n())) {
            return 0L;
        }
        return com.bykv.vk.openvk.component.video.a.e.b.a(cVar.b(), cVar.n());
    }

    private static void a(File[] fileArr, int i2, Set<String> set) {
        if (i2 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i2) {
                    List asList = Arrays.asList(fileArr);
                    Collections.sort(asList, new Comparator<File>() { // from class: com.bykv.vk.openvk.component.video.a.a.a.a.1
                        @Override // java.util.Comparator
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long lastModified = file2.lastModified() - file.lastModified();
                            if (lastModified == 0) {
                                return 0;
                            }
                            return lastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i2 < asList.size()) {
                        File file = (File) asList.get(i2);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) asList.get(i2)).delete();
                        }
                        i2++;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private List<com.bykv.vk.openvk.component.video.api.a.a> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.component.video.api.a.a(new File(a()).listFiles(), com.bykv.vk.openvk.component.video.a.a.c()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.a.a(new File(b()).listFiles(), com.bykv.vk.openvk.component.video.a.a.b()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.a.a(new File(e()).listFiles(), com.bykv.vk.openvk.component.video.a.a.d()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.a.a(new File(c()).listFiles(), com.bykv.vk.openvk.component.video.a.a.e()));
        return arrayList;
    }

    private Set<String> g() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.component.video.a.a.a aVar : com.bykv.vk.openvk.component.video.a.a.a.f1379a.values()) {
            if (aVar != null && aVar.a() != null) {
                com.bykv.vk.openvk.component.video.api.c.c a2 = aVar.a();
                hashSet.add(com.bykv.vk.openvk.component.video.a.e.b.b(a2.b(), a2.n()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.component.video.a.e.b.c(a2.b(), a2.n()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.component.video.a.a.b.b bVar : com.bykv.vk.openvk.component.video.a.a.b.c.f1413a.values()) {
            if (bVar != null && bVar.a() != null) {
                com.bykv.vk.openvk.component.video.api.c.c a3 = bVar.a();
                hashSet.add(com.bykv.vk.openvk.component.video.a.e.b.b(a3.b(), a3.n()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.component.video.a.e.b.c(a3.b(), a3.n()).getAbsolutePath());
            }
        }
        return hashSet;
    }
}
