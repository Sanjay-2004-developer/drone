package com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p121a.C1920a;
import com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.C1873a;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.C1874a;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b.C1879b;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b.C1880c;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1918b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: MediaCacheDirImpl.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a.a.a */
/* loaded from: classes.dex */
public class C1875a implements InterfaceC1921b {

    /* renamed from: a */
    private String f5827a = "video_reward_full";

    /* renamed from: b */
    private String f5828b = "video_brand";

    /* renamed from: c */
    private String f5829c = "video_splash";

    /* renamed from: d */
    private String f5830d = "video_default";

    /* renamed from: e */
    private String f5831e = null;

    /* renamed from: f */
    private String f5832f = null;

    /* renamed from: g */
    private String f5833g = null;

    /* renamed from: h */
    private String f5834h = null;

    /* renamed from: i */
    private String f5835i = null;

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: a */
    public void mo10120a(String str) {
        this.f5831e = str;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: c */
    public String mo10124c() {
        if (this.f5835i == null) {
            this.f5835i = this.f5831e + File.separator + this.f5830d;
            File file = new File(this.f5835i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f5835i;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: a */
    public String mo10119a() {
        if (this.f5832f == null) {
            this.f5832f = this.f5831e + File.separator + this.f5827a;
            File file = new File(this.f5832f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f5832f;
    }

    /* renamed from: e */
    public String m10126e() {
        if (this.f5833g == null) {
            this.f5833g = this.f5831e + File.separator + this.f5828b;
            File file = new File(this.f5833g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f5833g;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: b */
    public String mo10123b() {
        if (this.f5834h == null) {
            this.f5834h = this.f5831e + File.separator + this.f5829c;
            File file = new File(this.f5834h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f5834h;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: d */
    public synchronized void mo10125d() {
        C1935c.m10694b("Exec clear video cache ");
        C1935c.m10694b(this.f5831e);
        List<C1920a> m10117f = m10117f();
        if (Build.VERSION.SDK_INT >= 23) {
            Set<String> set = null;
            for (C1920a c1920a : m10117f) {
                File[] m10506a = c1920a.m10506a();
                if (m10506a != null && m10506a.length >= c1920a.m10507b()) {
                    if (set == null) {
                        set = m10118g();
                    }
                    int m10507b = c1920a.m10507b() - 2;
                    if (m10507b < 0) {
                        m10507b = 0;
                    }
                    m10116a(c1920a.m10506a(), m10507b, set);
                }
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: a */
    public boolean mo10121a(C1927c c1927c) {
        if (TextUtils.isEmpty(c1927c.m10584b()) || TextUtils.isEmpty(c1927c.m10606n())) {
            return false;
        }
        return new File(c1927c.m10584b(), c1927c.m10606n()).exists();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b
    /* renamed from: b */
    public long mo10122b(C1927c c1927c) {
        if (TextUtils.isEmpty(c1927c.m10584b()) || TextUtils.isEmpty(c1927c.m10606n())) {
            return 0L;
        }
        return C1918b.m10502a(c1927c.m10584b(), c1927c.m10606n());
    }

    /* renamed from: a */
    private static void m10116a(File[] fileArr, int i2, Set<String> set) {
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

    /* renamed from: f */
    private List<C1920a> m10117f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1920a(new File(mo10119a()).listFiles(), C1873a.m10111c()));
        arrayList.add(new C1920a(new File(mo10123b()).listFiles(), C1873a.m10110b()));
        arrayList.add(new C1920a(new File(m10126e()).listFiles(), C1873a.m10112d()));
        arrayList.add(new C1920a(new File(mo10124c()).listFiles(), C1873a.m10113e()));
        return arrayList;
    }

    /* renamed from: g */
    private Set<String> m10118g() {
        HashSet hashSet = new HashSet();
        for (C1874a c1874a : C1874a.f5822a.values()) {
            if (c1874a != null && c1874a.m10115a() != null) {
                C1927c m10115a = c1874a.m10115a();
                hashSet.add(C1918b.m10504b(m10115a.m10584b(), m10115a.m10606n()).getAbsolutePath());
                hashSet.add(C1918b.m10505c(m10115a.m10584b(), m10115a.m10606n()).getAbsolutePath());
            }
        }
        for (C1879b c1879b : C1880c.f5856a.values()) {
            if (c1879b != null && c1879b.m10166a() != null) {
                C1927c m10166a = c1879b.m10166a();
                hashSet.add(C1918b.m10504b(m10166a.m10584b(), m10166a.m10606n()).getAbsolutePath());
                hashSet.add(C1918b.m10505c(m10166a.m10584b(), m10166a.m10606n()).getAbsolutePath());
            }
        }
        return hashSet;
    }
}
