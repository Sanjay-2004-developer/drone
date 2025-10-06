package com.bykv.p106vk.openvk.preload.geckox.p139a.p140a;

import com.bykv.p106vk.openvk.preload.geckox.p139a.C2030c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: FIFOCachePolicy.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.a.a.e */
/* loaded from: classes.dex */
final class C2027e extends AbstractC2024b {
    C2027e() {
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p139a.p140a.AbstractC2024b
    /* renamed from: a */
    public final void mo10952a(C2023a c2023a, File file, List<String> list) {
        super.mo10952a(c2023a, file, list);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p139a.p140a.AbstractC2024b
    /* renamed from: a */
    public final void mo10951a() {
        List list;
        Iterator<String> it = this.f6592f.iterator();
        while (it.hasNext()) {
            File file = new File(this.f6591e, it.next());
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                list = (listFiles == null || listFiles.length <= 0) ? new ArrayList() : Arrays.asList(listFiles);
                if (list != null && list.size() > 0) {
                    Collections.sort(list, new Comparator<File>() { // from class: com.bykv.vk.openvk.preload.geckox.utils.c.1
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(File file2, File file3) {
                            return Long.compare(file2.lastModified(), file3.lastModified());
                        }
                    });
                }
            } else {
                list = null;
            }
            if (list != null && list.size() > this.f6590d.f6581a) {
                for (File file2 : list.subList(0, list.size() - this.f6590d.f6581a)) {
                    C2030c.m10959b(file2.getAbsolutePath());
                    if (this.f6590d.f6583c != null) {
                        file2.getName();
                    }
                }
            }
        }
    }
}
