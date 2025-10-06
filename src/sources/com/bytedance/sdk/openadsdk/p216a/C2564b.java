package com.bytedance.sdk.openadsdk.p216a;

import com.bytedance.sdk.component.utils.C2528l;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: TotalCountLruDiskFile.java */
/* renamed from: com.bytedance.sdk.openadsdk.a.b */
/* loaded from: classes2.dex */
public class C2564b extends AbstractC2563a {

    /* renamed from: a */
    private int f8882a;

    /* renamed from: b */
    private int f8883b;

    /* renamed from: c */
    private volatile boolean f8884c;

    public C2564b(int i2, int i3) {
        this.f8882a = 15;
        this.f8883b = 3;
        if (i2 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f8882a = i2;
        this.f8883b = i3;
    }

    public C2564b(int i2, int i3, boolean z) {
        this.f8882a = 15;
        this.f8883b = 3;
        if (i2 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f8882a = i2;
        this.f8883b = i3;
        this.f8884c = z;
    }

    @Override // com.bytedance.sdk.openadsdk.p216a.AbstractC2563a
    /* renamed from: a */
    protected boolean mo13671a(long j2, int i2) {
        return i2 <= this.f8882a;
    }

    @Override // com.bytedance.sdk.openadsdk.p216a.AbstractC2563a
    /* renamed from: a */
    protected boolean mo13672a(File file, long j2, int i2) {
        return i2 <= this.f8883b;
    }

    @Override // com.bytedance.sdk.openadsdk.p216a.AbstractC2563a
    /* renamed from: a */
    protected void mo13670a(List<File> list) {
        if (this.f8884c) {
            m13676d(list);
            this.f8884c = false;
        } else {
            m13675c(list);
        }
    }

    /* renamed from: c */
    private void m13675c(List<File> list) {
        long b2 = m13673b(list);
        int size = list.size();
        if (mo13671a(b2, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                b2 -= length;
            }
            if (mo13672a(file, b2, size)) {
                return;
            }
        }
    }

    /* renamed from: d */
    private void m13676d(List<File> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                long b2 = m13673b(list);
                int size = list.size();
                boolean mo13671a = mo13671a(b2, size);
                if (mo13671a) {
                    C2528l.m13482c("splashLoadAd", "Do not meet the delete condition, do not perform a delete operation(true)" + mo13671a);
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !mo13671a) {
                        ((Long) entry.getKey()).longValue();
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            b2 -= length;
                        }
                        if (mo13672a(file2, b2, size)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
