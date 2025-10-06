package com.bytedance.sdk.openadsdk.core.video.p253b;

import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.openadsdk.p216a.C2564b;
import java.io.File;
import java.util.List;

/* compiled from: TotalCountLruDiskDir.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.b.c */
/* loaded from: classes2.dex */
public class C3013c extends C2564b {
    public C3013c(int i2, int i3) {
        super(i2, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p216a.C2564b, com.bytedance.sdk.openadsdk.p216a.AbstractC2563a
    /* renamed from: a */
    protected void mo13670a(List<File> list) {
        int size = list.size();
        if (mo13671a(0L, size)) {
            return;
        }
        for (File file : list) {
            C2522f.m13452c(file);
            size--;
            if (mo13672a(file, 0L, size)) {
                return;
            }
        }
    }
}
